# Definește caracteristica generală a aplicației care este testată, și anume "funcționalitatea de login" in limbajul Gherchin
Feature: Loghin functionality test

  # gruparea sau filtrarea testelor în funcție de scopul lor
  @Run @UI

    # Scenario= Descrie un caz de testare specific: denumirea scenariului
  Scenario: Positive login page testing

  # Stabilește contextul inițial sau precondițiile testului.
    # Aici, presupune că există un utilizator și că numele său de utilizator este introdus în prealabil
    Given user insert username

#  Adaugă o altă precondiție, specificând că și parola este introdusă.
    And user insert password

#  Definește acțiunea sau evenimentul care declanșează comportamentul de testat.
  #  În acest caz, utilizatorul apasă pe butonul de login.
    When user cliks on loghin button

#  Specifică rezultatul așteptat sau validarea.
#  După acțiunea de mai sus, se verifică dacă utilizatorul este redirecționat cu succes către pagina principală a aplicației (homepage).
    Then user is redirect to homepage
#    And user clicks on LogOut button
#    And insert valid username
#    And insert valid password
