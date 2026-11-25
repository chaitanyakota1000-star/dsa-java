

import java.util.Arrays;

public class heap {
    int arr[] = new int[10];
    static int size = 0;

    // insert
    void insert(int val) {
        int index = size;
        arr[size] = val;
        size++;
        while (index > 0) {
            int parent = (int) (index - 1) / 2;
            if (arr[parent] > arr[index]) {
                // swap
                int temp = arr[parent];
                arr[parent] = arr[index];
                arr[index] = temp;
                index = parent;
            } else {
                break;
            }

        }
    }

    // remove
    int remove() {
        int removed = arr[0];
        arr[0] = arr[size];
        int index = 0;
        size--;
        while (true) {
            int left = index * 2 + 1;
            int right = index * 2 + 2;
            if (left >= size) {
                break;
            }
            int min = left;
            if (right > size && arr[right] < arr[left]) {
                min = right;
            }
            if (arr[left] < arr[index]) {
                // swap
                int temp = arr[index];
                arr[index] = arr[left];
                arr[left] = temp;
                index = min;
            } else {
                break;
            }
        }
        return removed;
    }

    static public void heapify(int arr[], int i, int n) {
        int largest = i;
        int left = i * 2 + 1;
        int right = i * 2 + 2;
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            heapify(arr, largest, n);
        }
    }

    static public void heapsort(int arr[]) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, i, n);
        }
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, 0, i);
        }
    }

    public static void main(String[] args) {
        int[] arr = { 4, 10, 3, 5, 1 };

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(arr));

        heapsort(arr);

        System.out.println("Sorted Array:");
        System.out.println(Arrays.toString(arr));
    }

}
