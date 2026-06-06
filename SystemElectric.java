import java.net.Socket;
import java.util.Scanner;

public class SystemElectric {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        bienvenida(sc); 
        String[] electrodomestico = new String[18];
        double[] watts = new double[18];
        Mostrarelectr(electrodomestico, watts);
        String [][] seleccionar = seleccionar(electrodomestico, watts, sc);
        mostrarselec(seleccionar);
        double [][] registrarhoras = registrarhoras(seleccionar, sc);
        Menu(seleccionar, registrarhoras, sc);
        

        
    }
    public static void bienvenida(Scanner sc)
    {
        System.out.println("======================================================");
        System.out.println("      SISTEMA DE CONTROL DE CONSUMO ELÉCTRICO");
        System.out.println("======================================================");

        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        System.out.println("Bienvenido(a), " + nombre + ".");
        System.out.println("Este sistema le ayudará a analizar el consumo");
        System.out.println("de energía de los electrodomésticos de su hogar.");
        System.out.println("======================================================");
    }

    public static void Mostrarelectr (String [] electrodomestico,double[]watts)
    {
        electrodomestico[0] = "1. Refrigerador"; watts[0] = 400;
        electrodomestico[1] = "2. Estufa eléctrica"; watts[1] = 1500;
        electrodomestico[2] = "3. Microondas"; watts[2] = 1200;
        electrodomestico[3] = "4. Licuadora"; watts[3] = 500;
        electrodomestico[4] = "5. Cafetera"; watts[4] = 1000;
        electrodomestico[5] = "6. Horno eléctrico"; watts[5] = 3000;
        electrodomestico[6] = "7. Batidora"; watts[6] = 300;
        electrodomestico[7] = "8. Lavadora"; watts[7] = 1000;
        electrodomestico[8] = "9. Secadora de ropa"; watts[8] = 3500;
        electrodomestico[9] = "10. Aspiradora"; watts[9] = 1200;
        electrodomestico[10] = "11. Plancha"; watts[10] = 2000;
        electrodomestico[11] = "12. Televisor LED 42”"; watts[11] = 100;
        electrodomestico[12] = "13. Equipo de sonido"; watts[12] = 200;
        electrodomestico[13] = "14. Ventilador"; watts[13] = 70;
        electrodomestico[14] = "15. Aire acondicionado"; watts[14] = 2500;
        electrodomestico[15] = "16. secador de cabello"; watts[15] = 1800;
        electrodomestico[16] = "17. computador de escritorio"; watts[16] = 300;
        electrodomestico[17] = "18. Router WiFi"; watts[17] = 10;

        String[][] matriz = new String[electrodomestico.length][2];

        for (int i = 0; i < electrodomestico.length; i++) {
            matriz[i][0] = electrodomestico[i];        
            matriz[i][1] = String.valueOf(watts[i]);   
        }

        System.out.printf("%-30s %-10s\n", "(Electrodoméstico)", "(Consumo(W))");
        System.out.println("----------------------------------------------");
        for (int i = 0; i < matriz.length; i++) {
            System.out.printf("%-30s %-10s\n", matriz[i][0], matriz[i][1]);
        }
    }
    public static String [][] seleccionar (String [] electrodomestico,double [] watts, Scanner sc)
    {
        int cantidad;
        do {
            System.out.print("¿Cuantos Electrodomesticos desea registrar? (1-18): ");
            cantidad = Integer.parseInt(sc.nextLine());

            if (cantidad < 1 || cantidad > 18)
            {
                System.out.println("Cantidad inválida.");
            }
        } while (cantidad < 1 || cantidad > 18);

        String [][] seleccionar = new String [cantidad][3];

        for (int i  = 0; i < cantidad; i++)
        {
            int opcion;
            boolean repetido;
             
            do 
            {
                repetido = false;
                System.out.print("Ingreasa el numero del Electrodomestico: ");
                opcion = Integer.parseInt(sc.nextLine());

                if (opcion < 1 || opcion >electrodomestico.length)
                {
                    System.out.println("Opcion ivalida.");
                    continue;
                }
                for (int j = 0; j < i; j++)
                {
                    if (seleccionar[j][0].equals(electrodomestico[opcion-1]))
                    {
                        repetido = true;
                        System.out.println("Ese electrodomestico ya fue registrado.");
                        break;
                    }
                }
            } while (opcion < 1 || opcion > electrodomestico.length || repetido);
            opcion --;
            seleccionar[i][0] = electrodomestico [opcion];
            seleccionar[i][1] = String.valueOf(watts[opcion]);
            int num;
            do
            {
                System.out.print("Cuantos de estos tiene en casa?: ");
                num = Integer.parseInt(sc.nextLine());
                
                if (num <= 0)
                {
                    System.out.println("Debe ingresar al menos 1.");
                }
            } while (num <=0);
            seleccionar[i][2] = String.valueOf(num);
        }
        limpiarPantalla();
        return seleccionar;
        
    }
    public static void mostrarselec(String [][] seleccionar)
    {
        System.out.println("Electrodomesticos seleccionados:");
        System.out.printf("%-25s %-10s %-10s\n", "Electrodomestico", "Watts", "Cantidad");
        System.out.println("------------------------------------------------");
        for (int i = 0; i < seleccionar.length; i++) 
        {
            System.out.printf("%-25s %-10s %-10s\n", 
            seleccionar[i][0], seleccionar[i][1], seleccionar[i][2]);
        }
        
    }
    public static double[][] registrarhoras(String[][] seleccionar, Scanner sc) 
    {
        int Aparatos = seleccionar.length;

        double[][] horasSemana = new double[Aparatos][7];
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        System.out.println("--- REGISTRO DE HORAS DE USO POR SEMANA ---");
    
        for (int i = 0; i < Aparatos; i++) 
        {
            System.out.println("Para el electrodoméstico: " + seleccionar[i][0]);
            for (int j = 0; j < 7; j++) 
            {
               boolean entradaValida = false;
                while (!entradaValida)
                {
                    System.out.print("  Horas de uso el " + dias[j] + ": ");
                    double horas = Double.parseDouble(sc.nextLine());
              
                    if (horas >= 0 && horas <= 24) 
                    {
                        horasSemana[i][j] = horas;
                        entradaValida = true;
                    } 
                    else
                    {
                        System.out.println("  ¡Error! Las horas deben estar entre 0 y 24.");
                    }
                }
            }
            limpiarPantalla();
        }
        return horasSemana;

    }
    public static void calcularConsumoFinal(String[][] seleccionar, double[][] horasSemana) 
    {
        limpiarPantalla();
        double costoKwh = 650.0;
        double consumoTotalSemana = 0;

        System.out.println("--- REPORTE FINAL DE CONSUMO ---");
        System.out.printf("%-25s %-15s %-15s\n", "Aparato", "Consumo (kWh)", "Costo ($)");
        System.out.println("-------------------------------------------------------------");

        for (int i = 0; i < seleccionar.length; i++) 
        {
            double watts = Double.parseDouble(seleccionar[i][1]);
            int cantidad = Integer.parseInt(seleccionar[i][2]);
            double sumaHoras = 0;

            for (int j = 0; j < 7; j++) 
            {
                sumaHoras += horasSemana[i][j];
            }

            double kwhAparato = (watts * sumaHoras * cantidad) / 1000;
            double costoAparato = kwhAparato * costoKwh;
            consumoTotalSemana += kwhAparato;

            System.out.printf("%-25s %-15.2f %-15.2f\n", seleccionar[i][0], kwhAparato, costoAparato);
        }

        System.out.println("-------------------------------------------------------------");
        System.out.printf("CONSUMO TOTAL SEMANAL: %.2f kWh\n", consumoTotalSemana);
        System.out.printf("COSTO TOTAL SEMANAL: $%.2f\n", (consumoTotalSemana * costoKwh));
    }
    public static void diaMaximoConsumo(String [][] seleccionar, double[][] horasSemana) 
    {
        limpiarPantalla();
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        double maxConsumo = 0;
        int diaM = 0;

        for (int i = 0; i < 7; i++) 
        {
            double consumoDia = 0;
           
            for (int j= 0; j < seleccionar.length; j++)
            {
                double watts = Double.parseDouble(seleccionar [j][1]);
                int cantidad = Integer.parseInt(seleccionar[j][2]);

                consumoDia += (watts * horasSemana [j][i] * cantidad)/ 1000;

            }

            if (consumoDia > maxConsumo)
            {
                maxConsumo =consumoDia;
                diaM = i;
            }
        }

        System.out.println("DIA DE MAYOR CONSUMO");
        System.out.println("DIA: "+ dias[diaM]);
        System.out.printf("CONSUMO: %-10.2f Kwt \n",maxConsumo);
    }
    public static void consumoMensual(String[][] seleccionar, double[][] horasSemana)
    {
        limpiarPantalla();
        double costoKwh = 860;
        double consumoSemanal = 0;

        for(int i=0; i<seleccionar.length; i++)
        {
            double watts = Double.parseDouble(seleccionar[i][1]);
            int cantidad = Integer.parseInt(seleccionar[i][2]);

            double horas = 0;

            for(int j=0; j<7; j++)
            {
                horas += horasSemana[i][j];
            }

            consumoSemanal += (watts * horas * cantidad)/1000;
        }

        double consumoMensual = consumoSemanal * 4;
        double costoMensual = consumoMensual * costoKwh;

        System.out.println("CONSUMO MENSUAL ESTIMADO");
        System.out.printf("Consumo: %.2f kWh\n", consumoMensual);
        System.out.printf("Costo: $%.2f\n", costoMensual);
    } 

    public static void aparatoMayorConsumo(String[][] seleccionar, double[][] horasSemana)
    {
        limpiarPantalla();
        double mayor = 0;
        String nombre = "";

        for(int i=0; i<seleccionar.length; i++)
        {
            double watts = Double.parseDouble(seleccionar[i][1]);
            int cantidad = Integer.parseInt(seleccionar[i][2]);

            double horas = 0;

            for(int j = 0; j < 7; j++)
            {
                horas += horasSemana[i][j];
            }

            double consumo = (watts * horas * cantidad)/1000;

            if(consumo > mayor)
            {
                mayor = consumo;
                nombre = seleccionar[i][0];
            }
        }

        System.out.println("\nELECTRODOMÉSTICO DE MAYOR CONSUMO");
        System.out.println(nombre);
        System.out.printf("Consumo semanal: %.2f kWh\n", mayor);
    }

    public static void generarRecomendaciones(String[][] seleccionar, double[][] horasSemana) 
    {
        limpiarPantalla();
        System.out.println("=============================================");
        System.out.println("   CONSEJOS DE AHORRO PERSONALIZADOS");
        System.out.println("=============================================\n");

        for (int i = 0; i < seleccionar.length; i++) {
           double watts = Double.parseDouble(seleccionar[i][1]);
           double sumaHoras = 0;
           for (int j = 0; j < 7; j++)
            {
               sumaHoras += horasSemana[i][j];
            }
            double promedioDiario = sumaHoras / 7;

           if (watts > 1000) 
            {
                System.out.println("-> ALERTA [" + seleccionar[i][0] + "]: Es un aparato de alto consumo.");
                if (promedioDiario > 2)
                {
                 System.out.println("   Recomendación: Reduce su uso a menos de 2 horas diarias.");
                } else 
                {
                   System.out.println("   Recomendación: Mantén su uso moderado.");
                }
            }
            else if (watts <= 100)
            {
                System.out.println("-> TIP [" + seleccionar[i][0] + "]: Aunque consume poco, el uso constante suma.");
                System.out.println("   Recomendación: Apágalo o desconéctalo cuando no lo uses.");
            }
            else
            {
                System.out.println("-> TIP [" + seleccionar[i][0] + "]: Consumo moderado.");
                System.out.println("   Recomendación: Úsalo de forma eficiente y evita dejarlo encendido innecesariamente.");
            }

        }
        System.out.println("=============================================\n");
    }
    public static void Menu(String[][] seleccionar, double[][] registrarhoras, Scanner sc) 
    {
        int opcionMenu;
        do 
        {
            System.out.println("========================================");
            System.out.println("   MENÚ DE ANÁLISIS DE CONSUMO");
            System.out.println("========================================");
            System.out.println("1. Ver Consumo Final y Costo ($)");
            System.out.println("2. Ver Día de Consumo Máximo");
            System.out.println("3. ver consumo Mensual");
            System.out.println("4. ver Electrodomestico que mas consume");
            System.out.println("5. Ver Recomendaciones de Ahorro");
            System.out.println("6. Salir del programa");
            System.out.print("Seleccione una opción: ");
        
            opcionMenu = Integer.parseInt(sc.nextLine());

            switch (opcionMenu) {
            case 1:
                calcularConsumoFinal(seleccionar, registrarhoras);
                break;
            case 2:
                diaMaximoConsumo(seleccionar, registrarhoras);
                break;
            case 3:
               consumoMensual(seleccionar, registrarhoras);
                break;
            case 4:
                aparatoMayorConsumo(seleccionar, registrarhoras);
                break;
            case 5:
                generarRecomendaciones(seleccionar, registrarhoras);
                break;
            case 6:
                System.out.println("Saliendo del Sistema...");
                break;
            default:
                System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcionMenu != 6);
    }
    public static void limpiarPantalla()
    {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
    public static void esperar(Scanner sc)
    {
        System.out.println("presione enter para continuar...");
        sc.nextLine();
    }
}
