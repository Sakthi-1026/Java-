public class Array2DExampleTwo {
    public static void main(String[] args) {
        int a[][]=new int [2][];
        a[0]= new int[2];
        a[1]= new int[5];
        for (int[]i:a){
            for (int j:i){
                System.out.print(j+" ");
            }
            System.out.println();
        }


    }
}
