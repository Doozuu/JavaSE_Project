package workshop.animal.entity;

// interface는 body 없는 추상 메서드만 생성 가능

public interface Pet {
	String getName();
	public abstract void setName(String name);
	void play();
}
