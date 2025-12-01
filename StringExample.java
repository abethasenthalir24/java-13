public class StringExample {
    public static void main(String[] args) {

        
        StringBuffer sbuf = new StringBuffer("Hello");
        sbuf.append(" World"); 
        sbuf.insert(6, "Java "); 
        sbuf.replace(0, 5, "Hi"); 
        sbuf.delete(3, 8); 
        sbuf.reverse(); 
        System.out.println("StringBuffer result: " + sbuf);

        
        StringBuilder sbld = new StringBuilder("Hello");
        sbld.append(" World");
        sbld.insert(6, "Java ");
        sbld.replace(0, 5, "Hi");
        sbld.delete(3, 8);
        sbld.reverse();
        System.out.println("StringBuilder result: " + sbld);
    }
}
