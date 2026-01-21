public class MinMax {

    static int min(int[] array, int n) {
        if (n == 1)
            return array[0];

        return Math.min(array[n - 1], min(array, n - 1));
    }

    static int max(int[] array, int n) {
        if (n == 1)
            return array[0];

        return Math.max(array[n - 1], max(array, n - 1));
    }

    public static void main(String[] args) {
        int[] data = {3, 8, 12, 20, 25, 30};

        System.out.println("Minimum value: " + min(data, data.length));
        System.out.println("Maximum value: " + max(data, data.length));
    }
}
