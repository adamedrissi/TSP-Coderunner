import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Small_Change_Operator {	//Ignore
	
    public static ArrayList<Integer> mutateTour(ArrayList<Integer> tour) {
        if (tour == null) {
            return null;
        }
        ArrayList<Integer> newTour = new ArrayList<Integer>(tour);
        if (newTour.size() < 2) {
            return newTour;
        }
        Random rand = new Random();
        int i = rand.nextInt(newTour.size());
        int j = rand.nextInt(newTour.size());

        while (j == i) {
            j = rand.nextInt(newTour.size());
        }
        Collections.swap(newTour, i, j);
        return newTour;
    }
	
}	//Ignore

/*
public static ArrayList<Integer> mutateTour(ArrayList<Integer> tour) {
	if (tour == null || tour.size() < 2) return tour;
    ArrayList<Integer> newTour = new ArrayList<>(tour);
	Random rand = new Random();
	int i = rand.nextInt(newTour.size());
	int j = rand.nextInt(newTour.size());
	while (j == i) { //Ensure i != j
		j = rand.nextInt(newTour.size());
	}
	Collections.swap(newTour, i, j); //Swap
	return newTour;
}
*/