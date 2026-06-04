public class UberAirportDispatcher {

    // 1. Variables y 2. Estructuras de Datos
    // Usamos un array primitivo nativo para simular la memoria de la Queue
    private String[] pasajerosQueue; 
    private int frente;
    private int finalCola;
    private int cantidadActual;
    private int capacidadMaxima;

    // (Punto 5 del Esqueleto: Funciones/Constructor)
    public UberAirportDispatcher(int capacidad) {
        this.capacidadMaxima = capacidad;
        this.pasajerosQueue = new String[capacidadMaxima]; // Array nativo
        this.frente = 0;
        this.finalCola = -1;
        this.cantidadActual = 0;
    }

    // Método para agregar pasajero a la cola (Enqueue)
    public void solicitarViaje(String nombrePasajero) {
        // 4. Control de Flujo y 7. Excepciones
        if (cantidadActual == capacidadMaxima) {
            throw new IllegalStateException("[ERROR] La cola del aeropuerto está llena.");
        }
        
        // Lógica de cola circular nativa
        finalCola = (finalCola + 1) % capacidadMaxima; 
        pasajerosQueue[finalCola] = nombrePasajero;
        cantidadActual++; // 3. Operadores
        
        System.out.println("Pasajero agregado: " + nombrePasajero);
    }

    // Método para despachar un auto (Dequeue)
    public String asignarConductor() {
        // 6. Scope: La variable 'pasajeroAsignado' solo vive dentro de este método
        if (cantidadActual == 0) {
            throw new IllegalStateException("[ERROR] No hay pasajeros esperando.");
        }

        String pasajeroAsignado = pasajerosQueue[frente];
        frente = (frente + 1) % capacidadMaxima;
        cantidadActual--;

        return pasajeroAsignado; // 5. Retorno
    }

    public static void main(String[] args) {
        // 7. Excepciones (Try/Catch para que el programa no muera si la cola se llena)
        try {
            UberAirportDispatcher aeropuertoGRU = new UberAirportDispatcher(3);
            
            aeropuertoGRU.solicitarViaje("Harre");
            aeropuertoGRU.solicitarViaje("Maria");
            
            System.out.println("Despachando auto para: " + aeropuertoGRU.asignarConductor());
            
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }
}