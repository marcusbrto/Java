public class ArraysMultidimensionais_PT1_08 {
    public static void main(String[] args) {
        int[][] dias = new int [3][3];

        for (int i = 0; i < dias.length; i++) {
            for (int j = 0; j < dias[i].length; j++) {
                dias[i][j] = i;
                System.out.println(dias[i][j]);
            }
        }
    }
}
