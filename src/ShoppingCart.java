public class ShoppingCart {
    public static void main(String[] args) {
        String[] items = {"Товар 1", "Товар 2", "Товар 3"};
        double[] price = {123.0, 456.0, 789.0};
        int[] quantities = {3, 2, 1};
        // Заголовок таблицы
        String header = String.format("%-15s %-10s %-10s %-10s", "Товар", "Цена", "Кол-во", "Итого");
        System.out.println(header);
        System.out.println("---------------------------------------------");
        double totalSum = 0.0; // Переменная для подсчёта общей суммы
        for (int i = 0; i < items.length; i++) {
            double itemsPrice = price[i] * quantities[i];
            totalSum += itemsPrice;
            String row = String.format("%-15s %-10.2f %-10d %-10.2f", items[i], price[i], quantities[i], itemsPrice);
            System.out.println(row);
        }
        System.out.println("---------------------------------------------");
        String totalRow = String.format("%-37s %-10.2f", "Общая сумма:", totalSum);
        System.out.println(totalRow);
    }
}
