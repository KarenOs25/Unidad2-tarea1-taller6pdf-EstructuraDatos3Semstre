public class TriquiApp {
    public char[][] tablero = {{' ',' ',' '},{' ',' ',' '},{' ',' ',' '}};
    public String p1, p2;
    public char s1, s2;
    public int turno = 0; 
    public boolean partidaActiva = false;

    public void registrarUsuarios(String n1, char sym1, String n2, char sym2) {
        this.p1 = n1; this.s1 = sym1;
        this.p2 = n2; this.s2 = sym2;
        this.turno = (Math.random() < 0.5) ? 1 : 2;
        cancelarPartida();
        this.partidaActiva = true;
    }

    public void cancelarPartida() {
        for(int i=0; i<3; i++) for(int j=0; j<3; j++) tablero[i][j] = ' ';
    }

    public boolean validarGanador(char s) {
        for(int i=0; i<3; i++) {
            if(tablero[i][0]==s && tablero[i][1]==s && tablero[i][2]==s) return true;
            if(tablero[0][i]==s && tablero[1][i]==s && tablero[2][i]==s) return true;
        }
        return (tablero[0][0]==s && tablero[1][1]==s && tablero[2][2]==s) ||
               (tablero[0][2]==s && tablero[1][1]==s && tablero[2][0]==s);
    }

    public void mostrarTriquiGrande(char s) {
        String x = String.valueOf(s);
        System.out.println("\n"+x+x+x+x+x+x+x+"  "+x+x+x+x+x+x+"  "+x+x+x+x+x+x+"  "+x+x+x+x+x+x+"  "+x+x+"      "+x+x+"  "+x+x+x+x+x+x);
        System.out.println("  "+x+x+"      "+x+x+"    "+x+x+"  "+x+x+"    "+x+x+"  "+x+x+"    "+x+x+"  "+x+x+"    "+x+x+"  "+x+x);
        System.out.println("  "+x+x+"      "+x+x+x+x+x+x+"   "+x+x+x+x+x+x+"  "+x+x+"    "+x+x+"  "+x+x+"      "+x+x+"  "+x+x);
        System.out.println("  "+x+x+"      "+x+x+"  "+x+x+"    "+x+x+"  "+x+x+"    "+x+x+"  "+x+x+"  "+x+x+x+x+"  "+x+x+"  "+x+x);
        System.out.println("  "+x+x+"      "+x+x+"   "+x+x+"   "+x+x+"  "+x+x+"    "+x+x+"  "+x+x+"  "+x+x+x+x+"  "+x+x+"  "+x+x);
        System.out.println("  "+x+x+"      "+x+x+"    "+x+x+"  "+x+x+x+x+x+x+"  "+x+x+x+x+x+x+"      "+x+x+x+x+x+x+"  "+x+x+x+x+x+x);
    }
}