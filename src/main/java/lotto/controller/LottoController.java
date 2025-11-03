package lotto.controller;

import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        int purchaseAmount = inputView.readPurchaseAmount();
        outputView.printPurchaseAmount(purchaseAmount);
        // 이후 LottoMachine, ResultCalculator 연결 예정
    }
}
