// Abstract class and method
abstract class Animal {                       //abstract class : can not be used to create object
	public abstract void sleep();              //abstract method does not have body
	public void sound(){
		System.out.println("Quack quack...");
	}
}
class Duck extends Animal{
	public void sleep() {                            //Body of abstract method is provided here        
		System.out.println("Zzzz");
	} 
}
