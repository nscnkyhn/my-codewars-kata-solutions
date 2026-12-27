package MatrixDeterminant;

public class Matrix {
    
    public static int determinant(int[][] matrix) {
        int dimension = matrix.length;
        if (dimension == 1) {
            return matrix[0][0];
        }

        int determinant = 0;
        int firstRow = 0;
        for (int col = 0; col < dimension; col++) {
            int[][] minorMatrix = new int[dimension - 1][dimension - 1];
            int minorRow = 0;
            int minorCol = 0;
            for (int i = 1; i < dimension; i++) {
                minorCol = 0;
                for (int j = 0; j < dimension; j++) {
                    if (j == col) continue;
                    minorMatrix[minorRow][minorCol] = matrix[i][j];
                    minorCol++;
                }
                minorRow++;
            }
            if (col % 2 == 0) {
                determinant = determinant + matrix[firstRow][col] * determinant(minorMatrix);
            } else {
                determinant = determinant - matrix[firstRow][col] * determinant(minorMatrix);
            }
        }

        return determinant;
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        /*
        int determinant = 0;
        int row = 0;
        for (int col = 0; col < matrix[row].length; col++) {
            int[][] minorMatrix = new int[matrix.length-1][matrix[row].length-1];
            int minorRow = 0;
            int minorCol = 0;
            for (int i = 0; i < matrix.length-1; i++) {
                if (i == row) continue;
                for (int j = 0; j < matrix[i].length-1; j++) {
                    if (j == col) continue;
                    minorMatrix[minorRow][minorCol] = matrix[i][j];
                    minorCol++; 
                }
                minorRow++;
            }
            if (col % 2 == 0) {
                determinant += matrix[row][col] * determinant(minorMatrix);
            } else {
                determinant -= matrix[row][col] * determinant(minorMatrix);
            }
        }
        return determinant;
        */
    }
}