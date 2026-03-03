interface Father {
    void house();
}

interface Mother {
    void jewelry();
}

class Child implements Father, Mother {
    public void house() {
        System.out.println("Father's house");
    }

    public void jewelry() {
        System.out.println("Mother's jewelry");
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {
        Child c = new Child();
        c.house();
        c.jewelry();
    }
}