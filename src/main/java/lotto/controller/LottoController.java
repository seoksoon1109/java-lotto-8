package lotto.controller;

import lotto.model.Lotto;
import lotto.model.LottoMachine;
import lotto.model.WinningLotto;
import lotto.view.InputView;
import lotto.view.OutputView;
import java.util.List;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = new LottoMachine();
    }

    public void run() {
        int purchaseAmount = inputView.readPurchaseAmount();
        List<Lotto> lottos = lottoMachine.createLottos(purchaseAmount);

        outputView.printPurchaseAmount(purchaseAmount);
        outputView.printLottos(lottos);

        List<Integer> winningNumbers = inputView.readWinningNumbers();
        int bonusNumber = inputView.readBonusNumber();

        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);
        // 이후 단계: 결과 계산 및 출력
    }
}
