package RaideX;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IllegalMenuWriteException, InterruptedException {
        boolean inMenu = true;
        Scanner write = new Scanner(System.in);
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
                Thread.sleep(1000);
                System.out.println("Ведите ник: ");
                yourName = write.nextLine();
                Thread.sleep(1000);
                System.out.println("Введите пароль: ");
                yourPass = write.nextLine();
                Thread.sleep(1000);
                System.out.println("Отлично теперь ввойдите");
                inMenu = true;
            }    // Зарегатся.

            if (wI == 1) {
                inMenu = false;
                write.nextLine();
                System.out.println("Войдите");
                System.out.println("Ваш ник: ");
                String interingName = write.nextLine();
                Thread.sleep(1000);
                System.out.println("Ваш пороль: ");
                String interingPass = write.nextLine();
                if (interingName.equals(yourName)) {
                    if (interingPass.equals(yourPass)) {
                        System.out.println("Вы вошли!");
                    }
                } else {
                    System.out.println("Пороль и ник неверные");
                    inMenu = true;
                }
            }

            try {
                MenuNumber(wI);
            } catch (IllegalMenuWriteException e) {
                System.out.println("Недопустимое число: " + e);
            }
        } while(inMenu);
    }
    static void MenuNumber(int i) throws IllegalMenuWriteException {
        if (i < 1) throw new IllegalMenuWriteException(i);
        if (i > 2) throw new IllegalMenuWriteException(i);
    }
}
