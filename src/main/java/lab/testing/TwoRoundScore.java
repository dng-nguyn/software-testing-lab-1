package lab.testing;

/** Tính tổng điểm của hai lượt. Đạt thì cộng điểm, không đạt thì trừ điểm. */
public final class TwoRoundScore {
    public int score(boolean firstPassed, boolean secondPassed) {
        boolean[] results = {firstPassed, secondPassed};
        int total = 0;
        for (int i = 0; i < results.length; i++) {
            int points = (i + 1) * 10;
            if (results[i]) {
                total += points;
            } else {
                total -= points;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        TwoRoundScore scorer = new TwoRoundScore();
        System.out.println("Điểm: " + scorer.score(true, false));
    }
}
