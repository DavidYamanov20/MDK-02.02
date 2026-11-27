//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FindRepeats findRepeats = new FindRepeats();
        System.out.println(findRepeats.numberOfRepeats("Раз, два, три, раз, раз", "раз")); // 1
        System.out.println(findRepeats.numberOfRepeats("Раз, два, три, раз, раз", "Раз")); // 2
    }
}