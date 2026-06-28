import java.util.Set;
import java.util.ArrayList;
import java.util.HashSet;

public class Complete_Valid_Tour {	//Ignore
	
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
	
public static boolean isValidTour(ArrayList<Integer> tour, double[][] matrix) {
	if (tour == null || matrix == null || matrix.length != tour.size()) return false;
	Set<Integer> citySet = new HashSet<>(tour);
	if (citySet.size() != matrix.length) return false;
	for (int city : tour) {
		if (city < 0 || city >= matrix.length) return false;
	}
	return isValidMatrix(matrix) == 1;
}
*/