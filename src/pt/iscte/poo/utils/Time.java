package pt.iscte.poo.utils;

public class Time {
	
	public static void Main() {
		
		Time time1 = new Time(3 , 15) ;
		Time time2 = new Time("04:45") ;
		
		Time time3 = time1.sum(time2) ;
		Time time4 = time2.sub(time1) ;
		
		System.out.println(time1.toString()) ;
		System.out.println(time2.toString()) ;
		System.out.println(time3.toString()) ;
		System.out.println(time4.toString()) ;
		
		
	}
	
	
	private final int mm ;
	private final int ss ;
	
	public Time (int mm , int ss) {
		if (mm < 0 || ss < 0 || ss >= 60) throw new IllegalArgumentException() ;
		this.mm = mm ;
		this.ss = ss ;
	}
	
	
	public Time (String time) {
		
		String full[] = time.split(":") ;
		if (full.length != 2) throw new IllegalArgumentException ("Argumento não respeita o formato mm:ss") ;
		
		int min = Integer.parseInt(full[0]) ;
		int sec = Integer.parseInt(full[1]) ;
		
		if (min < 0 || sec < 0 || sec >= 60) throw new IllegalArgumentException() ;
		
		this.mm = min ;
		this.ss = sec ;
		
	}
	
	
	public int getMinutes() {
		return mm ;
	}
	
	public int getSeconds() {
		return ss ;
	}	
	
	public int totalSeconds() {
		return getMinutes() * 60 + getSeconds() ;
	}
	
	
	public Time sum(Time other) {
		int totalSeconds = totalSeconds() + other.totalSeconds() ;
		Time time = convertToTime (totalSeconds) ;
		return time ;
	}
	
	
	public Time sub(Time other) {
		
		if(isLessThan(other)) throw new IllegalArgumentException() ;
		
		int totalSeconds = totalSeconds() - other.totalSeconds() ;
		Time time = convertToTime (totalSeconds) ;
		return time ;
		
	}
	
	
	public static Time convertToTime (int seconds) {
		int min = seconds / 60 ;
		int sec = seconds % 60 ;
		Time time = new Time (min , sec) ;
		return time ;
	}
	
	public boolean isLessThan(Time other) {
		return totalSeconds() < other.totalSeconds() ;
	}
	
	public boolean isGreaterThan(Time other) {
		return totalSeconds() > other.totalSeconds() ;
	}
	
	@Override
	public String toString() {
		String time = String.format("%02d:%02d" , getMinutes() , getSeconds()) ;
		return time ;
	}
	
}