import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //   Java Alarm Clock
        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime alarmTime = null;

        String alarmFilePath = "freesound_alarm.wav";

        while (alarmTime == null){
            try {
                System.out.print("Enter and alarm time (HH:MM:SS): ");
                String inputTime = scanner.next();

                alarmTime = LocalTime.parse(inputTime, formatter);

                System.out.printf("Alarm time set to %s%n", alarmTime);

            }catch (DateTimeParseException e){
                System.out.println("Incorrect Time format. Use HH:mm:ss");
            }
        }

        AlarmClock alarmClock = new AlarmClock(alarmTime, alarmFilePath);
        Thread alarmThread = new Thread(alarmClock);
        alarmThread.start();




        scanner.close();
    }
}
