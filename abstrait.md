# Les Classes Abstraites en Java

## 📚 Qu'est-ce qu'une classe abstraite ?

Une classe abstraite est un **mix entre une interface et une classe normale**. Elle peut contenir :
- Des méthodes **abstraites** (sans corps, comme une interface)
- Des méthodes **concrètes** (avec du code, comme une classe normale)
- Des **attributs** (contrairement aux interfaces)
- Des **constructeurs**

### Analogie
C'est comme un plan de maison **partiellement construit**. Certaines pièces sont déjà finies (méthodes concrètes), d'autres sont juste dessinées sur le plan et devront être construites par celui qui achète (méthodes abstraites).

---

## 🎯 Pourquoi utiliser des classes abstraites ?

### 1. Partager du code commun
Éviter de copier-coller le même code dans plusieurs classes enfants.

### 2. Imposer des règles
Forcer les classes enfants à implémenter certaines méthodes spécifiques.

### 3. Organiser la hiérarchie
Créer une structure logique : général → spécifique.

### 4. Empêcher l'instanciation directe
On ne peut pas créer d'objet d'une classe abstraite, seulement de ses enfants.

---

## 📝 Syntaxe de base

### Déclarer une classe abstraite

```java
public abstract class Animal {
    // Attributs (comme une classe normale)
    protected String nom;
    protected int age;
    
    // Constructeur (comme une classe normale)
    public Animal(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }
    
    // Méthode concrète (avec du code)
    public void dormir() {
        System.out.println(nom + " dort");
    }
    
    // Méthode abstraite (sans corps)
    public abstract void faireDuBruit();
    public abstract String getType();
}
```

**Points clés :**
- Mot-clé `abstract` devant `class`
- Peut avoir des attributs
- Peut avoir un constructeur
- Peut avoir des méthodes concrètes (avec `{}`)
- Peut avoir des méthodes abstraites (sans `{}`, avec `abstract`)

### Hériter d'une classe abstraite

```java
public class Chien extends Animal {
    private String race;
    
    public Chien(String nom, int age, String race) {
        super(nom, age);  // Appel du constructeur parent
        this.race = race;
    }
    
    // OBLIGATION d'implémenter les méthodes abstraites
    @Override
    public void faireDuBruit() {
        System.out.println(nom + " aboie: Woof!");
    }
    
    @Override
    public String getType() {
        return "Chien";
    }
    
    // Le chien hérite automatiquement de dormir()
}
```

**Points clés :**
- On utilise `extends` (comme pour l'héritage classique)
- **Obligation** d'implémenter toutes les méthodes abstraites
- On hérite des méthodes concrètes (pas besoin de les réécrire)
- On hérite des attributs

---

## 🆚 Classe abstraite vs Interface vs Classe normale

| Critère | **Classe abstraite** | **Interface** | **Classe normale** |
|---------|---------------------|---------------|-------------------|
| Mot-clé | `abstract class` | `interface` | `class` |
| Méthodes abstraites | ✅ Oui | ✅ Oui (toutes) | ❌ Non |
| Méthodes concrètes | ✅ Oui | ❌ Non | ✅ Oui |
| Attributs | ✅ Oui | ❌ Non (sauf constantes) | ✅ Oui |
| Constructeur | ✅ Oui | ❌ Non | ✅ Oui |
| Héritage multiple | ❌ Non (extends un seul) | ✅ Oui (implements plusieurs) | ❌ Non |
| Instanciation | ❌ Impossible | ❌ Impossible | ✅ Possible |
| Utilisation | `extends` | `implements` | `extends` |

---

## 💡 Exemple complet

```java
// ==================== CLASSE ABSTRAITE ====================
public abstract class Vehicule {
    // Attributs communs
    protected String marque;
    protected String modele;
    protected int annee;
    protected boolean estDemarre;
    
    // Constructeur
    public Vehicule(String marque, String modele, int annee) {
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.estDemarre = false;
    }
    
    // Méthodes concrètes (communes à tous les véhicules)
    public void demarrer() {
        if (!estDemarre) {
            estDemarre = true;
            System.out.println(marque + " " + modele + " démarre");
            faireBruitDemarrage();  // Appelle la méthode abstraite
        }
    }
    
    public void arreter() {
        if (estDemarre) {
            estDemarre = false;
            System.out.println(marque + " " + modele + " s'arrête");
        }
    }
    
    public void afficherInfos() {
        System.out.println("=== " + getType() + " ===");
        System.out.println("Marque: " + marque);
        System.out.println("Modèle: " + modele);
        System.out.println("Année: " + annee);
        System.out.println("Vitesse max: " + getVitesseMax() + " km/h");
    }
    
    // Méthodes abstraites (chaque véhicule les implémente différemment)
    public abstract void faireBruitDemarrage();
    public abstract int getVitesseMax();
    public abstract String getType();
}

// ==================== CLASSE ENFANT 1 ====================
public class Voiture extends Vehicule {
    private int nombrePortes;
    
    public Voiture(String marque, String modele, int annee, int nombrePortes) {
        super(marque, modele, annee);
        this.nombrePortes = nombrePortes;
    }
    
    @Override
    public void faireBruitDemarrage() {
        System.out.println("Vrooom vrooom!");
    }
    
    @Override
    public int getVitesseMax() {
        return 180;
    }
    
    @Override
    public String getType() {
        return "Voiture";
    }
}

// ==================== CLASSE ENFANT 2 ====================
public class Moto extends Vehicule {
    private String typeMoto;  // sport, routière, cross...
    
    public Moto(String marque, String modele, int annee, String typeMoto) {
        super(marque, modele, annee);
        this.typeMoto = typeMoto;
    }
    
    @Override
    public void faireBruitDemarrage() {
        System.out.println("VROOOOM VROOOOM!");
    }
    
    @Override
    public int getVitesseMax() {
        return 220;
    }
    
    @Override
    public String getType() {
        return "Moto " + typeMoto;
    }
}

// ==================== UTILISATION ====================
public class Test {
    public static void main(String[] args) {
        // ❌ IMPOSSIBLE : on ne peut pas instancier une classe abstraite
        // Vehicule v = new Vehicule("Test", "Test", 2024);
        
        // ✅ OK : on instancie les classes enfants
        Voiture voiture = new Voiture("Renault", "Clio", 2023, 5);
        Moto moto = new Moto("Yamaha", "R1", 2024, "sport");
        
        voiture.demarrer();
        voiture.afficherInfos();
        System.out.println();
        
        moto.demarrer();
        moto.afficherInfos();
        
        // Polymorphisme
        Vehicule[] vehicules = {voiture, moto};
        System.out.println("\n=== Tous les véhicules ===");
        for (Vehicule v : vehicules) {
            v.afficherInfos();
            System.out.println();
        }
    }
}
```

**Résultat :**
```
Renault Clio démarre
Vrooom vrooom!
=== Voiture ===
Marque: Renault
Modèle: Clio
Année: 2023
Vitesse max: 180 km/h

Yamaha R1 démarre
VROOOOM VROOOOM!
=== Moto sport ===
Marque: Yamaha
Modèle: R1
Année: 2024
Vitesse max: 220 km/h
```

---

## 🔑 Points importants

### 1. On ne peut PAS instancier une classe abstraite

```java
// ❌ ERREUR de compilation
Animal animal = new Animal("Rex", 5);

// ✅ OK
Animal animal = new Chien("Rex", 5, "Labrador");
```

### 2. Une classe abstraite peut avoir 0 méthode abstraite

```java
// C'est valide mais rare
public abstract class Base {
    public void methode1() {
        System.out.println("Méthode concrète");
    }
}
```

**Pourquoi faire ça ?** Pour empêcher l'instanciation directe de la classe.

### 3. Si une classe a au moins 1 méthode abstraite, elle DOIT être abstraite

```java
// ❌ ERREUR : la classe doit être abstract
public class Animal {
    public abstract void faireDuBruit();  // Méthode abstraite
}

// ✅ OK
public abstract class Animal {
    public abstract void faireDuBruit();
}
```

### 4. Une classe enfant peut aussi être abstraite

```java
public abstract class Animal {
    public abstract void faireDuBruit();
    public abstract void manger();
}

// Mammifere implémente seulement faireDuBruit()
public abstract class Mammifere extends Animal {
    @Override
    public void faireDuBruit() {
        System.out.println("Bruit de mammifère");
    }
    // manger() reste abstraite
}

// Chien doit implémenter manger()
public class Chien extends Mammifere {
    @Override
    public void manger() {
        System.out.println("Le chien mange");
    }
}
```

---

## 🎯 Quand utiliser une classe abstraite ?

### ✅ Utilise une classe abstraite quand :

1. **Tu veux partager du code commun** entre plusieurs classes
   ```java
   // Code partagé dans la classe abstraite
   public abstract class Personnage {
       protected int pointsVie;
       
       public void recevoirDegats(int degats) {
           pointsVie -= degats;  // Code commun
       }
       
       public abstract void attaquer();  // Chaque personnage attaque différemment
   }
   ```

2. **Tu as une relation "est-un" claire**
   - Un `Chien` **est un** `Animal`
   - Une `Voiture` **est un** `Vehicule`

3. **Tu veux imposer des méthodes ET partager du code**
   - Interface : impose seulement
   - Classe abstraite : impose + partage

4. **Tu veux des attributs partagés**
   - Les interfaces n'ont pas d'attributs (sauf constantes)
   - Les classes abstraites en ont

### ❌ N'utilise PAS de classe abstraite quand :

1. **Les classes n'ont aucun code en commun**
   → Utilise une interface

2. **Tu veux de l'héritage multiple**
   → Utilise des interfaces (on peut en implémenter plusieurs)

3. **Il n'y a pas de relation "est-un"**
   → Utilise la composition

---

## 🆚 Classe abstraite vs Interface : Quel choix ?

### Exemple : Système de paiement

**Avec interface :**
```java
public interface Payable {
    void payer(double montant);
}

public class CarteBancaire implements Payable {
    public void payer(double montant) {
        System.out.println("Paiement de " + montant + "€ par carte");
    }
}

public class PayPal implements Payable {
    public void payer(double montant) {
        System.out.println("Paiement de " + montant + "€ via PayPal");
    }
}
```

**Avec classe abstraite :**
```java
public abstract class MoyenPaiement {
    protected double frais;
    
    // Code commun
    public double calculerTotal(double montant) {
        return montant + frais;
    }
    
    // À implémenter
    public abstract void payer(double montant);
}

public class CarteBancaire extends MoyenPaiement {
    public CarteBancaire() {
        this.frais = 0.5;  // 0.50€ de frais
    }
    
    public void payer(double montant) {
        double total = calculerTotal(montant);
        System.out.println("Paiement de " + total + "€ par carte");
    }
}
```

**Choix :** Si tu as du code à partager (`frais`, `calculerTotal()`), utilise une classe abstraite.

---

## ⚠️ Erreurs courantes

### 1. Essayer d'instancier une classe abstraite

```java
// ❌ ERREUR
Animal animal = new Animal("Rex", 5);
```

### 2. Oublier d'implémenter les méthodes abstraites

```java
public class Chien extends Animal {
    // ❌ ERREUR : faireDuBruit() manque !
}
```

### 3. Mettre `abstract` sur une méthode concrète

```java
// ❌ FAUX
public abstract void manger() {
    System.out.println("Manger");  // Une méthode abstraite n'a pas de corps
}

// ✅ JUSTE (enlève abstract)
public void manger() {
    System.out.println("Manger");
}

// ✅ OU (enlève le corps)
public abstract void manger();
```

### 4. Oublier `abstract` sur la classe

```java
// ❌ ERREUR : la classe doit être abstract
public class Animal {
    public abstract void faireDuBruit();
}

// ✅ JUSTE
public abstract class Animal {
    public abstract void faireDuBruit();
}
```

---

## 💡 Combiner classe abstraite et interface

C'est possible et même recommandé !

```java
public interface Volant {
    void voler();
}

public abstract class Animal {
    protected String nom;
    
    public Animal(String nom) {
        this.nom = nom;
    }
    
    public abstract void faireDuBruit();
}

// Oiseau hérite d'Animal ET implémente Volant
public class Oiseau extends Animal implements Volant {
    public Oiseau(String nom) {
        super(nom);
    }
    
    @Override
    public void faireDuBruit() {
        System.out.println("Cui cui!");
    }
    
    @Override
    public void voler() {
        System.out.println(nom + " vole");
    }
}
```

---

## 🚀 En résumé

| Concept | Explication |
|---------|-------------|
| **Classe abstraite** | Mix entre interface et classe normale |
| **abstract class** | Mot-clé pour déclarer une classe abstraite |
| **abstract method** | Méthode sans corps, à implémenter dans les enfants |
| **extends** | Mot-clé pour hériter d'une classe abstraite |
| **Instanciation** | Impossible pour une classe abstraite |
| **Usage** | Partager du code + imposer des méthodes |

**Règle d'or :** 
- Interface = contrat pur (que des méthodes abstraites)
- Classe abstraite = contrat + code partagé
- Classe normale = code complet

---

## 📝 Exercices

### Exercice 1 : Comptes bancaires
Crée une classe abstraite `CompteBancaire` avec :
- Attributs : `numeroCompte`, `solde`, `titulaire`
- Méthode concrète : `deposer(double montant)`
- Méthode concrète : `afficherSolde()`
- Méthode abstraite : `retirer(double montant)` (les règles diffèrent selon le type de compte)

Puis crée :
- `CompteEpargne` : interdit le retrait si solde < 0
- `CompteCourant` : autorise un découvert de 500€

### Exercice 2 : Personnages de jeu
Crée une classe abstraite `Personnage` avec :
- Attributs : `nom`, `pointsVie`, `force`
- Méthode concrète : `recevoirDegats(int degats)`
- Méthode concrète : `estVivant()` qui retourne true si PV > 0
- Méthode abstraite : `attaquer(Personnage cible)`

Puis crée `Guerrier`, `Mage`, `Archer` avec des attaques différentes.

### Exercice 3 : Refactoring
Reprends ton système de formes géométriques. Est-ce que `FormeGeometrique` devrait être une classe abstraite ou une interface ? Pourquoi ?
