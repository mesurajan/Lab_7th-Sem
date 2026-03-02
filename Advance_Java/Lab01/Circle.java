public class Circle {
    private float radius;

    public Circle(float r) {
        radius = r;
    }

    public float findArea() {
        return 3.14f * radius * radius;
    }

    public float findCircumference() {
        return 2 * 3.14f * radius;
    }
}