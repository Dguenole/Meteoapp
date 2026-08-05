# MeteoApp — Météo des régions du Sénégal

![Android](https://img.shields.io/badge/Android-API%2024%2B-3DDC84?style=flat-square&logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Java-8-007396?style=flat-square&logo=openjdk&logoColor=white)
![Retrofit](https://img.shields.io/badge/Retrofit-2.9.0-48B983?style=flat-square&logo=square&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-KTS-02303A?style=flat-square&logo=gradle&logoColor=white)

Application mobile Android affichant les prévisions météorologiques des régions du Sénégal. L'utilisateur parcourt la liste des régions, en sélectionne une, et consulte les températures et prévisions journalières associées.

---

## Fonctionnalités

- **Liste des régions** — toutes les régions du Sénégal dans un `RecyclerView`
- **Températures en temps réel** — récupérées depuis une API REST distante
- **Prévisions journalières** — détail par jour pour la région sélectionnée
- **Interface Material Design** — CardView, fond dégradé, icônes vectorielles
- **Thème sombre** — ressources `values-night` dédiées
- **Mode paysage** — dimensions adaptées via `values-land`

---

## Technologies

| Technologie | Version | Rôle |
|-------------|---------|------|
| Java | — | Langage principal |
| Android SDK | compileSdk 35 / minSdk 24 | Plateforme cible (Android 7.0+) |
| Retrofit | 2.9.0 | Client HTTP pour l'API REST |
| Gson Converter | 2.9.0 | Désérialisation JSON → objets Java |
| RecyclerView | 1.3.0 | Liste performante des régions |
| CardView | 1.0.0 | Cartes de l'interface |
| Material Components | — | Composants Material Design |
| Navigation Component | — | Navigation entre fragments |
| Gradle Kotlin DSL | — | Build |

---

## Architecture

```
MainActivity
   └── FirstFragment ──────► liste des régions (RecyclerView + RegionsAdapter)
   └── SecondFragment
   
WeatherDetailsActivity ────► détail météo d'une région

ApiClient (Retrofit singleton)
   └── ApiService ─────────► GET /regions
                             GET /temperatures/{regionName}
```

---

## Structure du projet

```
app/src/main/
├── java/sn/ucao/meteoapp/
│   ├── MainActivity.java              # Activité hôte, navigation
│   ├── FirstFragment.java             # Écran liste des régions
│   ├── SecondFragment.java            # Second écran de navigation
│   ├── WeatherDetailsActivity.java    # Écran détail météo
│   ├── RegionsAdapter.java            # Adapter du RecyclerView
│   ├── ApiClient.java                 # Configuration Retrofit (singleton)
│   ├── ApiService.java                # Déclaration des endpoints
│   ├── Region.java                    # Modèle — région
│   ├── RegionsResponse.java           # Réponse API — liste de régions
│   ├── WeatherData.java               # Modèle — données météo
│   ├── DailyWeather.java              # Modèle — prévision journalière
│   └── WeatherResponse.java           # Réponse API — météo
└── res/
    ├── layout/                        # activity_main, item_region, activity_weather_details…
    ├── drawable/                      # icônes vectorielles, dégradé de fond
    ├── navigation/nav_graph.xml       # Graphe de navigation
    ├── values-night/                  # Thème sombre
    └── values-land/                   # Dimensions en mode paysage
```

---

## API consommée

**Base URL** : `https://ucao.openumeric.com/api/`

| Méthode | Endpoint | Description | Modèle de réponse |
|---------|----------|-------------|-------------------|
| `GET` | `/regions` | Liste des régions du Sénégal | `RegionsResponse` |
| `GET` | `/temperatures/{regionName}` | Météo d'une région donnée | `WeatherResponse` |

L'URL de base est définie dans [`ApiClient.java`](app/src/main/java/sn/ucao/meteoapp/ApiClient.java). Pour pointer vers une API locale :

| Contexte | URL à utiliser |
|----------|----------------|
| Émulateur Android → localhost du PC | `http://10.0.2.2:8000/api/` |
| Téléphone physique sur le même réseau | `http://<IP-locale-du-PC>:8000/api/` |

> Ne pas oublier le `/` final. En HTTP non chiffré, penser à autoriser le trafic clair (`android:usesCleartextTraffic="true"` ou une `network-security-config`).

---

## Installation

**Prérequis** : Android Studio (Ladybug ou plus récent), JDK 17, SDK Android 35.

```bash
# Cloner le dépôt
git clone https://github.com/Dguenole/Meteoapp.git
```

1. Ouvrir le dossier dans **Android Studio**
2. Laisser Gradle synchroniser les dépendances
3. Lancer sur un émulateur ou un appareil physique (Android 7.0 / API 24 minimum)

Ou en ligne de commande :

```bash
./gradlew assembleDebug     # génère app/build/outputs/apk/debug/app-debug.apk
./gradlew installDebug      # installe sur l'appareil connecté
```

---

## Configuration

| Paramètre | Valeur |
|-----------|--------|
| `applicationId` | `sn.ucao.meteoapp` |
| `minSdk` | 24 (Android 7.0 Nougat) |
| `targetSdk` / `compileSdk` | 35 |
| `versionName` | 1.0 |

---

## Pistes d'amélioration

- [ ] Gestion des erreurs réseau (hors ligne, timeout) avec message utilisateur
- [ ] Cache local des données (Room) pour un fonctionnement hors connexion
- [ ] Indicateur de chargement pendant les appels API
- [ ] Géolocalisation pour détecter automatiquement la région
- [ ] Migration de l'URL de base vers `BuildConfig` plutôt qu'en dur
- [ ] Widget écran d'accueil

---

## Auteur

**Dguenole** — [github.com/Dguenole](https://github.com/Dguenole)
