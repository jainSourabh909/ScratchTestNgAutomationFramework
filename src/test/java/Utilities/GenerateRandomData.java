package Utilities;

import java.util.Random;

public class GenerateRandomData {
	
	public static String generateRandomCity() {
	// List of major cities in Rajasthan
    String[] rajasthanCities = {
        "Jaipur", "Jodhpur", "Udaipur", "Kota", "Ajmer",
        "Bikaner", "Alwar", "Bharatpur", "Sikar", "Pali",
        "Chittorgarh", "Tonk", "Bhilwara", "Barmer", "Nagaur",
        "Jhunjhunu", "Hanumangarh", "Sawai Madhopur", "Jaisalmer", "Dholpur"
    };

    // Create a Random object
    Random random = new Random();

    // Generate a random index
    int randomIndex = random.nextInt(rajasthanCities.length);

    // Select and print the random city
    String City = rajasthanCities[randomIndex];
    System.out.println("Randomly selected city from Rajasthan: " + City);
    return City;
	}
	
	public static String generateRandomAddress() {
		// List of major Address in Kota

		String[] areas = {
	            "Talwandi", "Vigyan Nagar", "Mahaveer Nagar", "Rajeev Gandhi Nagar",
	            "Dadabari", "Jawahar Nagar", "Gumanpura", "Chambal Garden Road",
	            "Kunadi", "Anantpura", "Indraprastha Industrial Area", "Borkhera","Teachers Colony"
	        };
	    // Create a Random object
	    Random random = new Random();

	    // Generate a random index
	    int randomIndex = random.nextInt(areas.length);

	    // Select and print the random address in kota
	    String address= areas[randomIndex];
	    System.out.println("Randomly selected Address from Rajasthan: " + address);
	    return address;
		}
	
}

