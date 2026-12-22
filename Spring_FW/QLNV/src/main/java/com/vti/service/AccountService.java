package com.vti.service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vti.dto.AccountDto;
import com.vti.dto.LoginInfoDto;
import com.vti.dto.PageDto;
import com.vti.entity.Account;
import com.vti.entity.Department;
import com.vti.exception.InvalidDataException;
import com.vti.exception.NotFoundException;
import com.vti.form.AccountFilterForm;
import com.vti.form.AccountForm;
import com.vti.form.AccountFormForCreating;
import com.vti.form.AccountFormForUpdating;
import com.vti.repository.IAccountRepository;
import com.vti.repository.IDepartmentRepository;
import com.vti.repository.IPositionRepository;
import com.vti.specification.AccountSpecification;
import com.vti.utils.PageUtils;

@Service
@Transactional
public class AccountService implements IAccountService {
	private static final Set<String> SORTABLE_FIELDS = Set.of("id", "email", "username", "fullname", "createDate",
			"role", "department.name", "position.name");

	private final IAccountRepository accountRepository;
	private final IDepartmentRepository departmentRepository;
	private final IPositionRepository positionRepository;
	private final PasswordEncoder passwordEncoder;
	private final ModelMapper modelMapper;

	public AccountService(IAccountRepository accountRepository, IDepartmentRepository departmentRepository,
			IPositionRepository positionRepository, PasswordEncoder passwordEncoder, ModelMapper modelMapper) {
		this.accountRepository = accountRepository;
		this.departmentRepository = departmentRepository;
		this.positionRepository = positionRepository;
		this.passwordEncoder = passwordEncoder;
		this.modelMapper = modelMapper;
	}

	@Override
	@Transactional(readOnly = true)
	public PageDto<AccountDto> getAllAccounts(AccountFilterForm form, Sort sort) {
		Page<Account> page = accountRepository.findAll(AccountSpecification.from(form),
				PageUtils.toPageable(form, sort, SORTABLE_FIELDS));
		return PageDto.of(page.map(this::toDto));
	}

	@Override
	@Transactional(readOnly = true)
	public AccountDto getAccountById(Integer id) {
		return toDto(findById(id));
	}

	@Override
	@Transactional(readOnly = true)
	public LoginInfoDto getLoginInfo(String username) {
		Account account = accountRepository.findByUsername(username)
				.orElseThrow(() -> new NotFoundException("Không tồn tại account có username = " + username));
		return new LoginInfoDto(account.getId(), account.getUsername(), account.getFullname(), account.getRole());
	}

	@Override
	public AccountDto createAccount(AccountFormForCreating form) {
		validate(form, accountRepository.existsByEmail(form.getEmail()),
				accountRepository.existsByUsername(form.getUsername()));

		Account account = new Account();
		account.setCreateDate(LocalDateTime.now());
		account.setPassword(passwordEncoder.encode(form.getPassword()));
		copyToEntity(form, account);
		return toDto(accountRepository.save(account));
	}

	@Override
	public AccountDto updateAccount(Integer id, AccountFormForUpdating form) {
		Account account = findById(id);
		// bỏ qua chính account đang sửa khi kiểm tra trùng
		validate(form, accountRepository.existsByEmailAndIdNot(form.getEmail(), id),
				accountRepository.existsByUsernameAndIdNot(form.getUsername(), id));

		if (form.getPassword() != null) {
			account.setPassword(passwordEncoder.encode(form.getPassword()));
		}
		copyToEntity(form, account);
		return toDto(accountRepository.save(account));
	}

	/** Chỉ xóa account, department và position của nó vẫn còn. */
	@Override
	public void deleteAccount(Integer id) {
		accountRepository.delete(findById(id));
	}

	/** Kiểm tra các điều kiện phải đọc database. Gom hết lỗi rồi báo 1 lần. */
	private void validate(AccountForm form, boolean emailExists, boolean usernameExists) {
		Map<String, String> errors = new TreeMap<>();
		if (emailExists) {
			errors.put("email", "Email đã tồn tại");
		}
		if (usernameExists) {
			errors.put("username", "Username đã tồn tại");
		}
		if (form.getDepartmentId() != null) {
			if (!departmentRepository.existsById(form.getDepartmentId())) {
				errors.put("departmentId", "Phòng ban không tồn tại");
			}
		} else if (departmentRepository.existsByName(form.getDepartmentName().strip())) {
			errors.put("departmentName", "Tên phòng ban đã tồn tại, hãy dùng departmentId để gán vào phòng này");
		}
		if (!positionRepository.existsById(form.getPositionId())) {
			errors.put("positionId", "Vị trí không tồn tại");
		}
		if (!errors.isEmpty()) {
			throw new InvalidDataException(errors);
		}
	}

	private void copyToEntity(AccountForm form, Account account) {
		account.setEmail(form.getEmail());
		account.setUsername(form.getUsername());
		account.setFullname(form.getFullname().strip());
		account.setDepartment(form.getDepartmentId() != null
				? departmentRepository.getReferenceById(form.getDepartmentId())
				: departmentRepository.save(new Department(form.getDepartmentName().strip())));
		account.setPosition(positionRepository.getReferenceById(form.getPositionId()));
		if (form.getCreateDate() != null) {
			account.setCreateDate(form.getCreateDate().atStartOfDay());
		}
		if (form.getRole() != null) {
			account.setRole(form.getRole());
		}
	}

	private Account findById(Integer id) {
		return accountRepository.findById(id)
				.orElseThrow(() -> new NotFoundException("Không tồn tại account có id = " + id));
	}

	private AccountDto toDto(Account account) {
		return modelMapper.map(account, AccountDto.class);
	}
}
