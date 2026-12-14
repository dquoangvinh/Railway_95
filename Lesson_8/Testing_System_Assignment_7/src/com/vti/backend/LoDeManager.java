package com.vti.backend;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

import com.vti.entity.lode.Bet;
import com.vti.entity.lode.BetType;
import com.vti.entity.lode.LoDeAccount;
import com.vti.entity.lode.LoDeException;
import com.vti.entity.lode.LotteryResult;
import com.vti.entity.lode.Role;
import com.vti.utils.FileManager;
import com.vti.utils.IOManager;

// Exercise 5 - Question 3: bài lô đề (Assignment Day 03 Extra) có lưu dữ liệu ra file
public class LoDeManager {
	public static final int DE_RATE = 70; // trúng đề: tiền thắng = tiền cược * 70
	public static final int LO_POINT_PRICE = 23; // trúng lô: tiền thắng = (tiền cược / 23) * 80 * số nháy
	public static final int LO_RATE = 80;

	private static final String ACCOUNTS_FILE = "accounts.ser";
	private static final String RESULTS_FILE = "results.ser";
	private static final String BETS_FILE = "bets.ser";

	private static final String USERNAME_EXISTS = "Username đã tồn tại!";
	private static final String LOGIN_FAILED = "Sai username hoặc password!";
	private static final String NOT_LOGGED_IN = "Bạn chưa đăng nhập!";
	private static final String ADMIN_ONLY = "Chỉ admin mới dùng được chức năng này!";
	private static final String INVALID_AMOUNT = "Số tiền phải > 0!";
	private static final String NOT_ENOUGH_MONEY = "Số dư không đủ!";
	private static final String INVALID_NUMBER = "Số chơi phải gồm đúng 2 chữ số (00 - 99)!";
	private static final String RESULT_EXISTS = "Ngày này đã quay thưởng rồi!";
	private static final String INVALID_DATE_RANGE = "Ngày bắt đầu phải <= ngày kết thúc!";

	private final String dataFolder;
	private final Random random;
	private LoDeAccount currentAccount;

	public LoDeManager(String dataFolder, Random random) {
		this.dataFolder = dataFolder;
		this.random = random;
	}

	// a) Đăng ký tài khoản
	public void register(String username, String password, String fullName, Role role) throws Exception {
		if (username.isBlank() || password.isBlank()) {
			throw new LoDeException("Username và password không được để trống!");
		}
		List<LoDeAccount> accounts = readAccounts();
		for (LoDeAccount account : accounts) {
			if (account.getUsername().equalsIgnoreCase(username)) {
				throw new LoDeException(USERNAME_EXISTS);
			}
		}
		accounts.add(new LoDeAccount(username, password, fullName, role));
		save(accounts, ACCOUNTS_FILE);
	}

	// b) Đăng nhập
	public LoDeAccount login(String username, String password) throws Exception {
		for (LoDeAccount account : readAccounts()) {
			if (account.getUsername().equalsIgnoreCase(username) && account.checkPassword(password)) {
				currentAccount = account;
				return account;
			}
		}
		throw new LoDeException(LOGIN_FAILED);
	}

	// c) Đăng xuất
	public void logout() {
		currentAccount = null;
	}

	public LoDeAccount getCurrentAccount() {
		return currentAccount;
	}

	// d) Nạp tiền vào tài khoản đang đăng nhập
	public long deposit(long amount) throws Exception {
		requireLogin();
		if (amount <= 0) {
			throw new LoDeException(INVALID_AMOUNT);
		}
		List<LoDeAccount> accounts = readAccounts();
		LoDeAccount account = findAccount(accounts, currentAccount.getUsername());
		account.deposit(amount);
		save(accounts, ACCOUNTS_FILE);
		currentAccount = account;
		return account.getBalance();
	}

	// f) Người dùng chơi lô đề: trừ tiền cược và lưu thông tin vào file
	public void placeBet(BetType type, String number, long amount, LocalDate date) throws Exception {
		requireLogin();
		if (number == null || !number.matches("\\d{2}")) {
			throw new LoDeException(INVALID_NUMBER);
		}
		if (amount <= 0) {
			throw new LoDeException(INVALID_AMOUNT);
		}
		if (findResult(readResults(), date) != null) {
			throw new LoDeException("Ngày " + date + " đã có kết quả, không thể chơi nữa!");
		}
		List<LoDeAccount> accounts = readAccounts();
		LoDeAccount account = findAccount(accounts, currentAccount.getUsername());
		if (account.getBalance() < amount) {
			throw new LoDeException(NOT_ENOUGH_MONEY);
		}
		account.withdraw(amount);
		List<Bet> bets = readBets();
		bets.add(new Bet(account.getUsername(), date, type, number, amount));
		save(accounts, ACCOUNTS_FILE);
		save(bets, BETS_FILE);
		currentAccount = account;
	}

	// e) Admin quay thưởng 1 ngày: lưu kết quả vào file và trả thưởng cho các lượt chơi của ngày đó
	public LotteryResult draw(LocalDate date) throws Exception {
		requireAdmin();
		List<LotteryResult> results = readResults();
		if (findResult(results, date) != null) {
			throw new LoDeException(RESULT_EXISTS);
		}
		List<String> numbers = new ArrayList<>();
		for (int i = 0; i < LotteryResult.PRIZE_AMOUNTS.length; i++) {
			for (int j = 0; j < LotteryResult.PRIZE_AMOUNTS[i]; j++) {
				int digits = LotteryResult.PRIZE_DIGITS[i];
				numbers.add(String.format("%0" + digits + "d", random.nextInt((int) Math.pow(10, digits))));
			}
		}
		LotteryResult result = new LotteryResult(date, numbers);
		results.add(result);
		save(results, RESULTS_FILE);
		settleBets(result);
		return result;
	}

	public static long calculateWin(Bet bet, LotteryResult result) {
		if (bet.getType() == BetType.DE) {
			return bet.getNumber().equals(result.getDe()) ? bet.getAmount() * DE_RATE : 0;
		}
		int count = result.countLo(bet.getNumber());
		return bet.getAmount() * LO_RATE * count / LO_POINT_PRICE;
	}

	private void settleBets(LotteryResult result) throws Exception {
		List<Bet> bets = readBets();
		List<LoDeAccount> accounts = readAccounts();
		for (Bet bet : bets) {
			if (!bet.isSettled() && bet.getDate().equals(result.getDate())) {
				long win = calculateWin(bet, result);
				bet.settle(win);
				LoDeAccount account = findAccount(accounts, bet.getUsername());
				if (account != null) {
					account.deposit(win);
				}
			}
		}
		save(bets, BETS_FILE);
		save(accounts, ACCOUNTS_FILE);
		if (currentAccount != null) {
			currentAccount = findAccount(accounts, currentAccount.getUsername());
		}
	}

	// g1) Chỉ admin xem được tất cả tài khoản (ẩn mật khẩu)
	public List<LoDeAccount> getAllAccounts() throws Exception {
		requireAdmin();
		return readAccounts();
	}

	// g2) Xem kết quả theo ngày
	public LotteryResult getResultByDate(LocalDate date) throws Exception {
		LotteryResult result = findResult(readResults(), date);
		if (result == null) {
			throw new LoDeException("Chưa có kết quả ngày " + date);
		}
		return result;
	}

	// g2) Lọc kết quả từ ngày nào tới ngày nào
	public List<LotteryResult> getResultsBetween(LocalDate from, LocalDate to) throws Exception {
		if (from.isAfter(to)) {
			throw new LoDeException(INVALID_DATE_RANGE);
		}
		List<LotteryResult> filtered = new ArrayList<>();
		for (LotteryResult result : readResults()) {
			if (!result.getDate().isBefore(from) && !result.getDate().isAfter(to)) {
				filtered.add(result);
			}
		}
		filtered.sort(Comparator.comparing(LotteryResult::getDate));
		return filtered;
	}

	public List<Bet> getMyBets() throws Exception {
		requireLogin();
		List<Bet> myBets = new ArrayList<>();
		for (Bet bet : readBets()) {
			if (bet.getUsername().equalsIgnoreCase(currentAccount.getUsername())) {
				myBets.add(bet);
			}
		}
		return myBets;
	}

	private void requireLogin() throws LoDeException {
		if (currentAccount == null) {
			throw new LoDeException(NOT_LOGGED_IN);
		}
	}

	private void requireAdmin() throws LoDeException {
		requireLogin();
		if (currentAccount.getRole() != Role.ADMIN) {
			throw new LoDeException(ADMIN_ONLY);
		}
	}

	private static LoDeAccount findAccount(List<LoDeAccount> accounts, String username) {
		for (LoDeAccount account : accounts) {
			if (account.getUsername().equalsIgnoreCase(username)) {
				return account;
			}
		}
		return null;
	}

	private static LotteryResult findResult(List<LotteryResult> results, LocalDate date) {
		for (LotteryResult result : results) {
			if (result.getDate().equals(date)) {
				return result;
			}
		}
		return null;
	}

	private List<LoDeAccount> readAccounts() throws Exception {
		return read(ACCOUNTS_FILE);
	}

	private List<LotteryResult> readResults() throws Exception {
		return read(RESULTS_FILE);
	}

	private List<Bet> readBets() throws Exception {
		return read(BETS_FILE);
	}

	@SuppressWarnings("unchecked")
	private <T> List<T> read(String fileName) throws Exception {
		String path = dataFolder + File.separator + fileName;
		if (!FileManager.isFileExists(path)) {
			return new ArrayList<>();
		}
		return (List<T>) IOManager.readObject(path);
	}

	private void save(List<?> data, String fileName) throws Exception {
		IOManager.writeObject(new ArrayList<>(data), dataFolder, fileName);
	}
}
