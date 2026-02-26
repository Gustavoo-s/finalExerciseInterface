package model.services;

import model.entities.Contract;
import model.entities.Installment;

import java.time.LocalDate;

public class ContractService {

    private final OnlinePaymentService onlinePaymentService;

    public ContractService(OnlinePaymentService onlinePaymentService) {
        this.onlinePaymentService = onlinePaymentService;
    }

    public void processContract(Contract contract, Integer months) {

        double basicQuota = contract.getTotalValue() / months;

        for (int i = 1; i <= months; i++) {

            LocalDate dueDate = contract.getDate().plusMonths(i);

            double updatedAmount = basicQuota + onlinePaymentService.interest(basicQuota, i);
            double fullAmount = updatedAmount + onlinePaymentService.paymentFee(updatedAmount);

            contract.addInstallment(new Installment(dueDate, fullAmount));
        }
    }
}