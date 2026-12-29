package workshop.account.exception;

/*
 * Account의 잔액이 부족할 때 사용되는 사용자 정의 Exception 클래스
 */

public class InsufficientBalanceException extends Exception{
	private int currentBalance;
	
	public InsufficientBalanceException(String errorMessage, int currentBalance) {
		// 부모 클래스의 생성자 호출
		// errorMessage는 Throwable 이라는 Exception의 상위 클래스가 가진 메서드임.
		super(errorMessage);
		this.currentBalance = currentBalance;
	}
	
	public int getCurrentBalance() {
		return currentBalance;
	}
}
