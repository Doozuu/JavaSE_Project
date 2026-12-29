package workshop.account.entity;

import workshop.account.exception.InsufficientBalanceException;

// extends Object 생략되어 있음. 모든 자바 클래스는 Object라는 최상위 클래스의 자식 클래스임.
public class Account {
	// 고객 번호
	private String custId;
	// 계좌 번호
	private String acctId;
	// 잔액
	private int balance;
	
	// default constructor
	public Account() {
		System.out.println(this.getClass().getName() + "기본 생성자");
	}
	
	// 생성자 중복 정의 (overloaded constructor)
	// 상단 source 메뉴의 generate constructor using fields로 자동 생성
	public Account(String custId, String acctId, int balance) {
		this.custId = custId;
		this.acctId = acctId;
		this.balance = balance;
	}

	// getter, setter method 선언
	// 만드는 방법 1 : 소문자로 메서드 이름 적고 ctrl + spacebar 하면 자동완성
	// 만드는 방법 2 : 상단 Source 메뉴의 generate getter, setter 기능 활용하여 여러개 생성 가능 
	public String getCustId() {
		return custId;
	}
	
	public void setCustId(String custId) {
		this.custId = custId;
	}

	public String getAcctId() {
		return acctId;
	}

	public void setAcctId(String acctId) {
		this.acctId = acctId;
	}

	public int getBalance() {
		return balance;
	}
	
	// 입금
	public void deposit(int amount) {
		this.balance += amount;
	}
	
	// 출금
	public void withdraw(int amount) throws InsufficientBalanceException{
		// 잔액이 부족하면 예외 처리
		if(amount > this.balance) {
			// InsufficientBalanceException을 강제로 발생시킴
			throw new InsufficientBalanceException("잔액이 부족합니다. 현재잔액은 = ", balance);
		}
		this.balance -= amount;
	}

	// Object 부모 클래스가 상속해준 toString() 메서드를 재정의(overriding)하기	
	@Override
	public String toString() {
		return "Account [custId=" + custId + ", acctId=" + acctId + ", balance=" + balance + "]";
	}
	
}
