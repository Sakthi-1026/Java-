public class StringBuilderComp {
    public static void main(String[] args) {
        StringBuffer br = new StringBuffer();
        long startTime= System.currentTimeMillis();
        for(long i=0;i<1000000;i++)
        {

            br.append("Test" + i);
        }
        System.out.println(System.currentTimeMillis() - startTime);
    }
}
