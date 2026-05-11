package firstYears;

class AlgosFirstQuestion {

    static void doAction(int arr[], int l, int m, int r){
        
        int size1 = m - l + 1;
        int size2 = r - m;

        int left[] = new int[size1];
        int right[] = new int[size2];

        for (int i = 0; i < size1; ++i)
            left[i] = arr[l + i];
        for (int j = 0; j < size2; ++j)
            right[j] = arr[m + 1 + j];


        int i = 0, j = 0;

        int k = l;
        while (i < size1 && j < size2) {
            if (left[i] <= right[j]) {
                arr[k] = left[i];
                i++;
            }
            else {
                arr[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < size1) {
            arr[k] = left[i];
            i++;
            k++;
        }

        while (j < size2) {
            arr[k] = right[j];
            j++;
            k++;
        }
    }


    static void mainAction(int arr[], int l, int r){
        
        if (l < r) {

            int m = l + (r - l) / 2;

            mainAction(arr, l, m);
            mainAction(arr, m + 1, r);

            doAction(arr, l, m, r);
        }
    }
}