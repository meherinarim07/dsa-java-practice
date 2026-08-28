package Basics;

import java.io.*;

public class input {
    public static void main(String[] args) {
//        try(InputStreamReader isr=new InputStreamReader(System.in)){
//            System.out.println("Enter some letter:");
//            int letter=isr.read();
//            while(isr.ready()){
//                System.out.println((char)letter);
//                letter=isr.read();
//            }
//            isr.close();
//            System.out.println();
//        }catch(IOException e){
//            System.out.println(e.getMessage());
//        }
        try
        {
           File myFile=new File("now");
           myFile.createNewFile();

        }catch(IOException e){
            System.out.println(e.getMessage());
        }
        try
        {
           FileWriter fr=new FileWriter("now");
           fr.write("hello rim!");
           fr.close();
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
        try(FileReader fr=new FileReader("now")){
            int letter=fr.read();
            while(fr.ready()){
                System.out.print((char)letter);
                letter=fr.read();
            }
            fr.close();
            System.out.println();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
//        try(BufferedReader bf=new BufferedReader(new InputStreamReader((System.in)))){
//            System.out.println("you typed:"+bf.readLine());
//        }catch (IOException e) {
//            System.out.println(e.getMessage());
//        }
   // OutputStream os=System.out;
//
        try
        {
            FileWriter fr=new FileWriter("now",true);
            fr.write("hello mim!this should be appended");
            fr.close();
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
       try(BufferedReader br=new BufferedReader(new FileReader("now"))){
           while(br.ready()){
               System.out.println(br.readLine());
           }
           br.close();
       }
       catch (IOException e) {
           System.out.println(e.getMessage());
       }
    }
}
