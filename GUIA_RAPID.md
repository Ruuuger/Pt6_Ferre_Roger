# GUIA RÀPIDA - Pt6_Ferre_Roger

## ⚡ Inici Ràpid

### 1️⃣ Obrir amb Android Studio
```bash
cd /home/alumnet/AndroidStudioProjects/Pt6_Ferre_Roger
# Obre Android Studio i selecciona aquesta carpeta
```

### 2️⃣ Sincronitzar Gradle
- File → Sync Project with Gradle Files
- Espera que descarregui les dependències

### 3️⃣ Executar l'App
- Click al botó Run ▶️
- Selecciona un emulador o dispositiu físic

## 📱 Com Utilitzar l'App

### Pantalla Principal
1. Veuràs 5 imatges de lligues europees
2. Clica sobre qualsevol lliga (Spain, England, Italy, Germany, France)
3. Si no hi ha Internet, apareixerà un missatge d'error

### Pantalla d'Equips
1. Es carregarà la llista d'equips de la lliga seleccionada
2. Veuràs el nom i codi de cada equip en targetes (Cards)
3. Clica sobre qualsevol equip per veure els detalls

### Pantalla de Detalls
1. Veuràs:
   - Escut de l'equip
   - Nom de l'equip
   - Número de títols guanyats
   - Nom de l'estadi
2. L'escut es carrega automàticament des d'Internet

### Configuració (Menú)
1. A la pantalla principal, clica els 3 punts (⋮) a dalt a la dreta
2. Selecciona "Configuració"
3. Pots canviar la URL base:
   - **Per defecte**: `https://www.vidalibarraquer.net/android/sports/`
   - **Alternativa**: `https://www.vidalibarraquer.net/android/leagues/`

## 🔧 Requisits per Provar

### Connexió a Internet
- ✅ L'app comprova automàticament la connexió
- ❌ Sense Internet apareix un Toast d'error

### Permisos
- Internet: Concedit automàticament (no cal sol·licitar)
- Network State: Per comprovar si hi ha connexió

## 🎯 Funcionalitats Principals

| Requisit | Implementació | Fitxer |
|----------|---------------|--------|
| 1.1 Empty Activity | MainActivity | MainActivity.java |
| 1.2 5 ImageViews | Layout amb imatges | activity_main.xml |
| 1.2.1 Click + Extra | Intent amb "league" | MainActivity.java |
| 1.3 Carregar JSON URL | HttpURLConnection + Gson | TeamsActivity.java |
| 1.4 RecyclerView | Adapter + ViewHolder | TeamsAdapter.java |
| 1.5 Detalls Equip | JSON detall + Glide | TeamDetailActivity.java |
| 1.6 Control Errors | isInternetAvailable() | Totes les Activities |
| 1.7 Preferències | EditTextPreference | SettingsActivity.java |

## 🌐 URLs Utilitzades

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
https://www.vidalibarraquer.net/android/sports/england/mci.json
```

## 🐛 Solució de Problemes

### Error: "No hi ha connexió a Internet"
- Comprova la connexió Wi-Fi o dades mòbils
- Verifica que l'emulador té accés a Internet

### Error: "Error carregant les dades"
- Comprova que la URL és correcta a Configuració
- Verifica que el servidor està disponible
- Comprova que el format del JSON és correcte

### Les imatges no es carreguen
- Glide necessita Internet per carregar imatges
- Comprova la URL de l'escut al JSON

### Gradle no sincronitza
```bash
./gradlew clean
./gradlew build
```

## 📦 Dependències Principals

- **Gson**: Parseja JSON automàticament
- **Glide**: Carrega imatges des d'Internet amb caché
- **RecyclerView**: Llista eficient d'equips
- **Preferences**: Configuració persistent

## 💡 Consells

1. **Usa l'emulador**: Més fàcil de provar
2. **Comprova Internet**: Abans de provar funcionalitats
3. **Canvia URLs**: Prova amb les dues URLs per veure la diferència
4. **Navega enrere**: Usa el botó ← per tornar
5. **Mira els errors**: Els Toast mostren missatges clars

## 🎓 Conceptes Apresos

✓ RecyclerView amb Adapter personalitzat
✓ Peticions HTTP amb HttpURLConnection
✓ Parseig JSON amb Gson
✓ Càrrega d'imatges amb Glide
✓ SharedPreferences per configuració
✓ Threading (UI vs Background)
✓ Material Design amb CardView
✓ Navegació entre Activities amb Intents

---

**Gaudeix programant! 🚀**
