import java.util.ArrayList;
import java.util.Collections;

public class Initial_Starting_Point {	//Ignore

	public static ArrayList<Integer> generateInitialTour(int n) {
		ArrayList<Integer> tour = new ArrayList<Integer>();
		if (n <= 0) {
			return tour;
		}
		for (int i = 0; i < n; i++) {
			tour.add(i);
		}
		Collections.shuffle(tour);
		return tour;
	}

}	//Ignore

/*
public static ArrayList<Integer> generateInitialTour(int n) {
	ArrayList<Integer> tour = new ArrayList<>();
	for (int i = 0; i < n; i++) tour.add(i);
	Collections.shuffle(tour);
	return tour;
}
*/