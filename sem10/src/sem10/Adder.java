package sem10;
import java.rmi.*;
public interface Adder extends Remote {
	public String wish(String n) throws RemoteException;

}
