package workshop.animal.entity;

// 추상 메서드가 있으므로 클래스도 추상 클래스
public abstract class Animal {
	protected int legs;
	
	protected Animal(int legs) {
		this.legs = legs;
	}
	
	// abstract method
	public abstract void eat();
	
	// concrete method
	public void walk() {
		System.out.println("동물은" + legs + "발로 걷는다.");
	}
}
