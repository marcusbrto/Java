public class ArraysMultidimensionais_PT3_08 {
    public static void main(String[] args) {
        int[][] arrayInt = new int[3][];

        arrayInt[0] = new int[]{1, 2, 3, 4, 5, 6};
        arrayInt[1] = new int[]{2,7,1,2};
        arrayInt[2] = new int[]{9,32,1,6};

        int[][] arrayInt2 = {{1,2,3},{4,5,6,7,8},{9,10,11,12,13}};

        for (int[] arrayBase: arrayInt2){
            for (int num: arrayBase){
                System.out.println(num);
            }
        }
    }
}
