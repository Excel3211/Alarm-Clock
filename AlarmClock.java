import java.util.Scanner;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class AlarmClock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String inputTime;
        LocalTime alarmTime=null;
        String path = "C:\\Desktop\\Study\\Java\\Wildfire - Jessie Villa.wav";
        
        while (alarmTime==null) {
            try {
                System.out.print("Enter an alarm time (HH:MM:SS): ");
                inputTime = sc.nextLine();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                alarmTime = LocalTime.parse(inputTime, formatter);
                System.out.println("Alarm set for " + alarmTime);
                
            } catch (DateTimeParseException e) {
                System.out.println("Invalid input. Please use specified format (HH:MM:SS)\n");
                continue;
            }

            Clock clock=new Clock(alarmTime, path, sc);
            Thread thread =new Thread(clock);
            thread.start();

        }
       
    }
}
