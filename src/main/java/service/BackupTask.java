package service;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BackupTask extends Thread {

    @Override
    public void run() {

        while (true) {

            try {
                Thread.sleep(60000);

                FileInputStream input =
                        new FileInputStream("students.txt");

                FileOutputStream output =
                        new FileOutputStream("students_backup.txt");

                int data;

                while ((data = input.read()) != -1) {
                    output.write(data);
                }

                input.close();
                output.close();

                //System.out.println("Automatic backup completed!");

            } catch (IOException e) {
                System.out.println("Backup failed!");

            } catch (InterruptedException e) {
                System.out.println("Backup thread stopped!");
                break;
            }
        }

    }
}
