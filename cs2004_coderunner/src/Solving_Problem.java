import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class Solving_Problem {	//Ignore

	public static int isValidMatrix(double[][] matrix) { //Q1. Valid Matrix
		if (matrix == null || matrix.length == 0) {
			 return 0;
	     }
	     int n = matrix.length;
	     for (int i = 0; i < n; i++) {
	    	 if (matrix[i] == null || matrix[i].length != n) {
	    		 return 0;
	         }
	         for (int j = 0; j < n; j++) {
	        	 if (matrix[i][j] < 0) {
	        		 return 0;
	        	 }
	        	 if (i == j && matrix[i][j] != 0) {
	        		 return 0;
	        	 }
	        	 if (matrix[i][j] != matrix[j][i]) {
	        		 return 0;
	        	 }
	         }
	     }
	     return 1;
	} //Q1. Valid Matrix
	
	public static ArrayList<Integer> generateInitialTour(int n) {	//Q2. Initial Starting Point
		ArrayList<Integer> tour = new ArrayList<Integer>();
		if (n <= 0) {
			return tour;
		}
		for (int i = 0; i < n; i++) {
			tour.add(i);
		}
		Collections.shuffle(tour);
		return tour;
	}	//Q2. Initial Starting Point
	
    public static boolean isValidTour(ArrayList<Integer> tour, double[][] matrix) {	//Q3. Check if Tour is Complete and Valid
        if (tour == null || matrix == null) {
            return false;
        }
        if (isValidMatrix(matrix) != 1) {
            return false;
        }
        if (tour.size() != matrix.length) {
            return false;
        }
        Set<Integer> citySet = new HashSet<Integer>();
        for (int i = 0; i < tour.size(); i++) {
            Integer city = tour.get(i);
            if (city == null) {
                return false;
            }
            if (city < 0 || city >= matrix.length) {
                return false;
            }
            if (citySet.contains(city)) {
                return false;
            }
            citySet.add(city);
        }
        return citySet.size() == matrix.length;
    }	//Q3. Check if Tour is Complete and Valid
	
    public static double calculateFitness(ArrayList<Integer> tour, double[][] matrix) {	//Q4. Fitness Function
        if (!isValidTour(tour, matrix)) {
            return Double.MAX_VALUE;
        }
        double totalDistance = 0.0;
        for (int i = 0; i < tour.size() - 1; i++) {
            int from = tour.get(i);
            int to = tour.get(i + 1);
            totalDistance = totalDistance + matrix[from][to];
        }
        int lastCity = tour.get(tour.size() - 1);
        int firstCity = tour.get(0);
        totalDistance = totalDistance + matrix[lastCity][firstCity];
        return totalDistance;
    }	//Q4. Fitness Function
	
    public static ArrayList<Integer> mutateTour(ArrayList<Integer> tour) {	//Q5. Small Change Operator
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
    }	//Q5. Small Change Operator
    
    public static ArrayList<Integer> solveTSP(double[][] matrix, int iterations) {
    	if (isValidMatrix(matrix) != 1) {
            return new ArrayList<Integer>();
        }
        if (iterations < 1) {
            return new ArrayList<Integer>();
        }
        ArrayList<Integer> currentTour = generateInitialTour(matrix.length);
        double currentFitness = calculateFitness(currentTour, matrix);
        ArrayList<Integer> bestTour = new ArrayList<Integer>(currentTour);
        double bestFitness = currentFitness;
        for (int i = 0; i < iterations; i++) {
            ArrayList<Integer> candidateTour = mutateTour(currentTour);
            double candidateFitness = calculateFitness(candidateTour, matrix);
            if (candidateFitness < currentFitness) {
                currentTour = candidateTour;
                currentFitness = candidateFitness;
            }
            if (currentFitness < bestFitness) {
                bestTour = new ArrayList<Integer>(currentTour);
                bestFitness = currentFitness;
            }
        }
        return bestTour;
    }	
	
}	//Ignore