public class ArraysMultidimensionais_PT2_08 {
    public static void main(String[] args) {
        int[][] dias = new int [3][3];

        for (int i = 0; i < dias.length; i++) {
            for (int j = 0; j < dias[i].length; j++) {
                dias[i][j] = i;
                System.out.println(dias[i][j]);
            }
        }
        System.out.println("");
        System.out.println("================== FOREACH ==================");
        System.out.println("");
        for (int[] arrayBase: dias){
            for (int num: arrayBase){
                System.out.println(num);
            }
        }
    }
}
