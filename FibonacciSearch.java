class FibonacciSearchSimple {

    static int fibSearch(int arr[], int key) {
        int n = arr.length;

        int f0 = 0, f1 = 1, f2 = f0 + f1;

        while (f2 < n) {
            f0 = f1;
            f1 = f2;
            f2 = f0 + f1;
        }

        int offset = -1;

        while (f2 > 1) {
            int i = Math.min(offset + f0, n - 1);

            if (arr[i] < key) {
                f2 = f1;
                f1 = f0;
                f0 = f2 - f1;
                offset = i;
            } else if (arr[i] > key) {
                f2 = f0;
                f1 = f1 - f0;
                f0 = f2 - f1;
            } else {
                return i;
            }
        }

        if (f1 == 1 && offset + 1 < n && arr[offset + 1] == key)
            return offset + 1;

        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {5, 15, 25, 35, 45, 55};
        int key = 35;

        int result = fibSearch(arr, key);

        if (result != -1)
            System.out.println("Found at index: " + result);
        else
            System.out.println("Not found");
    }
}
