package com.project.bank.domain.serviceports;

import com.project.bank.domain.bo.TransactionBo;
import java.util.List;

public interface TransactionServicePort {

	List<TransactionBo> getTransactionList(String ibanSource);

	TransactionBo createTransaction(TransactionBo newTransactionBo);
}
