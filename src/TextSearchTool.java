import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
public class TextSearchTool {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter search term: ");
        String searchTerm = scanner.nextLine();

	if (searchTerm.trim().isEmpty()) {
            System.out.println("Search term cannot be empty.");
            return;
        }
        System.out.println("You entered: " + searchTerm);
	boolean found = false;
        try (BufferedReader reader = new BufferedReader(new FileReader("article.txt"))) {
            String line;
            // Count all lines so displayed numbers match the original file.
            int lineNumber = 0;
	    while ((line = reader.readLine()) != null) {
	        lineNumber++;
		// Substring matching allows users to search for phrases as well as words.
		if (line.contains(searchTerm)) {
	            found = true;
		    System.out.println("Line " + lineNumber + ": " + line);
		}
            }
            if (found) {
                System.out.println("Search term found!");
            } else {
                System.out.println("Search term not found.");
            }
	} catch (IOException e) {
	    System.out.println("Error: Could not read article.txt.");
	}
    }
}
