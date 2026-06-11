import java.util.Scanner;
import Service.ReverseWords;

public class Main {
  public static void main(String[] args) {

    System.out.print("Enter the text you want to reverse: ");
    
    boolean isTextEmpty = true;

    Scanner scanner = new Scanner(System.in);
    String text = scanner.nextLine();
    
    while(isTextEmpty){

    if (text.strip().isEmpty() == false) {
      isTextEmpty = false;
      ReverseWords reverseText = new ReverseWords();
      String invertedText = reverseText.reverse(text);
      System.out.println("Reversed text: " + invertedText);

    } 

    if (text.strip().isEmpty() == true) {
      System.out.print("Please enter a valid text: ");
      text = scanner.nextLine();
    }
  }

  scanner.close();
  }
}