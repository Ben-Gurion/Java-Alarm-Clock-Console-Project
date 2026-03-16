import javax.sound.sampled.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalTime;

public class AlarmClock implements Runnable{

    private final LocalTime alarmTime;
    private final String alarmFilePath;

    //Constructor
    AlarmClock(LocalTime alarmTime, String alarmFilePath){
        this.alarmTime = alarmTime;
        this.alarmFilePath = alarmFilePath;

    }

    @Override
    public void run(){

        while (LocalTime.now().isBefore(alarmTime)){
            try{
                Thread.sleep(1000);

                int hours = LocalTime.now().getHour();
                int mins = LocalTime.now().getMinute();
                int seconds = LocalTime.now().getSecond();

                System.out.printf("\r%02d:%02d:%02d", hours, mins, seconds);
//                System.out.println(LocalTime.now());
            }catch (InterruptedException e){
                System.out.println("Thread was interrupted");
            }
        }

        System.out.println("\nAlarm Noises");
        playSound(alarmFilePath);

    }

    private void playSound(String alarmFilePath){
        File audioFile = new File(alarmFilePath);

        try(AudioInputStream stream = AudioSystem.getAudioInputStream(audioFile)){
            Clip clip = AudioSystem.getClip();
            clip.open(stream);
            clip.start();

            Thread.sleep(5000);
        } catch (UnsupportedAudioFileException e) {
            System.out.println("Audio File not supported!");
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        } catch (LineUnavailableException e) {
            System.out.println("Audio File not Available");
        }


    }
}
