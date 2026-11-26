Feature: Eliminar producto de carrito de compras

  @EliminarProductoCarrito @HappyPath
  Scenario Outline: Eliminar un producto del carrito de compras de manera exitosa
    Given el usuario esta en pagina de inicio
    And inicia sesion con usuario "<username>" y contrasenia "<password>"
    And agrega el producto "<producto>" al carrito
    When elimina el producto "<producto>" del carrito
    Then el producto "<producto>" no debe mostrarse en el carrito

    Examples:
    |username|password|producto|
    |jcc321  |123     |Nexus 6|