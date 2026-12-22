package com.vti.controller;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.vti.dto.AccountDto;
import com.vti.dto.PageDto;
import com.vti.form.AccountFilterForm;
import com.vti.form.AccountFormForCreating;
import com.vti.form.AccountFormForUpdating;
import com.vti.service.IAccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {
	private final IAccountService accountService;

	public AccountController(IAccountService accountService) {
		this.accountService = accountService;
	}

	/** Ví dụ: ?page=1&size=5&sort=createDate,desc&search=sale&positionName=Dev */
	@GetMapping
	public PageDto<AccountDto> getAllAccounts(@Valid @ModelAttribute AccountFilterForm form, Sort sort) {
		return accountService.getAllAccounts(form, sort);
	}

	@GetMapping("/{id}")
	public AccountDto getAccountById(@PathVariable Integer id) {
		return accountService.getAccountById(id);
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public AccountDto createAccount(@Valid @RequestBody AccountFormForCreating form) {
		return accountService.createAccount(form);
	}

	@PutMapping("/{id}")
	public AccountDto updateAccount(@PathVariable Integer id, @Valid @RequestBody AccountFormForUpdating form) {
		return accountService.updateAccount(id, form);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteAccount(@PathVariable Integer id) {
		accountService.deleteAccount(id);
	}
}
