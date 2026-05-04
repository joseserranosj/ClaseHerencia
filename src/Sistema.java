import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sistema {

    private List<FiguraGeometrica>ListaFigura=new ArrayList<>();

    private Scanner sc;
    public Sistema() {
        sc=new Scanner(System.in);
    }

    public int menu(){
        System.out.println("Seleccione una opcion ");
        System.out.println("1. Crear figura");
        System.out.println("2. Calcular area");
        System.out.println("3. Calcular perimetro");
        System.out.print(">>");
        int opc= sc.nextInt();
        return opc;
    }

    public int tipofigura(){
        System.out.println("Seleccione una opcion ");
        System.out.println("1. Circulo");
        System.out.println("2. Triangulo");
        System.out.println("3. Rectangulo");
        System.out.println(">>");
        int opc= sc.nextInt();
        return opc;
    }
    public void CrearFigura(){
        int opc=tipofigura();
        switch (opc){
            case 1:
                System.out.print("INgrese el circulo: ");
                double radio= sc.nextDouble();
                Circulo circulo=new Circulo(radio);
                ListaFigura.add(circulo);
                break;
            case 2:
                System.out.println("Ingrese la longitud de los lados ");
                System.out.print("Lado a: ");
                double a= sc.nextDouble();
                System.out.print("Lado b: ");
                double b= sc.nextDouble();
                System.out.print("Lado c: ");
                double c= sc.nextDouble();
                Triangulo triangulo=new Triangulo(a,b,c);
                ListaFigura.add(triangulo);
                break;
            case 3:
                System.out.print("Ingrese base: ");
                double base= sc.nextDouble();
                System.out.print("Ingrese altura: ");
                double altura= sc.nextDouble();
                Rectangulo rectangulo=new Rectangulo(base,altura);
                ListaFigura.add(rectangulo);
                break;
            default:
                System.out.println(" No existe esa opcion");
                break;
        }

    }

    public void calculararea(){
        int i=0;
        for (FiguraGeometrica Figura: ListaFigura){
            System.out.println(i + ". "+Figura.toString());
            i++;
        }
        System.out.print(">>");
        int indice= sc.nextInt();
        System.out.println("El area es: "+ListaFigura.get(indice).calculararea());
    }

    public void calcularperimetro(){
        int i=0;
        for (FiguraGeometrica Figura: ListaFigura){
            System.out.println(i + ". "+Figura.toString());
            i++;
        }
        System.out.print(">>");
        int indice= sc.nextInt();
        System.out.println("El perimetro es: "+ListaFigura.get(indice).calcularperimetro());
    }
}
