package Books;

import java.util.ArrayList;
import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ArrayList<Books> books = new ArrayList<>();

		while (true) {
			System.out.println("Name (empty will stop):");
			String name = scanner.nextLine();
			if (name.isEmpty()) {
				break;
			}

			System.out.println("Publication year:");
			int publicationYear = Integer.valueOf(scanner.nextLine());
			Books book = new Books(name, publicationYear);
			if (!books.contains(book)) {
				books.add(book);
			} else {
				System.out.println("The book is already on the list. Let's not add the same book again.");
			}
		}

		// NB! Don't alter the line below!
		System.out.println("Thank you! Books added: " + books.size());
	}
}
