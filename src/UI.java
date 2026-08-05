import java.util.Scanner;

public class UI {
    public static void Menu(){
        Scanner teclado = new Scanner(System.in);
        double sum1 = 0, sum2 = 0, sum3 = 0, total = 0;
        boolean menu = true;
        do{
            System.out.println("Seleccione una opcion");
            System.out.println("[1] Agregar una nueva prenda");
            System.out.println("[2] Reporte de consola");
            int opc = teclado.nextInt();
            teclado.nextLine();
            switch(opc){
                case 1:
                    System.out.println("Ingresar cantidad:");
                    int cantidad = teclado.nextInt();
                    teclado.nextLine();
                    System.out.println("Seleccionar el tipo de prenda:");
                    System.out.println("[1] Camisa");
                    System.out.println("[2] Pantalon");
                    System.out.println("[3] Edredon");
                    int select = teclado.nextInt();
                    switch(select){
                        case 1:
                            Camisa camisa = new Camisa(cantidad);
                            Lavanderia.camisa.add(camisa);
                            break;
                        case 2:
                            Pantalon pantalon = new Pantalon(cantidad);
                            Lavanderia.pantalon.add(pantalon);
                            break;
                        case 3:
                            Edredon edredon = new Edredon(cantidad);
                            Lavanderia.edredon.add(edredon);
                            break;
                        default:
                            break;
                    }
                    break;
                case 2:

                    if(Lavanderia.camisa.isEmpty()){
                    }else{
                        for(Camisa c : Lavanderia.camisa){
                            System.out.println("tipo :"+c.tipo()+" | cantidad:"+c.cantidad+" | coste: "+c.calcular());
                            sum1 = sum1 + c.calcular();
                        }
                    }
                    if(Lavanderia.pantalon.isEmpty()){
                    }else{
                        for(Pantalon p : Lavanderia.pantalon){
                            System.out.println("tipo: "+p.tipo()+" | cantidad: "+p.cantidad+" | coste: "+p.calcular());
                            sum2 = sum2 + p.calcular();
                        }
                    }
                    if(Lavanderia.edredon.isEmpty()){
                    }else{
                        for(Edredon e : Lavanderia.edredon){
                            System.out.println("tipo: "+e.tipo()+" | cantidad: "+e.cantidad+" | coste: "+e.calcular());
                            sum3 = sum3 + e.calcular();
                        }
                    }
                    total = sum1+sum2+sum3;
                    System.out.println("El total es de: "+total);
                    break;
                default:
                    break;
            }
        }while(menu == true);


    }

}
