package exercise01;

public class TowerOfHanoi {

    public static void hanoi(int n, char source,
                             char auxiliary, char destination) {
        if (n == 1) {
            System.out.println(source + " -> " + destination);
            return;
        }

        hanoi(n - 1, source, destination, auxiliary);

        System.out.println(source + " -> " + destination);

        hanoi(n - 1, auxiliary, source, destination);
    }

    public static void main(String[] args) {
        int disks = 3;

        hanoi(disks, 'A', 'B', 'C');
    }
}