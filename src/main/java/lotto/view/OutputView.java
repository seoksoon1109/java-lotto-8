package lotto.view;

import lotto.model.Lotto;
import java.util.List;

public class OutputView {

    public void printPurchaseAmount(int amount) {
        int count = amount / 1000;
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }
}
