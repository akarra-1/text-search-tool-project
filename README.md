Text Search Tool
A simple Java program that searches a text file for a user-provided word or phrase and displays the matching lines.

The Problem:
Whenever we look up a question on the internet, there are tons of websites that don't contain the
information we're looking for, or talk about a slightly different topic. It's really time consuming
to open and read multiple to just figure out whether its even relevant to my question. This project
aims to make that easier by searching text files for specific words or phrases, helping users
identify potentially relevant information before spending time reading it in detail.

How It Works:
1. The user enters a search word or phrase.
2. The program checks whether the input is empty.
3. The program opens article.txt and reads it one line at a time.
4. Each line is checked for the search term.
5. Matching lines and their line numbers are displayed.
6. The program displays whether the search term was found.
7. If the file cannot be read, an error message is displayed.

Roadmap:
- [x] Read text file using BufferedReader
- [x] Accept user search term using Scanner
- [x] Search for a word or phrase
- [x] Handle empty input and file-reading errors
- [x] Display matching lines
- [x] Display line numbers for matching lines
- [x] Test different search terms and edge cases
- [ ] Support case-insensitive searching
- [ ] Support searching multiple terms

Instructions for setup:
1. git clone https://github.com/akarra-1/text-search-tool-project.git (clone the repository)
2. cd text-search-tool-project (navigates into project directory)
3. javac src/TextSearchTool.java (compiles the java program)
4. java -cp src TextSearchTool (runs the program)
5. Enter a word or phrase when prompted. The program will search the article.txt file, and display
any matching lines along with their line numbers.

Example:
Suppose article.txt contains:
Java is a programming language.
Java is commonly used to develop software applications.
Object-oriented programming is an important concept in java.
Python is another popular programming language.

Then, it would produce:
Enter search term: Python
You entered: Python
Line 4: Python is another popular programming language.
Search term found!

Otherwise, if it doesn't appear in the file, it'll display: Search term not found.

Tech Stack:
Programming language: Java
User Input: java.util.Scanner
File Reading: java.io.BufferedReader
Error handling: java exception handling
Input files: plain-text .txt files

System Diagram:
![System Diagram](images/system-diagram.png)

Demo:
Video Link: https://drive.google.com/file/d/1sdFgh4sNs-thiKsnihunTFjlOCuGPh6I/view?usp=sharing
