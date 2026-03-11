package string;

public class StringOperation {
      public static void main(String[] args){
          //String comparison
          String str1="Hello";
          String str2="hello";
          //case sensitive comparison
          System.out.println(str1.equals(str2));//false
          //in case sensitive comparison
          System.out.println(str1.equalsIgnoreCase(str2));//true

          //string replacement
          String txt="I love python";
          String newtxt=txt.replace("python","Java");
          System.out.println(newtxt);

          //Substring extraction
          String txt1="welcome to java";
          //extracting substring is a index
          String SubMessage=txt1.substring(11);
          System.out.println(SubMessage);
          System.out.println(SubMessage.substring(11,15));

      }

}
