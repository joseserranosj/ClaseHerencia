import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Sistema sis=new Sistema();
        Scanner sc= new Scanner(System.in);

        int opc1= 0, opc2= 0;
        do {
            opc1=sis.menu();
            switch (opc1){
                case 1:
                    sis.CrearFigura();
                    break;
                case 2:
                    sis.calculararea();
                    break;
                case 3:
                    sis.calcularperimetro();
                    break;
                default:
                    System.out.println("No existe esa opcion");
                    break;
            }
            System.out.println("Quiere seleccionar otra opcion 1. Si/ 2. No");
            System.out.println(">>");
            opc2=sc.nextInt();
        }while(opc2==1);


    }
}