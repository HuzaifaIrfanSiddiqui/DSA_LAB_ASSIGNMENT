class IsArraySorted {

    static boolean checkSorted(int[] array, int length) {
        if (length <= 1)
            return true;

        if (array[length - 1] < array[length - 2])
            return false;

        return checkSorted(array, length - 1);
    }

    public static void main(String[] args) {
        int[] data = {3, 5, 7, 9};
        System.out.println("Array is sorted: " + checkSorted(data, data.length));
    }
}
