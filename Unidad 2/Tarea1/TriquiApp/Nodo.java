public class Nodo {
    double coeficiente;
    int exponente;
    Nodo liga;

    public Nodo(double coeficiente, int exponente) {
        this.coeficiente = coeficiente;
        this.exponente = exponente;
        this.liga = null;
    }
}