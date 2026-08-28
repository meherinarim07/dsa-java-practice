package Basics;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serializationn {
    public static void main(String[] args) {
        Emp emp=new Emp();
        emp.name="Monica";
        emp.address="Hyderabad";
        try{
            FileOutputStream fileOut=new FileOutputStream("abc.txt");
            ObjectOutputStream obj=new ObjectOutputStream(fileOut);
            obj.writeObject(emp);
            obj.close();
            fileOut.close();
            System.out.println("Dtata saved!");

        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
