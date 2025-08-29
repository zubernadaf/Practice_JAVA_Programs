//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    String str = "Zuber";
    StringBuilder sb = new StringBuilder();
    for (int i= str.length()-1 ; i>=0 ; i--) {
        sb.append(str.charAt(i));

        System.out.println("Reversed String: " + sb.toString());
    }
    }
}