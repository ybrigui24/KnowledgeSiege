package game;

import user.*;

public class testmain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(ContentLoader.loadProfInfo());
		
		for (User user : UserUtil.loadUser()) {
			
			System.out.println(user.getUsername()+" "+user.getAvatarNumber()+user.getPassword()+" "+user.getHighScore());
			System.out.println(user.getSessions());
		}
		
		

	}

}
