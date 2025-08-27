package com.nttdata.glue;

import com.nttdata.steps.PedidosSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.thucydides.core.annotations.Steps;

public class ValidarPedidoDef {
    @Steps
    PedidosSteps pedidos; //creando objeto del tipo PedidoSteps

    @Given("que la API de petStore está disponible en URL {string}")
    public void queLaAPIDePetStoreEstáDisponibleEnURL(String url) {
    // INICIALIZAMOS LA VARIABLE Y YA LLAMAMOS CON EL METODO
        pedidos.setURL_BASE(url);
    }

    @When("envio una solicitud de nuevo pedido con id {string}, petId {string}, quantity {string}, status {string} y complete {string}")
    public void envioUnaSolicitudDeNuevoPedidoConIdPetIdQuantityStatusYComplete(String id, String pedId, String quantity, String status, String complete) {
        pedidos.crearPedido(id,pedId,quantity,status,complete);
    }

    @And("el codigo de respuesta debe ser {int}")
    public void elCodigoDeRespuestaDebeSer(int statusCodeEsperado) {
    pedidos.validarStatusCode(statusCodeEsperado);
    }


    @And("el pedido debe tener un status {string}")
    public void elPedidoDebeTenerUnIdYUnStatus( String status) {
        pedidos.validarPedido(status);
    }

    @When("se consulta el pedido con el id generado")
    public void seConsultaElPedidoConElIdGenerado() {
    pedidos.consultaPedidoConIdGenerado();
    }
}
