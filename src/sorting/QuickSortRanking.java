package sorting;

import java.util.ArrayList;
import model.Athlete;

public class QuickSortRanking {

    public void sort(ArrayList<Athlete> athletes, int low, int high) {
        if (low < high) {
            int pi = partition(athletes, low, high);
            sort(athletes, low, pi - 1);
            sort(athletes, pi + 1, high);
        }
    }

    private int partition(ArrayList<Athlete> athletes, int low, int high) {
        double pivot = athletes.get(high).getPerformanceScore();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (athletes.get(j).getPerformanceScore() > pivot) {
                i++;
                Athlete temp = athletes.get(i);
                athletes.set(i, athletes.get(j));
                athletes.set(j, temp);
            }
        }

        Athlete temp = athletes.get(i + 1);
        athletes.set(i + 1, athletes.get(high));
        athletes.set(high, temp);

        return i + 1;
    }
}