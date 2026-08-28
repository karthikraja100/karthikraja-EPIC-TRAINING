package test;
import java.util.*;
public class MovieRecommendation {
    public static String recommendMovie(int age, String preferred_genre) {
        if (age <= 12) {
            return "Animated Movies";
        } else if (age >= 13 && age <= 18) {
            return "Action Movies";
        } else {
            return "Drama Movies";
        }
    }

    public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = s1.nextInt();
        System.out.print("Enter your preferred genre: ");
        s1.nextLine();
        String preferred_genre = s1.nextLine();
        String recommendation = recommendMovie(age, preferred_genre);
        System.out.println("Recommended movie category: " + recommendation);

        s1.close();
    }
}


