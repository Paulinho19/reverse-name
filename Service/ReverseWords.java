package Service;

public class ReverseWords {
  public String reverse(String text){
    String invertedText = new StringBuilder(text).reverse().toString();

    return invertedText;

  }
}