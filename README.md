# LAB 22 - Développement Android avec JNI

## Description

Ce projet est une application Android développée en Java avec une couche native C++ grâce à JNI, Java Native Interface.

Il a été réalisé dans le cadre du cours **Programmation Mobile : Android avec Java**.

L’objectif du laboratoire est de construire une application nommée **JNIDemo** capable de communiquer avec du code natif C++ depuis une activité Android Java.

L’application appelle plusieurs fonctions natives, envoie des paramètres Java vers C++, récupère des résultats calculés côté natif, puis affiche ces résultats dans une interface Android simple.

Ce lab permet aussi de comprendre pourquoi JNI est encore utilisé dans certaines applications modernes, notamment pour :

* le calcul intensif ;
* la réutilisation de bibliothèques C ou C++ existantes ;
* l’encapsulation d’algorithmes sensibles ;
* le traitement temps réel ;
* l’ajout de couches de résistance au reverse engineering.

JNI est une passerelle puissante, mais elle doit être utilisée avec méthode. L’objectif est donc de garder une API native claire, simple et bien organisée.

## Objectifs du laboratoire

Ce lab permet de mettre en pratique les notions suivantes :

* Créer un projet Android avec support C++ ;
* Comprendre le rôle du NDK, de CMake et de JNI ;
* Déclarer des méthodes natives côté Java ;
* Implémenter des fonctions natives côté C++ ;
* Charger une bibliothèque native avec `System.loadLibrary` ;
* Manipuler des types simples entre Java et C++ ;
* Manipuler une chaîne `String` entre Java et C++ ;
* Manipuler un tableau `int[]` entre Java et C++ ;
* Retourner des résultats natifs vers l’interface Android ;
* Lire les logs natifs dans Logcat ;
* Comprendre les erreurs fréquentes comme `UnsatisfiedLinkError` ;
* Structurer proprement un mini-projet JNI.

## Fonctionnalités réalisées

L’application réalise quatre démonstrations principales :

* Appel d’une fonction native simple `helloFromJNI()` ;
* Calcul natif d’un factoriel avec contrôle d’erreur ;
* Inversion d’une chaîne de caractères envoyée depuis Java ;
* Calcul de la somme d’un tableau `int[]` envoyé au natif.

L’application permet aussi de relancer les tests JNI depuis un bouton.

## Technologies utilisées

* Java
* Android Studio
* Android SDK
* Android NDK
* C++
* JNI
* CMake
* LLDB
* AppCompat
* Material Components
* ConstraintLayout
* Logcat

## Structure du projet

```
JNIDemo/
│
├── settings.gradle.kts
├── build.gradle.kts
├── gradle/
│   └── libs.versions.toml
│
├── app/
│   ├── build.gradle.kts
│   │
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           │
│           ├── java/
│           │   └── com/
│           │       └── example/
│           │           └── jnidemo/
│           │               └── MainActivity.java
│           │
│           ├── cpp/
│           │   ├── CMakeLists.txt
│           │   └── native-lib.cpp
│           │
│           └── res/
│               ├── layout/
│               │   └── activity_main.xml
│               │
│               └── values/
│                   ├── strings.xml
│                   └── themes.xml
│
├── README.md
└── .gitignore
```

## Architecture logique

Le flux logique de l’application est le suivant :

```
MainActivity.java
        |
        | appelle une méthode native
        v
System.loadLibrary("native-lib")
        |
        | charge la bibliothèque native
        v
libnative-lib.so
        |
        | exécute le code C++
        v
native-lib.cpp
        |
        | retourne un résultat à Java
        v
MainActivity.java
        |
        | affiche le résultat
        v
Interface Android
```

## Package utilisé

Le package principal du projet est :

```
com.example.jnidemo
```

Ce package est très important, car les noms des fonctions JNI dépendent directement du package Java, du nom de la classe et du nom de la méthode native.

Par exemple, la méthode Java suivante :

```
public native String helloFromJNI();
```

correspond à la fonction C++ suivante :

```
Java_com_example_jnidemo_MainActivity_helloFromJNI
```

Si le package change, les noms des fonctions natives doivent aussi changer. Pour éviter les erreurs JNI, le package doit rester :

```
com.example.jnidemo
```

## Description des fichiers principaux

### MainActivity.java

`MainActivity.java` est l’activité principale de l’application.

Elle contient les déclarations des méthodes natives :

```
public native String helloFromJNI();

public native int factorial(int n);

public native String reverseString(String text);

public native int sumArray(int[] values);
```

Elle charge la bibliothèque native avec :

```
static {
    System.loadLibrary("native-lib");
}
```

Elle appelle ensuite les fonctions natives et affiche les résultats dans plusieurs `TextView`.

Elle contient aussi un bouton permettant de relancer les tests JNI.

### native-lib.cpp

`native-lib.cpp` contient le code natif C++.

Il contient les fonctions suivantes :

* `helloFromJNI()` ;
* `factorial(int n)` ;
* `reverseString(String text)` ;
* `sumArray(int[] values)`.

Ce fichier représente la partie native de l’application. Il reçoit les appels Java via JNI, exécute les traitements C++, puis retourne les résultats à Java.

### CMakeLists.txt

`CMakeLists.txt` est le fichier de configuration CMake.

Il permet de compiler le code C++ en bibliothèque native partagée.

La bibliothèque générée est :

```
libnative-lib.so
```

Le fichier permet aussi de lier la bibliothèque native avec la bibliothèque Android `log`, utilisée pour écrire des messages natifs dans Logcat.

### activity_main.xml

`activity_main.xml` définit l’interface graphique de l’application.

L’interface contient :

* un titre du laboratoire ;
* un sous-titre ;
* une zone pour le résultat `helloFromJNI()` ;
* une zone pour le résultat du factoriel ;
* une zone pour le résultat de l’inversion de chaîne ;
* une zone pour le résultat de la somme du tableau ;
* un bouton pour relancer les tests JNI.

### strings.xml

`strings.xml` contient les textes principaux utilisés par l’application.

Cela permet d’éviter d’écrire tous les textes directement dans le layout XML.

### themes.xml

`themes.xml` définit le thème visuel de l’application.

Le projet utilise un thème basé sur :

```
Theme.MaterialComponents.DayNight.NoActionBar
```

## Méthodes natives utilisées

### helloFromJNI()

Cette méthode retourne une chaîne de caractères depuis C++ vers Java.

Résultat attendu :

```
Hello from C++ via JNI !
```

Elle permet de valider que :

* la bibliothèque native est bien chargée ;
* JNI fonctionne correctement ;
* Java peut recevoir une chaîne créée côté C++.

### factorial(int n)

Cette méthode reçoit un entier depuis Java, calcule son factoriel côté C++, puis retourne le résultat.

Exemple utilisé dans l’application :

```
factorial(10)
```

Résultat attendu :

```
3628800
```

La méthode gère aussi certains cas d’erreur :

```
-1 : valeur négative
-2 : dépassement de capacité int
```

### reverseString(String text)

Cette méthode reçoit une chaîne Java, la convertit côté C++, l’inverse, puis retourne la chaîne inversée vers Java.

Texte envoyé :

```
JNI is powerful!
```

Résultat attendu :

```
!lufrewop si INJ
```

Cette méthode montre comment manipuler une `String` Java depuis le natif.

Elle utilise notamment :

```
GetStringUTFChars
ReleaseStringUTFChars
NewStringUTF
```

### sumArray(int[] values)

Cette méthode reçoit un tableau d’entiers Java, accède à ses éléments côté C++, calcule la somme, puis retourne le résultat.

Tableau envoyé :

```
10, 20, 30, 40, 50
```

Résultat attendu :

```
150
```

Cette méthode montre comment manipuler un tableau Java depuis C++.

Elle utilise notamment :

```
GetArrayLength
GetIntArrayElements
ReleaseIntArrayElements
```

## Code natif principal

Le fichier `native-lib.cpp` contient le code C++ suivant :

```
#include <jni.h>
#include <string>
#include <algorithm>
#include <climits>
#include <android/log.h>

#define LOG_TAG "JNI_DEMO"

#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, LOG_TAG, __VA_ARGS__)
#define LOGE(...) __android_log_print(ANDROID_LOG_ERROR, LOG_TAG, __VA_ARGS__)

extern "C"
JNIEXPORT jstring JNICALL
Java_com_example_jnidemo_MainActivity_helloFromJNI(
        JNIEnv *env,
        jobject thiz) {

    LOGI("Appel de helloFromJNI depuis le natif");

    return env->NewStringUTF("Hello from C++ via JNI !");
}

extern "C"
JNIEXPORT jint JNICALL
Java_com_example_jnidemo_MainActivity_factorial(
        JNIEnv *env,
        jobject thiz,
        jint n) {

    if (n < 0) {
        LOGE("Erreur : n negatif");
        return -1;
    }

    long long fact = 1;

    for (int i = 1; i <= n; i++) {
        fact *= i;

        if (fact > INT_MAX) {
            LOGE("Overflow detecte pour n=%d", n);
            return -2;
        }
    }

    LOGI("Factoriel de %d calcule en natif = %lld", n, fact);

    return static_cast<jint>(fact);
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_example_jnidemo_MainActivity_reverseString(
        JNIEnv *env,
        jobject thiz,
        jstring javaString) {

    if (javaString == nullptr) {
        LOGE("Chaine nulle recue");
        return env->NewStringUTF("Erreur : chaine nulle");
    }

    const char *chars = env->GetStringUTFChars(javaString, nullptr);

    if (chars == nullptr) {
        LOGE("Impossible de lire la chaine Java");
        return env->NewStringUTF("Erreur JNI");
    }

    std::string text(chars);

    env->ReleaseStringUTFChars(javaString, chars);

    std::reverse(text.begin(), text.end());

    LOGI("String inversee = %s", text.c_str());

    return env->NewStringUTF(text.c_str());
}

extern "C"
JNIEXPORT jint JNICALL
Java_com_example_jnidemo_MainActivity_sumArray(
        JNIEnv *env,
        jobject thiz,
        jintArray array) {

    if (array == nullptr) {
        LOGE("Tableau nul");
        return -1;
    }

    jsize length = env->GetArrayLength(array);

    jint *elements = env->GetIntArrayElements(array, nullptr);

    if (elements == nullptr) {
        LOGE("Impossible d'acceder aux elements du tableau");
        return -2;
    }

    long long sum = 0;

    for (jsize i = 0; i < length; i++) {
        sum += elements[i];
    }

    env->ReleaseIntArrayElements(array, elements, 0);

    if (sum > INT_MAX) {
        LOGE("Overflow sur la somme");
        return -3;
    }

    LOGI("Somme du tableau = %lld", sum);

    return static_cast<jint>(sum);
}
```

## Code Java principal

Le fichier `MainActivity.java` contient la logique Java de l’application.

Il déclare les méthodes natives, charge la bibliothèque `native-lib`, appelle les fonctions JNI, puis affiche les résultats dans l’interface.

Les méthodes natives déclarées sont :

```
public native String helloFromJNI();

public native int factorial(int n);

public native String reverseString(String text);

public native int sumArray(int[] values);
```

Le chargement de la bibliothèque se fait avec :

```
static {
    System.loadLibrary("native-lib");
}
```

Le nom passé à `loadLibrary` doit être :

```
native-lib
```

Il ne faut pas écrire :

```
libnative-lib.so
```

Android ajoute automatiquement le préfixe `lib` et le suffixe `.so`.

## Configuration CMake

Le fichier `CMakeLists.txt` utilisé est :

```
cmake_minimum_required(VERSION 3.22.1)

project("jnidemo")

add_library(
        native-lib
        SHARED
        native-lib.cpp
)

find_library(
        log-lib
        log
)

target_link_libraries(
        native-lib
        ${log-lib}
)
```

### Explication

L’instruction suivante crée la bibliothèque native :

```
add_library(
        native-lib
        SHARED
        native-lib.cpp
)
```

La bibliothèque générée devient :

```
libnative-lib.so
```

L’instruction suivante récupère la bibliothèque Android `log` :

```
find_library(
        log-lib
        log
)
```

L’instruction suivante lie `native-lib` avec `log` :

```
target_link_libraries(
        native-lib
        ${log-lib}
)
```

Cela permet d’utiliser :

```
__android_log_print(...)
```

## Dépendances principales

Dans le fichier `build.gradle.kts` du module `app`, les dépendances principales sont :

```
implementation(libs.appcompat)
implementation(libs.material)
implementation(libs.constraintlayout)
```

SQLite ou Internet ne sont pas nécessaires pour ce lab.

Le projet utilise aussi la configuration native suivante :

```
externalNativeBuild {
    cmake {
        path = file("src/main/cpp/CMakeLists.txt")
        version = "3.22.1"
    }
}
```

## Prérequis d’exécution

Pour exécuter ce projet, il faut :

* Android Studio installé ;
* JDK configuré ;
* Android SDK installé ;
* NDK installé ;
* CMake installé ;
* LLDB installé ;
* Gradle synchronisé correctement ;
* un émulateur Android ou un appareil Android.

## Installation des composants natifs

Dans Android Studio :

```
Tools > SDK Manager > SDK Tools
```

Cocher :

```
NDK
CMake
LLDB
```

Puis cliquer sur :

```
Apply
```

## Exécution du projet

1. Cloner le dépôt GitHub :

   ```
    git clone https://github.com/wiiam8/JNIDemo.git
   ```

2. Ouvrir le projet dans Android Studio.

3. Vérifier que le package est :

   ```
    com.example.jnidemo
   ```

4. Synchroniser Gradle :

   ```
    Sync Project with Gradle Files
   ```

5. Compiler le projet :

   ```
    Build > Make Project
   ```

6. Lancer l’application sur un émulateur ou un appareil Android.

7. Observer les résultats affichés dans l’interface.

8. Ouvrir Logcat et filtrer avec :

   ```
    JNI_DEMO
   ```

## Résultat attendu dans l’application

En exécution normale, l’application doit afficher :

```
Hello from C++ via JNI !

Factoriel de 10 = 3628800

Texte original : JNI is powerful!
Texte inverse : !lufrewop si INJ

Tableau : 10, 20, 30, 40, 50
Somme du tableau = 150
```

## Résultat attendu dans Logcat

Filtrer Logcat avec :

```
JNI_DEMO
```

Logs attendus :

```
Appel de helloFromJNI depuis le natif
Factoriel de 10 calcule en natif = 3628800
String inversee = !lufrewop si INJ
Somme du tableau = 150
```

## Tests recommandés

### Test 1 : helloFromJNI

Méthode appelée :

```
helloFromJNI()
```

Résultat attendu :

```
Hello from C++ via JNI !
```

### Test 2 : factoriel normal

Méthode appelée :

```
factorial(10)
```

Résultat attendu :

```
3628800
```

### Test 3 : factoriel négatif

Méthode à tester :

```
factorial(-5)
```

Résultat attendu :

```
-1
```

Signification :

```
Valeur négative non acceptée
```

### Test 4 : dépassement de capacité

Méthode à tester :

```
factorial(20)
```

Résultat attendu :

```
-2
```

Signification :

```
Overflow détecté
```

### Test 5 : inversion de chaîne

Méthode appelée :

```
reverseString("JNI is powerful!")
```

Résultat attendu :

```
!lufrewop si INJ
```

### Test 6 : chaîne vide

Méthode à tester :

```
reverseString("")
```

Résultat attendu :

```
chaîne vide
```

### Test 7 : somme du tableau

Méthode appelée :

```
sumArray(new int[]{10, 20, 30, 40, 50})
```

Résultat attendu :

```
150
```

### Test 8 : tableau vide

Méthode à tester :

```
sumArray(new int[]{})
```

Résultat attendu :

```
0
```

## Points importants sur JNI

JNI dépend fortement :

* du package Java ;
* du nom de la classe Java ;
* du nom de la méthode native ;
* des types des paramètres ;
* du type de retour.

Par exemple :

```
package com.example.jnidemo;

public native String helloFromJNI();
```

doit correspondre à :

```
Java_com_example_jnidemo_MainActivity_helloFromJNI
```

Si un seul élément change, l’application peut générer une erreur `UnsatisfiedLinkError`.

## Règles importantes

### Règle 1 : garder le package stable

Le package doit rester :

```
com.example.jnidemo
```

### Règle 2 : garder le nom de la bibliothèque stable

La bibliothèque s’appelle :

```
native-lib
```

Elle est chargée avec :

```
System.loadLibrary("native-lib");
```

### Règle 3 : toujours libérer les ressources JNI

Si le code utilise :

```
GetStringUTFChars
```

il doit ensuite appeler :

```
ReleaseStringUTFChars
```

Si le code utilise :

```
GetIntArrayElements
```

il doit ensuite appeler :

```
ReleaseIntArrayElements
```

### Règle 4 : limiter les appels Java vers natif

JNI est utile, mais il ne faut pas multiplier les petits appels inutiles. Il vaut mieux créer quelques fonctions natives claires et utiles.

## Erreurs fréquentes et solutions

### Erreur : UnsatisfiedLinkError

Cause possible :

* le nom de la fonction JNI ne correspond pas au package ;
* le nom de la bibliothèque est incorrect ;
* `System.loadLibrary("native-lib")` manque ;
* la bibliothèque `.so` n’a pas été générée.

Solution :

Vérifier que le package est :

```
com.example.jnidemo
```

Vérifier que les fonctions C++ commencent par :

```
Java_com_example_jnidemo_MainActivity_
```

Vérifier que le chargement est présent :

```
static {
    System.loadLibrary("native-lib");
}
```

### Erreur : CMakeLists.txt not found

Cause possible :

* le fichier `CMakeLists.txt` n’est pas dans le bon dossier ;
* le chemin Gradle est incorrect.

Solution :

Vérifier le chemin :

```
app/src/main/cpp/CMakeLists.txt
```

Vérifier dans `build.gradle.kts` :

```
externalNativeBuild {
    cmake {
        path = file("src/main/cpp/CMakeLists.txt")
    }
}
```

### Erreur : NDK not configured

Cause possible :

* NDK non installé ;
* CMake non installé.

Solution :

Installer les outils depuis :

```
Tools > SDK Manager > SDK Tools
```

Puis cocher :

```
NDK
CMake
LLDB
```

### Erreur de compilation C++

Cause possible :

* oubli de `#include <algorithm>` ;
* oubli de `#include <climits>` ;
* faute de syntaxe C++ ;
* mauvaise version CMake.

Solution :

Vérifier les imports dans `native-lib.cpp` :

```
#include <jni.h>
#include <string>
#include <algorithm>
#include <climits>
#include <android/log.h>
```

### Aucun log JNI_DEMO n’apparaît

Vérifier :

* que l’application est lancée ;
* que les méthodes natives sont bien appelées ;
* que Logcat filtre le bon tag ;
* que le tag utilisé est bien :

  ```
    JNI_DEMO
  ```

### Résultat incorrect pour la chaîne inversée

Texte original :

```
JNI is powerful!
```

Résultat attendu :

```
!lufrewop si INJ
```

L’inversion respecte tous les caractères, y compris les espaces et le point d’exclamation.

## Captures recommandées

Pour documenter le laboratoire, il est recommandé d’ajouter des captures montrant :

* l’interface principale de l’application ;
* le résultat de `helloFromJNI()` ;
* le résultat du factoriel ;
* le résultat de l’inversion de chaîne ;
* le résultat de la somme du tableau ;
* Logcat filtré avec `JNI_DEMO` ;
* le fichier `native-lib.cpp` ;
* le fichier `CMakeLists.txt` ;
* la structure du dossier `cpp`.



## Pourquoi JNI est utile

JNI peut être utile dans plusieurs cas :

### Calcul intensif

Certains traitements peuvent être plus adaptés au C++ :

* traitement d’image ;
* calcul scientifique ;
* chiffrement ;
* moteur de jeu ;
* traitement audio ou vidéo.

### Réutilisation de bibliothèques existantes

JNI permet d’intégrer des bibliothèques déjà écrites en C ou C++.

Exemples :

* OpenCV ;
* bibliothèques audio ;
* bibliothèques cryptographiques ;
* moteurs de rendu.

### Encapsulation d’une logique sensible

Le code natif reste analysable, mais il est souvent plus difficile à lire qu’un bytecode Java classique.

Cela peut être utile pour déplacer certaines parties sensibles hors de la couche Java.

### Interaction bas niveau

Le NDK permet d’accéder à certaines API natives Android et à des traitements proches du système.

## Limites de JNI

JNI est puissant, mais il ajoute aussi de la complexité.

Ses limites principales sont :

* erreurs de signature fréquentes ;
* debugging plus complexe ;
* risque de crash natif ;
* gestion manuelle de certaines ressources ;
* coût des transitions Java vers natif ;
* maintenance plus difficile ;
* dépendance aux ABI Android.

Il faut donc utiliser JNI quand il apporte une vraie valeur.

## Bonnes pratiques retenues

Ce projet applique plusieurs bonnes pratiques :

* garder une API JNI simple ;
* limiter le nombre de méthodes natives ;
* libérer les ressources JNI après usage ;
* utiliser Logcat pour diagnostiquer le code natif ;
* garder les signatures JNI cohérentes avec le package ;
* vérifier les erreurs possibles ;
* éviter les traitements natifs inutiles ;
* séparer proprement Java, C++ et CMake ;
* garder le projet facile à tester.

## Bilan pédagogique

Ce laboratoire permet de comprendre la base du développement Android avec JNI.

Il montre comment une application Java peut appeler du code C++, transmettre des paramètres, recevoir des résultats et afficher ces résultats dans une interface Android.

Les notions principales abordées sont :

* JNI ;
* NDK ;
* CMake ;
* bibliothèque native `.so` ;
* `System.loadLibrary` ;
* fonctions natives Java ;
* types JNI ;
* `jstring` ;
* `jint` ;
* `jintArray` ;
* `JNIEnv` ;
* Logcat natif ;
* gestion d’erreur ;
* communication Java vers C++.

## Extensions possibles

Ce projet peut être amélioré avec :

* une multiplication matricielle native ;
* un mini benchmark Java vs C++ ;
* une fonction native de chiffrement ;
* une fonction native de validation d’entrée ;
* un traitement d’image avec OpenCV ;
* une protection anti-debug native ;
* une détection d’environnement suspect ;
* une interface plus interactive avec des champs de saisie.



## Lab

LAB 22 : Développement Android avec JNI
