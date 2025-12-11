Feature: Je verifie la page registre 
  Entant que utilisateur je souhaite m inscrire sur le site Mercury

  @Register
  Scenario:  Je verifie la page registre
    Given Je me connecte sur l application 
    When je saisie le First Name "soumaya"
    And je saisie le Last Name "chaari"
    And je saisie le Phone "27148958"
    And je saisie l Email "chaarisoumaya9@gmail.com"
    And je saisie Address "montfleury"
    And je saisie City "tunis"
    And je saisie State/Province "tunisia"
    And je saisie Postal Code "1002"
    And je saisie Country "tunisia"
    And je saisie User Name "soumaya chaari"
    And je saisie password "pswd"
    And je saisie confirm password "pswd"
    And je clique sur le boutton Envoyer 
    Then je me rederige vers la page Home "regestring"
