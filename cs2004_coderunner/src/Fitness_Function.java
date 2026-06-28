import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Fitness_Function {	//Ignore
	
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

}	//Ignore

/*
public static int isValidMatrix(double[][] matrix) { //Q1. Valid Matrix
	if (matrix == null || matrix.length == 0) return 0;
	int n = matrix.length;
	for (int i = 0; i < n; i++) {
		if (matrix[i] == null || matrix[i].length != n) return 0;
		for (int j = 0; j < n; j++) {
			if (matrix[i][j] < 0) return 0;
			if (i == j && matrix[i][j] != 0) return 0;
			if (matrix[i][j] != matrix[j][i]) return 0;
		}
	}
	return 1;
} //Q1. Valid Matrix
	
public static boolean isValidTour(ArrayList<Integer> tour, double[][] matrix) { //Q3. Check if Tour is Complete and Valid
	if (tour == null || matrix == null || matrix.length != tour.size()) return false;
	Set<Integer> citySet = new HashSet<>(tour);
	if (citySet.size() != matrix.length) return false;
	for (int city : tour) {
		if (city < 0 || city >= matrix.length) return false;
	}
	return isValidMatrix(matrix) == 1;
} //Q3. Check if Tour is Complete and Valid
	
public static double calculateFitness(ArrayList<Integer> tour, double[][] matrix) {
	if (!isValidTour(tour, matrix)) return Double.MAX_VALUE;
		double totalDistance = 0;
	for (int i = 0; i < tour.size() - 1; i++) {
		totalDistance += matrix[tour.get(i)][tour.get(i + 1)];
	}
	totalDistance += matrix[tour.get(tour.size() - 1)][tour.get(0)]; //Return to start
	return totalDistance;
}
*/