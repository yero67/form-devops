Feature: Affichage des départements

  Scenario: lister un département

    Given appelle le service departement
    When appelle le service departement par type
    Then Le departement est affiche