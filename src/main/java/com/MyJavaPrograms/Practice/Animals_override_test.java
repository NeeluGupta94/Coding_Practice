class Animals_override {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dogs extends Animals_override {
	@Override                                              //helps in checking mistakes in method name (same method name in parent and child class but having different body ) and without override, there is no error showing in methods  
    void sound() {
        System.out.println("Dog barks");
    }
}

public class Animals_override_test {
    public static void main(String[] args) {
        Animals_override animal = new Animals_override();
        animal.sound();

        Dogs dog = new Dogs();
        dog.sound();
    }
}