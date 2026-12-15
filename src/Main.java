public class Main {
    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 2 | Aleyna Bozkurt | 250053403");

        Runner[] runners = RunnerGenerator.generate(1000, 250053403L);

        System.out.println(SearchTools.totalSeconds(runners, 0));
        System.out.println(SearchTools.fastest(runners, 0));
        System.out.println(SearchTools.countByCity(runners, 0, "Alanya"));

        Sorter.selectionSort(runners.clone());
        Sorter.insertionSort(runners.clone());

        System.out.println("İşlem tamamlandı.");
    }
}
