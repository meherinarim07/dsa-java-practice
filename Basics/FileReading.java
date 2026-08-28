package Basics;

import java.io.*;
import java.util.Scanner;

public class FileReading {
    public static void main(String[] args) {
        try {
            File fo = new File("new");
            fo.createNewFile();
            System.out.println("File created successfully");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try {
            FileWriter fw = new FileWriter("new");
            fw.write("Hello Bello!");
            fw.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        try(BufferedReader br=new BufferedReader(new FileReader("new"))){
            while(br.ready())
                System.out.println(br.readLine());
        }
      catch(IOException e){
            System.out.println(e.getMessage());
        }
        try{
            File fis=new File("random");
            fis.createNewFile();
            if(fis.delete()){
                System.out.println(fis.getName());
            }
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }

}
