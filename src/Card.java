
public class Card {
	public static final int ACE = 14;
	public static final int KING = 13;
	private int value = 0;
	private String suit;
	
	/**
	 * Takes two parameters, an integer and a String, and creates an object of type Card.
	 * Any invalid input results in a card that has value 0 and suit ERROR.
	 * @param val 	The integer (2 through 14) is the card value. 
	 * 				Jack has value 11, Queen has value 12, King has value 13, and Ace has value 14.
	 * @param s		Represents the card's suit, looking at the first letter of the value.
	 */
	public Card (int val, String s) {
		if (val < 2 || val > ACE) {
			value = 0;
			suit = "ERROR";
		}
		else {
			value = val;
			switch (s.toLowerCase().charAt(0)) {
			case 's':
				suit = "Spades";
				break;
			case 'h':
				suit = "Hearts";
				break;
			case 'c':
				suit = "Clubs";
				break;
			case 'd':
				suit = "Diamonds";
				break;
			default:
				value = 0;
				suit = "ERROR";
			}
		}
	}
	
	/**
	 * Takes one parameter, a String, and creates an object of type Card.
	 * @param s Represents the card value and suit. The first character in the string is 2 through 
	 * 			9 or J, Q, K, A. If the first character is ‘1’, then the second character must be ‘0’ to 
	 * 			indicate a card value of 10. The following character should be {s,h,c,d} to specify the suit.
	 */
	public Card (String s) {
		if (s.length() < 2) {
			value = 0;
			suit = "ERROR";
			return;
		}
		
		switch (s.toUpperCase().charAt(0)) {
		case '1':
			if (s.charAt(1) != '0') {
				value = 0;
				suit = "ERROR";
			}
			else {
				value = 10;
			}
			break;
		case '2':
		case '3':
		case '4':
		case '5':
		case '6':
		case '7':
		case '8':
		case '9':
			try {
				value = Integer.parseInt(s.substring(0,1));
			}
			catch (Exception x) {
				value = 0;
				suit = "ERROR";
			}
			break;
		case 'J':
			value = 11;
			break;
		case 'Q':
			value = 12;
			break;
		case 'K':
			value = KING;
			break;
		case 'A':
			value = ACE;
			break;
		default:
			value = 0;
			suit = "ERROR";
		}
		
		if (value > 0) {
			int suitPosition = 1 + (s.charAt(0) == '1' ? 1 : 0);
			if (s.length() < suitPosition + 1) {
				value = 0;
				suit = "ERROR";
			}
			else {
				switch (s.toLowerCase().charAt(suitPosition)) {
				case 's':
					suit = "Spades";
					break;
				case 'h':
					suit = "Hearts";
					break;
				case 'c':
					suit = "Clubs";
					break;
				case 'd':
					suit = "Diamonds";
					break;
				default:
					value = 0;
					suit = "ERROR";
				}
			}
		}
	}
	
	/**
	 * @return Returns the value of the card.
	 */
	public int Value() {
		return value;
	}
	
	/**
	 * @return Returns the suit of the card.
	 */
	public String Suit() {
		return suit.substring(0,1);
	}
	
	/**
	 * Returns the card's value and suit as a string.
	 */
	public String toString() {
		String cardValue = "";
		switch (value) {
		case 2:
		case 3:
		case 4:
		case 5:
		case 6:
		case 7:
		case 8:
		case 9:
		case 10:
			cardValue = Integer.toString(value);
			break;
		case 11:
			cardValue = "J";
			break;
		case 12:
			cardValue = "Q";
			break;
		case KING:
			cardValue = "K";
			break;
		case ACE:
			cardValue = "A";
			break;
		}
		return cardValue + Suit();
	}
	
	public boolean sameValue(Card card) {
		return value == card.value;
	}
	
	public boolean equals(Object obj) {
		Card card = (Card) obj;
		return value == card.value && suit.equals(card.suit);
	}
}
