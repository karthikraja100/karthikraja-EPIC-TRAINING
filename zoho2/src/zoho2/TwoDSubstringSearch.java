package zoho2;
public class TwoDSubstringSearch {

    public static void main(String[] args) {

        String str = "WELCOMETOZOHOCORPORATION";
        int cols = 5;

        int rows = (int) Math.ceil((double) str.length() / cols);
        //int rows = (str.length() + cols - 1) / cols; for cbse 

        char[][] grid = new char[rows][cols];

        // Fill 2D array
        int index = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (index < str.length()) {
                    grid[i][j] = str.charAt(index++);
                } else {
                    grid[i][j] = ' ';
                }
            }
        }

        String target = "TOO";

        search(grid, target);
    }

    public static void search(char[][] grid, String target) {

        int rows = grid.length;
        int cols = grid[0].length;
        int len = target.length();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                // Check Horizontal (Left → Right)
                if (j + len <= cols) {
                    int k;
                    for (k = 0; k < len; k++) {
                        if (grid[i][j + k] != target.charAt(k)) {
                            break;
                        }
                    }
                    if (k == len) {
                        System.out.println("Start index: <" + i + "," + j + ">");
                        System.out.println("End index: <" + i + "," + (j + len - 1) + ">");
                        return;
                    }
                }

                // Check Vertical (Top → Bottom)
                if (i + len <= rows) {
                    int k;
                    for (k = 0; k < len; k++) {
                        if (grid[i + k][j] != target.charAt(k)) {
                            break;
                        }
                    }
                    if (k == len) {
                        System.out.println("Start index: <" + i + "," + j + ">");
                        System.out.println("End index: <" + (i + len - 1) + "," + j + ">");
                        return;
                    }
                }
            }
        }

        System.out.println("Substring not found");
    }
}