# Exercice Pratique : Système de Formes Géométriques

## 🎯 Objectif
Créer un système de formes géométriques en utilisant **l'héritage** et les **interfaces** pour calculer surfaces et périmètres.

**Durée estimée :** 1h30 - 2h

---

## 📋 Cahier des charges

Tu dois créer un système qui permet de gérer différentes formes géométriques (Cercle, Rectangle). Chaque forme doit pouvoir calculer sa surface et son périmètre, et afficher ses informations.

### Ce que tu dois créer :

1. **Interface `Forme`**
   - Méthode `calculerSurface()` qui retourne un `double`
   - Méthode `calculerPerimetre()` qui retourne un `double`

2. **Classe abstraite `FormeGeometrique`** qui implémente `Forme`
   - Attributs : `nom` (String), `couleur` (String)
   - Constructeur qui initialise le nom et la couleur
   - Méthode `afficherInfos()` qui affiche le nom, la couleur, la surface et le périmètre
   - Les méthodes `calculerSurface()` et `calculerPerimetre()` restent abstraites

3. **Classe `Cercle`** qui hérite de `FormeGeometrique`
   - Attribut : `rayon` (double)
   - Constructeur qui prend le rayon et la couleur
   - Implémentation de `calculerSurface()` et `calculerPerimetre()`
   - Getter pour le rayon

4. **Classe `Rectangle`** qui hérite de `FormeGeometrique`
   - Attributs : `longueur` (double), `largeur` (double)
   - Constructeur qui prend la longueur, la largeur et la couleur
   - Implémentation de `calculerSurface()` et `calculerPerimetre()`
   - Getters pour longueur et largeur

5. **Classe `TestFormes`** avec une méthode `main`
   - Créer un cercle de rayon 5 et de couleur rouge
   - Créer un rectangle de longueur 4 et largeur 6, de couleur bleue
   - Afficher les infos de chaque forme
   - Créer un tableau de `FormeGeometrique[]` contenant ces formes
   - Parcourir le tableau et afficher les infos de chaque forme (polymorphisme)

---

## 📐 Formules à utiliser

### Cercle
- **Surface** : π × rayon²
- **Périmètre** : 2 × π × rayon
- En Java : `Math.PI` pour π

### Rectangle
- **Surface** : longueur × largeur
- **Périmètre** : 2 × (longueur + largeur)

---

## ✅ Critères de validation

Ton code doit :
- ✅ Compiler sans erreur
- ✅ Utiliser correctement l'héritage (`extends`)
- ✅ Utiliser correctement l'interface (`implements`)
- ✅ Appeler `super()` dans les constructeurs des classes enfants
- ✅ Utiliser `@Override` pour les méthodes redéfinies
- ✅ Utiliser `protected` pour les attributs de `FormeGeometrique`
- ✅ Démontrer le polymorphisme avec le tableau

## 🔍 Schéma de la hiérarchie

```
         [Forme]              ← Interface
            ↑
            | implements
            |
   [FormeGeometrique]          ← Classe abstraite
            ↑
            | extends
       _____|_____
      |           |
   [Cercle]   [Rectangle]     ← Classes concrètes
```

---

## 🚀 Exercices

### Bonus 1 : Méthode de comparaison
Ajoute une méthode `comparer(FormeGeometrique autre)` dans `FormeGeometrique` qui compare les surfaces de deux formes et affiche laquelle est la plus grande.

### Bonus 2 : Triangle
Crée une classe `Triangle` qui hérite de `FormeGeometrique` avec :
- Attributs : `base` et `hauteur`
- Surface : (base × hauteur) / 2
- Périmètre : tu peux simplifier en demandant les 3 côtés au constructeur

### Bonus 3 : Gestionnaire de formes
Crée une classe `GestionnaireFormes` qui :
- Stocke une liste de formes dans un `ArrayList<FormeGeometrique>`
- A une méthode `ajouterForme(FormeGeometrique forme)`
- A une méthode `afficherToutesLesFormes()`
- A une méthode `calculerSurfaceTotale()` qui retourne la somme des surfaces
