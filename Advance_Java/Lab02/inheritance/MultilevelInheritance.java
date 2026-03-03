class GrandFather {
    void property() {
        System.out.println("Grandfather property");
    }
}

class Father extends GrandFather {
    void house() {
        System.out.println("Father house");
    }
}

class Son extends Father {
    void car() {
        System.out.println("Son car");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        Son s = new Son();
        s.property();
        s.house();
        s.car();
    }
}