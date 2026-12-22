package com.vti.config.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.vti.repository.IAccountRepository;

/** Spring Security gọi class này để lấy account trong database khi đăng nhập. */
@Service
public class AccountDetailsService implements UserDetailsService {
	private final IAccountRepository accountRepository;

	public AccountDetailsService(IAccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) {
		return accountRepository.findByUsername(username)
				.map(account -> User.withUsername(account.getUsername())
						.password(account.getPassword())
						.roles(account.getRole().name())
						.build())
				.orElseThrow(() -> new UsernameNotFoundException("Không tồn tại username: " + username));
	}
}
