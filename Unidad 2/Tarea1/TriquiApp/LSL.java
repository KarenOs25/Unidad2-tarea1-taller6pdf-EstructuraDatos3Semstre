public class LSL {
    private Nodo primero;

    public LSL() { primero = null; }

    public void insertarTermino(double c, int e) {
        if (c == 0) return;
        Nodo nuevo = new Nodo(c, e);
        if (primero == null || e > primero.exponente) {
            nuevo.liga = primero;
            primero = nuevo;
        } else {
            Nodo p = primero, q = null;
            while (p != null && p.exponente > e) {
                q = p;
                p = p.liga;
            }
            if (p != null && p.exponente == e) {
                p.coeficiente += c; // Si existe, se suma al coeficiente
                if(p.coeficiente == 0) eliminarTermino(e);
            } else {
                nuevo.liga = p;
                if (q != null) q.liga = nuevo;
            }
        }
    }

    public void modificarTermino(int e, double nuevoC) {
        Nodo p = primero;
        while (p != null && p.exponente != e) p = p.liga;
        if (p != null) p.coeficiente = nuevoC;
        else System.out.println("Exponente no encontrado.");
    }

    public void eliminarTermino(int e) {
        Nodo p = primero, q = null;
        while (p != null && p.exponente != e) {
            q = p;
            p = p.liga;
        }
        if (p != null) {
            if (q == null) primero = p.liga;
            else q.liga = p.liga;
        }
    }

    public void mostrarPolinomio() {
        Nodo p = primero;
        if (p == null) { System.out.println("0"); return; }
        while (p != null) {
            String signo = (p == primero) ? "" : (p.coeficiente > 0 ? " + " : " ");
            System.out.print(signo + p.coeficiente + "x^" + p.exponente);
            p = p.liga;
        }
        System.out.println();
    }

    public double evaluar(double a) {
        double resultado = 0;
        Nodo p = primero;
        while (p != null) {
            resultado += p.coeficiente * Math.pow(a, p.exponente);
            p = p.liga;
        }
        return resultado;
    }

    public static LSL sumar(LSL f, LSL g) {
        LSL resultado = new LSL();
        Nodo p = f.primero;
        while (p != null) { resultado.insertarTermino(p.coeficiente, p.exponente); p = p.liga; }
        p = g.primero;
        while (p != null) { resultado.insertarTermino(p.coeficiente, p.exponente); p = p.liga; }
        return resultado;
    }

    public static LSL restar(LSL f, LSL g) {
        LSL resultado = new LSL();
        Nodo p = f.primero;
        while (p != null) { resultado.insertarTermino(p.coeficiente, p.exponente); p = p.liga; }
        p = g.primero;
        while (p != null) { resultado.insertarTermino(-p.coeficiente, p.exponente); p = p.liga; }
        return resultado;
    }
}