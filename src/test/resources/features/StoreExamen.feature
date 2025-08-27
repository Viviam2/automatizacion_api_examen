Feature: Validacion de API en PetStore

  @Test1
  Scenario Outline: Crear nuevos pedidos en la tienda
    Given que la API de petStore está disponible en URL "https://petstore.swagger.io/v2"
    When envio una solicitud de nuevo pedido con id "<id>", petId "<petId>", quantity "<quantity>", status "<status>" y complete "<complete>"
    And el codigo de respuesta debe ser 200
    And el pedido debe tener un status "<status>"


    Examples:
      | id | petId | quantity | status | complete |
      | 0  |   50   |    2     | placed | true    |

    @Test2
  #segundo escenario
  Scenario Outline: Consultar el nuevo pedido de la tienda
    Given que la API de petStore está disponible en URL "https://petstore.swagger.io/v2"
    When se consulta el pedido con el id generado
    Then el codigo de respuesta debe ser 200
    And el pedido debe tener un status "<status>"

    Examples:
      | status |
      | placed |


