package com.vti.service;

import org.springframework.data.domain.Sort;

import com.vti.dto.AccountDto;
import com.vti.dto.LoginInfoDto;
import com.vti.dto.PageDto;
import com.vti.form.AccountFilterForm;
import com.vti.form.AccountFormForCreating;
import com.vti.form.AccountFormForUpdating;

public interface IAccountService {
	PageDto<AccountDto> getAllAccounts(AccountFilterForm form, Sort sort);

	AccountDto getAccountById(Integer id);

	LoginInfoDto getLoginInfo(String username);

	AccountDto createAccount(AccountFormForCreating form);

	AccountDto updateAccount(Integer id, AccountFormForUpdating form);

	void deleteAccount(Integer id);
}
