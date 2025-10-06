# Objectifs de la semaine finale (du 03/06 au 09/06)

1. Terminer le déroulement du jeu, notamment coder la randomisation des pouvoirs.
2. Déboguer (défausse qui crash, certains Pokemon qui reviennent à répétition...).
3. Préparer et réaliser une batterie de tests unitaires.
4. Vérifier et compléter la Javadoc.
5. Ajouter des éléments visuels et/ou sonores en bonus, en fonction du temps disponible.
6. Filmer une démo.

# Travaux réalisés

## Démo

[Cliquer sur le lien pour regarder la démo](https://xyz.com)

## Diagramme UML

- Depuis le début de ce projet, nous nous sommes efforcées à garder le diagramme de classes à jour. Il a suffi donc d'ajouter un nouveau package `UI` pour tenir compte des nouvelles évolutions, qui regroupe le package `audio` (classes relatives à l'accompagnement sonore du jeu) et la classe `Affichage`.
- Nous avons également vérifié et corrigé toutes les représentations conventionnelles de relations entre classes (des compositions multiples, des héritages/polymorphismes, une agrégation, une association simple, des « uses »...), et passé un dernier coup de pinceau sur le tout, afin que le diagramme soit lisible et agréable à consulter. _Last but not least_, c'était pour nous un aspect non-négligeable du support visuel du projet.

## JavaDoc

- Complète et consultable dans le répertoire `doc/` dédié.

## Fonctionnalités principales

- Le jeu se présente **en ligne de commande, avec des éléments ASCII Art** au début et à la fin et du **coloriage**. Les règles sont expliquées au joueur au lancement, et un message _Game Over_ le termine.
- Des sons accompagnent certains événements. Nous avons opté pour un **bruitage simple en format WAV**, qui semblait aller de pair avec l'interface minimaliste du jeu.
- **Les Pokemons sont générés aléatoirement à partir d'une base de données stockée dans un fichier CSV.** Le code extrait et analyse les informations du fichier CSV correspondant au numéro fourni. En fonction du type du Pokemon extrait du fichier (Feu, Eau, Roche, Sol, Vol), il lui assigne un élément correspondant (feu, eau, terre, air) avec des avantages et désavantages spécifiques. Les points de vie et la force d'attaque du Pokemon sont initialisés de manière aléatoire dans des plages spécifiques. Pour résumer, le constructeur de `Pokemon` automatise l'instanciation et l'initialisation de tous ses attributs, y compris le nom.
- Les Pokemons disposent de **pouvoirs, qui sont huit** dans la version actuelle du jeu, dont quatre. Ils sont répartis aléatoirement sur tous les Pokemons d'un jeu, soit 8 sur 21+20=41. L'exploitation des pouvoirs suit une logique assez complexe, implémentée par un couple de méthodes dont l'une, **_activerEffet()_**, appartient à une classe de `pouvoirs` et définit l'effet du pouvoir, alors que l'autre, **_exercerPouvoir()_**, relève du package `joueurs`. Cela correspond à la logique du jeu demandée : en effet, bien qu'un pouvoir soit un attribut de Pokemon, ce dernier ne peut pas décider de lui-même, encore moins sans le dire à personne, à quel moment et contre qui l'employer.
- **Le plateau du jeu (classe `Pioche`, `Hand`, `Terrain` et `Defausse`) est créé au moment où le joueur entre en jeu en piochant**, dans la mesure où les Pokemons ainsi obtenus seront ensuite redistribués entre la pioche, la main, le terrain de leur maître et la défausse de son adversaire. Par contre, ils ne sont liés par aucune méthode au sein du package `plateau`.
- Une `Partie` est composée de `Tour`s. La classe **`Tour` a évolué vers une conception beaucoup plus simple** que celle initiale, pivotant autour de la méthode **_faireTour()_ **. Le coeur de la **classe `Partie` est son constructeur**, où toute la logique du début de jeu est implémentée.

## Implémentation des principes SOLID

1. **SRP** : Chaque classe et package ont une vocation bien définie :
	- `POOkemon` est le point d'entrée.
	- Les classes du package `UI` matérialisent une interface utilisateur (visuelle avec la classe `Affichage` et sonore avec le sous-package `audio`) ;
	- Les classes du package `partie` gèrent la logique des tours et de la partie ;
	- Les classes du package `joueurs` représentent les deux types de joueurs et encapsulent les comportements spécifiques de chacun ;
	- Les classes du package `plateau` gèrent les collections de Pokémon appartenant aux joueurs (pioche, main, terrain, défausse) ;
	- Les classes du package `pokemon` et ses sous-packages (`elements` et `pouvoirs`) définissent les Pokémon, leurs caractéristiques et comportements.
2. **OCP** : Les packages `elements` et `pouvoirs` illustrent ce principe :
	- Les éléments sont des spécialisations de la classe abstraite `Element`, permettant d'ajouter de nouveaux types d'éléments sans modifier la classe de base.
	- De même, différents types de pouvoirs (`SoinTotal`, `Peur`, `Resistance` etc.) sont des spécialisations de la classe abstraite `Pouvoir`.
	- Le principe d'encapsulation est respecté, tous les attributs étant privés, sauf ceux de `Joueur`, qui ont la visibilité `protected` afin qu'il puisse accéder à son plateau.
3. **LSP** :
	- `Utilisateur` et `Ordinateur` peuvent être utilisées de manière interchangeable où une instance de `Joueur` est attendue, sans affecter la logique du programme.
	- De même pour la classe abstraite `Element`, qui est une classe abstraite dont héritent `Air`, `Terre`, `Eau`, `Feu` (la liste reste ouverte, par ailleurs).
4. **ISP** :
	- Nous n'utilisons pas d'interfaces dans notre jeu, mais le principe ISP préconise, de manière plus général, de diviser des parties spécifiques du code, ce qui est respecté dans celui présenté.
5. **DIP** : Appliqué dans une certaine mesure :
	- Les modules de haut niveau (la partie, ou encore les deux catégories de joueurs) dépendent d'abstractions (comme les classes `Joueur`, `Element`, `Pouvoir`).
	- Les classes concrètes sont implémentées indépendamment, respectant ainsi une architecture où les modules de haut niveau ne dépendent pas des modules de bas niveau.

## Améliorations possibles

- Dans la version actuelle, de nombreux affichages se font encore alors que la philosophie de l'orienté objet préconise la séparation des fonctionnalités, le _Single Responsibility Principle_. Il faudrait les isoler dans la classe dédiée, `Affichage` en l'occurrence.
- Remplacer les (peu nombreux, mais présents) cas de `instanceof` par le polymorphisme (voir, par exemple, la méthode _faireTour()_ de la classe `Tour`, qui prévoit un affichage supplémentaire pour le joueur humain).
- On pourrait ajouter des pouvoirs plus complexes et plus variés - ce qui nous amènerait peut-être à repenser légèrement la structure du jeu. La gestion des pouvoirs reste encore, à notre sens, un point faible de la conception, car trop compliqué.
- Réalisé en un temps court en parallèle avec trois autres projets, le code proposé nécessiterait sans doute une relecture attentive suivie d'une optimisation.

### Outils

- Écrit en Java 17.0.11
- Projet géré avec Git et hébergé sur GitLab : https://git.unistra.fr/halimovic-frison/po-okemon/
- IDE utilisées : IntelliJ et Kate
- Documentation générée avec `javadoc`

### Sources

#### Éléments utilisés dans le jeu
- [ASCII Art Archive](https://www.asciiart.eu/)
- [pokemon.csv - data.gouv.fr](https://www.data.gouv.fr/fr/datasets/pokemon/)
- [Pokémon DP Sound Library](https://archive.org/details/pokemon-dp-sound-library-87200/)

#### Documentation de développeur
- [Documentation JUnit](http://junit.org/junit5/docs/current/user-guide/index.html)
- Supports de cours de P21, rappel rapide de certains concepts de la POO

### Auteures

Un effort collaboratif a permis la création de ce jeu. Seules les tâches techniques étaient réparties au sein du binôme :

[Elena FRISON](mailto:elena.frison@etu.unistra.fr) : gestion du dépôt Git, diagramme UML, documentation

[Emina HALIMOVIČ](mailto:emina.halimovic@etu.unistra.fr) : mise en place du point d'entrée du projet, vidéo de démonstration, renommages

v1.0 (2024)
