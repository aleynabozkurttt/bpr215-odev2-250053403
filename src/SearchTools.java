public class SearchTools {
    public static int inspectedCount;

    // Dizi bitince 0 döner.
    // Her çağrıda index artar.
    public static long totalSeconds(Runner[] runners, int index) {
        if (index == runners.length)
            return 0;

        return runners[index].getFinishSeconds()
            + totalSeconds(runners, index + 1);
    }

    // Son koşucuya gelince durur.
    // Her çağrıda sonraki koşucuya geçer.
    public static Runner fastest(Runner[] runners, int index) {
        if (index == runners.length - 1)
            return runners[index];

        Runner best = fastest(runners, index + 1);

        if (runners[index].compareTo(best) < 0)
            return runners[index];

        return best;
    }

    // Dizi bitince 0 döner.
    // Her çağrıda index artar.
    public static int countByCity(Runner[] runners, int index, String city) {
        if (index == runners.length)
            return 0;

        int count = 0;

        if (runners[index].getCity().equals(city))
            count = 1;

        return count + countByCity(runners, index + 1, city);
    }

    // Arama alanı bitince -1 döner.
    // Her çağrıda arama alanı yarıya iner.
    public static int binarySearchByBib(Runner[] runners, int bib, int low, int high) {
        if (low > high)
            return -1;

        int middle = (low + high) / 2;
        inspectedCount++;

        if (runners[middle].getBibNumber() == bib)
            return middle;

        if (runners[middle].getBibNumber() > bib)
            return binarySearchByBib(runners, bib, low, middle - 1);

        return binarySearchByBib(runners, bib, middle + 1, high);
    }

    public static int linearSearchByName(Runner[] runners, String name) {
        for (int i = 0; i < runners.length; i++) {
            inspectedCount++;

            if (runners[i].getName().equals(name))
                return i;
        }

        return -1;
    }
}
