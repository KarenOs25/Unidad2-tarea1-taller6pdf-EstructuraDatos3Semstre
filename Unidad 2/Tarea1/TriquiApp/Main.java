import java.util.Scanner;

public class Main {
    static LSL f = new LSL(), g = new LSL();
    static TriquiApp triqui = new TriquiApp();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opt = -1;
        while(opt != 0) {
            System.out.println("\n--- TAREA 1: MENU INTEGRADO ---");
            System.out.println("1. Gestionar Polinomios (LSL)");
            System.out.println("2. Triqui: Registrar/Sorteo");
            System.out.println("3. Triqui: Jugar/Reanudar");
            System.out.println("4. Triqui: Cambiar Datos");
            System.out.println("5. Triqui: Cancelar Juego");
            System.out.println("0. Salir");
            System.out.print("Seleccione: ");
            try {
                opt = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                opt = -1;
            }

            switch(opt) {
                case 1: menuLSL(sc); break;
                case 2:
                    System.out.print("Nombre P1: "); String p1 = sc.nextLine();
                    System.out.print("Simbolo P1: "); char s1 = sc.nextLine().charAt(0);
                    System.out.print("Nombre P2: "); String p2 = sc.nextLine();
                    System.out.print("Simbolo P2: "); char s2 = sc.nextLine().charAt(0);
                    triqui.registrarUsuarios(p1, s1, p2, s2);
                    System.out.println("Sorteo listo. Inicia: " + (triqui.turno == 1 ? triqui.p1 : triqui.p2));
                    break;
                case 3: if(triqui.partidaActiva) jugarTriqui(sc); else System.out.println("No hay partida."); break;
                case 4: 
                    System.out.print("Nuevo nombre P1: "); triqui.p1 = sc.nextLine();
                    System.out.print("Nuevo nombre P2: "); triqui.p2 = sc.nextLine();
                    break;
                case 5: triqui.cancelarPartida(); triqui.partidaActiva = false; break;
            }
        }
    }

    public static void menuLSL(Scanner sc) {
        int o = -1;
        while(o != 0) {
            System.out.println("\n--- SUBMENU POLINOMIOS ---");
            System.out.println("1. Agregar a f(x)  2. Agregar a g(x)  3. Ver ambos");
            System.out.println("4. Sumar (f+g)     5. Restar (f-g)    6. Evaluar f(a)");
            System.out.println("7. Modificar       8. Eliminar        0. Volver");
            try {
                o = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                o = -1;
            }
            if(o==1) { System.out.print("Coef: "); double c = Double.parseDouble(sc.nextLine()); System.out.print("Exp: "); int e = Integer.parseInt(sc.nextLine()); f.insertarTermino(c,e); }
            if(o==2) { System.out.print("Coef: "); double c = Double.parseDouble(sc.nextLine()); System.out.print("Exp: "); int e = Integer.parseInt(sc.nextLine()); g.insertarTermino(c,e); }
            if(o==3) { System.out.print("f(x): "); f.mostrarPolinomio(); System.out.print("g(x): "); g.mostrarPolinomio(); }
            if(o==4) { LSL res = LSL.sumar(f,g); System.out.print("Suma: "); res.mostrarPolinomio(); }
            if(o==5) { LSL res = LSL.restar(f,g); System.out.print("Resta: "); res.mostrarPolinomio(); }
            if(o==6) { System.out.print("Valor a: "); double a = Double.parseDouble(sc.nextLine()); System.out.println("f("+a+") = " + f.evaluar(a)); }
            if(o==7) { System.out.print("Exp a mod: "); int e = Integer.parseInt(sc.nextLine()); System.out.print("Nuevo Coef: "); double c = Double.parseDouble(sc.nextLine()); f.modificarTermino(e,c); }
            if(o==8) { System.out.print("Exp a eliminar: "); int e = Integer.parseInt(sc.nextLine()); f.eliminarTermino(e); }
        }
    }

    public static void jugarTriqui(Scanner sc) {
        while(true) {
            for(int i=0; i<3; i++) System.out.println("["+triqui.tablero[i][0]+"]["+triqui.tablero[i][1]+"]["+triqui.tablero[i][2]+"]");
            String nom = (triqui.turno == 1) ? triqui.p1 : triqui.p2;
            char sim = (triqui.turno == 1) ? triqui.s1 : triqui.s2;
            System.out.println("Turno: " + nom + " ("+sim+"). Fila(1-3) o 0 pausa:");
            
            int fi;
            try {
                fi = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada no válida.");
                continue;
            }

            if(fi == 0) break;
            
            System.out.print("Col(1-3): ");
            int co;
            try {
                co = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada no válida.");
                continue;
            }

            if (fi < 1 || fi > 3 || co < 1 || co > 3) {
                System.out.println("¡ERROR! Use números del 1 al 3.");
                continue;
            }

            if(triqui.tablero[fi-1][co-1] == ' ') {
                triqui.tablero[fi-1][co-1] = sim;
                if(triqui.validarGanador(sim)) {
                    for(int i=0; i<3; i++) System.out.println("["+triqui.tablero[i][0]+"]["+triqui.tablero[i][1]+"]["+triqui.tablero[i][2]+"]");
                    triqui.mostrarTriquiGrande(sim);
                    System.out.println("Felicidades " + nom + "!");
                    triqui.partidaActiva = false; break;
                }
                triqui.turno = (triqui.turno == 1) ? 2 : 1;
            } else {
                System.out.println("Casilla ocupada.");
            }
        }
    }
}