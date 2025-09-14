import java.util.Stack;

class Accions {
    int Id;
    String Accion;

    public Accions(int Id, String Accion) {
        this.Id = Id;
        this.Accion = Accion;
    }

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public String getAccion() {
        return Accion;
    }

    public void setAccion(String Accion) {
        this.Accion = Accion;
    }

    @Override
    public String toString() {
        return "Acciones: Id= " + Id + " Accion= " + Accion;
    }
}

public class App {
    public static void main(String[] args) {
        Stack<Accions> acciones = new Stack<>();

        // Agregar acciones
        acciones.push(new Accions(1, "Escribir título"));
        acciones.push(new Accions(2, "Escribir párrafo"));
        acciones.push(new Accions(3, "Borrar párrafo"));

        // Mostrar todas las acciones
        System.out.println("Acciones en la pila: " + acciones);

        // Deshacer la última acción
        System.out.println("Se deshizo la Accion: " + acciones.pop());

        // Mostrar la siguiente acción que se desharía
        System.out.println("La próxima Accion a deshacer es: " + acciones.peek());

        // Mostrar todas las acciones restantes
        System.out.println("Acciones restantes en la pila: " + acciones);
    }
}
