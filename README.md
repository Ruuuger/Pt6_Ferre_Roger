# Pt6_Ferre_Roger - App de Lligues de Futbol

## Descripció del Projecte

Aplicació Android que permet navegar per diferents lligues de futbol europees, veure els equips de cada lliga i consultar els detalls de cada equip (títols, estadi i escut).

## Requisits Implementats

### 1.1. Empty Activity ✓
- **MainActivity**: Activity principal amb layout d'imatges de lligues

### 1.2. Cinc ImageView de Lligues ✓
Les lligues implementades són:
- 🇪🇸 **LaLiga** (Espanya) - spain
- 🏴󐁧󐁢󐁥󐁮󐁧󐁿 **Premier League** (Anglaterra) - england
- 🇮🇹 **Serie A** (Itàlia) - italy
- 🇩🇪 **Bundesliga** (Alemanya) - germany
- 🇫🇷 **Ligue 1** (França) - france

### 1.2.1. Click per Obrir Activity ✓
- Cada imatge té un `OnClickListener`
- Obre `TeamsActivity` passant la lliga com a **Extra**
- Comprova connexió a Internet abans d'obrir

### 1.3. Carregar JSON des d'URL ✓
**URL Format**: `https://www.vidalibarraquer.net/android/sports/LLIGA.json`

Exemple:
```
https://www.vidalibarraquer.net/android/sports/spain.json
https://www.vidalibarraquer.net/android/sports/england.json
```

Utilitza:
- `HttpURLConnection` per fer la petició HTTP
- Thread secundari per no bloquejar la UI
- `Gson` per parsejar el JSON

### 1.4. RecyclerView amb Equips ✓
- **RecyclerView** a `TeamsActivity`
- **Adapter** personalitzat (`TeamsAdapter`)
- **ViewHolder** amb:
  - `TextView` per al nom de l'equip
  - `TextView` per al codi de l'equip
- **LinearLayoutManager** vertical
- **CardView** per a cada ítem

### 1.5. Detalls de l'Equip ✓
Al clicar un equip, obre `TeamDetailActivity` que mostra:
- **Escut** de l'equip (carregat amb Glide)
- **Nom** de l'equip
- **Títols** guanyats
- **Estadi** on juga

**URL Format**: `BASE_URL/LLIGA/codi_equip.json`

Exemple:
```
https://www.vidalibarraquer.net/android/sports/spain/fcb.json
https://www.vidalibarraquer.net/android/sports/england/mci.json
```

### 1.6. Control d'Errors ✓
#### Comprovació de Connexió a Internet
```java
private boolean isInternetAvailable() {
    ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
    NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
    return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
}
```

#### Permisos al Manifest
```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

#### Gestió d'Errors
- Comprova Internet abans de cada petició
- Mostra `Toast` amb missatges d'error clars
- Gestió d'excepcions amb try-catch
- Verificació de codi de resposta HTTP (200 OK)
- Validació de dades rebudes (null checks)

### 1.7. Menú de Preferències ✓
- **SettingsActivity** amb `PreferenceFragmentCompat`
- **EditTextPreference** per canviar la URL base
- URLs de prova:
  - **Per defecte**: `https://www.vidalibarraquer.net/android/sports/`
  - **Alternativa**: `https://www.vidalibarraquer.net/android/leagues/`

#### Accés al Menú
- Menú d'opcions a la `MainActivity`
- Opció "Configuració" al menú superior

## Estructura del Projecte

```
app/src/main/
├── java/com/example/pt6_ferre_roger/
│   ├── MainActivity.java              # 1.1, 1.2, 1.2.1
│   ├── TeamsActivity.java             # 1.3, 1.4
│   ├── TeamDetailActivity.java        # 1.5
│   ├── SettingsActivity.java          # 1.7
│   ├── TeamsAdapter.java              # Adapter RecyclerView
│   ├── Team.java                      # Model equip
│   └── TeamDetail.java                # Model detall equip
├── res/
│   ├── layout/
│   │   ├── activity_main.xml          # Layout principal amb ImageViews
│   │   ├── activity_teams.xml         # Layout amb RecyclerView
│   │   ├── activity_team_detail.xml   # Layout detalls equip
│   │   └── item_team.xml              # Item RecyclerView
│   ├── menu/
│   │   └── main_menu.xml              # Menú preferències
│   ├── values/
│   │   ├── strings.xml
│   │   ├── colors.xml
│   │   └── themes.xml
│   └── xml/
│       └── preferences.xml            # Preferències
└── AndroidManifest.xml
```

## Models de Dades

### Team (Llista d'Equips)
```java
public class Team {
    private String name;  // Nom de l'equip
    private String code;  // Codi de l'equip
}
```

### TeamDetail (Detalls de l'Equip)
```java
public class TeamDetail {
    private String name;    // Nom de l'equip
    private String code;    // Codi de l'equip
    private int titles;     // Número de títols
    private String stadium; // Nom de l'estadi
    private String shield;  // URL de l'escut
}
```

## Dependències

```gradle
// AndroidX
implementation 'androidx.appcompat:appcompat:1.6.1'
implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
implementation 'androidx.recyclerview:recyclerview:1.3.2'
implementation 'androidx.cardview:cardview:1.0.0'
implementation 'androidx.preference:preference:1.2.1'

// Material Design
implementation 'com.google.android.material:material:1.11.0'

// Gson (parsejar JSON)
implementation 'com.google.code.gson:gson:2.10.1'

// Glide (carregar imatges)
implementation 'com.github.bumptech.glide:glide:4.16.0'
annotationProcessor 'com.github.bumptech.glide:compiler:4.16.0'
```

## Flux de Navegació

```
MainActivity (Seleccionar Lliga)
    ↓ (click ImageView + Extra "league")
TeamsActivity (Llista d'Equips)
    ↓ (click RecyclerView + Extras "league", "teamCode", "teamName")
TeamDetailActivity (Detalls de l'Equip)
```

## Permisos Necessaris

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

## Compilació i Execució

### Amb Android Studio
1. Obre el projecte amb Android Studio
2. Espera la sincronització de Gradle
3. Executa l'aplicació (Run ▶️)

### Per Terminal
```bash
cd /home/alumnet/AndroidStudioProjects/Pt6_Ferre_Roger
./gradlew clean build
./gradlew installDebug
```

## Configuració Tècnica

- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Compile SDK**: 34
- **Java Version**: 11
- **Gradle**: 8.2

## URLs de Prova

### URL Per Defecte
```
https://www.vidalibarraquer.net/android/sports/
```

### URL Alternativa (per provar canvi de preferències)
```
https://www.vidalibarraquer.net/android/leagues/
```

## Notes Importants

1. **Connexió a Internet**: L'aplicació requereix connexió activa
2. **Permisos**: Cal acceptar els permisos d'Internet
3. **Preferències**: Es poden canviar les URLs base
4. **Imatges**: Els escuts es carreguen amb Glide
5. **Threading**: Les peticions HTTP es fan en thread secundari

## Funcionalitats Extra

✨ **ProgressBar** mentre es carreguen les dades
✨ **Material Design** amb CardView
✨ **Navegació amb ActionBar** (botó enrere)
✨ **Gestió d'errors** completa amb missatges clars
✨ **Glide** per càrrega eficient d'imatges

---

**Projecte completat i llest per usar!** ⚽🏆
