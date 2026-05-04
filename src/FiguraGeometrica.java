public class FiguraGeometrica {

    private int lados=0;
    private double area=0;
    private double perimetro=0;

    public FiguraGeometrica(int lados, double area, double perimetro) {
        this.lados = lados;
        this.area = area;
        this.perimetro = perimetro;
    }

    public FiguraGeometrica(int lados) {
        this.lados = lados;
    }

    public  double calculararea(){
        return  0;
    }

    public double calcularperimetro(){
        return 0;
    }

    public double getArea() {
        return area;
    }

    public double getPerimetro() {
        return perimetro;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void setPerimetro(double perimetro) {
        this.perimetro = perimetro;
    }

    public int getLados() {
        return lados;
    }

    @Override
    public String toString(){
        String tipofigura= " ";
        if (lados==0){
            tipofigura="Circulo";
        }
        if (lados==3){
            tipofigura="Triangulo";
        }
        if (lados==4){
            tipofigura="Rectangulo";
        }
        return tipofigura;

    }
}
