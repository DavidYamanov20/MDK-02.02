//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String start = "Привет! Меня зовут ";

        StringBuilder hello = new StringBuilder(); // создайте StringBuilder с началом start
        hello.append("Давид");
        hello.append(". Я из города ");
        hello.append("Зеленодольск");


        String asString = start + hello.toString();
        System.out.println(asString);

    }
}