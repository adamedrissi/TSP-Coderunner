import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.HashSet;
import java.util.Random;

public class TSP {

	public static void main(String[] args)
	{
		double [][] matrix = {
				{0, 2, 9, 10},
	            {2, 0, 6, 4},
	            {9, 6, 0, 8},
	            {10, 4, 8, 0}
		};
		ArrayList<Integer> tour = generateInitialTour(matrix.length);
		System.out.println(isValidMatrix(matrix)); //Q1 - VALID_MATRIX
		System.out.println(tour); //Q2 - INITIAL_STARTING_POINT
		System.out.println(isValidTour(tour, matrix)); //Q3 - COMPLETE_VALID_TOUR
		System.out.println(calculateFitness(tour, matrix)); //Q4 - FITNESS_FUNCTION
		System.out.println(mutateTour(tour)); //Q5 - SMALL_CHANGE_OPERATOR
		System.out.println(solveTSP(matrix, 1000));  //Q6 - SOLVING_PROBLEM
	}
	
	//Q1 - VALID_MATRIX
	public static int isValidMatrix(double[][] matrix) {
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
	}

    //Q2 - INITIAL_STARTING_POINT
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

    //Q3 - COMPLETE_VALID_TOUR
    public static boolean isValidTour(ArrayList<Integer> tour, double[][] matrix) {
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
    }

    //Q4 - FITNESS_FUNCTION
    public static double calculateFitness(ArrayList<Integer> tour, double[][] matrix) {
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
    }

    //Q5 - SMALL_CHANGE_OPERATOR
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
    
    //Q6 - SOLVING_PROBLEM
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
}