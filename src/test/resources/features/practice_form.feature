Feature: Practice Form Automation
  Test the Automation Practice Form at demoqa.com

  Background:
    Given I navigate to the Practice Form page

  @smoke
  Scenario: Escenario 1 - Registro exitoso con campos obligatorios
    When I fill the required fields with "Juan" and "Perez" and email "juan.perez@example.com" and phone "1234567890"
    And I select gender Male
    And I select hobby Sports
    And I submit the form
    Then I should see the confirmation modal
    And the modal title should be "Thanks for submitting the form"
    And the modal should contain the full name "Juan Perez"

  Scenario: Escenario 2 - Registro con campos adicionales
    When I fill the required fields with "Maria" and "Lopez" and email "maria.lopez@example.com" and phone "0987654321"
    And I select gender Female
    And I select hobby Reading
    And I fill address with "Av. Siempre Viva 123"
    And I submit the form
    Then I should see the confirmation modal
    And the modal should contain the full name "Maria Lopez"

  Scenario: Escenario 3 - Validación de formulario incompleto
    When I leave the required fields empty and submit the form
    Then the First Name field should show a required validation (red border)
