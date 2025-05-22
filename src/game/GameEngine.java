package game;

import java.awt.Graphics;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import characters.Keeper;
import characters.SL;
import characters.TA;
import characters.Prof;
import shotbox.ShotBox;
import shotbox.QuestionBox;
import shotbox.InfoBox;
import user.User;
import user.UserUtil;
import user.GameSession;

public class GameEngine {
    public interface GameEventListener {
        void onLevelUp(int newLevel);
        void onGameOver(boolean victory);
    }

    private final User currentUser;
    private final Player player;
    private final List<Keeper> keepers = new ArrayList<>();
    private final List<ShotBox> shotBoxes = new ArrayList<>();

    private final Map<KeeperType,List<String>> questionPool = new EnumMap<>(KeeperType.class);
    private final Map<KeeperType,List<String>> infoPool     = new EnumMap<>(KeeperType.class);
    private final List<GameEventListener> listeners = new ArrayList<>();

    private int currentLevel;
    private int spawnInterval;
    private int winScore;

    private int tickCount;
    private boolean isGameOver;

    private static final SecureRandom RNG = new SecureRandom();
    private static final int SL_SPEED      = 2;
    private static final int TA_SPEED      = 4;
    private static final int PROF_SPEED    = 6;
    private static final int KEEPER_Y      = 50;
    private static final int PLAYER_START_X = Constants.SCREEN_WIDTH / 2;
    private static final int PLAYER_START_Y = Constants.SCREEN_HEIGHT - 60;

    public GameEngine(User user) {
        this.currentUser = user;
        this.player = new Player(PLAYER_START_X, PLAYER_START_Y);
        try {
            questionPool.put(KeeperType.SL,   ContentLoader.loadSlQuestions());
            questionPool.put(KeeperType.TA,   ContentLoader.loadTaQuestions());
            questionPool.put(KeeperType.PROF, ContentLoader.loadProfQuestions());
            infoPool.put   (KeeperType.SL,   ContentLoader.loadSlInfo());
            infoPool.put   (KeeperType.TA,   ContentLoader.loadTaInfo());
            infoPool.put   (KeeperType.PROF, ContentLoader.loadProfInfo());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void addListener(GameEventListener l) {
        listeners.add(l);
    }

    public void startGame() {
        isGameOver   = false;
        currentLevel = 1;
        setupLevel(currentLevel);
    }

    private void setupLevel(int level) {
        keepers.clear();
        shotBoxes.clear();
        tickCount = 0;
        currentLevel = level;
        switch (level) {
            case 1:
                winScore      = 50;
                spawnInterval = 200;
                for (int i = 0; i < 4; i++) {
                    int x = RNG.nextInt(Constants.SCREEN_WIDTH - Player.WIDTH);
                    keepers.add(new SL(x, KEEPER_Y, SL_SPEED));
                }
                break;
            case 2:
                winScore      = 100;
                spawnInterval = 180;
                for (int i = 0; i < 4; i++) {
                    int x = RNG.nextInt(Constants.SCREEN_WIDTH - Player.WIDTH);
                    keepers.add(new SL(x, KEEPER_Y, SL_SPEED));
                }
                for (int i = 0; i < 2; i++) {
                    int x = RNG.nextInt(Constants.SCREEN_WIDTH - Player.WIDTH);
                    keepers.add(new TA(x, KEEPER_Y, TA_SPEED));
                }
                break;
            case 3:
                winScore      = 150;
                spawnInterval = 160;
                for (int i = 0; i < 2; i++) {
                    int x = RNG.nextInt(Constants.SCREEN_WIDTH - Player.WIDTH);
                    keepers.add(new TA(x, KEEPER_Y, TA_SPEED));
                }
                for (int i = 0; i < 2; i++) {
                    int x = RNG.nextInt(Constants.SCREEN_WIDTH - Player.WIDTH);
                    keepers.add(new Prof(x, KEEPER_Y, PROF_SPEED));
                }
                break;
            default:
                winScore      = 150;
                spawnInterval = 160;
                for (int i = 0; i < 2; i++) {
                    int x = RNG.nextInt(Constants.SCREEN_WIDTH - Player.WIDTH);
                    keepers.add(new Prof(x, KEEPER_Y, PROF_SPEED));
                }
        }
        GameLogger.log("Starting level " + currentLevel);
    }

    public void update() {
        if (isGameOver) return;
        tickCount++;
        for (Keeper k : keepers)   k.move(player);
        for (ShotBox sb : shotBoxes) sb.move();
        if (tickCount % spawnInterval == 0) spawnShotBoxes();
        checkCollisions();
        shotBoxes.removeIf(sb -> sb.getY() > Constants.SCREEN_HEIGHT);
        if (player.getHP() <= 0) {
            endGame(false);
        } else if (player.getScore() >= winScore) {
            levelUp();
        }
    }

    private void spawnShotBoxes() {
        for (Keeper k : keepers) {
            KeeperType type = k.getType();
            double questionProb = switch(type) {
                case SL   -> 0.3;
                case TA   -> 0.5;
                case PROF -> 0.7;
            };
            boolean isQuestion = RNG.nextDouble() < questionProb;
            int speed = switch(type) {
                case SL   -> SL_SPEED;
                case TA   -> TA_SPEED;
                case PROF -> PROF_SPEED;
            };
            String text = isQuestion
                ? questionPool.get(type).get(RNG.nextInt(questionPool.get(type).size()))
                : infoPool.get(type).get(RNG.nextInt(infoPool.get(type).size()));
            ShotBox sb = isQuestion
                ? new QuestionBox(k.getX(), KEEPER_Y, speed, text)
                : new InfoBox    (k.getX(), KEEPER_Y, speed, text);
            shotBoxes.add(sb);
        }
    }

    private void checkCollisions() {
        Iterator<ShotBox> it = shotBoxes.iterator();
        while (it.hasNext()) {
            ShotBox sb = it.next();
            if (CollisionChecker.intersects(player, sb)) {
                sb.applyEffect(player);
                GameLogger.log(sb instanceof QuestionBox
                    ? "Hit question → HP=" + player.getHP()
                    : "Collected info → Score=" + player.getScore());
                it.remove();
            }
        }
    }

    private void levelUp() {
        GameLogger.log("Completed level " + currentLevel);
        currentLevel++;
        if (currentLevel > 3) {
            endGame(true);
        } else {
            listeners.forEach(l -> l.onLevelUp(currentLevel));
            setupLevel(currentLevel);
        }
    }

    private void endGame(boolean victory) {
        isGameOver = true;
        GameLogger.log(victory ? "Victory!" : "Game Over");
        int nextSession = currentUser.getSessions().size() + 1;
        GameSession sess = new GameSession(currentLevel, player.getScore(), nextSession);
        currentUser.addSession(sess);
        UserUtil.saveUserProgress(currentUser);
        listeners.forEach(l -> l.onGameOver(victory));
    }

    public void renderAll(Graphics g) {
        player.draw(g);
        for (Keeper k : keepers)   k.draw(g);
        for (ShotBox sb : shotBoxes) sb.draw(g);
        g.drawString("HP: " + player.getHP(), 10, 20);
        g.drawString("Score: " + player.getScore(), 10, 40);
        g.drawString("Level: " + currentLevel, 10, 60);
    }
}
