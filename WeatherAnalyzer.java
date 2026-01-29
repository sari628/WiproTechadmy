package wiproTechademy;

public class WeatherAnalyzer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        if (args.length < 2) {
		            System.out.println("Please provide City Name and Temperature.");
		            return;
		        }

		        String city = args[0];
		        float temp = Float.parseFloat(args[1]);
		        boolean isHot;
		        final int threshold = 30;
		        if (temp > threshold) {
		            isHot = true;
		        } else {
		            isHot = false;
		        }

		    
		        WeatherRecord record = new WeatherRecord(city, temp);

		        System.out.println("City: " + city);
		        System.out.println("Temperature: " + temp + "°C");

		        if (isHot) {
		            System.out.println("Condition: Hot Day");
		        } else {
		            System.out.println("Condition: Normal Day");
		        }

		   
		        record = null;
		    }
		}

		class WeatherRecord {
		    String city;
		    float temperature;

		    public WeatherRecord(String city, float temperature) {
		        this.city = city;
		        this.temperature = temperature;
		    }
		}

	