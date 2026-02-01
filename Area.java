class Area {

    void calcArea(int side) {
        int result = side * side;
        System.out.println("Area: " + result);
    }

    void calcArea(double side) {
        double result = side * side;
        System.out.println("Area: " + result);
    }

    public static void main(String[] args) {
        Area obj = new Area();
        obj.calcArea(5);
        obj.calcArea(5.5);
    }
}