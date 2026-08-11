@testfeaturestore
Feature: Product - Store
  Scenario Outline: Crear cuenta y loguearse

    Given estoy en la pagina de la tienda "https://qalab.bensg.com/store"
    When doy click en la opcion iniciar sesion
    And doy click en el link text cree una cuenta aqui
    And lleno los campos del formulario para el registro "<nombre>" "<apellidos>" "<correo>" "<clave>" "<fecha_naci>"
    Then doy click en el boton guardar y se visualiza logueo exitoso
    Examples:
      |nombre  |apellidos|correo|clave|fecha_naci|
      |Deyvis| Salome|devis.salome@example.com|Clave123@.|31/07/1990|

    @testStore
  Scenario Outline: Validación del precio de un producto

  Given estoy en la página de la tienda "https://qalab.bensg.com/store"
  And me logueo con mi usuario "<nombre>" y clave "<clave>"
  When navego a la categoria "Clothes" y subcategoria "Men"
  And agrego 2 unidades del primer producto al carrito
  When valido en el popup la confirmación del producto agregado
  And valido en el popup que el monto total sea calculado correctamente
  When finalizo la compra
  Then valido el titulo de la pagina del carrito
  And vuelvo a validar el calculo de precios en el carrito
    Examples:
      | nombre                        | clave     |
      | "deydey.salome@example.com" | "Clave123@." |