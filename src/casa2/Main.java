package casa2;

public class Main {
    public static void main(String[] args) {
        Proyecto p = new Proyecto();
        p.setNombre("App Inventario");
        p.setResponsable("Camila");
        p.setProgreso(40);

        p.setProgreso(150);
        p.avanzar(35);
        System.out.println(p.getNombre() + " -> " + p.getProgreso() + "% | Terminado: " + p.isTerminado());

        p.avanzar(50);
        System.out.println(p.getNombre() + " -> " + p.getProgreso() + "% | Terminado: " + p.isTerminado());
    }
}
