# Les Interfaces en Java

## 📚 Qu'est-ce qu'une interface ?

Une interface est un **contrat** que s'engage à respecter une classe. Elle définit **quoi faire** sans dire **comment le faire**.

### Analogie
Imagine une prise électrique : c'est une interface. Peu importe l'appareil (télé, ordi, lampe), s'il respecte le "contrat" de la prise (bonnes dimensions, bon voltage), il peut s'y brancher. L'interface définit juste les "trous", pas ce que fait l'appareil une fois branché.

---

## 🎯 Pourquoi utiliser des interfaces ?

### 1. Définir un comportement commun
Plusieurs classes différentes peuvent partager les mêmes actions, même si elles n'ont rien à voir entre elles.

**Exemple** : `Voiture` et `Telephone` n'ont rien en commun, mais les deux peuvent `seDemarrer()`.

### 2. Imposer des règles
Tu forces les classes qui implémentent l'interface à avoir certaines méthodes.

### 3. Polymorphisme
Tu peux manipuler différents objets via leur interface commune.

```java
// Tu peux stocker différents types d'objets dans une liste
List<Demarrable> objets = new ArrayList<>();
objets.add(new Voiture());
objets.add(new Telephone());

// Et les démarrer tous de la même façon
for (Demarrable obj : objets) {
    obj.seDemarrer();
}
```

---

## 📝 Syntaxe de base

### Déclarer une interface

```java
public interface Forme {
    // Méthodes abstraites (pas de corps)
    double calculerSurface();
    double calculerPerimetre();
    
    // Pas de constructeur dans une interface
    // Pas d'attributs (sauf constantes)
}
```

**Points clés :**
- Mot-clé `interface` au lieu de `class`
- Toutes les méthodes sont **abstraites** par défaut (pas de corps `{}`)
- Toutes les méthodes sont **publiques** par défaut
- Pas de constructeur
- On peut avoir des constantes (`public static final` par défaut)

### Implémenter une interface

```java
public class Cercle implements Forme {
    private double rayon;
    
    public Cercle(double rayon) {
        this.rayon = rayon;
    }
    
    // OBLIGATION d'implémenter toutes les méthodes de l'interface
    @Override
    public double calculerSurface() {
        return Math.PI * rayon * rayon;
    }
    
    @Override
    public double calculerPerimetre() {
        return 2 * Math.PI * rayon;
    }
}
```

**Points clés :**
- Mot-clé `implements` (et non `extends`)
- **Obligation** d'implémenter toutes les méthodes de l'interface
- Utilise `@Override` pour indiquer qu'on implémente une méthode de l'interface

---

## 🔄 Une classe peut implémenter plusieurs interfaces

Contrairement à l'héritage (une seule classe parente), une classe peut implémenter **plusieurs interfaces**.

```java
public interface Affichable {
    void afficher();
}

public interface Comparable {
    int comparer(Object autre);
}

// Rectangle implémente 3 interfaces !
public class Rectangle implements Forme, Affichable, Comparable {
    private double longueur;
    private double largeur;
    
    // Constructeur
    public Rectangle(double longueur, double largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }
    
    // Méthodes de Forme
    @Override
    public double calculerSurface() {
        return longueur * largeur;
    }
    
    @Override
    public double calculerPerimetre() {
        return 2 * (longueur + largeur);
    }
    
    // Méthode de Affichable
    @Override
    public void afficher() {
        System.out.println("Rectangle: " + longueur + "x" + largeur);
    }
    
    // Méthode de Comparable
    @Override
    public int comparer(Object autre) {
        if (autre instanceof Rectangle) {
            Rectangle r = (Rectangle) autre;
            return Double.compare(this.calculerSurface(), r.calculerSurface());
        }
        return 0;
    }
}
```

---

## 🆚 Interface vs Classe

| **Interface** | **Classe** |
|---------------|------------|
| Mot-clé `interface` | Mot-clé `class` |
| Méthodes abstraites (sans corps) | Méthodes concrètes (avec corps) |
| Pas de constructeur | A un constructeur |
| Pas d'attributs (sauf constantes) | Peut avoir des attributs |
| On `implements` | On `extends` |
| Une classe peut implémenter plusieurs interfaces | Une classe ne peut hériter que d'une seule classe |

---

## 💡 Exemple complet

```java
// ==================== INTERFACE ====================
public interface Animal {
    void manger();
    void dormir();
    String getCri();
}

// ==================== CLASSES ====================
public class Chien implements Animal {
    private String nom;
    
    public Chien(String nom) {
        this.nom = nom;
    }
    
    @Override
    public void manger() {
        System.out.println(nom + " mange des croquettes");
    }
    
    @Override
    public void dormir() {
        System.out.println(nom + " dort dans son panier");
    }
    
    @Override
    public String getCri() {
        return "Woof!";
    }
}

public class Chat implements Animal {
    private String nom;
    
    public Chat(String nom) {
        this.nom = nom;
    }
    
    @Override
    public void manger() {
        System.out.println(nom + " mange des croquettes");
    }
    
    @Override
    public void dormir() {
        System.out.println(nom + " dort sur le canapé");
    }
    
    @Override
    public String getCri() {
        return "Miaou!";
    }
}

// ==================== UTILISATION ====================
public class Test {
    public static void main(String[] args) {
        // Polymorphisme : on utilise le type Animal
        Animal animal1 = new Chien("Rex");
        Animal animal2 = new Chat("Félix");
        
        // On peut les mettre dans un tableau/liste
        Animal[] animaux = {animal1, animal2};
        
        // Et les traiter de la même façon
        for (Animal animal : animaux) {
            animal.manger();
            animal.dormir();
            System.out.println("Cri: " + animal.getCri());
            System.out.println("---");
        }
    }
}
```

**Résultat :**
```
Rex mange des croquettes
Rex dort dans son panier
Cri: Woof!
---
Félix mange des croquettes
Félix dort sur le canapé
Cri: Miaou!
---
```

---

## ⚠️ Erreurs courantes

### 1. Oublier d'implémenter une méthode
```java
public class Carre implements Forme {
    // ❌ ERREUR : calculerPerimetre() manque !
    @Override
    public double calculerSurface() {
        return 0;
    }
}
```
**Java refuse de compiler** si tu n'implémente pas toutes les méthodes.

### 2. Confondre `implements` et `extends`
```java
// ❌ FAUX
public class Cercle extends Forme { ... }

// ✅ JUSTE
public class Cercle implements Forme { ... }
```

### 3. Essayer de créer une instance d'interface
```java
// ❌ IMPOSSIBLE
Forme f = new Forme(); 

// ✅ JUSTE
Forme f = new Cercle(5.0);
```

---

## 🎓 Quand utiliser une interface ?

### ✅ Utilise une interface quand :
- Plusieurs classes **sans lien** doivent partager un comportement
- Tu veux définir un **contrat** que d'autres doivent respecter
- Tu as besoin du **polymorphisme** (traiter différents objets de la même façon)
- Tu veux implémenter **plusieurs comportements** (car on peut implémenter plusieurs interfaces)

### ❌ N'utilise PAS d'interface quand :
- Tu as besoin de partager du **code commun** (utilise l'héritage ou une classe abstraite)
- Tu as besoin d'**attributs** partagés (utilise une classe abstraite)
- Les classes ont une **vraie relation parent-enfant** (utilise l'héritage)

---

## 🚀 En résumé

| Concept | Explication |
|---------|-------------|
| **Interface** | Contrat définissant des méthodes sans les implémenter |
| **implements** | Mot-clé pour dire qu'une classe respecte le contrat |
| **Obligation** | Toutes les méthodes de l'interface doivent être implémentées |
| **Polymorphisme** | On peut manipuler des objets via leur interface commune |
| **Multi-implémentation** | Une classe peut implémenter plusieurs interfaces |

---

## 📝 Exercices

### Exercice 1 : Interface `Vehicule`
Crée une interface `Vehicule` avec les méthodes :
- `void demarrer()`
- `void arreter()`
- `int getVitesseMax()`

Puis crée les classes `Voiture` et `Velo` qui implémentent cette interface.

### Exercice 2 : Système de formes
Crée l'interface `Forme` avec :
- `double calculerSurface()`
- `double calculerPerimetre()`

Implémente-la dans les classes `Cercle`, `Rectangle`, `Triangle`.

Crée une classe `TestFormes` qui :
1. Crée plusieurs formes
2. Les stocke dans un tableau de type `Forme[]`
3. Affiche la surface et le périmètre de chaque forme
