import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.Arrays;
import java.util.List;

/**
 * file name: TestPoker.java
 * @author Gabriel Zubovsky
 * purpose: to test methods and classes in the poker project
 */
public class TestPoker {
	public static void main(String[] args) {
		try {
			System.out.println("Commencing tests: \n");
			
			// testing the Card class constructor 
			testCard("2C", 2, "C");
			testCard("3S", 3, "S");
			testCard("4H", 4, "H");
			testCard("5D", 5, "D");
			testCard("6D", 6, "D");
			testCard("7H", 7, "H");
			testCard("8S", 8, "S");
			testCard("9C", 9, "C");
			testCard("10D", 10, "D");
			testCard("JC", 11, "C");
			testCard("QS", 12, "S");
			testCard("KH", Card.KING, "H");
			testCard("AD", Card.ACE, "D");
			System.out.print("\n");
			
			// testing the BetCommand class constructor 
			testBetCommand("bet1:200:24:2:KS:10D:up:AS:8H:10D:QD:2C", 200, 24, 2, "KS 10D", "AS 8H 10D QD 2C");
			testBetCommand("bet2:200:24:2:KS:10D:2H:up:AS:8H:10D:3H:QD:2C", 200, 24, 2, "KS 10D 2H", "AS 8H 10D 3H QD 2C");
			System.out.print("\n");
			
			
			// testing response to dealer issuing bet1 commands
			testNextBet("bet1:200:24:0:KS:10D:up:AS:8H:10D:QD:2C", 0);
			testNextBet("bet1:100:24:12:KS:10D:up:AS:8H:10D:QD:2C", -1);
			testNextBet("bet1:5:24:12:KS:10D:up:AS:8H:10D:QD:2C", -1);
			testNextBet("bet1:500:24:30:3S:3D:up:AS:8H:3D:QD:2C", 35);
			testNextBet("bet1:500:24:150:3S:3D:up:AS:8H:3D:QD:2C", -1);

			System.out.print("\n");
			
			// testing response to dealer issuing bet2 commands
			testNextBet("bet2:200:24:0:KS:10D:3C:up:AS:9C:8H:QS:10D:3C:QD:4H:2C:AD", 0);
			testNextBet("bet2:200:24:12:KS:10D:3C:up:AS:9C:8H:QS:10D:3C:QD:4H:2C:AD", -1);
			testNextBet("bet2:5:24:12:KS:10D:3C:up:AS:9C:8H:QS:10D:3C:QD:4H:2C:AD", -1);
			testNextBet("bet2:500:24:30:10S:10D:3C:up:AS:9C:8H:QS:10D:3C:QD:4H:2C:AD", 35);
			testNextBet("bet2:500:24:75:10S:10D:10C:up:AS:9C:8H:QS:10D:10C:QD:4H:2C:AD", 85);
			testNextBet("bet2:500:24:200:10S:10D:10C:up:AS:9C:8H:QS:10D:10C:QD:4H:2C:AD", -1);

			System.out.print("\n");
			
			
			// testing responses to dealer issuing multiple various commands
			testGameProtocol("login\ndone: out of money!\n", "GabrielZub0vsky:GHZ\n");
			testGameProtocol("login\nlogin\ndone: out of money!\n", "GabrielZub0vsky:GHZ\nGabrielZub0vsky:GHZ\n");
			testGameProtocol("bet1:200:24:2:KS:10D:up:AS:8H:10D:QD:2C\ndone: out of money!\n", "fold\n");
			testGameProtocol("bet1:200:24:2:KS:10D:up:QS:8H:10D:QD:2C\nbet1:200:24:12:KS:10D:up:QS:8H:10D:QD:2C\ndone: out of money!\n", "bet:2\nbet:12\n");
			testGameProtocol("login\nbet1:200:24:2:KS:10D:up:QS:8H:10D:QD:2C\nlogin\nbet1:200:24:5:KS:10D:up:QS:8H:10D:QD:2C\ndone: out of money!\n", "GabrielZub0vsky:GHZ\nbet:2\nGabrielZub0vsky:GHZ\nbet:5\n");
			System.out.print("\n");
			
			// testing calculation of an ace in a hand of cards
			testIsAce("", false);
			testIsAce("10H", false);
			testIsAce("AH", true);
			testIsAce("10H 10S", false);
			testIsAce("10H AS", true);
			testIsAce("10H 9D QS", false);
			testIsAce("10H 9D AS", true);
			testIsAce("AS 9D 10H 3C", true);
			System.out.print("\n");
			
			// testing calculation of a king in a hand of cards
			testIsKing("", false);
			testIsKing("10H", false);
			testIsKing("KH", true);
			testIsKing("10H 10S", false);
			testIsKing("10H KS", true);
			testIsKing("10H 9D QS", false);
			testIsKing("10H 9D KS", true);
			testIsKing("KS 9D 10H 3C", true); 
			System.out.print("\n");
			
			// testing calculation of a pair in the player's hand of cards
			testIsPair("", false);
			testIsPair("10H", false);
			testIsPair("10H KS", false);
			testIsPair("10H 10S", true);
			testIsPair("10H KS 4D", false);
			testIsPair("10H 10S 4D", true);
			testIsPair("10H 4S 4D", true);
			testIsPair("10H KS 10D", true);
			testIsPair("10H 10S 10D", true);
			testIsPair("10H 10S KD QC", false);   	   //should return true but we don't handle more than 3 cards
			System.out.print("\n");
			
			// testing calculation of three of a kind in the player's hand of cards
			testIsThreeKind("", false);
			testIsThreeKind("10H", false);
			testIsThreeKind("10H KS", false);
			testIsThreeKind("10H 10S", false);
			testIsThreeKind("10H KS 4D", false);
			testIsThreeKind("10H 10S 4D", false);
			testIsThreeKind("10H 4S 4D", false);
			testIsThreeKind("10H KS 10D", false);
			testIsThreeKind("10H 10S 10D", true);
			testIsThreeKind("10H 10S 10D 10C", false); 	   //should return true but we don't handle more than 3 cards
			System.out.print("\n");
						
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Method to test the Card class 
	 * 
	 * @param valueSuit				Representation of the card's desired value and suit together as one string.
	 * @param value					The desired value of the card.
	 * @param suit					The desired suit of the card.
	 * @throws Exception			If the card has been created with wrong suit or value.
	 */
	private static void testCard(String valueSuit, int value, String suit) throws Exception {
		System.out.printf("Testing card %s: ", valueSuit);
		
		Card card = new Card(valueSuit);
		
		if (card.Value() != value) {
			throw new Exception(String.format("Expected card value to be %s but was %s", value, card.Value()));
		}
		else if (!card.Suit().equals(suit)) {
			throw new Exception(String.format("Expected card suit to be %s but was %s", suit, card.Suit()));
		}
		else {
			System.out.println("✓");
		}
	}
	
	/**
	 * Method to test the BetCommand class constructor
	 * 
	 * @param command				Dealer's command to be parsed by the class constructor
	 * @param numOfChips			The number of chips remaining in the player's stack.
	 * @param currentPot			The current pot of the round.
	 * @param betToMatchOrRaise		The bet that the player has to match or raise
	 * @param myCardInput			Player's hand of cards expressed as a string.
	 * @param allCardInput			Opponents' up cards expressed as a string.
	 * @throws Exception			When expected value does not match the actual value.
	 */
	private static void testBetCommand(String command, int numOfChips, int currentPot, int betToMatchOrRaise, String myCardInput, String oppCardInput) throws Exception {
		System.out.printf("Testing bet command %s ", command);
		BetCommand cmd = new BetCommand(command);
		
		String[] pcards = myCardInput.split(" ");
		Card[] plyrcards = new Card[pcards.length];
		
		for(int i = 0; i < pcards.length; i++) {
			plyrcards[i] = new Card(pcards[i]);
		}
		
		String[] ocards = oppCardInput.split(" ");
		Card[] oppcards = new Card[ocards.length];
		
		for(int i = 0; i < ocards.length; i++) {
			oppcards[i] = new Card(ocards[i]);
		}
		
		List<Card> myCardList = Arrays.asList(cmd.myCards);
		List<Card> allUpCardList = Arrays.asList(cmd.allUpCards);
		List<Card> playerCardList = Arrays.asList(plyrcards);
		List<Card> opponentCardList = Arrays.asList(oppcards);
		
		if (cmd.numOfChips != numOfChips) {
			throw new Exception(String.format("Expected number of chips to be %s but was actually %s", numOfChips, cmd.numOfChips));
		}
		else if (cmd.currentPot != currentPot) {
			throw new Exception(String.format("Expected current pot to be %s but was actually %s", currentPot, cmd.currentPot));
		}
		else if (cmd.betToMatchOrRaise != betToMatchOrRaise) {
			throw new Exception(String.format("Expected bet to match/raise to be %s but was actually %s", betToMatchOrRaise, cmd.betToMatchOrRaise));
		}
		else if (!(myCardList.containsAll(playerCardList) && playerCardList.containsAll(myCardList))) {
			throw new Exception(String.format("Expected player's hand of cards to be %s but was actually %s", playerCardList, myCardList));
		}
		else if (!(allUpCardList.containsAll(opponentCardList) && opponentCardList.containsAll(allUpCardList))) {
			throw new Exception(String.format("Expected opponents' up cards to be %s but were actually %s", opponentCardList, allUpCardList));
		}
		else {
			System.out.println("✓");
		}
		
	}
	
	/**
	 * Method to test the nextBet() method of the BetCommand class
	 * 
	 * @param command
	 * @param nextBet				The current standing bet of the round.	
	 * @throws Exception			If the player's bet is invalid.
	 */
	private static void testNextBet(String command, int nextBet) throws Exception {
		System.out.printf("Testing next bet %s ", command);
		
		BetCommand cmd = new BetCommand(command);
		int actualBet = cmd.getNextBet();
		
		if (actualBet != nextBet) {
			throw new Exception(String.format("Expected next bet to be %s but was %s", nextBet, actualBet));
		}
		else {
			System.out.println("✓");
		}
	}
	
	/**
	 * Method to test the GameProtocol class
	 * 
	 * @param fromDealer			The string representing the command issued by the dealer.
	 * @param toDealer				The string representing the correct response to the dealer.
	 * @throws Exception			If the response to the dealer is incorrect.
	 */
	private static void testGameProtocol(String fromDealer, String toDealer) throws Exception {
		System.out.println("Testing game protocol " + fromDealer.replace('\n', ' ') + "// " + toDealer.replace('\n', ' '));
		
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		GameProtocol p = new GameProtocol(new DataInputStream(new ByteArrayInputStream(fromDealer.getBytes())), new DataOutputStream(out), false);
		
		p.interpretCommands();
		
		if (!toDealer.equals(out.toString())) {
			throw new Exception(String.format("Expected response to dealer to be %s but was %s", toDealer, out.toString()));
		}
	}
	
	/**
	 * Method to test isAce() in BetCommand class
	 * @param cardInput				A given set of cards.	
	 * @param expectedResult 		True/false if there is/isn't an ace in the player's hand.
	 * @throws Exception			If presence of an ace is computed incorrectly.
	 */
	private static void testIsAce(String cardInput, boolean expectedResult) throws Exception {
		String[] playercards = cardInput.split(" ");
		Card[] cards = new Card[playercards.length];
		
		for(int i = 0; i < playercards.length; i++) {
			cards[i] = new Card(playercards[i]);
		}
		
		boolean actualResult = BetCommand.isAce(cards);
		
		if(actualResult != expectedResult) {
			throw new Exception(String.format("Expected presence of an ace in the hand to be %s but was %s", expectedResult, actualResult));
		}

		System.out.println("Testing if the following hand " + (cardInput.isEmpty() ? "{empty hand}" : cardInput) + " has an ace: " + actualResult);
	}
	
	/**
	 * Method to test isKing() in BetCommand class
	 * @param cardInput				A given set of cards.
	 * @param expectedResult		True/false if there is/isn't a king in the player's hand.
	 * @throws Exception			If presence of a king is computed incorrectly.
	 */
	private static void testIsKing(String cardInput, boolean expectedResult) throws Exception{
		String[] playercards = cardInput.split(" ");
		Card[] cards = new Card[playercards.length];
		
		for(int i = 0; i < playercards.length; i++) {
			cards[i] = new Card(playercards[i]);
		}
		
		boolean actualResult = BetCommand.isKing(cards);
		
		if(actualResult != expectedResult) {
			throw new Exception(String.format("Expected presence of a king in the hand to be %s but was %s", expectedResult, actualResult));
		}

		System.out.println("Testing if the following hand " + (cardInput.isEmpty() ? "{empty hand}" : cardInput) + " has a king: " + actualResult);
	}
	
	/**
	 * Method to test isPair() in BetCommand class
	 * @param cardInput				The player's hand of cards.
	 * @param expectedResult		True/false if there is/isn't a pair in the player's hand.
	 * @throws Exception			If presence of a pair is computed incorrectly.
	 */
	private static void testIsPair(String cardInput, boolean expectedResult) throws Exception {
		String[] playercards = cardInput.split(" ");
		Card[] cards = new Card[playercards.length];
		
		for(int i = 0; i < playercards.length; i++) {
			cards[i] = new Card(playercards[i]);
		}

		boolean actualResult = BetCommand.isPair(cards);
		if(actualResult != expectedResult) {
			throw new Exception(String.format("Expected presence of a pair in the hand to be %s but was %s", expectedResult, actualResult));
		}

		System.out.println("Testing if the following hand " + (cardInput.isEmpty() ? "{empty hand}" : cardInput) + " has a pair: " + actualResult);
	}
	
	/**
	 * Method to test isThreeKind() in BetCommand class
	 * @param cardInput				The player's hand of cards.
	 * @param expectedResult		True/false if there is/isn't three of a kind in the player's hand.
	 * @throws Exception			If presence of 3 of a kind is computed incorrectly.
	 */
	private static void testIsThreeKind(String cardInput, boolean expectedResult) throws Exception {
		String[] playercards = cardInput.split(" ");
		Card[] cards = new Card[playercards.length];
		
		for(int i = 0; i < playercards.length; i++) {
			cards[i] = new Card(playercards[i]);
		}
		
		boolean actualResult = BetCommand.isThreeKind(cards);
		
		if(actualResult != expectedResult) {
			throw new Exception(String.format("Expected presence of three of a kind in the hand to be %s but was %s", expectedResult, actualResult));
		}
		
		System.out.println("Testing if the following hand " + (cardInput.isEmpty() ? "{empty hand}" : cardInput) + " has three of a kind: " + actualResult);
	}
}
