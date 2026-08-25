package centro_deporte;

import centro_deporte.manager.ICentroDeporte;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class CentroDeDeporteTest {

    private ICentroDeporte centroDeporte;

    @BeforeAll
    static void beforeAll() {
        System.out.println("Inicio de la ejecución de pruebas");
    }

    @BeforeEach
    void setUp() {
        centroDeporte = ICentroDeporte.create();
        System.out.println("Preparando ejecución de prueba");
    }

    @Test
    void obtenerDeportes_existeFutbol() {
        List<String> deportes = centroDeporte.obtenerDeportes();

        assertEquals(21, deportes.size());
        assertTrue(deportes.contains("Fútbol"));
        System.out.println("Ejecutando prueba 1");

    }

    @Test
    void obtenerDeportes_conLetraG() {
        List<String> deportes = centroDeporte.obtenerDeportes("G");

        assertEquals(2, deportes.size());
        System.out.println("Ejecutando prueba 2");

    }

    @Test
    void crearDeporte() {
        centroDeporte.crearDeporte("Handball");

        List<String> deportes = centroDeporte.obtenerDeportes();

        assertTrue(deportes.contains("Handball"));
        System.out.println("Ejecutando prueba 3");

    }

    @Test
    void modificarDeporte() {
        centroDeporte.modificarDeporte("Tenis", "Ping Pong");

        List<String> deportes = centroDeporte.obtenerDeportes();

        assertTrue(deportes.contains("Ping Pong"));
        assertFalse(deportes.contains("Tenis"));
        System.out.println("Ejecutando prueba 4");

    }

    @Test
    void eliminarDeporte() {
        centroDeporte.eliminarDeporte("Boxeo");

        List<String> deportes = centroDeporte.obtenerDeportes();

        assertFalse(deportes.contains("Boxeo"));
        System.out.println("Ejecutando prueba 5");

    }

    @AfterEach
    void tearDown() {
        centroDeporte = null;
        System.out.println("Prueba ejecutada");

    }

    @AfterAll
    static void afterAll() {
        System.out.println("Se han ejecutado todas las pruebas");
    }
}