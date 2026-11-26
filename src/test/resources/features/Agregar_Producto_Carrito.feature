Feature: Agregar producto al carrito de compras

  @AgregarCarrito @HappyPath
  Scenario Outline: Agregar producto al carrito de manera exitosa
    Given el usuario esta en pagina de inicio
    And inicia sesion con usuario "<username>" y contrasenia "<password>"
    When selecciona el producto "<producto>"
    And lo agrega al carro
    Then el producto "<producto>" debe mostrarse en el carrito

    Examples:
    |username|password|producto|
    |jcc321  |123     |Samsung galaxy s6|