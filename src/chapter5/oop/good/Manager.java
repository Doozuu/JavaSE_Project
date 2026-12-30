package chapter5.oop.good;
/* 관리자 클래스 */

// extract super class
public class Manager extends Employee {
	// manager만 가진 부서명 변수 추가
	private String department;
	
    public Manager (String name, double salary) {
//        this.name = name;
//        this.salary = salary;
    	// 직접 호출 불가하므로 super()로 부모 클래스 호출
    	super(name, salary);
    }
    
    public Manager(String name, double salary, String department) {
		this(name, salary);
		this.department = department;
	}

    // 부모 클래스의 추상 메서드 오버라이드
    @Override
	public void manageSalary(double rate) {
        salary = salary+ salary*(rate/100);
        salary += 20; // 20만원을 추가로 받는다.
    }
	
	public String getDepartment() {
		return department;
	}
}
