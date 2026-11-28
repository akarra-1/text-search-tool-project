import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
public class TextSearchTool {

	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
            System.out.print("Enter search term: ");
            String searchTerm = scanner.nextLine();
            System.out.println("You entered: " + searchTerm);
            try (BufferedReader reader = new BufferedReader(new FileReader("article.txt"))) {
		String line;

		while ((line = reader.readLine()) != null) {
				System.out.println(line);
		}
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
        }
}




