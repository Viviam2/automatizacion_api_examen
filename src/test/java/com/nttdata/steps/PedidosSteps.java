package com.nttdata.steps;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Assert;
import static io.restassured.RestAssured.baseURI;


public class PedidosSteps {
    private String URL_BASE;
    Response response;
    private String idGenerado;

    //metodo get y set
    public String getURL_BASE() {return URL_BASE;}

    public void setURL_BASE(String URL_BASE) {
        this.URL_BASE = URL_BASE;
        baseURI = URL_BASE;
    }

    public Response getResponse() {
        return response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }

    public void crearPedido(String id, String petId, String quantity,String status, String complete ){
    response = RestAssured
            .given()
            .header("Content-Type", "application/json")
            .body("{\"id\":" + id + ", \"petId\":" + petId + ", \"quantity\":" + quantity + ", \"status\":\"" + status + "\", \"complete\":" + complete + "}")
            .when()
            .post("/store/order");

    idGenerado=response.jsonPath().getString("id");
    }

    public void consultaPedidoConIdGenerado(){
        response = RestAssured.given().when().get("/store/order/" + idGenerado);
    }

    //public void consultaPedido(String orderId){
    //    response = RestAssured.given().when().get("/store/order/" + orderId);
    //}
    public void validarStatusCode(int statusCodeEsperado){
        Assert.assertEquals("Status code",statusCodeEsperado, response.getStatusCode());
        //Assert.assertEquals("El código de respuesta no coincide", statusCodeEsperado, response.getStatusCode());
    }

    public void validarPedido( String status){

        String statusr =response.jsonPath().getString("status");

        Assert.assertEquals("El status no coincide",status, statusr);
    }
}
