public class Arrays_PT3_07 {
    public static void main(String[] args) {
        // byte, short, int, long, float e double  0
        // char  '\u0000'
        // boolean  false
        // String  null

        String[] nomes = {"Goku","Jiraya","Luffy","Kuririn"};

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
    }
}
