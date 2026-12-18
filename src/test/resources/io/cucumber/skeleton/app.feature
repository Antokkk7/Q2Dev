Feature:

  Scenario: Aucune réduction pour l'achat d'un livre
    Given une boutique en ligne
    When j'ajoute un livre au panier
    Then le prix total est de 8.0€

  Scenario: réduction de 5% lorsque pour l'achat d'un lot de 2 livres différents
      Given une boutique en ligne
      When j'ajoute le tome 1 au panier
      When j'ajoute le tome 2 au panier
      Then le prix total est de 15.2€

 Scenario: Aucune réduction pour l'achat de deux livres identiques
     Given une boutique en ligne
     When j'ajoute un livre au panier
     When j'ajoute un livre au panier
     Then le prix total est de 16.0€

  Scenario: réduction de 10% lorsque pour l'achat d'un lot de 3 livres différents
      Given une boutique en ligne
      When j'ajoute le tome 1 au panier
      When j'ajoute le tome 2 au panier
      When j'ajoute le tome 3 au panier
      Then le prix total est de 21.6€

  Scenario: réduction de 20% lorsque pour l'achat d'un lot de 4 livres différents
        Given une boutique en ligne
        When j'ajoute le tome 1 au panier
        When j'ajoute le tome 2 au panier
        When j'ajoute le tome 3 au panier
        When j'ajoute le tome 4 au panier
        Then le prix total est de 25.6€
