package sr;

import java.util.Scanner;

public class weatherdataanalyser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter City Name: ");
		String city = sc.nextLine();
		
		System.out.print("Enter Temperature: ");
		float temp = sc.nextFloat();
		
		int threshold = 30;
		boolean isHot;
		
		if (temp > threshold) {
			isHot = true;
			System.out.println("\nCity: " + city);
			System.out.println("Temperature: " + temp + "C");
			System.out.println("Condition: Hot Day");
		}
		else {
			isHot = false;
			System.out.println("\nCity: " + city);
			System.out.println("Temperature: " + temp + "C");
			System.out.println("Condition: Normal Day");
		}
		WeatherRecord record = new WeatherRecord(city, temp, isHot);
		record.city = city;
		record.Temperature = temp;
		
		record = null;
		
		sc.close();

	}

}

class WeatherRecord {
	String city;
	float Temperature;
	boolean isHot;
	
	WeatherRecord(String city, float Temperature, boolean isHot) {
		this.city = city;
		this.Temperature = Temperature;
		this.isHot = isHot;
	}
}

