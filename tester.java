import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.TreeMap;

public class tester {

    public static void main(String[] args) throws FileNotFoundException {

        WordTree wt = new WordTree();

        System.out.println("True? " + wt.add("cat"));
        System.out.println("True? " + wt.add("catalogue"));
        System.out.println("True? " + wt.add("catagory"));
        System.out.println("True? " + wt.add("car"));
        System.out.println("True? " + wt.add("corporate"));
        System.out.println("True? " + wt.add("cartoon"));
        System.out.println("False? " + wt.add("cat"));
        System.out.println("False? " + wt.add("cat"));
        System.out.println("True ? " + wt.contains("cat"));
        System.out.println("False ? " + wt.contains("cata"));
        System.out.println("True ? " + wt.contains("car"));
        System.out.println("False ? " + wt.contains("dingdong"));
        System.out.println("False ? " + wt.contains(""));
        System.out.println("True ? " + wt.contains("cartoon"));
        System.out.println("True ? " + wt.contains("corporate"));
        wt.clear();
        System.out.println("\nTesting the Counts");
        System.out.println("True? " + wt.add("cat"));
        System.out.println("True? " + wt.add("catalogue"));
        System.out.println("True? " + wt.add("car"));
        System.out.println("True? " + wt.add("cartoon"));
        System.out.println("14? " + wt.nodeCount());
        System.out.println("22? " + wt.letterCount());
        System.out.println("4? " + wt.wordCount());
        
        System.out.println("\nTesting the Printers");
        wt.add("bark");
        wt.add("barb");
        wt.add("apple");
        wt.add("aphrodesiac");
        wt.add("art");
        wt.add("loop");
        System.out.println("In order?" + wt.wordList());
        System.out.println("a:3 b:2 c:4 l:1 " + wt.letterMap());
        
        wt.clear();
        System.out.println("\nRemoval Time");
        
        wt.add("car");
        wt.add("cat");
        wt.add("catalogue");
        wt.add("catagory");
        wt.add("carpet");
        wt.add("cartoon");
        
        System.out.println(wt);
        
        System.out.println("False? " + wt.remove(""));
        System.out.println("True? " + wt.remove("cartoon"));
        System.out.println("True? " + wt.remove("carpet"));
        System.out.println("True " + wt.remove("car"));
        System.out.println("True " + wt.remove("catalogue"));
        System.out.println("True " + wt.remove("cat"));
        System.out.println("True? " + wt.remove("catagory"));
        System.out.println("0\n [.");
        System.out.println(wt);
        
        wt.clear();

        System.out.println("True? " + wt.add("cat"));
        System.out.println("True? " + wt.add("catalogue"));
        System.out.println("True? " + wt.add("catagory"));
        System.out.println("True? " + wt.add("car"));
        System.out.println("True? " + wt.add("corporate"));
        System.out.println("True? " + wt.add("cartoon"));
        System.out.println("False? " + wt.add("cat"));
        System.out.println("False? " + wt.add("cat"));
        System.out.println("True ? " + wt.contains("cat"));
        System.out.println("False ? " + wt.contains("cata"));
        System.out.println("True ? " + wt.contains("car"));
        System.out.println("False ? " + wt.contains("dingdong"));
        System.out.println("False ? " + wt.contains(""));
        System.out.println("True ? " + wt.contains("cartoon"));
        System.out.println("True ? " + wt.contains("corporate"));
        wt.clear();
        System.out.println("\nTesting the Counts");
        System.out.println("True? " + wt.add("cat"));
        System.out.println("True? " + wt.add("catalogue"));
        System.out.println("True? " + wt.add("car"));
        System.out.println("True? " + wt.add("cartoon"));
        System.out.println("14? " + wt.nodeCount());
        System.out.println("22? " + wt.letterCount());
        System.out.println("4? " + wt.wordCount());
        
        System.out.println("/nTesting the Printers");
        wt.add("bark");
        wt.add("barb");
        wt.add("apple");
        wt.add("aphrodesiac");
        wt.add("art");
        wt.add("loop");
        System.out.println("In order?" + wt.wordList());
        System.out.println("a:3 b:2 c:4 l:1 " + wt.letterMap());
        
        wt.clear();
        System.out.println("\nRemoval Time");
        
        wt.add("car");
        wt.add("cat");
        wt.add("catalogue");
        wt.add("catagory");
        wt.add("carpet");
        wt.add("cartoon");
        
        System.out.println(wt);
        
        System.out.println("False? " + wt.remove(""));
        System.out.println("True? " + wt.remove("cartoon"));
        System.out.println("True? " + wt.remove("carpet"));
        System.out.println("True " + wt.remove("car"));
        System.out.println("True " + wt.remove("catalogue"));
        System.out.println("True " + wt.remove("cat"));
        System.out.println("True? " + wt.remove("catagory"));
        System.out.println("0\n [.");
        System.out.println(wt);
        
        wt.clear();
        
        Scanner in = new Scanner(new File("bigwordlist.txt"));
        
        while(in.hasNext()) {
            String s = in.next();
            wt.add(s);
            
        }
        
        System.out.println("370023 " + wt.wordCount());
        System.out.println("3494025 " + wt.letterCount());
        System.out.println("1027645 " + wt.nodeCount());
        
        wt.clear();
        
        Scanner p2 = new Scanner(new File("bigwordlist.txt"));
        
        while(p2.hasNext()) {
            String s = p2.next();
            wt.add(s);
            
        }
        
        System.out.println("370023 " + wt.wordCount());
        System.out.println("3494025 " + wt.letterCount());
        System.out.println("1027645 " + wt.nodeCount());
        
        
        
        
        
        
        
    }

}
