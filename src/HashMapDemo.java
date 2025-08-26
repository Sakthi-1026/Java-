import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        Map<String,String> np=new HashMap<>();
        np.put("test","user");
        np.put("Test","User");
        np.put("test","Sabru");
        np.put(null,"sakthi");
        np.remove(null);
        /*System.out.println(np);
        System.out.println(np.get("test"));
        System.out.println(np.get("test").hashCode());
        System.out.println(np.get("Test"));
        System.out.println(np.get("Test").hashCode());
        System.out.println(np.get(null));*/
        for(Map.Entry<String, String> v : np.entrySet()) {
            System.out.println("Key "+ v.getKey() + " " + v.getValue() );
        }

        //np.entrySet().forEach(e-> System.out.println("Key "+ e.getKey() + " value "+ e.getValue()));
    }
}
