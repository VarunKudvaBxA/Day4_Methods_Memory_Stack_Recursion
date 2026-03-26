public class CountDemo {
    static void countDown(int n) {
        if (n == 0) return;
        System.out.print(n + " ");
        countDown(n - 1);
    }
    static void countUp(int n) {
        if (n == 0) return;
        countUp(n - 1);
        System.out.print(n + " ");
    }
    public static void main(String[] args) {
        countDown(5);
        System.out.println();
        countUp(5);
    }
}