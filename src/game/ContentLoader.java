package game;

import java.nio.file.Files;

import java.nio.file.Paths;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;



/**
 * an abstract utility class responsible for loading the questions and info from their respective test files giving them as a list through different methods.
 */
public abstract class ContentLoader {
    
	
	public static List<String> loadSlQuestions() {
        List<String> results = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Paths.get("data/questions.txt"))) {
                if (line.startsWith("SL:")) {
                    results.add(line.substring(3).trim());
                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return results;
    }

    public static List<String> loadTaQuestions() {
        List<String> results = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Paths.get("data/questions.txt"))) {
                if (line.startsWith("TA:")) {
                    results.add(line.substring(3).trim());
                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return results;
    }

    public static List<String> loadProfQuestions() {
        List<String> results = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Paths.get("data/questions.txt"))) {
                if (line.startsWith("PROF:")) {
                    results.add(line.substring(5).trim());
                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return results;
    }

    public static List<String> loadSlInfo() {
        List<String> results = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Paths.get("data/info.txt"))) {
                if (line.startsWith("SL:")) {
                    results.add(line.substring(3).trim());
                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return results;
    }

    public static List<String> loadTaInfo() {
        List<String> results = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Paths.get("data/info.txt"))) {
                if (line.startsWith("TA:")) {
                    results.add(line.substring(3).trim());
                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        return results;
    }

    public static List<String> loadProfInfo() {
    	//System.out.println("here");
        List<String> results = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(Paths.get("data/info.txt"))) {
                if (line.startsWith("PROF:")) {
                	//System.out.println("got it");
                    results.add(line.substring(5).trim());
                }
            }
        } catch (IOException e) {
        	//System.out.println("in catch");
            System.err.println(e.getMessage());
        }
        return results;
    }
}
