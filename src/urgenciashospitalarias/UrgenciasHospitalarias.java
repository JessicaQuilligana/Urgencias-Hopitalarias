package urgenciashospitalarias;

import urgenciashospitalarias.Clases.*;
import urgenciashospitalarias.enumeraciones.*;

public class UrgenciasHospitalarias {
    public static void main(String[] args) {
        
        // Atencion  Paulo con dolor toracico
        System.out.println("=== Atencion de Paulo ===");
        //70%
        CoberturaSeguro seguroPaulo = new CoberturaSeguro(70);
        Paciente paulo = new Paciente("Paulo", seguroPaulo);
        Atencion atencionPaulo = new Atencion("AB001", paulo);

        // Triaje
        atencionPaulo.agregarElemento("Triaje: Prioridad Rojo, dolor irradiado, sudoracion");

        // Procedimientos
        atencionPaulo.agregarProcedimiento("ECG001", 50);
        atencionPaulo.agregarProcedimiento("LAB001", 100);

        // Observación de alergia
        atencionPaulo.agregarElemento("Observacion: Alergia a penicilina");

        // Medicacion
        atencionPaulo.agregarMedicacion("Paracetamol", 500);

        // Pasar a ListaParaAlta
        atencionPaulo.cambiarEstado(EstadoAtencion.LISTA_PARA_ALTA, null);

        // Facturacion con cobertura
        double totalConCobertura = atencionPaulo.getFactura().aplicarCobertura(seguroPaulo);
        System.out.println("Total a pagar con cobertura: " + totalConCobertura);
        atencionPaulo.getFactura().emitirComprobante("RUC123456", "Av. 9d e octubre 100");

        atencionPaulo.cambiarEstado(EstadoAtencion.ALTA_EMITIDA, null);

        atencionPaulo.mostrarElementos();

        // CURACION DE MARCOS
        System.out.println("\n=== Atencion de Marcos ===");
        Paciente marcos = new Paciente("Marcos", null);
        Atencion atencionMarcos = new Atencion("AT002", marcos);

        atencionMarcos.agregarElemento("Curacion de herida");
        atencionMarcos.agregarElemento("Insumos: Gasas 10u, Solucion salina");
        atencionMarcos.agregarMedicacion("Antiseptico", 50);

        atencionMarcos.cambiarEstado(EstadoAtencion.EN_ATENCION, null);
        atencionMarcos.mostrarElementos();

        // Atencion de Clara CANCELADA
        System.out.println("\n=== Atencion de Clara ===");
        Paciente niño = new Paciente("Hijo de Clara", null);
        Atencion atencionClara = new Atencion("AT003", niño);

        atencionClara.cambiarEstado(EstadoAtencion.CANCELADA, "Desistimiento de la familia");
        atencionClara.mostrarElementos();

        // Atencion del turista francés
        System.out.println("\n=== Atencion del turista Frances ===");
        Paciente turista = new Paciente("Turista Frances", null);
        Atencion atencionTurista = new Atencion("AT004", turista);

        // Triaje
        atencionTurista.agregarElemento("Triaje: Prioridad Amarillo");

        // Procedimiento de radiografia
        atencionTurista.agregarProcedimiento("RAD001", 80);

        // Pasar a ListaParaAlta
        atencionTurista.cambiarEstado(EstadoAtencion.LISTA_PARA_ALTA, null);

        // Facturacion sin seguro
        atencionTurista.getFactura().emitirComprobante("RUC_FR123", "Ruc de Paris 12");

        atencionTurista.cambiarEstado(EstadoAtencion.ALTA_EMITIDA, null);

        atencionTurista.mostrarElementos();
    }
}
