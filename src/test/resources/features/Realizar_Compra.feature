Feature: Realizar compra desde el carrito

  @RealizarCompra @HappyPath
  Scenario Outline: Completar una compra exitosamente
    Given el usuario esta en pagina de inicio
    And inicia sesion con usuario "<username>" y contrasenia "<password>"
    And agrega el producto "<producto>" al carrito
    When selecciona el boton place order
    And completa los datos de compra con "<name>" "<country>" "<city>" "<credit_card>" "<month>" "<year>"
    And selecciona el boton compra
    Then se debe mostrar el mensaje de compra exitosa

    Examples:
    | username | password | producto          | name       | country | city | credit_card     | month | year |
    | jcc321   | 123      | Samsung galaxy s6 | Juan Cesar | Peru    | Ica  | 444433322221111 | 12    | 2030 |