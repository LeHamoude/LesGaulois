package test_fonctionnel;

import personnages.Gaulois;
import personnages.Romain;

public class TestGaulois {
	public static void main(String[] args) {
		Gaulois asterix = new Gaulois("Asterix", 8);
		Gaulois obelix = new Gaulois("Obelix", 16);
		Romain minus = new Romain("Minus", 6);
		asterix.parler("Bonjour");
		obelix.parler("Bonmjoru");
		asterix.parler("allons exploser " + minus.getNom());
		obelix.parler("ouais carrement");
		for (int i = 0; i < 4; i++) {
			asterix.frapper(minus);
		}
	}
}
