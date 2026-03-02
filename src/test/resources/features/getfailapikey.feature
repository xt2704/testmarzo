Feature: producto - get

    @getError
    Scenario: error without apikey
      Given url urlApi
      And header x-api-key = ''
      And path '/api/products'
      When method get
      Then status 401
