
public class BookFinder {
    static String findBook(int shelfNumber) {
        switch (shelfNumber) {
            case 1:
                return "The Three Body Problem";
            case 2:
                return "The Dark Forest";
            case 3:
                return "Death's End";
            case 4:
                return "The Wandering Earth";
            default:
                return "Could not find your book!";
        }
    }

    public static void main(String[] args) {
        String titleOne = findBook(1);
        String titleThree = findBook(3);
        System.out.println("Shelf one has " + titleOne);
        System.out.println("Shelf three has " + titleThree);
    }
}