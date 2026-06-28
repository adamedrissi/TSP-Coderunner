public class Valid_Matrix {	//Ignore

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
	
}	//Ignore

/*
public static int isValidMatrix(double[][] matrix) {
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
}
*/