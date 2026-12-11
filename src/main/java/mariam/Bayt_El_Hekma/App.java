package mariam.Bayt_El_Hekma;

import java.util.Scanner;

import mariam.Bayt_El_Hekma.member.Member;
import mariam.Bayt_El_Hekma.member.Student;
import mariam.Bayt_El_Hekma.member.Teacher;
import mariam_Bayt_El_Hekma_library.Book;
import mariam_Bayt_El_Hekma_library.DVD;
import mariam_Bayt_El_Hekma_library.Magazine;
import mariam_Bayt_El_Hekma_library.LibraryItem;

public class App {

	private static  Library library;
	private static Scanner scanner;

	public static void main(String[] args) {
		library = new Library();
		scanner = new Scanner(System.in);

		start();
	}

	public static void start() {

		int choice;

		do {
			displayMenu();

			choice = readInt("Enter your choice: ");

			switch (choice) {

			case 1:
				addItem();
				break;

			case 2:
				registerMember();
				break;

			case 3:
				library.displayItems();
				break;

			case 4:
				library.displayMembers();
				break;

			case 5:
				borrowItem();
				break;

			case 6:
				returnItem();
				break;

			case 0:
				System.out.println("Thank you for using Bayt El Hekma Library!");
				break;

			default:
				System.out.println("Invalid choice. Please try again.");
			}

		} while (choice != 0);

		scanner.close();
	}

	private static void displayMenu() {

		System.out.println("\n===== BAYT EL HEKMA LIBRARY =====");
		System.out.println("1. Add Item");
		System.out.println("2. Register Member");
		System.out.println("3. Display All Items");
		System.out.println("4. Display All Members");
		System.out.println("5. Borrow Item");
		System.out.println("6. Return Item");
		System.out.println("0. Exit");
	}

	private static void addItem() {

		System.out.println("\n===== ADD ITEM =====");

		System.out.println("1. Book");
		System.out.println("2. Magazine");
		System.out.println("3. DVD");

		int type = readInt("Choose item type: ");

		int id = readInt("Enter Catalogue ID: ");
		String title = readText("Enter Title: ");

		LibraryItem item = null;

		try {

			switch (type) {

			case 1:
				String author = readText("Enter Author: ");
				item = new Book(id, title, author);
				break;

			case 2:
				int issueNumber = readInt("Enter Issue Number: ");
				item = new Magazine(id, title, issueNumber);
				break;

			case 3:
				int duration = readInt("Enter Duration in Minutes: ");
				item = new DVD(id, title, duration);
				break;

			default:
				System.out.println("Invalid item type.");
				return;
			}

			if (library.addItem(item)) {
				System.out.println("Item added successfully!");
			} else {
				System.out.println("Failed to add item. ID may already exist or library is full.");
			}

		} catch (IllegalArgumentException e) {
			System.out.println("Invalid data: " + e.getMessage());
		}
	}

	private static void registerMember() {

		System.out.println("\n===== REGISTER MEMBER =====");

		System.out.println("1. Student");
		System.out.println("2. Teacher");

		int type = readInt("Choose member type: ");

		int id = readInt("Enter Membership ID: ");
		String name = readText("Enter Name: ");

		Member member = null;

		try {

			switch (type) {

			case 1:
				int grade = readInt("Enter Grade (1-12): ");
				member = new Student(id, name, grade);
				break;

			case 2:
				String department = readText("Enter Department: ");
				member = new Teacher(id, name, department);
				break;

			default:
				System.out.println("Invalid member type.");
				return;
			}

			if (library.registerMember(member)) {
				System.out.println("Member registered successfully!");
			} else {
				System.out.println("Failed to register member. ID may already exist or library is full.");
			}

		} catch (IllegalArgumentException e) {
			System.out.println("Invalid data: " + e.getMessage());
		}
	}

	private static void borrowItem() {

		System.out.println("\n===== BORROW ITEM =====");

		int memberId = readInt("Enter Member ID: ");
		int itemId = readInt("Enter Item ID: ");

		if (library.borrowItem(memberId, itemId)) {
			System.out.println("Borrowing successful!");
		} else {
			System.out.println("Borrowing failed. Please check member, item availability and borrowing limit.");
		}
	}

	private static void returnItem() {

		System.out.println("\n===== RETURN ITEM =====");

		int memberId = readInt("Enter Member ID: ");
		int itemId = readInt("Enter Item ID: ");
		int daysLate = readInt("Enter Late Days: ");

		double fee = library.returnItem(memberId, itemId, daysLate);

		if (fee >= 0) {
			System.out.println("Item returned successfully!");
			System.out.printf("Late Fee: %.2f EGP%n", fee);
		} else {
			System.out.println("Return failed. Please check the entered information.");
		}
	}

	private static int readInt(String message) {

		System.out.print(message);

		int number = scanner.nextInt();
		scanner.nextLine();

		return number;
	}

	private static String readText(String message) {

		while (true) {

			System.out.print(message);

			String input = scanner.nextLine().trim();

			if (!input.isEmpty()) {
				return input;
			}

			System.out.println("Input cannot be empty. Please try again.");
		}
	}

}
