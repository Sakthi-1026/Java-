public class Array2DExampleOne {
    public static void main(String[] args) {
        int a[][] ={{6,5,4},{2,4,6}};
        int b[][]=a.clone();
        a[0][1]=100;
        System.out.println(b[0][1]);
    }

}
