# Language:fr
Feature: Je verifie la page d authentification 
  Entant que utilisateur je souhaite me connecter sur le site Mercury

  @connexion
  Scenario: Je verifie la page d authentification
    Given Je me connecte sur l application Mercury
    When je saisie le username  "test"
    And je saisie le password   "test"
    And je clique sur le boutton Submit 
    Then je me rederige vers la page Home "Login Successfully"

  