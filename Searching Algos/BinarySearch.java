public class BinarySearch {

    static int search(int[] array, int key) {
        int low = 0;
        int high = array.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (array[mid] == key)
                return mid;
            else if (key > array[mid])
                low = mid + 1;
            else
                high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] data = {3, 8, 12, 20, 25, 30};

        int result = search(data, 20);
        System.out.println("Element found at index: " + result);
    }
}
