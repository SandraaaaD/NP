package math;

import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;

public class Math {
    public static String statistics(List<? extends Number> numbers) {
        DoubleSummaryStatistics doubleSummaryStatistics = new DoubleSummaryStatistics();
        doubleSummaryStatistics=numbers.stream()
                .mapToDouble(number -> number.doubleValue())
                .summaryStatistics();




        return doubleSummaryStatistics.toString();
    }

    static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        String statistiki=statistics(numbers);
        System.out.println(statistiki);
    }
}
