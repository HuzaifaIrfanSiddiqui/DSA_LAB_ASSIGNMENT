import java.util.Arrays;

public class MergeSort {

    static void split(int[] array, int left, int right) {
        if (left >= right)
            return;

        int mid = left + (right - left) / 2;

        split(array, left, mid);
        split(array, mid + 1, right);

        merge(array, left, mid, right);
    }

    static void merge(int[] array, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];

        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            if (array[i] <= array[j])
                temp[k++] = array[i++];
            else
                temp[k++] = array[j++];
        }

        while (i <= mid)
            temp[k++] = array[i++];

        while (j <= right)
            temp[k++] = array[j++];

        for (int x = 0; x < temp.length; x++)
            array[left + x] = temp[x];
    }

    public static void main(String[] args) {
        int[] data = {5, 1, 4, 2, 8};

        split(data, 0, data.length - 1);

        System.out.println("Sorted Array: " + Arrays.toString(data));
    }
}
