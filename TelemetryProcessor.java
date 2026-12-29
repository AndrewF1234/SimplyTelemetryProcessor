import java.util.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
import java.io.InputStreamReader;

public class TelemetryProcessor {
    public static void main(String[] args) {
        try(BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.contains(",")) {
                    System.err.println("Invalid record: " + line);
                }
                else {
                    String[] str = line.split(",");

                    String sensor = str[0];
                    int temperature = Integer.valueOf(str[1]);
                    if (temperature >= 35) {
                        System.out.println("Alert " + sensor + " Temperature=" + temperature);
                    }
                }
                
            }
        } catch (IOException e) {
            System.err.println("Error : " + e);
        }
        
    }
    


}