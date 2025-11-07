package h3;

public class H3_main {
	public static void main(String[] args) {
		int max = 5; // kapazität
		int fix = 2; // reservierungen
		int wartend = 2; // warteliste
		boolean istVoll = false;
		int PlatzFrei = max - fix;

		if (max > fix) {
			if (wartend >= PlatzFrei) {
				fix = fix + PlatzFrei;
				wartend = wartend - PlatzFrei;
			} else {
				fix = fix + wartend;
				wartend = 0;
			}
		}
		istVoll = (fix >= max);
	}
}
