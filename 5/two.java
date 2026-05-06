import java.rmi.*;
import java.rmi.server.*;

public class two extends UnicastRemoteObject implements one {

    public two() throws RemoteException {}

    public int palin(String a) throws RemoteException {

        StringBuffer str = new StringBuffer(a);

        String str1 = str.toString();
        String str2 = str.reverse().toString();

        if(str1.equals(str2))
            return 1;
        else
            return 0;
    }
}
