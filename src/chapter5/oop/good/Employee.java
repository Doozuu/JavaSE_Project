package chapter5.oop.good;

// manageSalary 추상 메서드를 추가하기 위해 추상 클래스 선언. abstract 키워드 추가
// 추상 클래스는 스스로 객체 생성 불가함. 추상 클래스 내용이 비워져 있기 때문.
// Employee emp = new Employee(); (x)
// Employee mgr = new Manager(); (o)
// 추상 메서드 없어도 추상 클래스 선언은 가능함.

public abstract class Employee {
	 
	private String name;
	protected double salary;

	public Employee() {
		super();
	}

	// private으로 선언된 name은 자식 클래스가 참조할 수 없으므로 생성자 선언.
	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}

	public String getName() {
	    return this.name;
	}

	// concrete method
	public double getSalary() {
	    return this.salary;
	}
	
	// abstract method 
	// body가 없어야 하며 abstract 키워드가 있어야 함.
	// 구체적인 내용은 자식 클래스에서 구현.
	public abstract void manageSalary(double rate);
}