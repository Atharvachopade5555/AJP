import java.rmi.*;

public class rmiclient {

    public static void main(String args[]) {

        try {

            one o = (one) Naming.lookup("rmi://localhost/palin");

            int m = o.palin("madam");

            if(m == 1)
                System.out.println("Palindrome");
            else
                System.out.println("Not Palindrome");

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}
