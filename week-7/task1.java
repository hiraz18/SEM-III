public class main {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int key = 40;
        int low = 0, high = a.length - 1;
        int pos = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (a[mid] == key) {
                pos = mid;
                break;
            } else if (a[mid] < key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (pos != -1) {
            System.out.println("Found at index " + pos);
        } else {
            System.out.println("Not found");
        }
    }
}
