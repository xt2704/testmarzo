Feature: login
  Background:
    * header x-api-key = keyApi
  @post
  Scenario: usuario inicia sesion

    Given url urlApi
    And path '/api/login'
    And request
    """
    {
      "email": "eve.holt@reqres.in",
      "password": "cityslicka"
    }
    """
    When method post
    Then status 200