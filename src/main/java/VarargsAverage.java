public class VarargsAverage {
    static double calculateAverage(double... numbers) {
        double sum = 0;
        for (double n : numbers) sum += n;
        return numbers.length == 0 ? 0 : sum / numbers.length;
    }
    public static void main(String[] args) {
        System.out.println(calculateAverage(2, 4, 6));
        System.out.println(calculateAverage(1, 2, 3, 4, 5));
    }
}
