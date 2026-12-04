Feature: Login

  Background: Precondicion
    Given Se navega a la pagina de Login

  Scenario: Login exitoso
    When Se escribe el username "admin"
    And Se escribe el password "12345"
    And Se hace clic en el boton de login
    Then Se verifica que el mensaje es "Bienvenido, admin"