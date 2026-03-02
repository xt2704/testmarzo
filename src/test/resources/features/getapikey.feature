Feature: producto - get

  Background:
    * configure ssl = true
    And header x-api-key = keyApi
  @get
  Scenario: Get All producto
    Given url urlApi
    And path '/api/products'
    When method get
    Then status 200
