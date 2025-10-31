import java.util.Scanner;

public class MusicPlayerSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MusicLibrary library = new MusicLibrary();

        library.addTrack(new MP3Player("Cha3bi.mp3"));
        library.addTrack(new MP3Player("Rap.mp3"));
        library.addTrack(new CDPlayer("Classic"));
        library.addTrack(new CDPlayer("Rock"));

        int choice;
        do {
            System.out.println("\n=== MUSIC PLAYER SYSTEM ===");
            System.out.println("1. List Tracks");
            System.out.println("2. Play Track");
            System.out.println("3. Pause Track");
            System.out.println("4. Stop Track");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:library.listTrack();
                break;

                case 2:library.listTrack();
                    System.out.println("Enter track number to play : ");
                    library.playTrack(sc.nextInt() - 1);
                    break;
                case 3:
                    library.listTrack();
                    System.out.print("Enter track number to pause: ");
                    library.pauseTrack(sc.nextInt() - 1);
                    break;
                case 4:
                    library.listTrack();
                    System.out.print("Enter track number to stop: ");
                    library.stopTrack(sc.nextInt() - 1);
                    break;
                case 5:
                    System.out.println("🎧 Exiting Music Player. Goodbye!");
                    break;
                default:
                    System.out.println("⚠️ Invalid choice. Try again.");
            }
        } while (choice != 5);
        sc.close();
    }
}
