package pt.iscte.poo.game;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import pt.iscte.poo.utils.Time;

public class Highscores {
	
	private static List<Integer> scores = new ArrayList<>() ;
	
	static {
        try {
            File file = new File("highscores.txt") ;
            if (file.exists()) {
                Scanner s = new Scanner(file) ;
                while (s.hasNextLine()) {
                	Time scoreTime = new Time(s.nextLine()) ;
                    int score = scoreTime.getSeconds();
                    scores.add(score) ;
                }
                s.close() ;
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
    }
	
	public static void savePlayerScore(int time) {
	  if (!scores.contains(time)) {
		try {
			scores.add(time) ;
			scores.sort((a , b) -> Integer.compare(a , b) ) ;
			if (scores.size() > 10) {
				scores = scores.subList(0 , 10) ;
			}
			PrintWriter w = new PrintWriter (new File("highscores.txt")) ;
			for (int score : scores) {
				Time scoreToTime = Time.convertToTime(score) ;
				w.println(scoreToTime.toString());
			}
			w.close() ;
		} catch (FileNotFoundException e) {
			System.out.println("File not found");
		}
	  }
	}
	
	public static List<Integer> getHighestScores () {
		return scores ;
	}
	
}