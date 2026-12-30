import java.util.Scanner;
public class Recommendation {
    static String findMovie (int movieGenre) {
        switch (movieGenre) {
            case 1:
                return "The Iron Lung";
            case 2:
                return "Obsession";
            case 3:
                return "Project Hail Mary";
            case 4:
                return "Spider Man: Brand New Day";
            case 5:
                return "The Oddyssey";
            case 6:
                return "Michael";
            default:
                return "Could not find your movie!";
    }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String movieOne = findMovie(1);
        String movieTwo = findMovie(2);
        String movieThree = findMovie(3);
        String movieFour = findMovie(4);
        String movieFive = findMovie(5);
        String movieSix = findMovie(6);
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Enter your age (as an integer): ");
        int age = scanner.nextInt();
        System.out.println("Do you prefer video games or books? (Enter 'video games' or 'books' -- answer THIS prompt if you're under 18): ");
        String preference = scanner.nextLine();
        System.out.println("Do you prefer thrillers or action movies? (Enter 'thriller' or 'action' -- answer THIS prompt if you're above 18): ");
        String genre = scanner.nextLine();
        System.out.println("Do you prefer franchise movies or standalone movies? (Enter 'franchise' or 'standalone'): ");
        String franchisePreference = scanner.nextLine();

        // Process the user's input and provide movie recommendations
        System.out.println("Thank you for filling this out, " + name + "! Here are some movie recommendations for you:");
        if (age < 18) {
            System.out.println("Since you're under 18, we recommend:");
            if (preference.equals("video games")) {
                System.out.println(movieOne);
            } else {
                System.out.println(movieThree);
            }
        } else {
            System.out.println("Since you're 18 or older, we recommend:");
            if (genre.equals("thriller")) {
                System.out.println(movieTwo);
            } else {
                System.out.println(movieFive);
            }
        }

        if (franchisePreference.equals("franchise")) {
            System.out.println("As you prefer franchise movies, you might also like:");
            System.out.println(movieFour);
        } else {
            System.out.println("As you prefer standalone movies, you might also like:");
            System.out.println(movieSix);
        }
        scanner.close();
    }
    
}

         
