public class Array1DDemo {
    public static void main(String[] args) {
        String[] a=new String[10];

        System.out.println(a[3]);
        a[0]="Hello";
        a[1]="test";
        System.out.println(a);
        String[] b=a.clone();
        a[1] ="user";
        for (int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
        for (String k:a){
            System.out.println("ttt"+k);
        }
        for (String p:b){
            System.out.println("cloned"+ p);
        }
    }
}
