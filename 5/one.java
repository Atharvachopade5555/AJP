import java.rmi.*;

public interface one extends Remote {

    int palin(String a) throws RemoteException;
}
