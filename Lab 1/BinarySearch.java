public class BinarySearch {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};
        int key = 30;

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (arr[mid] == key) {
                System.out.println("Element Found");
                break;
            }

            if (key > arr[mid])
                low = mid + 1;
            else
                high = mid - 1;
        }
    }
}