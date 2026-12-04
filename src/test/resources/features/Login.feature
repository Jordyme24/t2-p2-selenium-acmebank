Feature: Login

  Background: Precondicion
    Given Se navega a la pagina de Login

  Scenario: Login exitoso
    When Se escribe el username "admin"
    And Se escribe el password "12345"
    And Se hace clic en el boton de login
    Then Se verifica que el mensaje es "Bienvenido, admin"

  Scenario: Credenciales invalidas
    When Se escribe el username "usuario_falso"
    And Se escribe el password "clave_falsa"
    And Se hace clic en el boton de login
    Then Se verifica que el mensaje es "Credenciales inválidas"

  Scenario: Campos vacios
    When Se hace clic en el boton de login
    Then Se verifica que el mensaje es "Todos los campos son obligatorios"
