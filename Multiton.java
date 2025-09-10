import java.util.HashMap;
import java.util.Map;

public class Multiton {

    // Mapa que guarda las instancias únicas
    private static Map<String, Multiton> instances = new HashMap<>();

    // Constructor privado
    private Multiton() {
        System.out.println("Instancia creada");
    }

    // Método estático para obtener instancia según clave
    public static Multiton getInstance(String key) {
        if (!instances.containsKey(key)) {
            instances.put(key, new Multiton());
        }
        return instances.get(key);
    }

    // Método para crear 10 instancias diferentes
    public static void createTenInstances() {
        for (int i = 1; i <= 10; i++) {
            String key = "Obj" + i;  // Claves: Obj1, Obj2, ..., Obj10
            Multiton.getInstance(key);
        }
    }

    // Ejemplo de uso
    public static void main(String[] args) {
        // Generar los 10 objetos únicos
        Multiton.createTenInstances();

        // Verificar que realmente existen 10 instancias
        System.out.println("Número de objetos únicos creados: " + instances.size());

        // Probar acceso repetido (no crea nuevos, solo devuelve los existentes)
        Multiton obj5a = Multiton.getInstance("Obj5");
        Multiton obj5b = Multiton.getInstance("Obj5");
        System.out.println("¿Obj5a y Obj5b son el mismo objeto? " + (obj5a == obj5b));
    }
}
