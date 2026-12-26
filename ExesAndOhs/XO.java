package ExesAndOhs;

public class XO {
  
  public static boolean getXO (String str) {
    int equlibrium = 0;
    for (char letter : str.toLowerCase().toCharArray()) {
        if (letter == 'x') {
            equlibrium++;
        } else if (letter == 'o') {
            equlibrium--;
        }
    }
    return equlibrium == 0;
  }
}
