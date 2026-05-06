import java.rmi.*;

public class rmiserver {

    public static void main(String args[]) {

        try {

            two t = new two();

            Naming.bind("palin", t);

            System.out.println("Object Registered");

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}
