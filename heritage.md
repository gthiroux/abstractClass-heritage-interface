# L'Héritage en Java

## 📚 Qu'est-ce que l'héritage ?

L'héritage permet à une classe de **récupérer** les propriétés et méthodes d'une autre classe. C'est comme hériter des traits de tes parents : tu récupères certaines caractéristiques sans avoir à les redéfinir.

### Analogie
Tu as une classe `Vehicule` qui définit ce qu'est un véhicule (roues, moteur, démarrer, etc.). Plutôt que de tout réécrire pour `Voiture`, `Moto`, `Camion`, tu **hérites** de `Vehicule` et tu ajoutes juste ce qui est spécifique à chaque type.

---

## 🎯 Pourquoi utiliser l'héritage ?

### 1. Réutiliser du code
Pas besoin de copier-coller le même code partout.

### 2. Organiser le code
Tu structures ton code de façon logique : du général au spécifique.

### 3. Faciliter la maintenance
Si tu modifies la classe parente, tous les enfants en profitent automatiquement.

### 4. Relation "est-un"
L'héritage exprime une relation **"est-un"** :
- Un `Chien` **est un** `Animal`
- Une `Voiture` **est un** `Vehicule`
- Un `Etudiant` **est une** `Personne`

---

## 📝 Syntaxe de base

### Classe parente (ou super-classe)

```java
public class Animal {
    protected String nom;
    protected int age;
    
    public Animal(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }
    
    public void manger() {
        System.out.println(nom + " mange");
    }
    
    public void dormir() {
        System.out.println(nom + " dort");
    }
    
    public void afficherInfos() {
        System.out.println("Nom: " + nom + ", Age: " + age);
    }
}
```

### Classe enfant (ou sous-classe)

```java
public class Chien extends Animal {
    private String race;
    
    // Constructeur
    public Chien(String nom, int age, String race) {
        super(nom, age);  // Appel du constructeur parent
        this.race = race;
    }
    
    // Méthode spécifique au chien
    public void aboyer() {
        System.out.println(nom + " aboie: Woof!");
    }
    
    // Le chien hérite automatiquement de manger(), dormir(), afficherInfos()
}
```

**Points clés :**
- Mot-clé `extends` pour hériter
- `super(...)` pour appeler le constructeur parent
- Le chien hérite de tous les attributs et méthodes de `Animal`
- Le chien peut ajouter ses propres attributs et méthodes

---

## 🔑 Le mot-clé `super`

`super` permet d'accéder aux éléments de la classe parente.

### 1. Appeler le constructeur parent

```java
public class Chien extends Animal {
    private String race;
    
    public Chien(String nom, int age, String race) {
        super(nom, age);  // ⚠️ DOIT être la première ligne
        this.race = race;
    }
}
```

**Important :** `super(...)` doit **toujours** être la première instruction du constructeur.

### 2. Appeler une méthode du parent

```java
public class Chien extends Animal {
    
    @Override
    public void manger() {
        super.manger();  // Appel de la méthode parent
        System.out.println("Et il remue la queue!");
    }
}
```

### 3. Accéder à un attribut du parent

```java
public class Chien extends Animal {
    
    public void sePresenter() {
        System.out.println("Je m'appelle " + super.nom);  // Accès à l'attribut du parent
    }
}
```

---

## 🔄 Redéfinition de méthodes (@Override)

Tu peux **redéfinir** (override) une méthode héritée pour changer son comportement.

```java
public class Animal {
    public void faireDuBruit() {
        System.out.println("L'animal fait du bruit");
    }
}

public class Chien extends Animal {
    @Override
    public void faireDuBruit() {
        System.out.println("Le chien aboie: Woof!");
    }
}

public class Chat extends Animal {
    @Override
    public void faireDuBruit() {
        System.out.println("Le chat miaule: Miaou!");
    }
}
```

**L'annotation `@Override` :**
- Indique que tu redéfinis une méthode du parent
- Java vérifie que la méthode existe bien dans le parent
- Aide à éviter les erreurs de typo

---

## 🔐 Modificateurs d'accès et héritage

| Modificateur | Accessible dans la classe enfant ? |
|--------------|-----------------------------------|
| `public` | ✅ Oui |
| `protected` | ✅ Oui |
| `private` | ❌ Non (mais existe quand même) |
| *(default)* | ✅ Oui (si même package) |

### Exemple

```java
public class Parent {
    public String attributPublic = "public";
    protected String attributProtected = "protected";
    private String attributPrive = "privé";
    
    public void methodePublique() { }
    protected void methodeProtegee() { }
    private void methodePrivee() { }
}

public class Enfant extends Parent {
    public void test() {
        System.out.println(attributPublic);      // ✅ OK
        System.out.println(attributProtected);   // ✅ OK
        System.out.println(attributPrive);       // ❌ ERREUR
        
        methodePublique();    // ✅ OK
        methodeProtegee();    // ✅ OK
        methodePrivee();      // ❌ ERREUR
    }
}
```

**Conseil :** Utilise `protected` pour les attributs que tu veux rendre accessibles aux classes enfants.

---

## 💡 Exemple complet

```java
// ==================== CLASSE PARENTE ====================
public class Personne {
    protected String nom;
    protected String prenom;
    protected int age;
    
    public Personne(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }
    
    public void sePresenter() {
        System.out.println("Je m'appelle " + prenom + " " + nom + ", j'ai " + age + " ans");
    }
    
    public void anniversaire() {
        age++;
        System.out.println("Joyeux anniversaire ! J'ai maintenant " + age + " ans");
    }
}

// ==================== CLASSE ENFANT 1 ====================
public class Etudiant extends Personne {
    private String ecole;
    private String filiere;
    
    public Etudiant(String nom, String prenom, int age, String ecole, String filiere) {
        super(nom, prenom, age);  // Appel du constructeur parent
        this.ecole = ecole;
        this.filiere = filiere;
    }
    
    // Redéfinition
    @Override
    public void sePresenter() {
        super.sePresenter();  // Appel de la présentation de base
        System.out.println("Je suis étudiant en " + filiere + " à " + ecole);
    }
    
    // Méthode spécifique
    public void etudier() {
        System.out.println(prenom + " étudie pour ses examens");
    }
}

// ==================== CLASSE ENFANT 2 ====================
public class Professeur extends Personne {
    private String matiere;
    private double salaire;
    
    public Professeur(String nom, String prenom, int age, String matiere, double salaire) {
        super(nom, prenom, age);
        this.matiere = matiere;
        this.salaire = salaire;
    }
    
    // Redéfinition
    @Override
    public void sePresenter() {
        super.sePresenter();
        System.out.println("J'enseigne " + matiere);
    }
    
    // Méthode spécifique
    public void enseigner() {
        System.out.println(prenom + " donne un cours de " + matiere);
    }
}

// ==================== UTILISATION ====================
public class Test {
    public static void main(String[] args) {
        Personne p = new Personne("Dupont", "Jean", 30);
        Etudiant e = new Etudiant("Martin", "Sophie", 20, "EPSI", "Développement");
        Professeur prof = new Professeur("Durand", "Pierre", 45, "Java", 3000);
        
        p.sePresenter();
        System.out.println("---");
        
        e.sePresenter();
        e.etudier();
        System.out.println("---");
        
        prof.sePresenter();
        prof.enseigner();
    }
}
```

**Résultat :**
```
Je m'appelle Jean Dupont, j'ai 30 ans
---
Je m'appelle Sophie Martin, j'ai 20 ans
Je suis étudiant en Développement à EPSI
Sophie étudie pour ses examens
---
Je m'appelle Pierre Durand, j'ai 45 ans
J'enseigne Java
Pierre donne un cours de Java
```

---

## 🔗 Polymorphisme avec l'héritage

Tu peux stocker un objet enfant dans une variable de type parent.

```java
// Le type de la variable est Personne
// Mais l'objet réel est un Etudiant
Personne personne = new Etudiant("Martin", "Sophie", 20, "EPSI", "Dev");

// On peut appeler les méthodes de Personne
personne.sePresenter();  // Appelle la version d'Etudiant grâce au polymorphisme

// Mais pas les méthodes spécifiques à Etudiant
// personne.etudier();  // ❌ ERREUR de compilation
```

### Tableau polymorphe

```java
Personne[] personnes = new Personne[3];
personnes[0] = new Personne("Dupont", "Jean", 30);
personnes[1] = new Etudiant("Martin", "Sophie", 20, "EPSI", "Dev");
personnes[2] = new Professeur("Durand", "Pierre", 45, "Java", 3000);

// Chaque objet appelle sa propre version de sePresenter()
for (Personne p : personnes) {
    p.sePresenter();
    System.out.println("---");
}
```

---

## ⚠️ Erreurs courantes

### 1. Oublier d'appeler `super()` dans le constructeur

```java
public class Chien extends Animal {
    private String race;
    
    public Chien(String nom, int age, String race) {
        // ❌ ERREUR : super() manque !
        this.race = race;
    }
}
```

**Solution :** Toujours appeler `super()` en premier.

### 2. Confondre `super` et `this`

```java
// ❌ FAUX
public Chien(String nom, int age, String race) {
    this(nom, age);  // Appelle un autre constructeur de Chien (qui n'existe pas)
}

// ✅ JUSTE
public Chien(String nom, int age, String race) {
    super(nom, age);  // Appelle le constructeur de Animal
}
```

### 3. Essayer d'accéder à des attributs `private` du parent

```java
public class Animal {
    private String nom;  // private !
}

public class Chien extends Animal {
    public void test() {
        System.out.println(nom);  // ❌ ERREUR : nom est private
    }
}
```

**Solution :** Utilise `protected` au lieu de `private` pour les attributs que tu veux partager.

### 4. Oublier `@Override`

```java
// ❌ Risqué (erreur de typo non détectée)
public void faireDubruit() {  // Typo : "bruit" au lieu de "Bruit"
    System.out.println("Woof");
}

// ✅ Mieux (Java détecte l'erreur)
@Override
public void faireDubruit() {  // Java dit : "cette méthode n'existe pas dans le parent"
    System.out.println("Woof");
}
```

---

## 🆚 Héritage vs Interface

| **Héritage** | **Interface** |
|--------------|---------------|
| Relation "est-un" | Relation "peut faire" |
| `extends` | `implements` |
| Une seule classe parente | Plusieurs interfaces possibles |
| Hérite du **code** (méthodes concrètes) | Hérite du **contrat** (méthodes abstraites) |
| Partage d'attributs | Pas d'attributs (sauf constantes) |

### Exemple

```java
// Héritage : relation "est-un"
public class Chien extends Animal { }  // Un Chien EST UN Animal

// Interface : capacité "peut faire"
public class Chien implements Dressable { }  // Un Chien PEUT ÊTRE dressé
```

Tu peux combiner les deux :

```java
public class Chien extends Animal implements Dressable, Comparable {
    // Hérite d'Animal
    // Implémente Dressable et Comparable
}
```

---

## 🎓 Quand utiliser l'héritage ?

### ✅ Utilise l'héritage quand :
- Tu as une vraie relation **"est-un"** (pas juste du code similaire)
- Tu veux **partager du code** entre plusieurs classes
- Tu as une hiérarchie logique (général → spécifique)
- Les classes enfants sont des **spécialisations** de la classe parente

### ❌ N'utilise PAS l'héritage quand :
- Tu veux juste réutiliser du code (utilise la composition)
- Il n'y a pas de relation logique "est-un"
- Tu voudrais hériter de plusieurs classes (utilise des interfaces)
- La relation est "a-un" plutôt que "est-un" (composition)

### Exemple : Mauvais usage

```java
// ❌ MAUVAIS : une Voiture n'EST PAS un Moteur
public class Voiture extends Moteur { }

// ✅ BON : une Voiture A UN Moteur (composition)
public class Voiture {
    private Moteur moteur;
}
```

---

## 🚀 En résumé

| Concept | Explication |
|---------|-------------|
| **Héritage** | Une classe récupère les propriétés et méthodes d'une autre |
| **extends** | Mot-clé pour hériter d'une classe |
| **super** | Accède aux éléments de la classe parente |
| **@Override** | Redéfinit une méthode héritée |
| **protected** | Modificateur pour partager avec les enfants |
| **Polymorphisme** | Un objet enfant peut être stocké dans une variable parent |

---

## 📝 Exercices

### Exercice 1 : Hiérarchie de véhicules
Crée une classe `Vehicule` avec :
- Attributs : `marque`, `modele`, `annee`
- Méthodes : `demarrer()`, `arreter()`, `afficherInfos()`

Puis crée les classes :
- `Voiture` (ajoute `nombrePortes`)
- `Moto` (ajoute `typeMoto` : sport, routière, etc.)
- `Camion` (ajoute `chargeMaximale`)

Chaque classe doit redéfinir `afficherInfos()` pour inclure ses attributs spécifiques.

### Exercice 2 : Système de comptes bancaires
Crée une classe `CompteBancaire` avec :
- Attributs : `numeroCompte`, `solde`, `titulaire`
- Méthodes : `deposer()`, `retirer()`, `afficherSolde()`

Puis crée :
- `CompteEpargne` (ajoute `tauxInteret` et méthode `calculerInterets()`)
- `CompteCourant` (ajoute `decouvertAutorise` et vérifie le découvert dans `retirer()`)

### Exercice 3 : Polymorphisme
Reprends l'exercice précédent et crée un tableau de `CompteBancaire[]` contenant des comptes épargne et courants. Parcours le tableau et affiche le solde de chaque compte.
