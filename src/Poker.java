import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;

/** 
 * file name: Poker.java
 * @author Gabriel Zubovsky
 * purpose: to play three card stud, a type of poker game
 */
public class Poker {
	public static void main(String[] args) {
		DataInputStream dis;
		DataOutputStream dos;
		Socket socket = null;

		try {
			// connect to remote dealer using socket
			socket = new Socket(args[0], Integer.parseInt(args[1]));
			dis = new DataInputStream(socket.getInputStream());
			dos = new DataOutputStream(socket.getOutputStream());	
			
			GameProtocol protocol = new GameProtocol(dis, dos, socket != null);
			protocol.interpretCommands();
			
			if(socket != null) { // closing socket if it was created
				socket.close();
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	} 
}
