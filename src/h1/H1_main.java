package h1;

public class H1_main {
	public static void main(String[] args) {
		double guthaben = 100;
		double monEingang = 0;
		int rating = -5;
		boolean warnhinweis = false;
		boolean negativ = true;

		if (guthaben < 0) {
			negativ = true;

			if (Math.abs(monEingang) >= Math.abs(guthaben)) {
				rating = rating + 1;
				warnhinweis = false;
			} else {
				rating = rating - 1;
			}

			if (Math.abs(monEingang) < Math.abs(guthaben) && rating < 0) {
				warnhinweis = true;
			} else {
				warnhinweis = false;
			}
			
		}else if (guthaben > 0) {
				negativ = false;
				rating = rating + 3;
				warnhinweis = false;
				
			}else if (guthaben == 0) {
				negativ = false;
				rating = rating + 2;
				warnhinweis = false;
			}
		}

	}
