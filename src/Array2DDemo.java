public class Array2DDemo {
    public static void main(String[] args) {
        int a[][] = new int[2][3];
        a[0][0] =1;
        a[1][1]=4;
        for (int [] i:a){
            for(int j:i){
                System.out.print(j);
            }
            System.out.println();
        }
    }


}
