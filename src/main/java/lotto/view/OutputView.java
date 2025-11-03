package lotto.view;

public class OutputView {

    public void printPurchaseAmount(int amount) {
        int count = amount / 1000;
        System.out.println(count + "개를 구매했습니다.");
    }
}
