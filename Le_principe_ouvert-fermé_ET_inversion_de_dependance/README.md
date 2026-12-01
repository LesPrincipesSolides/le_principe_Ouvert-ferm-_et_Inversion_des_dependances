On est passé d'une classe monolithique à conditions multiples vers une architecture modulaire fondée sur une interface commune, des classes spécialisées par moyen de paiement et l'injection de dépendance, ce qui rend chaque classe plus ciblée (forte cohésion) et moins dépendante des changements futurs (faible couplage).
Les modifications apportées au modèle
 Introduction d'une interface (PaymentMethod) : On a extrait le comportement commun (processPayment(double amount)) dans un contrat abstrait plutôt que de le laisser figé dans une méthode conditionnelle.
 Découpage des moyens de paiement en classes dédiées (CreditCardPayment, PaypalPayment) : Chaque mode de paiement a désormais sa propre classe qui implémente PaymentMethod, au lieu d'être traité par des if / else if sur des chaînes de caractères.
 Remplacement des if / else if par le polymorphisme et la délégation : PaymentProcessor2 ne choisit plus le mode de paiement par comparaison de texte ; il appelle simplement paymentMethod.processPayment(amount).
 * Injection de dépendance via le constructeur : PaymentProcessor2 reçoit un PaymentMethod en paramètre de son constructeur (new PaymentProcessor2(...)), au lieu d'être lié à une logique interne unique.
 * Déplacement du choix concret vers la classe appelante (Main) : C'est Main qui instancie le moyen de paiement concret (CreditCardPayment, PaypalPayment) et l'associe au processeur.
2. Comment cela réduit le couplage
Le couplage, c'est le degré de dépendance entre deux composants : plus il est fort, plus modifier l'un oblige à modifier l'autre.
 * Dépendance vers une abstraction plutôt que vers des cas concrets : PaymentProcessor2 dépend uniquement de l'interface PaymentMethod, et non des détails de chaque moyen de paiement (carte, PayPal, mobile, crypto).
 * Extensibilité sans modifier l'existant (principe Ouvert/Fermé) : Si on ajoute un nouveau moyen de paiement plus tard, on crée une nouvelle classe implémentant PaymentMethod sans avoir à réécrire PaymentProcessor2.
 * Élimination des chaînes de caractères magiques : On ne dépend plus de textes comme "mobil_pay" ou "credit_card" dispersés dans des conditions, ce qui réduit les erreurs silencieuses liées aux fautes de frappe.
3. Comment cela augmente la cohésion
La cohésion, c'est la clarté et l'unité de responsabilité à l'intérieur d'une même classe : une classe a une forte cohésion quand tous ses éléments servent un seul objectif bien défini.
 * Responsabilité unique par classe de paiement : CreditCardPayment ne s'occupe que du paiement par carte bancaire ; PaypalPayment ne s'occupe que de PayPal. Chacune regroupe uniquement la logique qui lui appartient.
 * Rôle centré sur l'orchestration pour PaymentProcessor2 : Son unique rôle est de coordonner l'exécution du paiement via l'objet PaymentMethod qui lui a été confié, sans mélanger les règles métier de chaque opérateur.
 * Code plus lisible et maintenable : Chaque classe est plus courte, plus ciblée et plus facile à tester ou faire évoluer séparément.









