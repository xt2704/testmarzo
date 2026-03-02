Feature: actualizar last_name

  Background:
    * header x-api-key = keyApi
  @patch
  Scenario: Actualizar last_name

    Given url urlApi
    And path '/api/user/4'
    And request
    """
    {
      "last_name": "morphe",
     }
    """
    When method patch
    Then status 200