public class Sorter {
    public static long comparisonCount;

    public static void selectionSort(Runner[] runners) {
        for (int i = 0; i < runners.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < runners.length; j++) {
                comparisonCount++;
                if (runners[j].compareTo(runners[min]) < 0)
                    min = j;
            }
            Runner temp = runners[i];
            runners[i] = runners[min];
            runners[min] = temp;
        }
    }

    public static void insertionSort(Runner[] runners) {
        for (int i = 1; i < runners.length; i++) {
            Runner temp = runners[i];
            int j = i - 1;
            while (j >= 0 && runners[j].compareTo(temp) > 0) {
                comparisonCount++;
                runners[j + 1] = runners[j];
                j--;
            }
            runners[j + 1] = temp;
        }
    }
}
