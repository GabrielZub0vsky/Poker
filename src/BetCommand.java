/**
 * file name: BetCommand.java
 * @author Gabriel Zubovsky
 * purpose: to parse the dealer command and assess how much to bet, or to fold. 
 */

public class BetCommand {
	public static final int FOLD = -1;
	int numOfChips;
	int currentPot;
	int betToMatchOrRaise;
	Card[] myCards;
	Card[] allUpCards;
	
	/**
	 * Constructor parses dealer's command into variables.
	 * 
	 * @param s			String representing the dealer's command.
	 */
	public BetCommand(String s) {
		String[] parts = s.split(":up:");
		String[] left = parts[0].split(":");
		
		numOfChips = Integer.parseInt(left[1]);
		currentPot = Integer.parseInt(left[2]);
		betToMatchOrRaise = Integer.parseInt(left[3]);
		
		myCards = new Card[left.length - 4];
		for (int i = 0; i < myCards.length; i++) {
			myCards[i] = new Card(left[i+4]);
		}
		
		String[] upCards = parts[1].split(":");
		allUpCards = new Card[upCards.length];
		for (int i = 0; i < upCards.length; i++) {
			allUpCards[i] = new Card(upCards[i]);
		}
	}
	
	/**
	 * Controls the next amount that the player can bet.
	 * 
	 * @return					-1 if the player has less chips than can be bet.
	 * 							the maximum bet if there is 3 of a kind in the hand. 
	 * 							half of the maximum bet if there is a pair in the hand. 
	 * 							* For both of the above conditions, if the bet to match/beat is greater than 100, then return -1.
	 * 							returns betToMatchOrRaise if there is an ace/king in the hand, or the bet to match/raise is 0.
	 */
	public int getNextBet() {
		final int TOOMUCH = 120;
		int intendedBet = FOLD;		// preset to folding
		
		if(numOfChips >= betToMatchOrRaise) {	// make sure player has chips at least to match
			if(betToMatchOrRaise < TOOMUCH) {	// prevents from betting an exorbitant amount of chips
				if(isThreeKind(myCards)) {											
					intendedBet = betToMatchOrRaise + 10;	// on 3 of a kind, bet the max
				}
				else if(isPair(myCards)) {
					intendedBet = betToMatchOrRaise + 5;	// on a pair, bet halfway between matching and max 
				}
				else if(betToMatchOrRaise == 0) {			// if everyone has bad cards and bets 0, also bet 0 
					intendedBet = betToMatchOrRaise;
				}
				else if((!isAce(allUpCards) && !isKing(allUpCards)) && (isAce(myCards) || isKing(myCards))) {
					intendedBet = betToMatchOrRaise;	// match bet if player has king/ace and opponents don't show king/ace
				}
			}
		}
				
		if (intendedBet >= 0) {
			if(intendedBet > numOfChips) { 
				intendedBet = numOfChips;		// player has to fold if there aren't enough chips to raise
			}
		}
		return intendedBet;
	}
	
	/**
	 * Checks if there is a king in an array of cards.
	 * 
	 * @param cards				Array of cards (could be player's hand or opponents' up cards).
	 * @return					True if there is a king.
	 */
	protected static boolean isKing(Card[] cards) {
		for(int i = 0; i < cards.length; i++) {
			if (cards[i].Value() == Card.KING) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Checks if there is an ace in an array of cards.
	 * 
	 * @param cards				Array of cards (could be player's hand or opponents' up cards).
	 * @return					True if there is an ace.
	 */
	protected static boolean isAce(Card[] cards) {
		for(int i = 0; i < cards.length; i++) {
			if (cards[i].Value() == Card.ACE) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Checks if there is a pair in a hand of cards.
	 * 
	 * @param cards			Hand of at most 3 cards.
	 * @return				True if there is a pair. Note: false is also returned when more than 3 cards are supplied.
	 */
	protected static boolean isPair(Card[] cards) {
		if(cards.length == 2) {
			return cards[0].sameValue(cards[1]);
		}
		else if(cards.length == 3) {
			return cards[0].sameValue(cards[1]) || cards[0].sameValue(cards[2]) || cards[1].sameValue(cards[2]);
		}	
		return false;
	}
	
	/**
	 * Checks if there is a three of a kind in a hand of cards.
	 * 
	 * @param cards			Hand of at most 3 cards.
	 * @return				True if there are 3 of a kind. Note: false is also returned when more than 3 cards are supplied. 
	 */
	protected static boolean isThreeKind(Card[] cards) {
		if(cards.length == 3) {
			return cards[0].sameValue(cards[1]) && cards[0].sameValue(cards[2]);
		}
		return false;
	}
}
