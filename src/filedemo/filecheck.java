package filedemo;
import java.io.*;
import java.util.Scanner;

class fileCheck {
    public static void main(String[] args) throws IOException {
        File file1 = new File("C:\\Java\\");//create a folder
        file1.mkdir();
       // File file_1 = new File("C:\\Java1\\");//create a folder
       // file_1.mkdir();
        File file2 = new File("C:\\Java\\file.txt");
        file2.createNewFile();//createNewFile is created a java file
        File file3 = new File("C:\\Java\\file.pdf");
        file3.createNewFile();
        File file4 = new File("C:\\Java\\file.docs");
        file4.createNewFile();

        //file writer
        FileWriter w1 = new FileWriter(file2);
        w1.write("java programming");//write the java program in text file
        w1.close();//

        FileReader R1 = new FileReader(file2);
        int a;
        while ((a = R1.read()) != -1) {
           char b = (char) a;
            System.out.print(b);
        }

       /* Scanner sc = new Scanner(file2);
        while (sc.hasNext()) {
            System.out.print(sc.next());
        }*/

        System.out.println(file2.exists());//check the file directory return true or false
        System.out.println(file2.getName());//return file name
        System.out.println(file2.getAbsoluteFile());//return file path
        System.out.println(file2.canExecute());//return boolean value
        System.out.println(file2.canRead());
        System.out.println(file2.canWrite());
        System.out.println(file2.isDirectory());
        System.out.println(file2.isFile());
        System.out.println(file2.getPath());
    }
}


