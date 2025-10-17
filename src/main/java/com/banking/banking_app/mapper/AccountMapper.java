package com.banking.banking_app.mapper;

import com.banking.banking_app.dto.AccountDto;
import com.banking.banking_app.entity.Account;

public class AccountMapper {
    public static Account maptToAccount(AccountDto accountDto){
        Account account = new Account(
//                accountDto.getId(),
//                accountDto.getAccountHolderName(),
//                accountDto.getBalance()
                //used because we used record in place of normal in AccountDto
                accountDto.id(),
                accountDto.accountHolderName(),
                accountDto.balance()
        );
        return account;
    }
    public static AccountDto mapToAccountDto(Account account){
        AccountDto accountDto = new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
        return accountDto;
    }
}
