public class Rectangulo extends  FiguraGeometrica{

    private double base=0;
    private double altura=0;

    public Rectangulo(double base, double altura) {
        super(0);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calculararea(){
        double area= base+altura;
        setArea(area);
        return getArea();
    }

    @Override
    public double calcularperimetro(){
        double perimetro= 2+base +2+ altura;
        setPerimetro(perimetro);
        return getPerimetro();
    }
}
