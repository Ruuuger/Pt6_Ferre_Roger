# ✅ PROJECTE PT6_COGNOM_NOM CREAT AMB ÈXIT

## 🎉 Projecte Completat

S'ha creat un **NOU projecte Android** anomenat **Pt6_Ferre_Roger** amb TOTES les funcionalitats sol·licitades.

**Ubicació**: `/home/alumnet/AndroidStudioProjects/Pt6_Ferre_Roger`

---

## 📋 Checklist de Requisits Implementats

### ✅ 1.1. Empty Activity
- **MainActivity.java** creat com activity principal
- Layout amb 5 ImageViews de lligues

### ✅ 1.2. Cinc ImageView de Lligues
- 🇪🇸 Spain (LaLiga)
- 🏴󐁧󐁢󐁥󐁮󐁧󐁿 England (Premier League)
- 🇮🇹 Italy (Serie A)
- 🇩🇪 Germany (Bundesliga)
- 🇫🇷 France (Ligue 1)

### ✅ 1.2.1. Click amb Extra
- Cada imatge obre `TeamsActivity`
- Passa la lliga com a **Extra** en l'Intent
- Comprova Internet abans d'obrir

### ✅ 1.3. Carregar JSON des d'URL
**URL**: `https://www.vidalibarraquer.net/android/sports/LLIGA.json`

Implementació:
- `HttpURLConnection` per peticions HTTP
- Thread secundari per no bloquejar UI
- `Gson` per parsejar JSON automàticament

### ✅ 1.4. RecyclerView amb Equips
- **RecyclerView** a `TeamsActivity`
- **TeamsAdapter** personalitzat
- **ViewHolder** amb TextViews (nom i codi)
- **CardView** per cada equip
- Click listener per obrir detalls

### ✅ 1.5. Detalls de l'Equip
**URL**: `BASE_URL/LLIGA/codi_equip.json`

Mostra:
- 🛡️ **Escut** (carregat amb Glide)
- 📝 **Nom** de l'equip
- 🏆 **Títols** guanyats
- 🏟️ **Estadi** on juga

### ✅ 1.6. Control d'Errors
- ✓ Comprova connexió a Internet amb `ConnectivityManager`
- ✓ Permisos al Manifest (INTERNET, ACCESS_NETWORK_STATE)
- ✓ Try-catch per excepcions
- ✓ Verificació de resposta HTTP (200 OK)
- ✓ Validació de dades (null checks)
- ✓ Missatges Toast informatius

### ✅ 1.7. Menú de Preferències
- **SettingsActivity** amb PreferenceFragment
- **EditTextPreference** per canviar URL base
- URLs de prova:
  - `https://www.vidalibarraquer.net/android/sports/` (per defecte)
  - `https://www.vidalibarraquer.net/android/leagues/` (alternativa)

---

## 📁 Estructura del Projecte Creat

```
Pt6_Ferre_Roger/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/pt6_ferre_roger/
│   │   │   ├── MainActivity.java          ⭐ 1.1, 1.2, 1.2.1
│   │   │   ├── TeamsActivity.java         ⭐ 1.3, 1.4
│   │   │   ├── TeamDetailActivity.java    ⭐ 1.5
│   │   │   ├── SettingsActivity.java      ⭐ 1.7
│   │   │   ├── TeamsAdapter.java          (RecyclerView)
│   │   │   ├── Team.java                  (Model)
│   │   │   └── TeamDetail.java            (Model)
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   ├── activity_main.xml
│   │   │   │   ├── activity_teams.xml
│   │   │   │   ├── activity_team_detail.xml
│   │   │   │   └── item_team.xml
│   │   │   ├── menu/
│   │   │   │   └── main_menu.xml
│   │   │   ├── values/
│   │   │   │   ├── strings.xml
│   │   │   │   ├── colors.xml
│   │   │   │   └── themes.xml
│   │   │   └── xml/
│   │   │       └── preferences.xml
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── README.md                              📖 Documentació completa
└── GUIA_RAPID.md                          ⚡ Guia d'ús ràpida
```

---

## 🚀 COM EXECUTAR EL PROJECTE

### Opció 1: Android Studio (Recomanat)

1. **Obre Android Studio**
2. **File → Open**
3. Selecciona: `/home/alumnet/AndroidStudioProjects/Pt6_Ferre_Roger`
4. Espera la sincronització de Gradle (pot trigar uns minuts)
5. Click **Run ▶️** (Shift+F10)

### Opció 2: Terminal

```bash
cd /home/alumnet/AndroidStudioProjects/Pt6_Ferre_Roger

# Compilar el projecte
./gradlew clean build

# Instal·lar a un dispositiu/emulador
./gradlew installDebug
```

---

## 🎯 FUNCIONALITATS CLAU

### 🌐 Connexió a Internet
```java
private boolean isInternetAvailable() {
    ConnectivityManager cm = (ConnectivityManager) 
        getSystemService(Context.CONNECTIVITY_SERVICE);
    NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
    return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
}
```

### 📡 Petició HTTP + JSON
```java
URL url = new URL(urlString);
HttpURLConnection connection = (HttpURLConnection) url.openConnection();
// ... llegir resposta ...
Gson gson = new Gson();
List<Team> teams = gson.fromJson(response, listType);
```

### 🖼️ Carregar Imatges amb Glide
```java
Glide.with(this)
    .load(imageUrl)
    .placeholder(R.mipmap.ic_launcher)
    .into(imageView);
```

### 📱 RecyclerView
```java
recyclerView.setLayoutManager(new LinearLayoutManager(this));
adapter = new TeamsAdapter(this);
recyclerView.setAdapter(adapter);
```

---

## 📦 DEPENDÈNCIES UTILITZADES

```gradle
// AndroidX & Material Design
implementation 'androidx.appcompat:appcompat:1.6.1'
implementation 'androidx.recyclerview:recyclerview:1.3.2'
implementation 'androidx.cardview:cardview:1.0.0'
implementation 'androidx.preference:preference:1.2.1'
implementation 'com.google.android.material:material:1.11.0'

// Gson (parsejar JSON)
implementation 'com.google.code.gson:gson:2.10.1'

// Glide (carregar imatges)
implementation 'com.github.bumptech.glide:glide:4.16.0'
```

---

## 🔒 PERMISOS NECESSARIS

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

---

## 🧪 URLS PER PROVAR

### Llista d'Equips
```
https://www.vidalibarraquer.net/android/sports/spain.json
https://www.vidalibarraquer.net/android/sports/england.json
https://www.vidalibarraquer.net/android/sports/italy.json
https://www.vidalibarraquer.net/android/sports/germany.json
https://www.vidalibarraquer.net/android/sports/france.json
```

### Detalls d'Equip (exemple)
```
https://www.vidalibarraquer.net/android/sports/spain/fcb.json
https://www.vidalibarraquer.net/android/sports/spain/rma.json
https://www.vidalibarraquer.net/android/sports/england/mci.json
```

### URLs Alternatives (Preferències)
```
URL Per Defecte:   https://www.vidalibarraquer.net/android/sports/
URL Alternativa:   https://www.vidalibarraquer.net/android/leagues/
```

---

## 🎓 CONCEPTES IMPLEMENTATS

✅ **Activities**: MainActivity, TeamsActivity, TeamDetailActivity, SettingsActivity
✅ **RecyclerView + Adapter + ViewHolder**: Llista eficient d'equips
✅ **HTTP Requests**: HttpURLConnection en thread secundari
✅ **JSON Parsing**: Gson per convertir JSON → Objects Java
✅ **Image Loading**: Glide amb caché automàtica
✅ **SharedPreferences**: Guardar configuració persistent
✅ **Intents + Extras**: Passar dades entre Activities
✅ **Material Design**: CardView, ProgressBar, Themes
✅ **Error Handling**: Try-catch, Internet check, validacions
✅ **Threading**: UI Thread vs Background Thread

---

## 📚 DOCUMENTS CREATS

1. **README.md** - Documentació completa del projecte
2. **GUIA_RAPID.md** - Guia d'ús ràpida
3. **RESUM_PROJECTE.md** (aquest fitxer) - Resum executiu

---

## ✨ FUNCIONALITATS EXTRA

🎨 **Material Design** amb CardView i colors personalitzats
⏳ **ProgressBar** mentre es carreguen dades
🔙 **Navegació amb ActionBar** (botó tornar enrere)
🖼️ **Caché d'imatges** amb Glide
📱 **Responsive UI** amb ScrollView
🎯 **Toast informativos** per cada acció

---

## 🎉 EL PROJECTE ESTÀ LLEST!

Tots els requisits de la **Pràctica 6** han estat implementats correctament.

**Següent pas**: Obre el projecte amb Android Studio i prova-ho! ⚽🏆

---

**Data de creació**: 15 de gener de 2026
**Projecte**: Pt6_Ferre_Roger
**Estat**: ✅ COMPLETAT
