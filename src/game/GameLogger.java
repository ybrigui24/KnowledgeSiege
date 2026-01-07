package game;

import java.nio.file.*;


import java.io.*;
import java.util.*;





/**
 * an abstract utility class that contains a log method to log a string message in the log.txt of the file.
 */
public abstract class GameLogger {
	
	
	
	
	
	public static void log (String msg) {
		
		try (BufferedWriter writer = new BufferedWriter(new FileWriter("data/log.txt", true));) {
			
			//System.out.println("here1");
			
			
			
			writer.write(msg+"\n");
			
			
			//System.out.println("here2");
			
			
		} catch (Exception e) {
			//System.out.println("here3");
			System.err.println(e.getMessage());		
			
	    }
		
		
		
	}
	
	
	

}
