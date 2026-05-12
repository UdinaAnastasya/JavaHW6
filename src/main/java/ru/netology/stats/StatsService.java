package ru.netology.stats;

public class StatsService {

    //Сумма всех продаж
    public long sumSales(long[] sales) {
        long sumAllSales = 0; // Сумма всех продаж
        for (int i = 0; i < sales.length; i++) {
            sumAllSales = sumAllSales + sales[i];
        }
        return sumAllSales;
    }

    //Средняя сумма продаж в месяц
    public long averageSumSales(long[] sales) {
        return sumSales(sales) / sales.length;
    }

    //Номер месяца, в котором был пик продаж
    public int mounthMaxSales(long[] sales) {
        int maxMonth = 0; // Номер месяца с максимальными продажами из уже просмотренных
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) { // Если в сравниваемом месяце продаж больше, чем в максимальном на данный момент
                maxMonth = i; // запоминаем как максимальный его
            }
        }
        return maxMonth + 1; // Так как индексы массива нумеруются с 0, сдвигаем ответ на 1
    }

    //Номер месяца, c продажами на минимальную сумму
    public int mounthMinSales(long[] sales) {
        int minMonth = 0; // Номер месяца с минимальными продажами из уже просмотренных
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // Если в сравниваемом месяце продаж меньше, чем в минимальном на данный момент
                minMonth = i; // запоминаем его как минимальный
            }
        }
        return minMonth + 1;
    }

    //Количество месяцев, в которых продажи были ниже среднего
    public int monthUnderAverage(long[] sales) {
        int monthAmount = 0; // Счетчик количества месяцев, в которых продажи были ниже среднего
        long averageSales = averageSumSales(sales); // Средняя сумма продаж в месяц
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < averageSales) { // Если в сравниваемом месяце продаж меньше, чем средняя сумма,
                monthAmount++; // увеличиваем счетчик месяцев, в которых продажи были ниже среднего
            }
        }
        return monthAmount;
    }

    //Количество месяцев, в которых продажи были выше среднего
    public int monthBeforeAverage(long[] sales) {
        int monthAmount = 0; // Счетчик количества месяцев, в которых продажи были выше среднего
        long averageSales = averageSumSales(sales); // Средняя сумма продаж в месяц
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > averageSales) { // Если в сравниваемом месяце продаж больше, чем средняя сумма,
                monthAmount++; // увеличиваем счетчик месяцев, в которых продажи были выше среднего
            }
        }
        return monthAmount;
    }

}
