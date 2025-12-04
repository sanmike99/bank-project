package com.project.bank.domain.serviceports;

import com.project.bank.domain.bo.TransactionBo;

public interface TransactionServicePort {

	TransactionBo createTransaction(TransactionBo newTransactionBo);
}
