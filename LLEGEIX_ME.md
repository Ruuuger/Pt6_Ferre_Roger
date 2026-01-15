# ✅ PROJECTE PT6_FERRE_ROGER - COMPLETAT

## 📍 Ubicació del Projecte

**Ruta**: `/home/alumnet/AndroidStudioProjects/Pt6_Ferre_Roger`

---

## 📋 Informació del Projecte

- **Nom del projecte**: Pt6_Ferre_Roger
- **Package name**: com.example.pt6_ferre_roger
- **Application ID**: com.example.pt6_ferre_roger
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

---

## 🚀 Com Obrir el Projecte

### Amb Android Studio:
1. Obre **Android Studio**
2. **File → Open**
3. Navega a: `/home/alumnet/AndroidStudioProjects/Pt6_Ferre_Roger`
4. Clica **OK**
5. Espera que Gradle sincronitzi (pot trigar uns minuts)
6. **Run ▶️** per executar

### Des del terminal:
```bash
cd /home/alumnet/AndroidStudioProjects/Pt6_Ferre_Roger
./gradlew clean build
./gradlew installDebug
```

---

## ✅ Requisits Implementats

### 1.1. Empty Activity ✓
- MainActivity amb layout d'imatges de lligues

### 1.2. Cinc ImageView ✓
- 🇪🇸 Spain (LaLiga)
- 🏴󐁧󐁢󐁥󐁮󐁧󐁿 England (Premier League)
- 🇮🇹 Italy (Serie A)
- 🇩🇪 Germany (Bundesliga)
- 🇫🇷 France (Ligue 1)

### 1.2.1. Click amb Extra ✓
- OnClickListener a cada ImageView
- Passa "league" com Extra a TeamsActivity
- Comprova Internet abans d'obrir

### 1.3. Carregar JSON des d'URL ✓
- URL: `https://www.vidalibarraquer.net/android/sports/LLIGA.json`
- HttpURLConnection en thread secundari
- Gson per parsejar JSON

### 1.4. RecyclerView ✓
- TeamsAdapter personalitzat
- CardView per cada equip
- TextViews: nom i codi

### 1.5. Detalls de l'Equip ✓
- URL: `BASE_URL/LLIGA/codi_equip.json`
- Mostra: escut, títols, estadi
- Glide per carregar imatges

### 1.6. Control d'Errors ✓
- Comprova connexió a Internet
- Permisos al Manifest
- Try-catch per excepcions
- Missatges Toast informatius

### 1.7. Menú de Preferències ✓
- SettingsActivity amb PreferenceFragment
- EditTextPreference per URL base
- URLs: sports/ i leagues/

---

## 📁 Estructura del Projecte

```
Pt6_Ferre_Roger/
├── app/src/main/
│   ├── java/com/example/pt6_ferre_roger/
│   │   ├── MainActivity.java
│   │   ├── TeamsActivity.java
│   │   ├── TeamDetailActivity.java
│   │   ├── SettingsActivity.java
│   │   ├── TeamsAdapter.java
│   │   ├── Team.java
│   │   └── TeamDetail.java
│   ├── res/
│   │   ├── layout/
│   │   ├── menu/
│   │   ├── values/
│   │   └── xml/
│   └── AndroidManifest.xml
├── build.gradle.kts
├── settings.gradle.kts
├── README.md
├── GUIA_RAPID.md
└── RESUM_PROJECTE.md
```

---

## 🌐 URLs de Prova

### Llista d'Equips:
```
https://www.vidalibarraquer.net/android/sports/spain.json
https://www.vidalibarraquer.net/android/sports/england.json
https://www.vidalibarraquer.net/android/sports/italy.json
https://www.vidalibarraquer.net/android/sports/germany.json
https://www.vidalibarraquer.net/android/sports/france.json
```

### Detalls d'Equip (exemple):
```
https://www.vidalibarraquer.net/android/sports/spain/fcb.json
https://www.vidalibarraquer.net/android/sports/england/mci.json
```

### URLs Alternatives:
- **Per defecte**: `https://www.vidalibarraquer.net/android/sports/`
- **Alternativa**: `https://www.vidalibarraquer.net/android/leagues/`

---

## 📦 Dependències

```gradle
// AndroidX
implementation 'androidx.appcompat:appcompat:1.6.1'
implementation 'androidx.recyclerview:recyclerview:1.3.2'
implementation 'androidx.preference:preference:1.2.1'

// Material Design
implementation 'com.google.android.material:material:1.11.0'

// Gson (JSON)
implementation 'com.google.code.gson:gson:2.10.1'

// Glide (Imatges)
implementation 'com.github.bumptech.glide:glide:4.16.0'
```

---

## 🎉 El projecte està llest!

Tots els noms han estat actualitzats a **Pt6_Ferre_Roger**.

**Següent pas**: Obre amb Android Studio i executa! ⚽
