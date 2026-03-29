import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/**
 * file name: GameProtocol.java
 * @author Gabriel Zubovsky
 * purpose: establishes a communication protocol between dealer/developer and poker player
 */
public class GameProtocol {
	DataInputStream dis;
	DataOutputStream dos;
	boolean notTesting;
	
	public GameProtocol(DataInputStream is, DataOutputStream os, boolean haveSocket) {
		dis = is;
		dos = os;
		notTesting = haveSocket; // allows for test mode and regular program operation
	}
	
	/**
	 * interprets the commands, whether they are issued by dealer or by developer
	 */
	public void interpretCommands() {
		String command = null;
		do {
			try {
				String issuedCmd = read();
				String[] interpretCmd = issuedCmd.split(":");
				command = interpretCmd[0];
	
				// cases for all 5 types of commands that can be issued to the player
				switch (command) {
				case "login":
					write("GabrielZub0vsky:GHZ");
					break;
					
				case "bet1":
					BetCommand betCmd1 = new BetCommand(issuedCmd);
					if(betCmd1.getNextBet() == BetCommand.FOLD) {
						write("fold");
					}
					else {
						write("bet:" + betCmd1.getNextBet());
					}
					break;
					
				case "bet2":
					BetCommand betCmd2 = new BetCommand(issuedCmd);
					if(betCmd2.getNextBet() == BetCommand.FOLD) {
						write("fold");
					}
					else {
						write("bet:" + betCmd2.getNextBet());
					}
					break;
					
				case "status":
					String statusMessage = interpretCmd[1];
					System.out.println(statusMessage);
					break;
					
				case "done":
					String doneMessage = interpretCmd[1]; 
					System.out.println("Done: " + doneMessage);
					break;
				}
			}
			catch (Exception e) {
				e.printStackTrace();
			}
		} while (!command.equals("done")); // constantly looping, reading to check for commands from dealer
		
	}
	
	/**
	 * Writes responses to commands given by dealer or developer.
	 * 
	 * @param s 				The response to write.
	 * @throws IOException		Could not be written.
	 */
	private void write(String s) throws IOException {
		if (notTesting) {
			dos.writeUTF(s);			
		}
		else {
			dos.writeBytes(s);
			dos.writeBytes("\n");
		}
		dos.flush();
	}
	
	/**
	 * Reads commands given by dealer or developer.
	 * 
	 * @return					String representing the command.
	 * @throws IOException		Could not be read.
	 */
	private String read() throws IOException {
		if (notTesting) {
			return dis.readUTF();
		}
		else {
			return dis.readLine();
		}
	}
}
