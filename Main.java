public public class Main {
    public static void main(String[] args) {
        int[][] matrix = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        boolean found = false;

        for (int i = 0; i < rows; i++) {
            // Find minimum in row i
            int minRowVal = matrix[i][0];
            int colIndex = 0;

            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] < minRowVal) {
                    minRowVal = matrix[i][j];
                    colIndex = j;
                }
            }

            // Check if it's maximum in its column
            boolean isSaddle = true;
            for (int k = 0; k < rows; k++) {
                if (matrix[k][colIndex] > minRowVal) {
                    isSaddle = false;
                    break;
                }
            }

            if (isSaddle) {
                System.out.println("Saddle Point: " + minRowVal);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point found");
        }
    }

    
}
