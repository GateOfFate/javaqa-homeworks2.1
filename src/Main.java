//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int amount = 10512; // Cтоимость билета
        int bonus = 20; // Количество рублей для одной бонусной мили
        int summary = amount / bonus; // Количество начисляемых бонусных миль

        System.out.println(summary);

    }
}