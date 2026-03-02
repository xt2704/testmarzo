Feature: deleteapikey

  Background:
   * header x-api-key = keyApi
  @delete
  Scenario: eliminar usuario 4
    Given url urlApi
    And path '/api/user/4'
    When method delete
    Then status 204