public class TowerOfHanoi {
    static void solve(int n, char src, char aux, char dest) {
        if (n == 1) {
            System.out.println("Move 1 from " + src + " to " + dest);
            return;
        }
        solve(n - 1, src, dest, aux);
        System.out.println("Move " + n + " from " + src + " to " + dest);
        solve(n - 1, aux, src, dest);
    }

    public static void main(String[] args) {
        solve(3, 'A', 'B', 'C');
    }
}
