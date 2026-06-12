//Interface class and method
public interface Fruit {
public void peeling();
public void cutting();
}

class Apple implements Fruit{
	public void peeling() {
		System.out.println("peel the apple");
	}
	public void cutting() {
		System.out.println("cut the apple");
	}
}

