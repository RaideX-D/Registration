package RaideX;

import java.io.*;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IllegalMenuWriteException, InterruptedException {
        try {
            boolean inMenu = true;
            Scanner write = new Scanner(System.in);
            BufferedWriter bw = new BufferedWriter(new FileWriter("data/users.txt",true));
            BufferedReader br = new BufferedReader(new FileReader("data/users.txt"));
            String fileName = br.readLine();
            String filePass = br.readLine();
            int wI;
            String yourName = "";
            String yourPass = "";

            do {
                System.out.println("Лыыыыл");
                System.out.println();
                System.out.println("1.Войти");
                System.out.println("2.Зарегестрироватся");
                wI = write.nextInt();

                if (wI == 2) {
                    inMenu = false;
                    write.nextLine();
                    System.out.println("Регистрация");
                    Thread.sleep(700);
                    System.out.println("Ведите новый ник: ");
                    yourName = write.nextLine();
                    bw.write(yourName);
                    Thread.sleep(700);
                    System.out.println("Введите новый пароль: ");
                    yourPass = write.nextLine();
                    bw.newLine();
                    bw.write(yourPass);
                    Thread.sleep(700);
                    System.out.println("Отлично теперь ввойдите");
                    bw.flush();
                }    // Зарегатся.

                if (wI == 1) {
                    inMenu = false;
                    write.nextLine();
                    System.out.println("Войдите");
                    System.out.println("Ваш ник: ");
                    String interingName = write.nextLine();
                    Thread.sleep(700);
                    System.out.println("Ваш пороль: ");
                    String interingPass = write.nextLine();
                    br.readLine();
                    if (interingName.equals(fileName) && interingPass.equals(filePass)) {
                        Thread.sleep(700);
                        System.out.println("Вы вошли");
                    } else {
                        Thread.sleep(700);
                        System.out.println("Пароль или ник неверные");
                        inMenu = true;
                    }
                }

                try {
                    MenuNumber(wI);
                } catch (IllegalMenuWriteException e) {
                    System.out.println("Недопустимое число: " + e);
                }
            } while(inMenu);
        } catch (IOException e) {
            System.out.println(e);
        }
    }
    static void MenuNumber(int i) throws IllegalMenuWriteException {
        if (i < 1) throw new IllegalMenuWriteException(i);
        if (i > 2) throw new IllegalMenuWriteException(i);
    }
}
