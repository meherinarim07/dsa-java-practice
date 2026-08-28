package Basics;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Deserialization {
    public static void main(String[] args)throws IOException,ClassNotFoundException {
        Emp emp=null;
        try{
            FileInputStream file=new FileInputStream("abc.txt");
            ObjectInputStream in=new ObjectInputStream(file);
            emp=(Emp)in.readObject();
            in.close();
            file.close();
        }finally{
            System.out.println("Deserialization Employee:");
            System.out.println("Name:"+emp.name);
            System.out.println("Address:"+emp.address);
        }

    }
}
