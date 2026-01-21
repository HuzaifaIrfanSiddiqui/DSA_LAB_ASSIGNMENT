public class MinMax {

    static int min(int[] arr, int n) {
        if (n == 1)
            return arr[0];

        return Math.min(arr[n - 1], min(arr, n - 1));
    }

    static int max(int[] arr, int n) {
        if (n == 1)
            return arr[0];

        return Math.max(arr[n - 1], max(arr, n - 1));
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8};

        System.out.println("Minimum = " + min(arr, arr.length));
        System.out.println("Maximum = " + max(arr, arr.length));
    }
}
