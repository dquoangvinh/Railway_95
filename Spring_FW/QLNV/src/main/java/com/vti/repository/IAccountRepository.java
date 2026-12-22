package com.vti.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.vti.entity.Account;

public interface IAccountRepository extends JpaRepository<Account, Integer>, JpaSpecificationExecutor<Account> {

	/** Lấy luôn department và position trong 1 câu SELECT, tránh lỗi N+1 query. */
	@Override
	@EntityGraph(attributePaths = { "department", "position" })
	Page<Account> findAll(Specification<Account> specification, Pageable pageable);

	Optional<Account> findByUsername(String username);

	boolean existsByEmail(String email);

	boolean existsByUsername(String username);

	boolean existsByEmailAndIdNot(String email, Integer id);

	boolean existsByUsernameAndIdNot(String username, Integer id);
}
