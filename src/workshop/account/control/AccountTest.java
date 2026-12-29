package workshop.account.control;

import workshop.account.entity.Account;
import workshop.account.exception.InsufficientBalanceException;

// 객체 import 방법 2가지
// 1. ctrl + shift + O
// 2. ctrl + spacebar

public class AccountTest {
	// main 입력하고 ctrl + spacebar 입력하면 자동 완성
	public static void main(String[] args) {
		// Account 객체 생성
		// 반환 타입 자동 생성 방법 : alt + shift + l
		System.out.println("객체 생성");
		
		// try/catch 구문 선언
		try{
			//고객번호 : “A1100”, 계좌번호 : “221-22-3477”, 잔액 : 100000
			Account account = new Account();
			
			account.setCustId("A1100");
			account.setAcctId("221-22-3477");
			account.deposit(100000);
			account.withdraw(1000);
			
			System.out.println("계좌번호 =" + account.getCustId());
			System.out.println("고객번호 =" + account.getAcctId());
			System.out.println("잔액 =" + account.getBalance());
			
			// 객체를 생성하면서 한 번에 초기화
			Account account2 = new Account("A2100", "321-22-3477", 11000);
			System.out.println("계좌번호 =" + account.getCustId());
			System.out.println("고객번호 =" + account.getAcctId());
			System.out.println("잔액 =" + account.getBalance());
			
			// toString() 메서드 호출하기
			// println 메서드 내부적으로 toString 메서드를 호출함. ctrl 클릭하면 내부 구현 보임.
			// workshop.account.entity.Account@2a139a55 이렇게 출력되면 부모 클래스 Object의 toString() 메서드가 호출된 것임
			// Account [custId=A2100, acctId=321-22-3477, balance=11000] 이렇게 출력되면 Account 클래스의 메서드가 호출된 것
			// withdraw() 호출
			account2.withdraw(20000);
			System.out.println(account2);
		}catch(InsufficientBalanceException e){
			System.err.println("error message:" + e.getMessage() + e.getCurrentBalance());
		} 
	}
}
