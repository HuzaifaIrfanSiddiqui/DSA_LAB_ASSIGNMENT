public class LinearSearchRec {

    public static int LinearSearchRecursion(int [] arr, int target, int index){

        if (index == arr.length){
            return -1;
        }
        if (arr[index] == target){
            return index;
        }
        return LinearSearchRecursion(arr, target, index+1);
    }

    public static void main (String[] args){
        int [] arr = {3, 8, 12, 20, 25, 30};

        int result = LinearSearchRecursion(arr, 12, 0);

        if (result == -1){
            System.out.println("result  not found");
        } else{
            System.out.println("Result found at index: " + result);
        }
    }
}
