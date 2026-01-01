class Shape{
    public double getArea(){
        return 0;
    }
}
class Triangle extends Shape{
    private double base;
    private double height;
    public Triangle(double base,double height){
        this.base=base;
        this.height=height;
    }
    public double getArea(){
        return 0.5*base*height;
    }
}
class area{
    public static void main(String[] args) {
        Shape[] shape=new Shape[2];
        shape[0]=new Triangle(2,2);
        System.out.println("area of the triangle:"+shape[0].getArea());
    }
}