
import java.util.Random;
import java.util.Scanner;

public class BirthdayWishesGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] wishes = {
            "Happy Birthday! May all your dreams come true!",
            "Wishing you a day full of happiness!",
            "May your life be filled with success and joy!",
            "Have a wonderful birthday celebration!",
            "Stay happy, healthy and keep smiling!",
            "May this year bring you beautiful memories!"
        };

        System.out.println("===== BIRTHDAY WISHES GENERATOR =====");

        System.out.print("Enter the person's name: ");
        String name = sc.nextLine();

        int index = random.nextInt(wishes.length);

        System.out.println("\n🎂 Happy Birthday, " + name + "! 🎂");
        System.out.println(wishes[index]);

        sc.close();
    }
}
