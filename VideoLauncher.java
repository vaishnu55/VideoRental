package com.videorental;

import java.util.Scanner;

public class VideoLauncher {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VideoStore store = new VideoStore();
        boolean running = true;

        while (running) {
            System.out.println("\nMAIN MENU\n=========");
            System.out.println("1.Add Videos:");
            System.out.println("2. Check Out Video :");
            System.out.println("3. Return Video :");
            System.out.println("4. Receive Rating :");
            System.out.println("5. List Inventory :");
            System.out.println("6. Exit :");
            System.out.print("Enter your choice (1..6): ");

            String line = sc.nextLine().trim();
            int choice;
            try {
                choice = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Enter a number 1..6.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("\nEnter the name of the video you want to add: ");
                    String nameToAdd = sc.nextLine();
                    store.addVideo(nameToAdd);
                    break;
                case 2:
                    System.out.print("\nEnter the name of the video you want to check out: ");
                    String nameChk = sc.nextLine();
                    store.doCheckout(nameChk);
                    break;
                case 3:
                    System.out.print("\nEnter the name of the video you want to Return: ");
                    String nameRet = sc.nextLine();
                    store.doReturn(nameRet);
                    break;
                case 4:
                    System.out.print("\nEnter the name of the video you want to Rate: ");
                    String nameRate = sc.nextLine();
                    System.out.print("Enter the rating for this video (1-10): ");
                    int rating;
                    try {
                        rating = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid rating. Must be an integer 1-10.");
                        break;
                    }
                    store.receiveRating(nameRate, rating);
                    break;
                case 5:
                    store.listInventory();
                    break;
                case 6:
                    System.out.println("Exiting...!! Thanks for using the application.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Enter 1..6.");
            }
        }
        sc.close();
    }
}
