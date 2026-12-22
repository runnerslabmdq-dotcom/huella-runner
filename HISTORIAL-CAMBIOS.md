# Historial de cambios — Huella Runner

Este archivo es un registro de todo lo que se fue arreglando o cambiando en
cada archivo del proyecto. **Antes de pedir un arreglo, fijate acá si ya
está hecho** — así no le pedimos a Claude que revise dos veces lo mismo.

Cada archivo `.gs` y `.html` tiene además su propio encabezado con fecha y
hora de la última actualización, para que sepas si lo que tenés pegado en
el GAS es la versión más nueva.

> Se actualiza cada vez que se mergea un cambio a GitHub.

---

## 22/12/2026 10:24 — Nuevo: widget de pasos para Android

El fundador pidió un widget 2x1, con fondo transparente, que muestre los
pasos del día y se reinicie solo. Va en una carpeta aparte: no toca Huella
Runner ni Profe-Runner, y **no se copia al GAS** (es una app Android).

- **`widget-pasos/`** (nueva): mini app "Pasos" (Android 10 o más).
  - Los pasos los cuenta Google Play Services con el sensor del celu, sin
    cuenta ni Google Fit. No se guardan ni se mandan a ningún servidor.
  - El widget muestra el número y una barra hacia la meta de 8.000. Se
    refresca cada 30 minutos aprox., al tocarlo, y al cambiar el día.
  - Se compila con `gradle assembleRelease` (el instalador no se sube al
    repo). Está firmada con una clave de prueba: para pasar a una versión
    nueva puede hacer falta desinstalar la anterior.

---

## 27/10/2026 13:20 — Profe-Runner: primera pantalla real (Panel del profe)

El fundador confirmó que `estebandragotto@gmail.com` es el profe
piloto y pidió arrancar la construcción, con el mismo flujo de
siempre (commit → PR → merge a `main` → avisar para copiar al GAS).

- **`gas-profe-runner/codigo.gs`**:
  - `PROFE_EMAILS` / `_esEmailProfe()`: mismo criterio que
    `ADMIN_EMAILS` de `admin.gs`, por ahora un solo email hardcodeado.
  - `loginUser()` ahora devuelve también `esProfe`.
  - Nuevas `getPanelProfeData()`, `crearRutina()`, `asignarPlan()` —
    traen runners + biblioteca de rutinas, guardan una rutina nueva, y
    asignan una rutina de la biblioteca a una fecha para un runner
    puntual o para todos.
  - `configurarHojasProfeRunner()` corregida: ya no crea su propia
    versión de la pestaña `Usuarios` (quedaba con columnas distintas
    a `USERS_HEADERS`, que el resto del código ya sabe auto-crear
    bien) — ahora solo toca las 3 pestañas realmente nuevas.
- **`gas-profe-runner/index.html`**: nueva vista `view-profe-panel` —
  el profe entra ahí en vez de al dashboard de zapatillas. Primera
  versión: lista de runners, biblioteca de rutinas (con formulario
  para crear una nueva) y un formulario para asignar una rutina a una
  fecha/runner. Todo texto, sin fotos, reusando los mismos estilos de
  `.card`/`.form-group` que ya existen.
- **Todavía no existe** el lado del runner ("Hoy" / "Mi semana") — lo
  que el profe asigna acá no lo ve nadie del otro lado todavía. Es el
  siguiente paso acordado.

---

## 26/10/2026 12:56 — Profe-Runner: conectado a la Sheet real

El fundador creó la Sheet nueva ("Profe Huella Runner") y pasó su link.

- **`gas-profe-runner/codigo.gs`**: `SHEET_ID` pasa del placeholder a
  apuntar de verdad a esa Sheet (`1ifKbVcTqHMQokJdBlv0p6L-mny8WgKnPEPSjpB1J1Y8`).
  Falta un solo paso antes de poder usar la app: correr una vez
  `configurarHojasProfeRunner()` desde el editor de Apps Script nuevo
  (ver instrucciones de copiado que se le pasaron por chat).

---

## 26/10/2026 12:22 — Nuevo proyecto "Profe-Runner": copia base

El fundador decidió dejar de lado Huella Runner como app de zapatillas
(2385 seguidores en IG, 30 registrados, casi sin movimiento hace un mes)
y arrancar un proyecto distinto sobre la misma base técnica: una app
para que un profe de running le arme el plan de entrenamiento a sus
runners (en vez de un grupo de WhatsApp), y el runner cargue km, ritmo,
sensaciones y molestias. Se charló el diseño completo antes de tocar
nada (biblioteca de rutinas + calendario de asignación + panel de
control del profe, un solo profe piloto para arrancar, selector de
botones en vez de chat real).

- **Carpeta nueva `gas-profe-runner/`** (al lado de `gas/`, que sigue
  intacta): copia exacta de los 4 archivos de producción
  (`index.html`, `codigo.gs`, `admin.gs`, `admin.html`), tal cual
  estaban el día de la copia — es el punto de partida, todavía no
  tiene ninguna pantalla de profe/runner construida.
- **`gas-profe-runner/codigo.gs`**:
  - `SHEET_ID` se deja en un placeholder que tira error a propósito
    (`PEGAR_AQUI_ID_SHEET_NUEVA`) — así es imposible que este proyecto
    escriba por accidente en la Sheet real de Huella Runner.
  - Nueva función `configurarHojasProfeRunner()`: se corre UNA vez a
    mano desde el editor de Apps Script (después de pegar el ID de una
    Sheet nueva y vacía) y crea solas las pestañas que van a hacer
    falta — `Usuarios` (con el campo nuevo `Rol`), `Biblioteca_Rutinas`,
    `Plan_Asignado` y `Registros_Runner` — con sus columnas. Se puede
    correr de nuevo sin miedo, no duplica pestañas que ya existan.
- Es un proyecto nuevo de Apps Script separado (link propio) — es el
  fundador quien crea ese proyecto, pega estos archivos y lo deploya,
  igual que se hace con Huella Runner hoy.

---

## 14/10/2026 11:11 — PRUEBA Ranerz Club: todos los botones principales en rosa

El fundador mandó capturas de los botones "Guardar Puntuación",
"Guardar" (del Chequeo de desgaste) e "Iniciar Sesión" y preguntó si
también podían pasar a rosa pastel. Como los tres son en realidad el
mismo botón reutilizado en toda la app (clase `.btn-primary`: Iniciar
Sesión, Crear Cuenta, Añadir a Mis Zapas, Guardar Entrenamiento,
Guardar Puntuación, Guardar del Chequeo, Guardar Perfil, etc.), se le
avisó que el cambio los iba a afectar a todos, no solo a esos 3 — eligió
que sí, todos.

- **`gas/index.html`**:
  - `:root.tema-ranerz .btn-primary` pasa su fondo de degradé mostaza
    (`--amarillo-top/--amarillo/--amarillo-dark`) a un degradé rosa
    pastel de 3 tonos (`#F3C4DE` → `--rosa-ranerz` → `#C96FA0`), mismo
    patrón que el amarillo original.
  - Solo afecta la cuenta de prueba `estebandragotto@gmail.com` — el
    resto de usuarios sigue viendo el amarillo de siempre.

---

## 14/10/2026 10:17 — PRUEBA Ranerz Club: botones y título en rosa + blanco

El fundador vio el resultado del cambio anterior (amarillo pastel + rosa
en íconos y borde del carrusel) y pidió llevar ese mismo "rosa chicle +
blanco" a dos lugares más que todavía quedaban en dorado/amarillo. Se
charló primero (2 opciones) y se eligió la más conservadora: quedarse en
la misma familia de rosa pastel ya definida, sin sumar un tercer color.

- **`gas/index.html`**:
  - Los botones "⚡ Sumar Km" y "📋 Historial" de la tarjeta activa pasan
    su reborde de dorado/gris apagado a `--rosa-ranerz` (el mismo rosa
    pastel del borde del carrusel), y el texto a blanco puro.
  - En el título "Tus zapatillas activas", la palabra "zapatillas" pasa
    de amarillo a ese mismo rosa — "Tus" y "activas" ya se veían casi
    blancos (usan `--plata`), no hizo falta tocarlos.
  - Todo queda igual para el resto de los usuarios — es un ajuste solo
    dentro de `:root.tema-ranerz`.

---

## 09/10/2026 09:36 — PRUEBA Ranerz Club: colores pastel + rosa en íconos y borde

El fundador mandó capturas de la web real de Ranerz Club (no solo sus
historias de Instagram) y notó que el amarillo que habíamos usado era
mucho más neón de lo que ellos realmente usan — se charló antes de
tocar nada (3 puntos, con opciones) y se definió:

- **`gas/index.html`**:
  - El amarillo del tema pasa de neón (`#F2E94E`) a un tono mostaza
    pastel (`#D9BC4A`), más fiel a la web real de Ranerz que a sus
    historias (que son más vivas).
  - Nuevo color `--rosa-ranerz` (`#E99BC2`, rosa pastel) para
    diferenciar del amarillo en dos lugares puntuales:
    - El brillo (drop-shadow) de los íconos ⭐ y 🔔 del header al
      tocarlos/activarlos — importante: esos son emojis de color fijo
      del sistema operativo, no se puede teñir el ícono en sí, solo
      el resplandor alrededor y el color al pasar el mouse/tocar.
    - El borde con brillo de la tarjeta activa del carrusel de
      zapatillas, que antes era cian-naranja (el de siempre, igual en
      todos los temas) y ahora es un degradé rosa-mostaza para esta
      cuenta — se respeta `prefers-reduced-motion` igual que el
      original.
  - Verificado con `getComputedStyle` que el degradé y los colores de
    sombra resuelven correctamente.

---

## 09/10/2026 09:17 — PRUEBA Ranerz Club: tipografía y botones píldora

El fundador probó la muestra anterior en el celu y pidió acercar más
el diseño al de Ranerz Club: tipografía y forma de los botones.

- **`gas/index.html`**:
  - Sumada la fuente "Baloo 2" (Google Fonts, pesos 700/800) junto a
    las que ya se usaban — es la más parecida disponible al estilo
    redondeado/"bubbly" del logo de Ranerz. No es su fuente exacta (no
    tenemos su manual de marca), es la aproximación más cercana.
  - Se aplica solo dentro de `.tema-ranerz`: al logo grande ("HUELLA
    RANERZ") y a los botones principales (Iniciar sesión, Crear
    cuenta, Guardar..., y los de Sumar Km/Historial de cada
    zapatilla).
  - Esos mismos botones pasan de rectángulo con esquinas redondeadas a
    **forma de píldora** (`border-radius: 999px`), como el botón "Ver
    días y horarios" que usa Ranerz en sus historias.
  - Nada de esto afecta a ningún otro usuario — todo queda bajo el
    seudo-selector `:root.tema-ranerz`.

---

## 09/10/2026 08:34 — PRUEBA Ranerz Club, misma cuenta que Run & Bike

El fundador está evaluando entregar el proyecto (app + IG) a Ranerz
Club, un grupo de running real de Mar del Plata (entrenan, entre otros
puntos, en Run & Bike). Pidió una muestra rápida con la estética de
Ranerz, reusando la misma cuenta de prueba que ya tenía Run & Bike.

- **`gas/index.html`**:
  - Nueva clase `:root.tema-ranerz`, mismo criterio que
    `tema-runandbike`/`tema-todotrail` (fondo negro de siempre, solo
    cambia el acento — acá a amarillo vivo `#F2E94E`).
  - A diferencia de los demás temas, acá el "Powered by" **no
    cambia** (sigue "Huella Runner MDQ", a pedido puntual del
    fundador) — lo que cambia es el logo grande, que pasa a decir
    "HUELLA RANERZ" (RANERZ en rosa `#E91E8C`). Como el logo es una
    imagen con "HUELLA RUNNER" fijo, se oculta y se usa el texto de
    respaldo, al que `_pintarPoweredBy()` ahora le cambia la segunda
    palabra en vivo según el email.
  - Mismo email de prueba que Run & Bike (`estebandragotto@gmail.com`)
    — Ranerz tiene prioridad para esa cuenta puntual (el código de
    Run & Bike queda intacto, solo deja de activarse mientras se
    prueba Ranerz; alcanza con pedir que se vuelva a priorizar si
    hace falta mostrar Run & Bike de nuevo).
  - Botón "Ver en tienda": chip inerte "RANERZ CLUB — Próximamente"
    (es un club, no una tienda — no hay link real a dónde mandar
    todavía).
  - Verificado con capturas: logo y colores correctos en Login y
    Dashboard, "Powered by" sin cambios.

---

## 22/09/2026 08:29 — pwa/: se saca el cartel "Empezar →" de Instagram

Diagnóstico previo (mirando el panel de Admin): casi nadie externo
llegaba a abrir la app desde el link de Instagram — la fricción estaba
antes de entrar, no en el registro. Una de las hipótesis: el cartel
extra que obligaba a tocar un botón antes de ver la app, solo para
quien entraba desde Instagram/Facebook/TikTok.

- **`pwa/index.html`**: se saca por completo el bloque `.iab-banner`
  ("Probá Huella Runner... Empezar →") y la detección de navegador
  in-app que lo activaba. Ahora **cualquier** navegador —incluido el de
  Instagram— se comporta igual: ve el splash de siempre y pasa solo a
  los 1.2 segundos a la app, sin tocar nada.
  Ese cartel existía por una razón real (dos intentos previos de
  auto-avance habían fallado — ver el historial que tenía el propio
  código, ya reemplazado por esta entrada): la primera vez pedía
  elegir "salir a Chrome o seguir acá" (mucha fricción), la segunda
  auto-avanzaba a los 3.5s pero con un texto largo que no daba tiempo
  a leer. Como el texto de hoy es mucho más corto, se decidió probar
  de nuevo el auto-avance, esta vez con el mismo tiempo (1.2s) que ya
  usa cualquier otro navegador.
  Verificado: con user-agent de Instagram forzado, no aparece ninguna
  pantalla intermedia, entra directo.

---

## 21/09/2026 08:09 — Ficha técnica de la New Balance Fresh Foam X 860 v15

- **`gas/index.html`**: el fundador pasó el dato que faltaba —
  drop 8mm, talón 43mm, antepié 35mm. Ya queda completa (foto,
  clasificación rodadora y ahora también ficha técnica).

---

## 21/09/2026 08:01 — 3 modelos nuevos de New Balance

- **`gas/index.html`**: agregados al catálogo, con foto propia y
  clasificación rodadora/voladora:
  - **Fresh Foam X 880v15** — drop 6mm, talón 40.5mm, antepié 34.5mm,
    rodadora (línea 1080/880, entrenamiento diario amortiguado).
  - **Fresh Foam X 860 v15** — modelo de estabilidad, rodadora. El
    fundador todavía no pasó drop/talón/antepié para esta — queda con
    foto y clasificación, sin ficha técnica hasta que llegue ese dato.
  - **FuelCell SuperComp Trainer v3** — drop 6mm, talón 40mm, antepié
    34mm, voladora (misma familia que la v4 ya cargada, entrenador con
    placa de carbono).

---

## 18/09/2026 12:18 — Run & Bike y Todo Trail: de tema claro a tema oscuro

Al fundador no le convenció el fondo blanco de ninguna de las dos
demos, después de probarlas en el celu. Pidió pasarlas a oscuro,
manteniendo el resto (colores de marca, botones, "Powered by") — para
todos los demás usuarios, Huella Runner sigue exactamente igual.

- **`gas/index.html`**: como casi todo el diseño de Huella Runner ya
  está pensado para fondo negro (inputs, tarjetas, el logo con
  "HUELLA" en blanco), pasar las dos demos a oscuro fue más simple que
  el tema claro — no hay que "parchar" nada, solo cambiar el color de
  acento:
  - `:root.tema-runandbike` y `:root.tema-todotrail` dejan de
    redefinir `--bg-color`, `--card-bg`, `--plata`, `--gris-texto`,
    `--gris-powered` y `--borde` (quedan en el negro de siempre) — solo
    redefinen `--amarillo`/`--amarillo-top`/`--amarillo-dark` (amarillo
    vivo para Run & Bike, celeste para Todo Trail).
  - Se borraron ~110 líneas de CSS que existían solo para arreglar
    cajas/inputs/modales con color fijo sobre fondo claro — ya no hacen
    falta en oscuro.
  - Se sacaron las reglas que ocultaban el logo con imagen (el
    problema era "HUELLA" en blanco sobre fondo BLANCO — en fondo
    negro esa misma imagen se ve perfecta, como siempre).
  - `_pintarEstrellas()` vuelve a su versión de siempre (estrella
    rellena, sin el contorno ☆ que se había agregado para los temas
    claros — ya no hace falta, no hay ningún tema claro).
  - Se mantienen los toques puntuales por marca que no dependían del
    fondo: verde lima en Run & Bike (zapatillas, estrellas, botón),
    naranja en "Trail" del pie de página de Todo Trail, y el botón "Ver
    en tienda" de cada una (ya con link real).
  - Verificado con capturas: Run & Bike oscuro, Todo Trail oscuro, y
    un usuario normal sin ningún cambio.

---

## 18/09/2026 11:10 — PRUEBA Todo Trail: color real de "Trail" en el pie de página

El fundador probó Todo Trail en el celu (primera prueba real de ese
tema) y mandó el logo real: "todo" en gris oscuro, "trail" en naranja.

- **`gas/index.html`**: "Powered by Todo Trail" tenía la palabra
  "Trail" en `var(--amarillo)` (el celeste del tema, pensado para
  botones) — ahora es naranja fijo (`#F28500`, el mismo de la
  identidad real de Todo Trail, ya lo había pasado el fundador en el
  manual de estilo). "Todo" no se tocó — ya sale en el gris ambiente
  de esa línea, que es lo que pedía el fundador.

---

## 18/09/2026 10:18 — PRUEBA Run & Bike: botón "Ver en tienda" con link real

El fundador pasó capturas de la estructura real de filtrado de
runandbike.com.ar (por talle y género) y confirmó que también venden
trail.

- **`gas/index.html`**: nueva función `irARunAndBike(genero, talleEU,
  esTrail)`, mismo criterio que `irATiendaSponsor()` (Open Sports) e
  `irATodoTrail()` ya existentes. Arma la URL:
  `https://www.runandbike.com.ar/run/zapatillas/{calle|trail}/talle-calzado-{talle}/género-{genero}.html`
  — el talle se pasa con **coma** (42,5), no punto, como usa Run & Bike
  en su URL real. El botón del Dashboard para
  `estebandragotto@gmail.com` deja de decir "Próximamente" y ahora
  abre esa tienda filtrada, en una pestaña nueva.
  Ojo: el nombre exacto de la categoría "trail" (`.../zapatillas/trail/...`)
  se asumió por simetría con "calle" — no se pudo confirmar
  navegando el sitio en vivo (sin acceso a internet desde este
  entorno). Si el link de una zapatilla de trail no cae en la página
  correcta, se ajusta en una sola línea de código (la función
  `irARunAndBike`).

---

## 18/09/2026 09:58 — PRUEBA Run & Bike: retoques de detalle (verde lima, estrellas, botón)

El fundador mandó capturas puntuales con feedback fino después de
probar de nuevo en el celu, más un color de referencia (`#CFC60B`,
"verde lima") tomado de la identidad real de Run & Bike.

- **`gas/index.html`**, todo scoped a `estebandragotto@gmail.com`
  (no toca el amarillo general del tema, solo estos 3 lugares
  puntuales que pidió el fundador):
  - La palabra "zapatillas" (arriba del Dashboard) pasa de amarillo a
    verde lima (`#CFC60B`).
  - En el modal "Valoración Runners": las estrellas ya elegidas y el
    botón "Guardar puntuación" pasan a verde lima.
  - "Powered by Run & Bike": antes "& Bike" completo iba en amarillo —
    ahora "Run" y "Bike" van del mismo color (el gris normal del pie
    de página) y solo el símbolo "&" en verde lima, más negrita, para
    acercarse más a la tipografía del logo real.
  - Botón "Ver en tienda": antes usaba la versión "apagada" (gris
    sobre negro, sin brillo, en 2-3 líneas) — ahora tiene colores
    "encendidos" (dorado sobre negro, como el resto de los botones del
    tema) y "RUN & BIKE" entra en un solo renglón, con "Próximamente"
    como segunda línea más chica debajo. Sigue sin link real (no hay
    tienda online de Run & Bike todavía), por eso sigue sin click.
  - De paso, en cualquier tema claro (Run & Bike, Todo Trail) las
    estrellas sin valorar del modal de Valoración Runners pasan de
    "estrella gris rellena" a "solo el contorno" (☆) — se notaba
    demasiado sólida sobre fondo claro. El tema oscuro de siempre
    sigue exactamente igual (estrella gris rellena, sin cambios).

---

## 18/09/2026 09:36 — PRUEBA Todo Trail (Provincia = "San Luis")

Segunda demo de sponsor, mismo mecanismo que Run & Bike pero gateada
por **provincia** en vez de email — reusa el campo `Provincia` del
perfil que ya existía (hoy solo se usaba para decidir qué botón de
"Ver en tienda" mostrar). El fundador mandó capturas y un manual de
estilo real de todotrail.com.ar con la paleta exacta.

- **`gas/index.html`**:
  - Nueva clase `:root.tema-todotrail`, mismo patrón que
    `tema-runandbike`: fondo gris clarito (`#F8F9FA`), celeste
    (`#00A3E0`) como color principal en vez del amarillo/bronce de
    siempre, texto gris oscuro (`#222222`). Mismas reglas puntuales
    para las cajas de color fijo (inputs, tarjetas, modales, etc.).
  - A diferencia de Open Sports/Run & Bike (que se deciden por email,
    en vivo desde Login), la Provincia recién se sabe **después** de
    loguearse (`getPerfilUsuario`), así que el tema Todo Trail solo se
    aplica en el Dashboard — nueva función `_aplicarTemaProvincia()`,
    llamada al final de `loadDashboard()`. Login/Registro no cambian
    para estos usuarios.
  - `dash-powered-by` pasa a "Powered by Todo Trail" para Provincia =
    "San Luis".
  - El botón "Ver en tienda" para esa provincia mostraba antes Open
    Sports y Todo Trail juntos — a pedido del fundador, ahora que toda
    la app tiene la imagen de Todo Trail para esos usuarios, se sacó
    el botón de Open Sports para no mezclar dos marcas en la misma
    demo. Queda solo el botón "TODO TRAIL" (blanco/naranja, ya
    existía, no se tocó su estilo).
  - `doLogout()`: también resetea `currentUserProvincia` y saca la
    clase `tema-todotrail`, mismo motivo que el reset que ya se había
    agregado para Run & Bike.

---

## 18/09/2026 09:28 — PRUEBA Run & Bike: 2 ajustes tras la primera prueba real en el celu

El fundador probó la demo en su celu (con `estebandragotto@gmail.com`)
y encontró 2 cosas para corregir:

- **`gas/index.html`**:
  - El logo grande de Login/Registro y el del header del Dashboard son
    imágenes (no texto), pensadas para el fondo negro de siempre — la
    palabra "HUELLA" está en blanco adentro de esas imágenes, así que
    en el fondo claro de Run & Bike quedaba invisible (solo se veía
    "RUNNER", en dorado). Se ocultan esas imágenes y se usa el texto
    de respaldo que ya existía (`login-logo-fallback`,
    `reg-logo-fallback`, `dash-logo-fallback`) — ese texto sí usa las
    variables de color, así que se adapta solo al tema.
  - El botón "Ver en tienda" de cada zapatilla decía "OPEN SPORTS
    PRÓXIMAMENTE" también para este usuario (es el cartel genérico que
    ve cualquier usuario mientras no haya un sponsor de tienda
    confirmado). Ahora, solo para `estebandragotto@gmail.com`, dice
    "RUN & BIKE PRÓXIMAMENTE" en su lugar — mismo estilo, ningún link
    real todavía (no tenemos tienda online de Run & Bike para apuntar).

---

## 18/09/2026 09:15 — PRUEBA (solo estebandragotto@gmail.com): "Run & Bike" adentro de la app real

Se intentó primero el plan de hacer una copia aparte del proyecto de
Apps Script (`gas-demo-runandbike/index.html`, ver más abajo), pero el
fundador tuvo problemas para encontrar "Hacer una copia" en el editor
nuevo de Apps Script. Para no quedarse trabado antes de mostrarle la
demo a Run & Bike, se optó por el mismo mecanismo que ya se usa hace
semanas para la prueba de Open Sports: un gate por email, **adentro de
la app real**, reversible y sin ningún efecto para el resto de los
usuarios.

- **`gas/index.html`**:
  - Nueva clase CSS `:root.tema-runandbike` con la misma paleta clara
    (fondo blanco, amarillo vivo, texto casi negro) de
    `gas-demo-runandbike/index.html`, más las reglas puntuales
    (`!important`) para las cajas que tenían un color fijo en vez de
    variable (inputs, tarjetas, modales, tooltips, etc.) — mismo
    trabajo de fondo ya hecho para la copia aparte, reaplicado acá.
  - `_pintarPoweredBy()` ahora reconoce un tercer caso además de
    Huella/Open Sports: `EMAIL_DEMO_RUNANDBIKE =
    'estebandragotto@gmail.com'`. Cuando ese email se escribe en
    Login/Registro o es el que está logueado, pinta "Powered by Run &
    Bike" y agrega la clase `tema-runandbike` al `<html>`; para
    cualquier otro email, todo sigue exactamente igual que siempre.
  - `doLogout()`: ahora llama a `_pintarPoweredBy('login', '')` al
    cerrar sesión, para que la paleta vuelva a la normal antes de que
    entre el próximo usuario en el mismo dispositivo (este mismo
    detalle le faltaba también a la prueba de Open Sports, quedó
    arreglado de paso).
  - Verificado con capturas: usuario normal ve la app de siempre sin
    ningún cambio; con `estebandragotto@gmail.com` se ve la paleta de
    Run & Bike en Login, Registro y Dashboard.

Sigue en pie el plan de la copia aparte del proyecto (más prolijo a
futuro, para cuando haya más de un sponsor a la vez) — este gate es la
solución rápida para esta primera demo, se puede sacar sin drama el
día que se resuelva el tema de "Hacer una copia" en Apps Script.

---

## 18/09/2026 08:17 — Ficha técnica de Salomon Speedcross Peak

- **`gas/index.html`**: la Speedcross Peak ya estaba en el desplegable
  de Salomon y marcada como trail, pero le faltaban la foto y la ficha
  técnica. Se agregó la foto (Cloudinary) y drop 10mm / talón 35mm /
  antepié 25mm. No se agregó a la clasificación rodadora/voladora
  porque ninguna otra Salomon la tiene (esa clasificación es solo para
  calle, no para trail).

---

## 18/09/2026 08:08 — Primera copia reskin: "Run & Bike"

Arranca el plan de mostrarle demos funcionando a posibles auspiciantes:
en vez de meter lógica condicional dentro de la app real (como se hizo
en su momento con Open Sports), se arma una **copia aparte** del
proyecto, solo con la imagen cambiada. El producto sigue llamándose
"Huella Runner" y apunta al mismo Sheet de siempre — no hace falta
tocar `codigo.gs` ni ningún otro archivo `.gs` para esto, porque
`ScriptApp.getService().getUrl()` ya resuelve solo a la URL de cada
copia.

- **`gas-demo-runandbike/index.html`** (archivo nuevo): copia de
  `gas/index.html` con el fondo pasado a blanco/crema, el amarillo
  bronce de siempre reemplazado por un amarillo vivo, el texto
  principal en gris casi negro (en vez de plata sobre negro), y todas
  las cajas que antes eran fondos oscuros fijos (inputs, tarjetas de
  zapatilla, modales, tooltips, scrollbars) pasadas a un gris muy claro
  para que no quede ninguna "caja negra" perdida sobre el fondo claro.
  El pie de página pasa de "Powered by Huella Runner MDQ" a
  "Powered by Run & Bike". Quedaron sin tocar, a propósito, los
  chips de sponsor que ya eran de otro color fijo (Open Sports,
  Plantillas Jump Box, Todo Trail) — son casos aparte, de otra prueba,
  y no afectan a este reskin.
  El amarillo exacto es una aproximación a partir de las capturas que
  mandó el fundador (no del hex real del logo) — se ajusta rápido si
  hace falta.
  Para publicarlo: en el editor de Apps Script, "Hacer una copia" del
  proyecto completo (así se traen todos los `.gs` sin tocarlos) y
  pegar SOLO este `index.html` en la copia. Ahí sí corresponde
  "Nueva implementación" (es un proyecto nuevo, no el de producción).

---

## 16/09/2026 10:11 — Modelo nuevo: New Balance Ellipse V1

- **`gas/index.html`**: se agregó a los 4 lugares de siempre —
  catálogo (desplegable de "Nueva zapatilla"), foto propia, ficha
  técnica (drop 8mm, talón 37.9mm, antepié 29.9mm) y clasificación
  (rodadora, "running diario / uso diario").

---

## 16/09/2026 08:24 — "Chequeo de desgaste" también sale de "solo prueba"

Mismo criterio que hace un rato con Valoración Runners: el fundador
pidió abrirlo a todos los usuarios ya, sin esperar más pruebas
privadas.

- **`gas/index.html`**: el botón "¿Cómo la sentís?" (con las 3
  preguntas sí/no sobre señales reales de desgaste) ya no está gateado
  a `edragotto@hotmail.com` — aparece en la tarjeta de cualquier
  usuario. `guardarChequeoDesgaste()` (codigo.gs) nunca tuvo gate del
  lado del servidor, así que ahí solo se actualizó el comentario.

---

## 16/09/2026 08:19 — Valoración Runners y Panel de Valoración: ya no son "solo prueba"

Decisión del fundador: la app está en open beta, sin auspiciantes, sin
depender de nadie — prefiere abrir esto a todos los usuarios ya y ver
cómo se comporta con poca gente, en vez de seguir puliendo en privado.

- **`gas/index.html`**: el botón ⭐ del Panel de Valoración deja de
  estar gateado a `edragotto@hotmail.com` — visible para todos. Se le
  agregó una animación suave (se apaga y se prende de a poco) para que
  los usuarios noten que hay algo nuevo; se puede sacar más adelante
  sin tocar nada más (clase CSS `btn-valoracion-brillo`, respeta
  `prefers-reduced-motion`).
- El comentario corto en el modal de "Valoración Runners" (que ya
  estaba disponible para todos desde que se agregó, solo la *vista*
  del Panel estaba gateada) queda igual, documentado como definitivo.
- **Sin filtro de palabras todavía**, a propósito — es una decisión
  consciente del fundador dado el tamaño actual de la app. Si aparece
  algún comentario inapropiado, se puede borrar a mano directo en la
  columna `Opinion_Texto` de la hoja `Zapatillas`, sin necesidad de
  ninguna pantalla nueva. El filtro (y un botón para ocultar
  comentarios desde el panel admin) sigue en la lista de pendientes
  para cuando la base de usuarios crezca.

---

## 15/09/2026 19:06 — PRUEBA (solo edragotto@hotmail.com): separar el ranking de las opiniones sueltas

El fundador planteó un problema real: aunque Huella Runner llegue a
200-300 usuarios, va a haber zapatillas que solo una persona haya
puntuado (modelos de nicho) — y con la regla de "mínimo 5 para
mostrar", esa opinión nunca se vería en ningún lado. Se charlaron 3
alternativas (separar ranking de opiniones sueltas / un puntaje
ajustado por cantidad tipo IMDb / aprobación manual por modelo desde
el panel admin) y se eligió la primera.

- **`gas/codigo.gs`** (`_calcularValoracionPorModelo`): ahora arma una
  lista de `opiniones` (nombre abreviado, la estrella propia de esa
  persona, comentario si escribió uno) para **cualquier** modelo con 1
  o más puntuaciones — antes esto solo pasaba con comentario de texto,
  y solo importaba para el ranking. El campo `listoParaPublicar` (5+
  usuarios distintos) sigue existiendo tal cual, para separar "esto ya
  se puede comparar contra otras" de "esto ya se puede mostrar".

- **`gas/index.html`**: las filas de "Juntando opiniones" ahora se
  pueden tocar y abren el mismo modal de detalle que las del ranking,
  pero **sin promedio combinado ni desglose por ítem** — mostrar un
  número único con 1 a 4 personas detrás daría una falsa sensación de
  "esto ya está probado". En su lugar, se lista la opinión de cada
  persona tal cual la dejó, con su propia puntuación. Al llegar a 5
  usuarios distintos, el modelo pasa solo al ranking y ahí sí aparece
  el promedio combinado de siempre.

Con esto, ninguna opinión queda invisible para siempre por falta de
muestra — solo el **ranking comparativo** (que si necesita muestra
real para ser justo) sigue esperando el mínimo.

---

## 15/09/2026 10:54 — PRUEBA (solo edragotto@hotmail.com): fotos en el Panel de Valoración

- **`gas/index.html`**: el ranking, la sección "Juntando opiniones" y
  el modal de detalle del Panel de Valoración ahora muestran una foto
  de la zapatilla — la misma que ya usan las tarjetas de "Mis Zapas"
  (`getShoeImage()` + `_cloudinaryChica()`, foto propia si el modelo la
  tiene cargada, si no la genérica de la marca). Chica en el ranking
  (38×38), más grande arriba del detalle.

---

## 15/09/2026 08:43 — PRUEBA (solo edragotto@hotmail.com): comentario corto en Valoración Runners

Seguimiento de lo hablado sobre el texto libre: como todo esto sigue
100% gateado a una sola cuenta (nadie más lo ve todavía), se cargó el
campo de comentario ahora y el filtro de palabras se deja para más
adelante, para cuando se decida sacarlo de "solo prueba" — no mezclar
las dos cosas en el mismo cambio.

- **`gas/index.html`**: el modal real de "Valoración Runners"
  (`puntuar-modal`) suma un `<textarea>` opcional debajo de las 3
  estrellas, con tope de 150 caracteres y contador en vivo. Se
  precarga si la zapatilla ya tenía un comentario guardado.
- **`gas/codigo.gs`**: `guardarPuntuacionZapatilla()` ahora recibe y
  guarda el texto (columna `Opinion_Texto`, recortada a 150 caracteres
  también del lado del servidor, no solo en el `<textarea>`).
  `_calcularValoracionPorModelo()` arma además la lista de comentarios
  por modelo, con el nombre del corredor abreviado ("Nombre I.", nunca
  el apellido completo ni el email) — un comentario por persona y
  modelo, aunque tenga 2 pares del mismo.
- El detalle de cada modelo en el **Panel de Valoración** ahora
  muestra esos comentarios debajo del desglose de ítems.

**Pendiente antes de abrir esto a más gente**: el filtro de palabras +
un botón para ocultar un comentario puntual desde el panel admin, tal
como se charló. Sin eso, no sacar el gate de `edragotto@hotmail.com`.

---

## 14/09/2026 18:48 — PRUEBA (solo edragotto@hotmail.com): "Panel de Valoración" real + explicación de ítems

Primera versión real (no mockup) del ranking público de zapatillas que
veníamos diseñando. Gateado solo a `edragotto@hotmail.com` para
probarlo con datos reales cargados a mano (2 cuentas puntuando las
mismas zapatillas) antes de mostrárselo a nadie más.

- **`gas/index.html`**:
  - Botón ⭐ nuevo en el header (antes del 👤 de Mi Perfil), visible
    solo para `edragotto@hotmail.com` — abre la vista "Panel de
    Valoración" (`view-valoracion`).
  - Esa vista muestra: promedio por marca, filtro Rodadora / Voladora
    / Mixta, ranking de modelos con 5+ usuarios distintos, y una
    sección "Juntando opiniones" (con barra de progreso) para los que
    todavía no llegan al mínimo — mismo diseño que se probó primero en
    un mockup aparte.
  - Tocar un modelo abre el detalle: desglose de Confort / Durabilidad
    / Valor con una ⓘ que explica cada ítem (sin lista de opiniones
    individuales — el sistema real sigue siendo solo estrellas, sin
    texto libre).
  - Nueva `modelosTipoUso`: 97 de los 165 modelos del catálogo ya
    clasificados como Rodadora/Voladora/Mixta (investigación manual de
    las últimas semanas). Los que faltan (Salomon entera + sueltos)
    simplemente no muestran la etiqueta de tipo todavía.
  - El modal real de "Valoración Runners" (`puntuar-modal`, el que ya
    usan todos los usuarios para puntuar) ahora también tiene una ⓘ en
    cada uno de los 3 ítems, con la misma explicación.

- **`gas/codigo.gs`**: nueva `_calcularValoracionPorModelo()` — el
  cálculo de promedio/usuarios distintos por modelo que antes vivía
  duplicado adentro de `getInsightsExtendidos()` (admin.gs) ahora está
  en un solo lugar, y lo usan tanto el panel admin como
  `getValoracionPublica()` (nueva, sin token — el dato no es sensible,
  lo que está gateado es el botón de acceso en `index.html`). También
  devuelve el desglose por ítem (Confort/Durabilidad/Valor), no solo
  el promedio combinado.

- **`gas/admin.gs`**: `getInsightsExtendidos()` usa la función
  compartida en vez de la lógica duplicada — mismo resultado, menos
  código.

**Ojo al probarlo**: con solo 2 cuentas cargando datos, ningún modelo
va a llegar al mínimo de 5 usuarios distintos — todo va a aparecer en
"Juntando opiniones", no en el ranking principal. Es lo esperado, no
un bug: confirma que ese estado funciona bien. Para ver el ranking de
verdad hace falta que 5 cuentas distintas puntúen el mismo modelo.

---

## 14/09/2026 09:32 — PRUEBA (solo edragotto@hotmail.com): "Chequeo de desgaste"

Idea que surgió de un video sobre cuándo cambiar las zapatillas: el
kilometraje solo no alcanza — hay señales reales (piernas cansadas,
pérdida de reactividad, roturas visibles) que avisan antes o después
que el número de km. Se prueba primero con un solo usuario antes de
sacarla a todos.

- **`gas/index.html`**: nuevo botón "¿Cómo la sentís?" en la tarjeta
  de cada zapatilla (solo para `edragotto@hotmail.com`), que abre un
  modal con 3 preguntas sí/no: piernas más cansadas después de correr,
  pérdida de reactividad, y roturas/suela lisa. Con 2 o más "sí", la
  tarjeta muestra "⚠️ Señales de desgaste real" — **independiente del
  % de km**, no toca para nada el cálculo de `KM_Limite`.
- **`gas/codigo.gs`**: nueva `guardarChequeoDesgaste()`, mismo patrón
  que `guardarPuntuacionZapatilla()` — guarda las 3 respuestas y la
  fecha en columnas nuevas de `Zapatillas` (`Chequeo_Piernas`,
  `Chequeo_Reactividad`, `Chequeo_Visual`, `Chequeo_Fecha`, se crean
  solas).

Si funciona bien con el uso real, el siguiente paso es sacarla de
"PRUEBA" y dejarla disponible para todos los usuarios.

---

## 13/09/2026 23:22 — Peso del runner en "Mi Perfil" (paso 1 de 2)

Primer paso hacia ajustar el tope de km de cada zapatilla según el peso
del corredor (a más peso, más impacto, la zapatilla se gasta más
rápido — ver charla con el fundador). Por ahora **solo se agrega y se
guarda el dato**, no cambia ningún cálculo todavía.

- **`gas/index.html`**: nuevo campo "Peso (kg · opcional)" en el modal
  de Mi Perfil, junto a Celular. Se precarga al abrir el modal y se
  guarda al tocar "Guardar", igual que los demás campos del perfil.
- **`gas/codigo.gs`**: `getPerfilUsuario()` devuelve el peso guardado,
  `actualizarPerfilUsuario()` lo persiste (columna `Peso`, se crea sola
  la primera vez que alguien lo carga).

**Paso 2, pendiente y aparte a propósito**: usar este peso para ajustar
`KM_Limite` de cada zapatilla. Se dejó para otro cambio porque el
límite de km se lee y se recalcula en **8 lugares distintos** del
código (`trail-points.gs`, `codigo.gs` en 4 funciones, `admin.gs`,
`index.html` en 2 lugares) — meter el ajuste por peso a mano en cada
uno, en el mismo cambio que esto, es la forma más fácil de terminar con
el mismo tipo de bug que se arregló el 11/09 (un número que no
coincide entre pantallas). Hace falta una función central única que
todos esos lugares usen, y eso merece su propio cambio prolijo.

---

## 12/09/2026 23:09 — Aperturas: excluir dispositivos de prueba + saber de dónde vienen

El fundador miró el número real de "aperturas de la app esta semana"
(48) y sospechó que la mayoría era él mismo probando. Dos cambios para
que ese número sirva de verdad:

- **`gas/index.html`** (`initApp`): un dispositivo se marca "de
  prueba" abriendo la app una vez con `?admin_device=1` al final del
  link — queda guardado en ese navegador (localStorage) para siempre,
  y desde ahí las aperturas dejan de registrarse. Es por dispositivo,
  no por cuenta (la visita se cuenta antes de que exista un login), así
  que hay que hacerlo una vez en cada celu/PC que use el fundador para
  probar.

- **Atribución de origen**: si el link que se comparte termina en
  `?src=instagram` (o `whatsapp`, etc.), ese origen viaja junto con la
  visita. Nuevo campo `Origen` en `Log_Visitas` (`gas/codigo.gs`,
  `registrarVisita`), desglose por origen en `gas/admin.gs`
  (`getInsightsExtendidos` → `visitasVsRegistros.origenes`), y se
  muestra en la tarjeta de "aperturas vs. registros" del panel
  (`gas/admin.html`). **Ojo**: esto es de ahora en adelante — no hay
  forma de saber retroactivamente de dónde vinieron las aperturas de
  antes de este cambio, porque ese dato nunca se guardó. Para que
  sirva, hay que empezar a agregar `?src=...` a los links que se
  comparten en cada lugar (Instagram, WhatsApp, etc.).

---

## 11/09/2026 12:29 — Fix login (contraseña con "$") + contador de inactivos que mentía + panel Insights que se quedaba mudo en error

Revisión de bugs pedida por el fundador sobre todo `codigo.gs` y
`admin.gs`. Se arreglaron los 2 más urgentes de la lista, más un
tercero encontrado al investigar por qué "Valoración Runners" podía
no mostrar nada.

- **`gas/codigo.gs`** (`_verificarPassword`): las contraseñas viejas
  (de antes del cambio a hasheo) se guardan en texto plano. La función
  decidía si una contraseña ya estaba hasheada solo mirando si tenía
  un "$" adentro — si la contraseña vieja en texto plano casualmente
  tenía un "$" (ej. `abc$123`), se la trataba como si ya fuera el
  formato nuevo `salt$hash`, la comparación nunca daba bien, y esa
  persona quedaba sin poder entrar **nunca más**, ni cambiando la
  clave arreglaba el problema de fondo. Ahora se valida el formato
  exacto (`uuid$hash-sha256-de-64-caracteres`), no cualquier "$".

- **`gas/admin.gs`** (`getInsightsExtendidos`): `abandono.lista` viene
  recortada a los primeros 10 runners inactivos (para no mostrar una
  lista gigante en pantalla), pero dos lugares del panel usaban
  `lista.length` como si fuera el total real — si había 23 runners
  sin actividad, en el chip de alerta y en la tarjeta de "Insight
  Comercial" se veía "10" en vez de "23" (el botón de notificar sí le
  llegaba a los 23, solo el número mostrado estaba mal). Se agregó
  `abandono.totalInactivos` con la cantidad real, y `gas/admin.html`
  ahora usa ese campo en los dos lugares.

- **`gas/admin.html`** (`cargarInsightsExtendidos`): si la llamada al
  servidor fallaba, el error se ignoraba en silencio y las secciones
  "Constancia" y "Valoración Runners" se quedaban con el texto
  "Cargando..." para siempre — parecía que la sección no existía,
  cuando en realidad había un error que nadie veía. Ahora, si falla,
  esas dos secciones muestran el motivo del error en pantalla.

---

## 11/09/2026 11:02 — Barra de pestañas de Insights: de scroll a varias líneas

El fundador avisó que en la PC le costaba mucho scrollear la barra de
pestañas de Insights hacia el costado, y por eso ni se enteraba de que
existía la pestaña "★ Valoración Runners" (quedaba fuera de la vista,
sin ninguna flecha ni indicio de que había más pestañas para el lado).

- **`gas/admin.html`**: `.ins-tabs` deja de tener `overflow-x: auto`
  (scroll horizontal con barra oculta) y pasa a `flex-wrap: wrap` —
  las pestañas que no entran en una línea bajan a la siguiente, todas
  visibles de una sin tocar nada. Ocupa un poco más de alto en la
  pantalla, pero no hay más pestañas escondidas.

---

## 11/09/2026 10:49 — Fix: pestaña "Valoración Runners" inaccesible en Insights

La sección "★ Valoración Runners por modelo" se había agregado al panel
en la versión anterior (dato privado, ver entrada de abajo), pero el
botón de pestaña y la entrada correspondiente en el array de
`setInsTab()` nunca se agregaron — el panel quedó armado en el HTML
pero sin forma de abrirlo desde la UI.

- **`gas/admin.html`**: agregado el `<div class="ins-tab">★ Valoración
  Runners</div>` en la barra de pestañas de Insights, y `'valoracion'`
  al array `tabs` de `setInsTab()` (tiene que estar en la misma
  posición que el botón en el DOM, porque `setInsTab()` los empareja
  por índice).

---

## 11/09/2026 09:50 — Ícono de la PWA pasa a Cloudinary, se sacan los archivos locales

Seguimiento del pendiente de la entrada anterior: el fundador no pudo
adjuntar los 2 PNG como archivo (se pegaban como imagen, no como
adjunto descargable), así que se optó por la opción 2 que se le
planteó: usar los links de Cloudinary directo, aceptando que el
ícono de instalación dependa de Cloudinary (igual que ya depende el
resto de las fotos de la app).

- **`pwa/manifest.json`**: los 2 `icons[].src` pasan de
  `icons/icon-192.png` / `icons/icon-512.png` (archivos locales) a
  las URLs de Cloudinary.
- **`pwa/index.html`**: el `apple-touch-icon` apunta a la misma URL
  de Cloudinary del ícono de 512px.
- **`gas/codigo.gs`**: el manifest que arma `doGet()` para
  `?page=manifest` (se usa al instalar desde la URL de Apps Script
  directamente, no solo desde la PWA) también apuntaba a los archivos
  locales de `pwa/icons/` vía `huella-runner.vercel.app` — actualizado
  a las mismas URLs de Cloudinary para que no quede una tercera
  versión desincronizada.
- **`pwa/service-worker.js`**: sacadas las 2 líneas que precacheaban
  los íconos locales (ya no existen) de `STATIC_ASSETS`, y subida la
  versión de caché (`v3` → `v4`) para que el cambio llegue a quien ya
  tenía la PWA instalada.
- **Borrados** `pwa/icons/icon-192.png` y `icon-512.png` — dejaron de
  usarse en cualquier lado del proyecto. `pwa/README.md` actualizado
  para no seguir mencionando esa carpeta.

## 11/09/2026 09:02 — Ícono nuevo en gas/index.html + New Balance Propel V5

**Ícono**: en `gas/index.html`, reemplazadas las 4 URLs del ícono
viejo (favicon, apple-touch-icon, y las 2 copias dentro del manifest
embebido) — pasaron de la cuenta vieja de Cloudinary (`dlayzh9ln`) a
la cuenta actual (`klxkj07e`), con el diseño nuevo "HR" dorado sobre
negro que pasó el fundador.

**Pendiente, aparte**: el ícono de la PWA (`pwa/icons/icon-192.png` y
`icon-512.png`) son archivos locales guardados en el repo (a
propósito, para no depender de Cloudinary — ver la prueba de
resiliencia del 02/09) — no se pudieron actualizar en esta vuelta
porque este entorno de trabajo tiene bloqueado el acceso a Cloudinary
para bajar la imagen. Falta que el fundador adjunte los 2 archivos
PNG directamente (no como link) para poder guardarlos en el repo.

**New Balance Propel V5** (de calle): modelo nuevo en `catalogo{}`,
con foto propia y drop 6mm / talón 35mm / antepié 29mm.

## 11/09/2026 00:04 — Panel admin: "Valoración Runners por modelo" (dato privado)

El fundador notó, viendo su propia zapatilla puntuada, el mismo
problema que ya se había anotado antes: con 25 usuarios, varios de
esos registros son él mismo probando (founder + admin + cuentas de
prueba) — 5 puntuaciones de un modelo podrían ser en realidad 2 o 3
personas reales. No tenía sentido armar el "Top zapatillas" público
todavía sin resolver eso primero.

**En `gas/admin.gs`**: `getInsightsExtendidos()` suma
`valoracionPorModelo` — recorre `Zapatillas`, agrupa por Marca+Modelo,
y por cada modelo cuenta **usuarios distintos** (por email), no filas.
Si la misma persona tiene 2 pares del mismo modelo, primero se
promedian sus propias filas — ese número es "su voto" para el modelo,
cuenta una sola vez. Cada modelo queda marcado `listoParaPublicar:
true` a partir de 5 usuarios distintos (mismo mínimo ya usado en otros
datos de comunidad).

**En `gas/admin.html`**: nueva sección en Insights, "★ Valoración
Runners por modelo", con la lista ordenada por cantidad de usuarios
distintos y el promedio de cada uno, aclarando cuáles ya están
"listo para publicar" y cuáles todavía "falta muestra".

**Importante**: esto es solo para que el fundador vea en el panel
cuándo un modelo junta muestra real — no se muestra nada de esto en
la app todavía. La decisión de sacarlo a la vista de los corredores
(y dónde — se habló de la pantalla "Nueva zapatilla") queda pendiente
para cuando haya modelos reales por encima del mínimo.

## 10/09/2026 11:00 — Ajuste visual del botón "Valoración Runners"

En `gas/index.html`: antes, una vez que la zapatilla ya tenía
puntaje, el botón solo mostraba "★ 4.3" — la frase "Valoración
Runners" desaparecía. Ahora queda siempre visible al lado del
puntaje ("★ 4.3 Valoración Runners"), en letra más chica
(`.cf-btn-puntuar-label`, 0.85em) que el puntaje, para que se lea
como una etiqueta y no compita con el número.

## 10/09/2026 10:40 — "Valoración Runners" sale de prueba, para todos los usuarios

El fundador decidió abrir la puntuación de zapatillas a toda la base,
no solo al usuario demo — la prueba con `edragotto@hotmail.com` andaba
bien y es un cambio de bajo riesgo (botón opcional, no interrumpe
nada). De paso, la funcionalidad se renombra a **"Valoración
Runners"** (antes "Puntuar zapatilla" / "★ Puntuar") para que hable el
mismo idioma que el resto de la app ("runner", no "usuario").

- **`gas/index.html`**: sacada la condición `if
  (esUsuarioDemoOpenSports)` que limitaba el botón — ahora se pinta
  siempre. Botón: "★ Valoración Runners" (o "★ 4.3" una vez puntuada).
  Título del modal: "VALORACIÓN RUNNERS".
- **`gas/codigo.gs`**: sin cambios funcionales en
  `guardarPuntuacionZapatilla()` (nunca chequeó el email, el gateo
  era solo del lado del frontend) — actualizado el comentario que
  decía "solo edragotto@hotmail.com" para que no quede desactualizado.
- Limpiados todos los comentarios de "PRUEBA, solo edragotto..." de
  esta funcionalidad puntual (CSS, HTML del modal, JS) — el resto de
  las pruebas activas (Open Sports dorado, Plantillas Jump Box,
  "Powered by Open Sports") siguen acotadas al usuario demo, sin
  cambios.

## 10/09/2026 10:22 — PRUEBA (ajuste): renombradas las 3 etiquetas de puntuación

El fundador pasó una propuesta con nombres más descriptivos y
numerados para los 3 ítems del modal de puntuación (solo
`edragotto@hotmail.com`), acompañando cada uno con el detalle de qué
abarca (para uso interno, no se agregó ese detalle a la UI todavía):

- "Comodidad" → **"1. Experiencia y Confort"**
- "Durabilidad" → **"2. Rendimiento y Durabilidad"**
- "Precio / Calidad" → **"3. Valor y Versatilidad"**

Cambio solo de texto en `gas/index.html` — las columnas del Sheet
(`Puntaje_Comodidad`, `Puntaje_Durabilidad`, `Puntaje_PrecioCalidad`)
y las claves internas del JS no cambiaron, para no tener que migrar
nada.

## 10/09/2026 10:07 — Fotos y 2 modelos nuevos: Speedgoat 7, Hurricane 26, Paramount Max

En `gas/index.html`:

- **Hoka Speedgoat 7**: ya estaba cargada (drop 5mm / talón 40mm /
  antepié 35mm, en `modelosTrail`) con una foto de Imgur de
  placeholder — reemplazada por la foto propia en Cloudinary.
- **Saucony Hurricane 26** (nueva, de calle): foto propia, drop 6mm /
  talón 41mm / antepié 35mm.
- **Saucony Paramount Max** (nueva, de calle): foto propia, drop 6mm /
  talón 43mm / antepié 37mm.

## 10/09/2026 07:35 — PRUEBA: puntuar zapatillas (solo edragotto@hotmail.com)

Charla larga sobre una idea nueva: dejar que el corredor puntúe cada
zapatilla, tipo Uber pero más chico y en dorado/bronce. Se decidió
entre varias vueltas: 3 ítems por separado al cargar (Comodidad,
Durabilidad, Precio/Calidad), pero en la tarjeta solo se ve **un**
promedio combinado — mostrar las 3 estrellas separadas ahí saturaba
la tarjeta, que ya tiene bastante info. Sin disparador automático por
ahora (ni por km ni por % del límite) — se puntúa cuando el usuario
quiere, eso queda para una vuelta futura si el mecanismo básico
sirve. El ranking público / compartir en Instagram también queda
para después, con el mismo cuidado de "mínimo de muestra" que ya se
usa en otros datos de comunidad — no tiene sentido armar un ranking
todavía con tan pocos usuarios.

**Primera versión, acotada a `edragotto@hotmail.com`:**

- **`gas/codigo.gs`**: nueva `guardarPuntuacionZapatilla(email,
  idZapatilla, comodidad, durabilidad, precioCalidad)` — busca la
  fila en Zapatillas por ID_Zapa, crea las columnas `Puntaje_Comodidad`,
  `Puntaje_Durabilidad`, `Puntaje_PrecioCalidad` si no existen
  (`_colEnsure()`, ya usado en `archiveShoe()`) y guarda los 3
  valores. El gateo por usuario demo es del lado del frontend, mismo
  criterio que el resto de las pruebas de esta familia (Open Sports
  dorado, Plantillas Jump Box) — la función en sí no vuelve a chequear
  el email.
- **`gas/index.html`**:
  - Botón "★ Puntuar" en la tarjeta (o "★ 4.3" si ya tiene puntaje),
    visible solo para el usuario demo.
  - Nuevo modal (`#puntuar-modal`) con 3 filas de 5 estrellas cada
    una — vacías en gris (#444), se llenan en dorado (#D4AF37) al
    tocar. Guarda con `guardarPuntuacionZapatilla()` y refresca la
    tarjeta.
  - `getUserShoes()` ya devolvía dinámicamente cualquier columna de
    Zapatillas (`_filaZapaAObjeto()`), así que las columnas `Puntaje_*`
    llegan solas al frontend sin tocar esa función.

## 09/09/2026 13:35 — Nueva plantilla rápida: "Recordá cargar tus km"

En `gas/admin.html`, sección "Enviar notificación": nueva plantilla
`recordarKm` — "¡Hola, runner! 🏃‍♂️ Te recordamos registrar tus
últimos entrenamientos en Huella Runner. Mantener tus kilómetros al
día te ayuda a cuidar la vida útil de tus zapatillas. ¡A seguir
sumando!".

## 08/09/2026 10:43 — "Powered by Open Sports" pasa a dorado/bronce

Charlamos sobre un rediseño general de la app hacia la paleta
negro/dorado/bronce (25 usuarios, todavía en demo — buen momento para
fijar identidad visual antes de escalar). Antes de decidir el alcance
completo, se arregló la inconsistencia obvia: desde que el botón de
Open Sports (solo `edragotto@hotmail.com`) pasó a dorado/bronce, la
frase "Powered by Open Sports" de al lado había quedado en rojo/amarillo
de siempre — desentonaba con su propio botón.

Ahora `HTML_POWERED_OPENSPORTS` usa "Open" en dorado (#D4AF37) y
"Sports" en bronce (#B8923D) — mismos dos tonos que ya usa el botón en
sus estados normal/pressed, para no inventar colores nuevos.

**Pendiente, a decidir después**: si conviene extender la paleta
dorado/bronce a más elementos de la app. Ojo con no aplicarlo a los
colores que informan algo real (la barra de desgaste verde→naranja→rojo,
los íconos de alerta) — esos no son de marca, son funcionales.

## 08/09/2026 09:21 — 2 grupos nuevos en el desplegable

En `gas/index.html`: "Elite Running Team (La Plata)" y "Le Group
(MDP)".

## 08/09/2026 08:40 — Rediseño Sumar Km/Historial + Open Sports dorado (demo)

El fundador pasó varias fichas de diseño (colores hexadecimales,
estados normal/hover/pressed) para unificar el estilo visual de los
botones de la tarjeta — hoy Sumar Km era amarillo neón brillante,
Historial gris plata frío, y Open Sports rojo bien saturado: tres
temperaturas de color distintas en la misma fila. Se charló primero
qué variante elegir (ver conversación) antes de tocar código.

**Sumar Km + Historial (toda la app, `gas/index.html`)**: elegida la
variante de fondo con degradado (no la de solo contorno), para que
combine con Open Sports que también es relleno:
- `.cf-btn-train` (Sumar Km): degradado bronce oscuro (#3B2E1E →
  #2A2115), texto dorado champán (#E5C158), borde fino dorado
  (#D4AF37). Antes era amarillo neón sólido con sombra rgba(240,255,0)
  — un resto de un diseño neón viejo que ya no pegaba con el resto.
- `.cf-btn-history`: fondo negro mate (#1A1A1A), texto/borde bronce
  tenue (#A69482 / #5E5248). Antes era plata (#C0C0C0) — desentonaba
  con el resto de la app, que es toda cálida.
- Los dos bajan el radio de "pastilla" (50px) a 10px, igual que el
  botón de Open Sports de abajo, para que la fila entera se vea como
  un mismo conjunto.

**Open Sports, solo `edragotto@hotmail.com`**: nueva clase modificadora
`.cf-btn-opensports-gold` — mismo botón de siempre, pero con
degradado negro/bronce (#2C251E → #1F170F) y dorado (#D4AF37) en vez
de rojo. Se descartaron a propósito las otras dos variantes que pasó
el fundador (una en tono bordó, otra de solo contorno): el bordó
reintroducía un color que "llama la atención" —el mismo problema que
tenía el rojo, más oscuro— y mezclar un botón de contorno con dos
rellenos hubiera roto la unificación buscada. El resto de los
usuarios (y la excepción de San Luis) siguen viendo el rojo de
siempre, sin tocar nada.

## 07/09/2026 09:16 — Métrica: aperturas de la app vs. registros nuevos

El fundador plantea un problema real: crecen los seguidores en
Instagram pero no los usuarios de la app, y hoy no había ninguna
forma de saber si el problema está en que poca gente entra a la app,
o en que entra pero no termina de registrarse — se estaría
adivinando a ciegas qué arreglar.

**Cómo se mide, en 3 partes:**

1. `registrarVisita()` (`codigo.gs`): una fila liviana (solo fecha) en
   una hoja nueva `Log_Visitas`, cada vez que se abre la app y se ve
   la pantalla de Login. Se llama desde `initApp()`
   (`gas/index.html`), sin bloquear nada si falla — es solo una
   métrica, no algo crítico.
2. `getInsightsExtendidos()` (`admin.gs`) suma `visitasVsRegistros`:
   cuenta filas de `Log_Visitas` de los últimos 7 días y las compara
   contra usuarios con `Fecha_Registro` en esos mismos 7 días, con el
   % de conversión.
3. Nueva tarjeta en Insights del panel admin (`admin.html`): "X
   aperturas de la app esta semana → Y registros nuevos (~Z%)", con
   botón "Actualizar".

**Ojo con la lectura de este dato** (dejado bien claro en la
descripción de la tarjeta): "aperturas" cuenta cada vez que se abre
la app, no gente distinta — alguien que entra todos los días suma
varias filas. Sirve para ver la tendencia (¿el problema es que no
entra gente, o que entra y no se registra?), no como un número exacto
de visitantes únicos. Con esto ya se puede saber, la semana que
viene, si conviene invertir esfuerzo en el contenido de Instagram o
en simplificar el formulario de registro.

## 04/09/2026 13:03 — PRUEBA (ajuste): botón "Jump Box" con su Instagram

Sobre la prueba de recién, dos cambios en `gas/index.html`, siempre
acotados a `edragotto@hotmail.com`:

- El botón de tienda de la tarjeta de "Plantillas Jump Box" ya no
  muestra "OPEN SPORTS" (no tiene sentido para este producto) — nuevo
  `.cf-btn-jumpbox`, negro casi puro con letra verde lima (mismos
  colores del logo de Jump Box), texto "📷 JUMP BOX", que abre
  `instagram.com/jumpbox.ar` en una pestaña nueva. No usa
  `irATiendaSponsor()` (esa función filtra por talle/género en una
  tienda online — acá no aplica, es un link directo al Instagram).
- Fix chico de paso: la línea de info de la tarjeta ("MARCA | Talle |
  Género") armaba "EU AR 33 - 34" para este producto — duplicaba el
  prefijo porque el talle ya viene con "AR" adelante. Ahora, solo para
  esta marca, no antepone "EU".

## 04/09/2026 12:48 — PRUEBA: "Plantillas Jump Box", solo edragotto@hotmail.com

Producto demo — no es una marca de zapatillas real, es una prueba de
si Huella Runner puede trackear otro tipo de producto (una plantilla
de fibra de carbono). Visible únicamente para el usuario
`edragotto@hotmail.com`; el resto de los usuarios no ve nada distinto.

En `gas/index.html`:

- **Desplegable de Marca** (pantalla "Nueva zapatilla"): nueva
  `_agregarMarcaDemo()`, llamada desde `loadDashboard()` — agrega
  "Plantillas Jump Box" al final de la lista (antes de "Otras...")
  solo si el usuario logueado es el demo; si no lo es, la saca (por si
  quedó de una sesión anterior en el mismo navegador).
- **Catálogo**: `catalogo["Plantillas Jump Box"] = ["Fibra de
  Carbono"]` — sin datos de Drop/Talón/Antepié (no es calzado, no
  aplica) y sin la etiqueta "(Trail)/(Calle)" en el desplegable de
  modelo (tampoco aplica).
- **Foto**: propia, con un badge nuevo "FIBRA DE CARBONO" en la
  esquina superior derecha de la tarjeta (`.cf-badge-carbono`) — al
  lado del badge de marca de siempre, que queda a la izquierda.
- **Talles**: al elegir esta "marca", el desplegable de talle cambia
  de EU (35-48) a rango AR con la medida de la plantilla en cm (tabla
  oficial de Jump Box, 33-34 a 47-48), y la etiqueta del campo pasa a
  decir "Talle (AR)". Nuevas `_fillTalleEU()` / `_fillTalleAR()`.
- **Todo lo demás sigue igual**: el límite de km por defecto (850) y
  la carga de kilómetros usan exactamente el mismo mecanismo que
  cualquier zapatilla — no se tocó nada ahí.

## 03/09/2026 12:21 — Puma Fast-R Nitro Elite 3

Modelo nuevo en `catalogo{}` (`gas/index.html`), con foto propia y
drop 8mm / talón 40mm / antepié 32mm.

## 03/09/2026 10:35 — 3 Adidas Terrex nuevos + grupo "En Carrera | Running MDQ"

En `gas/index.html`:

- **Adidas Terrex Anylander**: 10mm drop / 27mm talón / 17mm antepié.
- **Adidas Terrex Freehiker 3**: 9.5mm drop (rango 9-10mm) / 42.5mm
  talón (rango 42-43mm) / 33mm antepié.
- **Adidas Terrex Skychaser Ax5**: 10mm drop / 32mm talón / 22mm
  antepié.

Los 3 con foto propia y agregados a `modelosTrail` (línea Terrex, son
de trail/hiking).

Grupo nuevo en el desplegable de registro/perfil: "En Carrera |
Running MDQ".

## 02/09/2026 17:30 — Respaldo si Cloudinary se cae

El fundador preguntó por un respaldo de texto para el logo por si se
cae el servicio, y de paso hizo notar algo más grande: **todas** las
fotos de zapatillas, las genéricas por marca, y hasta la imagen de
"Imagen no disponible" (`IMG_NO_DISPONIBLE`) están alojadas en
Cloudinary — si el servicio tiene una caída completa, no se rompe solo
el logo, se rompe toda la parte visual de la app a la vez, íconos
rotos por todos lados.

No se migró nada de lugar (sería un esfuerzo grande para un riesgo de
baja probabilidad) — en cambio, se agregó un respaldo en dos frentes,
usando el evento `onerror` de `<img>`:

**Logos** (`gas/index.html` ×4: Login, Registro, encabezado del
dashboard, "Elegí tu contraseña nueva"; `gas/admin.html` ×1;
`pwa/index.html` ×1, el splash): si la imagen no carga, cae al mismo
texto+CSS con el que arrancó el proyecto (skew, plata/amarillo) — ya
no vive en el CSS compartido (se había limpiado al pasar al logo real,
ver 31/08), así que quedó como bloque inline al lado de cada `<img>`,
oculto hasta que haga falta.

**Fotos de zapatillas** (`gas/index.html`, tarjeta activa, Locker, y
preview de "Nueva zapatilla"): nueva `_localImgFallback()`. Si la foto
real falla, primero prueba con `IMG_NO_DISPONIBLE` (la genérica de
siempre); si ESA también falla (Cloudinary caído del todo), cae a un
SVG armado directo en el HTML con `data:` URI — no pide nada a ningún
servidor, así que no puede fallar por el mismo motivo que las demás.

## 02/09/2026 12:50 — Skechers Max Cushioning Propulsion: foto propia + drop

En `gas/index.html`: agregada la foto propia del modelo (`modelImages`,
antes usaba la genérica de Skechers) y sus datos de drop (8mm / talón
38mm / antepié 30mm) en `dropData`. Es zapatilla de calle, no se
agregó a `modelosTrail`.

## 02/09/2026 09:46 — PRUEBA (ajuste): "Powered by Open Sports" más chico

El fundador probó en el celu desde Instagram (con
`edragotto@hotmail.com`) y se veía grande, en Login y en el pie del
dashboard. Bajado de 0.9rem a 0.72rem en `_pintarPoweredBy()`
(`gas/index.html`) — afecta a los dos lugares porque comparten la
misma función. Sigue dentro del mismo checkpoint de vuelta (`dcbc68f`).

## 02/09/2026 09:18 — Prueba Open Sports acotada solo al usuario demo

El fundador notó que `pwa/index.html` está online para usuarios
reales (no es solo demo) y la prueba de "Powered by Open Sports" no
puede quedar ahí para todo el mundo. Dos cambios:

**`pwa/index.html`**: el splash vuelve a decir "Powered by Huella
Runner MDQ" (letra amarilla en "Huella Runner", como siempre) para
todos los usuarios. Se conserva la mejora que salió de la prueba: el
texto entra con zoom-in a los 0.3s en vez de aparecer de golpe sin
color.

**`gas/index.html`**: Login, Registro y pie del dashboard vuelven a
mostrar "Huella Runner MDQ" por defecto — "Powered by Open Sports"
queda solo para `edragotto@hotmail.com`. Cómo se decide en cada
pantalla:
- Login y Registro son pre-login (no se sabe todavía quién es hasta
  que se escribe el email) — nueva función `_pintarPoweredBy()`,
  enganchada a `oninput`/`onblur` de `#log-email` y `#reg-email`:
  si lo que se va escribiendo coincide con el email demo, cambia en
  vivo a Open Sports (texto, colores y logo 5% más chico); cualquier
  otro valor (o campo vacío) se queda en Huella Runner.
- Pie del dashboard: ya logueado, se decide directo por
  `currentUserEmail` al entrar (`loadDashboard()`).

Sigue dentro del mismo checkpoint de vuelta (`dcbc68f`) para cuando se
quiera sacar la prueba del todo.

## 02/09/2026 08:53 — PRUEBA (ajuste): sacado el justify feo, letra bien más grande

El fundador mandó captura: el `text-align-last:justify` del cambio
anterior quedaba mal — estiraba "POWERED", "BY", "OPEN" y "SPORTS"
con espacios forzados entre sí para llenar el ancho, se veía raro.
Sacado, y en cambio subida la letra en serio (0.62rem → 0.9rem) para
que se acerque al ancho del logo de forma natural, sin estirar nada.
Sigue dentro del mismo checkpoint de vuelta (`dcbc68f`).

## 02/09/2026 08:45 — PRUEBA (ajuste): "Powered by Open Sports" más grande en Login/Registro

A pedido del fundador viendo la captura del celu — el texto se veía
chico. Subido de 0.5rem a 0.62rem (mismo tamaño que ya usa el
"Powered by" del pie del dashboard). Sigue dentro del mismo checkpoint
de vuelta (`dcbc68f`).

## 02/09/2026 08:19 — PRUEBA (ajuste): splash con "Powered by" invisible + Login/Registro al ancho del logo

Dos arreglos sobre la prueba de recién, todavía dentro del mismo
checkpoint de vuelta (`dcbc68f`).

**Bug real en el splash de la PWA**: al sacarle el `color: #555` a
`.splash-sub` para poder pintar "Open" de rojo y "Sports" de amarillo
por separado, quedó sin color la palabra "Powered by" — se veía negra
sobre el fondo casi negro, invisible. Además la animación (zoom-in con
1s de espera + 0.5s de duración, terminaba a los 1.5s) no llegaba a
mostrarse entera: el splash se tapa con la app a los 1.2s
(`setTimeout(irALaApp, 1200)`), así que se cortaba a la mitad. Ahora:
color gris visible (`#999`) para "Powered by", texto un poco más
grande (0.65rem → 0.78rem), y la animación arranca a los 0.3s y dura
0.6s (termina a los 0.9s) — se ve completa con margen antes de que
entre la app.

**Login y Registro**: el logo y el texto "Powered by" ya tenían el
mismo ancho de *contenedor* (70%, máx. 280px), pero el logo (imagen)
llena ese contenedor de punta a punta y el texto, al estar centrado,
no — quedaba visiblemente más angosto que el logo. Arreglado con
`text-align-last: justify` (estira el texto con los espacios entre
palabras hasta ocupar el ancho completo), más el logo un 5% más chico
(70%→66%, 280px→266px) para que las dos líneas queden mejor
proporcionadas.

## 02/09/2026 08:00 — PRUEBA: "Powered by Open Sports" en Login, Registro, splash y pie del dashboard

**Reversible** — ver el checkpoint justo abajo (commit `dcbc68f`) para
volver a "Powered by Huella Runner MDQ" si la prueba no convence.

Simulación para mostrarle a Open Sports en la reunión cómo se vería su
marca integrada a la app, sin tocar el logo todavía (eso lo definimos
después, a pedido del fundador). Cambiado el texto "Powered by Huella
Runner MDQ" por "Powered by Open Sports", con los mismos colores de
marca que ya usa el botón "Ver en tienda" (`.cf-btn-opensports` en
`gas/index.html`): rojo `#D12127` para "Open", amarillo `#FFE600` para
"Sports", misma tipografía (Montserrat, cursiva) que tenía "Huella
Runner".

4 lugares tocados:
- `gas/index.html`: Login, Registro y pie del dashboard.
- `pwa/index.html`: splash de entrada — de paso, el texto ahora
  aparece con una animación de zoom-in (opacity + scale) 1 segundo
  después de que se ve el logo, para que la marca de Open Sports entre
  con un poco más de impacto en vez de aparecer de golpe.

## 02/09/2026 08:00 — Checkpoint de respaldo antes de la prueba "Powered by Open Sports"

Commit de referencia `dcbc68f`, punto "conocido bueno" confirmado por
Esteban antes de tocar `gas/index.html` y `pwa/index.html` para
simular cómo se vería la app con "Powered by Open Sports" en vez de
"Powered by Huella Runner MDQ" — pensado para mostrarle a Open Sports
en la reunión, no para quedar así en producción. Mismo mecanismo ya
usado antes con esta misma idea (agosto, "PRUEBA v1/v2/v3 Naming
Rights Open Sports") y con el experimento del iframe (12/08).

Si la prueba no convence: volver al estado de `dcbc68f` en
`gas/index.html` y `pwa/index.html`.

## 01/09/2026 11:47 — "Powered by" achicado al ancho del logo

A pedido del fundador, viendo capturas del celu: en Login y Registro
(`gas/index.html`) y en el splash de entrada (`pwa/index.html`), el
texto "Powered by Huella Runner MDQ" se veía más ancho que el logo de
abajo — quedaba raro visualmente, como si no fueran del mismo bloque.

Arreglado poniéndole al texto el mismo ancho que ya usa el logo (70%
del contenedor / 80% en la PWA, con el mismo máximo de 280px,
centrado) y bajándole un poco el espacio entre letras para que entre
cómodo en una sola línea. El "Powered by" del pie del dashboard (sin
logo al lado) se dejó como estaba — no tenía con qué alinearse.

## 01/09/2026 11:01 — Fix: atajos de Insights mandaban a "Todos" en vez del segmento

BUG real, encontrado charlando con el fundador sobre qué mejorar del
panel admin (a raíz de la pregunta "¿el desplegable de notificación no
tiene inactivos?" — el segmento sí existe, el problema era otro).

En `gas/admin.html`, la sección de Insights tiene cards con botones de
acción rápida ("Ver y notificar", "Filtrar inactivos"). Dos de esos
botones llamaban a `irANotificar('todos', mensaje)` — abrían la
pestaña **Todos** con el mensaje ya escrito, en vez de la pestaña
**Segmento** con el grupo correcto seleccionado. Si el admin no se
daba cuenta y tocaba "Enviar", el mensaje pensado para "zapas en
alerta" o "inactivos" le llegaba a **todos los usuarios registrados**.

Arreglado con una función nueva, `irANotificarSegmento(segmento,
mensaje)`, que abre la pestaña Segmento y deja el segmento correcto
(`alerta` o `inactivos`) ya elegido — el admin ve el conteo real de
destinatarios antes de mandar. El card de "usuarios sin zapatillas"
sigue apuntando a "Todos" a propósito (no hay segmento para eso en el
backend, y ya estaba bien rotulado "Notificar a todos").

## 31/08/2026 12:36 — Logo: cambio de color

El fundador pasó dos imágenes nuevas (mismo logo, paleta de color
distinta) para reemplazar las subidas hace un rato. Actualizadas las
URLs de Cloudinary en los mismos 3 archivos:

- **`gas/index.html`**: Login/Registro (2 líneas) y encabezado de la
  app logueado (1 línea).
- **`gas/admin.html`**: encabezado del panel (1 línea).
- **`pwa/index.html`**: splash de entrada (2 líneas).

## 31/08/2026 12:11 — Logo nuevo (imagen real) en vez de texto+CSS

Cambio visual en los 3 frentes de la app — se reemplaza el logo hecho
con texto y CSS ("HUELLA" plata + "RUNNER" amarillo/neón inclinados)
por la imagen real del logo nuevo, alojada en Cloudinary.

- **`gas/index.html`**: Login/Registro (logo grande, 2 líneas) y
  encabezado de la app ya logueado (logo chico, 1 línea, en
  `.nav-logo-inline`). Limpiado el CSS que quedó sin uso
  (`.logo-open`, `.logo-sports`, `.logo-runbike`, `.logo-powered`,
  `.logo-name-row`).
- **`gas/admin.html`**: encabezado del panel — reemplaza
  `.adm-logo-text`, sacado del CSS.
- **`pwa/index.html`**: pantalla de splash al abrir la app — logo
  grande en vez del ícono cuadrado + texto "HUELLA RUNNER". Sacado
  `.splash-title` y `.splash img` del CSS (sin uso).

Dos imágenes distintas en Cloudinary: una versión "1 línea" (logo
chico, para encabezados) y otra "2 líneas" (logo grande, para
Login/Registro y splash).

## 31/08/2026 11:19 — Drop de Puma Foreverrun Nitro 2 W

`dropData{}` (`gas/index.html`): 10mm drop / 38mm talón / 28mm
antepié — el modelo mujer agregado hoy mismo.

## 31/08/2026 10:38 — Puma Foreverrun Nitro 2 W

Modelo nuevo en `catalogo{}` (`gas/index.html`) — variante mujer del
Foreverrun Nitro 2 que ya estaba, con foto propia. Sufijo "W" (no
"M"), mismo criterio ya usado en Bondi 9 W / Cayano 32 W.

## 31/08/2026 09:39 — 7 grupos de running más (los "dudosos" confirmados)

En `gas/index.html`, a pedido del fundador: de los 9 casos dudosos de
la tanda anterior, confirmó 7 y descartó 2 — `runhub.uy` (es de
Uruguay, no de acá) y `running_kclips` (parece una cuenta de
contenido/clips de running, no un grupo de entrenamiento).

Agregados: AG Running Team, Ciro Team Entrenamientos, Ezeiza Run,
Mariana Mendiburu Running Team (Lobos), MT Running, MyP Run Trail,
Oxigeno4.

Nota: algunos de estos nombres se armaron a partir del nombre de
usuario de Instagram (no había un nombre de fantasía confirmado en el
listado original) — si alguno no es el nombre exacto del grupo,
avisar para corregirlo.

## 31/08/2026 09:35 — 9 grupos de running nuevos en el desplegable

En `gas/index.html` (`<select id="reg-grupo">`, compartido con Mi
Perfil), a pedido del fundador. Pasó un listado largo de cuentas de
Instagram (nombre de usuario + nombre visible) y se filtró en dos
pasos: primero separando grupos reales de cuentas de personas
individuales (aunque mencionaran "running" en el nombre), después
sacando duplicados y casos dudosos (cuentas de contenido/clips,
servicios como venta de sujeta-dorsales, o cuentas que podían ser la
personal de quien organiza un grupo en vez del grupo en sí — esos
quedaron afuera por ahora, pendientes de que el fundador los
confirme).

Agregados: Conquistando KM Running Team, Cuerpos en Movimiento Team,
Fenix Team, Kona Team, RG Running Team, Running Group General Pirán,
San Pedro Trail Running, Team Physical Runners (Cosquín), Treinorun
Running Team. ("Necochea Running" no se agregó de nuevo — ya estaba
en la lista.)

## 30/08/2026 09:59 — Fix: km con ruido de coma flotante (ej. "77.86999999999999 km")

BUG real. El fundador vio en una zapatilla real "77.86999999999999 km
/ 950 km" en vez de "77.87 km". Causa: al sumar km con decimales
muchas veces seguidas (5.3, 10.5, etc.), JavaScript acumula el error
de coma flotante estándar del lenguaje (0.1 + 0.2 no da exactamente
0.3 en ninguna computadora) — con el tiempo eso queda guardado tal
cual en la columna KM_Actuales del Sheet.

Arreglado en dos frentes:

- **De acá en más, se guarda limpio**: nuevo `_kmRedondeado()`
  (`trail-points.gs`) — redondea a 2 decimales antes de guardar
  KM_Actuales. Aplicado en `_sumarKmYVerificarUmbral()`
  (trail-points.gs) y en `deleteTraining()` / `editarEntrenamiento()`
  (codigo.gs) — los 3 lugares donde se escribe ese campo.
- **Lo que ya estaba guardado con ruido, se ve bien igual**: nuevo
  `_fmtKm()` en `gas/index.html`, aplicado en todos los lugares donde
  se muestra km — la tarjeta de "Mis Zapas", el Locker, compartir
  zapatilla, la imagen para compartir, el historial de entrenamientos,
  el toast de "+X km guardados" y el mensaje de confirmación al
  borrar. Redondea a 2 decimales sin dejar ceros de más (78 se ve
  "78", no "78.00"). Con esto, aunque un dato viejo siga "sucio" en el
  Sheet, en la app siempre se ve prolijo — y se termina de limpiar
  solo la próxima vez que se le sume o edite km a esa zapatilla.

## 29/08/2026 23:28 — Notificaciones del panel admin: opción de mandarlas también por email

A pedido del fundador (después de hablar sobre publicidad dirigida en
Instagram y por qué mandar DM automáticos rompe las reglas de la
plataforma): el email queda como el canal manual para mensajes más
personalizados desde el panel, sin tocar Instagram. El resto de la
comunicación automática (cumpleaños, zapas en alerta) sigue siendo
solo por la app, como hasta ahora.

- `gas/codigo.gs`: `enviarNotificacion()` acepta un 7mo parámetro
  opcional `tambienEmail` — si viene en `true`, además de guardar la
  notificación en la app, le manda el mismo mensaje por mail a cada
  destinatario (mismo estilo visual que los mails de bienvenida y
  recuperación de contraseña que ya existían). Un error de mail
  puntual no frena el resto del envío, se loguea y sigue.
- `gas/admin.html`: nuevo checkbox "✉️ También por email" en "Enviar
  notificación" (funciona con las 4 pestañas: Todos / Por grupo /
  Individual / Segmento).
- Recordatorio para el fundador: Gmail normal permite hasta 100 mails
  por día desde Apps Script — no es un problema con la base de
  usuarios actual, pero es un techo a tener en cuenta si el envío
  "a todos" se usa seguido con una base mucho más grande.

## 28/08/2026 13:07 — New Balance Hierro v9 + etiqueta Trail/Calle en el desplegable

En `gas/index.html`, a pedido del fundador:

- **New Balance Fresh Foam X Hierro v9**: modelo nuevo en `catalogo{}`
  — primera zapatilla de trail de esta marca en el catálogo (hasta
  ahora New Balance solo tenía modelos de ruta) — con foto propia.
- **Etiqueta Trail/Calle en el desplegable**: al elegir marca en
  "Nueva zapatilla", cada modelo del desplegable ahora se ve como
  "Modelo (Trail)" o "Modelo (Calle)", para ayudar a elegir. A
  propósito **solo en el desplegable, no en la tarjeta de "Mis
  Zapas"** — el fundador lo pidió puntualmente así. Nuevo
  `modelosTrail{}` (set con los ~34 modelos de trail, clasificados por
  el fundador) + `_esTrail(marca, modelo)`. Solo cambia el texto
  visible del `<option>` — el valor que se guarda en el Sheet (columna
  Modelo) sigue siendo el nombre limpio de siempre, sin el sufijo.

## 27/08/2026 09:08 — Fix: fecha en inglés en el historial de notificaciones

BUG real, en `gas/admin.gs`. El historial de notificaciones del panel
admin ("Ver historial completo") mostraba fechas así: *"Wed Aug 26
2026 21:36:00 GMT-0300 (hora estándar de Argentina)"* — el `toString()`
nativo de un objeto Date de JavaScript. Causa: `enviarNotificacion()`
guarda la Fecha como texto formateado, pero Google Sheets a veces
convierte esa celda sola a un Date real (mismo tipo de bug que ya
afectó al kilometraje y a la fecha de nacimiento), y
`getHistorialNotificaciones()` hacía `.toString()` directo sobre eso
sin chequear.

Nuevo `_formatFechaCortaConHora()` (reusa `_celdaADate()`, que ya
entiende los dos formatos) muestra siempre **dd/MM/aa hh:mm** — ej.
"26/08/26 21:36" — corto, en español, sin importar cómo haya quedado
guardada la celda.

## 27/08/2026 08:27 — Drop de Terrex Agravic 3 y Adizero Evo SL

En `gas/index.html`, `dropData{}`: agregados Adidas Terrex Agravic 3
(8mm drop / 31mm talón / 23mm antepié) y Adizero Evo SL (6mm drop /
38.5mm talón / 32.5mm antepié) — los dos modelos que se agregaron ayer
al catálogo.

## 26/08/2026 18:15 — Adidas Terrex Agravic 3 (nueva) + foto de Adizero Evo SL

En `gas/index.html`, a pedido del fundador — surgió al revisar las
zapatillas de una usuaria real (Luli Blanco) desde el nuevo botón 👟
del panel admin:

- **Terrex Agravic 3**: no existía en el catálogo (solo la 4).
  Agregada a `catalogo{}`, con foto propia.
- **Adizero Evo SL**: ya estaba en el catálogo, pero sin foto propia
  (caía en la genérica de Adidas). Agregada.

## 26/08/2026 13:10 — Botón de Open Sports activo para un usuario de muestra

A pedido del fundador, de cara a la reunión con Open Sports: en
`gas/index.html`, `edragotto@hotmail.com` ahora ve el botón "Ver en
tienda" de Open Sports activo (el mismo diseño ya usado para San
Luis), sin el botón de Todo Trail. San Luis sigue igual, con los 2
botones activos. Para cualquier otro usuario no cambia nada — sigue
"Próximamente". Es una excepción puntual por email, para tener algo
andando para mostrar en la demo — se saca cuando haya un sponsor real
confirmado (ver `docs/plan-boton-tienda-por-provincia.md`).

## 26/08/2026 12:42 — Panel admin: botón 👟 para ver las zapatillas de un usuario

A pedido del fundador: antes, para ver qué zapatillas tenía cargadas
una persona había que ir directo a la pestaña "Zapatillas" del Sheet y
filtrar a mano por su email. Ahora, en "Usuarios registrados", cada
fila (tabla de escritorio) o tarjeta (mobile) tiene un botón 👟 nuevo,
al lado del de notificar, que abre una ventanita con la lista de esa
persona: marca, modelo (+ alias si tiene), talle, género, km
actual/límite y estado (Normal/Positivo/Bajo/Crítico, o "Archivada"),
coloreado igual que el semáforo que ya usás en Alertas/Insights.

- `gas/admin.gs`: nueva `getZapatillasDeUsuario(token, email)` —
  requiere token de admin, devuelve activas y archivadas de esa
  persona, más recientes primero.
- `gas/admin.html`: nuevo modal (`uz-modal-overlay`) + `verZapasUsuario()`
  / `renderZapasUsuario()` / `cerrarModalZapas()`.

## 26/08/2026 12:27 — Última tanda de dropData{}: 22 modelos más

En `gas/index.html`, a pedido del fundador: cargados los últimos 22
modelos que faltaban — Dynafit (1), Joma (1), La Sportiva (3), Nnormal
(3), Osx (1), Brooks (1), On (1), Puma resto (9), Topper (1), Under
Armour (1).

Con esto quedan **107 de las 108 zapas con foto propia** con dato de
Drop/Talón/Antepié cargado — solo queda afuera **Adidas Zenboost**,
porque el fundador confirmó que no tiene especificaciones técnicas de
running estandarizadas (es un modelo orientado a casual wear). Las 48
zapas restantes del catálogo (las que caen en la foto genérica de
marca, o sin ninguna foto) siguen sin dato — se puede sumar más
adelante si en algún momento se les consigue foto propia también.

## 26/08/2026 11:09 — Cajita de Drop/Talón/Antepié en las tarjetas + 3 typos corregidos

En `gas/index.html`, a pedido del fundador:

- **Nueva cajita de dato técnico** en la tarjeta de "Mis Zapas": Drop,
  altura de talón y de antepié, arriba a la derecha, adentro de la
  foto — transparente, sin emojis, letra chica (ajustado en varias
  vueltas de muestra antes de ir al código real). Nuevo `dropData{}` +
  `getDropInfo(marca, modelo)`, mismo criterio de clave que
  `modelImages{}`. Si un modelo no tiene el dato cargado, la cajita
  simplemente no aparece — no bloquea nada.
- **Cargados 85 modelos** con drop/talón/antepié: Adidas (16, Zenboost
  quedó afuera por no tener specs estándar), Nike (17), Saucony (13),
  Asics (11), Hoka (19), New Balance (2), Salomon (7).
- Cuando el aviso de "zapa en zona crítica" (mismo rincón, arriba a la
  derecha) también está visible, la cajita de drop se corre para abajo
  para no superponerse (`.cf-drop-box-shifted`).
- **3 nombres de modelo corregidos** en `catalogo{}` — typos viejos
  que salieron a la luz al cruzar los datos de drop contra los
  nombres reales de fábrica:
  - Asics "Cayano 32" → "**Kayano 32**" (el nombre real de Asics; no
    se tocó "Cayano 32 W", queda como estaba a pedido del fundador).
  - Asics "Soniblast" → "**Sonicblast**".
  - Hoka "Match 6" → "**Mach 6**".
  `modelImages{}` actualizado con las mismas claves nuevas — las fotos
  no cambiaron, solo la clave que las liga al modelo.

## 26/08/2026 10:05 — Salomon S/LAB Genesis 2

Modelo nuevo en `catalogo{}` (`gas/index.html`), con foto propia.

## 26/08/2026 09:25 — Salomon Spectur 3

Modelo nuevo en `catalogo{}` (`gas/index.html`), con foto propia — a
pedido del fundador, se le había pasado por alto en la tanda anterior.

## 26/08/2026 09:19 — Marca nueva Topper + Puma Scend Pro 2 + foto nueva de Salomon Ultra Flow 2

En `gas/index.html`, a pedido del fundador:

- **Topper (marca argentina), nueva de verdad** — no existía ni en el
  catálogo ni en el desplegable. Sumada a `catalogo{}`, al `<option>`
  fijo de `<select id="shoe-marca">`, y a `brandImages{}` con su
  genérica. Mismo cuidado que la vez que "On" no aparecía por faltarle
  el `<option>` del desplegable (ver 17/08/2026). Primer modelo:
  **Stance 3**, con foto propia.
- **Puma Scend Pro 2** — modelo nuevo, agregado a `catalogo{}` con foto
  propia (de paso, ya no depende de la genérica de Puma agregada hoy
  más temprano).
- **Salomon Ultra Flow 2** — no era nueva, ya estaba en el catálogo con
  foto propia. El fundador pasó una foto distinta y pidió reemplazarla;
  reemplazada en `modelImages{}`.

## 25/08/2026 16:12 — Foto genérica de Puma

Agregada a `brandImages{}` en `gas/index.html` — Puma era una de las
pocas marcas sin genérica cargada (junto con Brooks), así que sus
modelos sin foto propia (Deviate Nitro 3 Wtr+, Deviate Nitro Elite 3,
Electrify Nitro 3, Velocity Nitro 4 Digitokyo) mostraban "imagen no
disponible" en vez de al menos una zapatilla Puma cualquiera, como
pasa con el resto de las marcas. Detectado en la auditoría de las 152
zapatillas del catálogo — de esas 48 sin foto propia, estas 4 eran las
únicas sin ni siquiera la genérica.

## 25/08/2026 12:40 — Panel admin: nueva "franja de atención" arriba de todo

A pedido del fundador, pensando en cuando la base de usuarios crezca
(hoy ~19, pero no va a quedar así): en `gas/admin.html`, arriba de
"Resumen general", nueva franja con 3 contadores compactos y
clickeables — 🔥 Zapas en alerta, 🕵️ Sospechosos, 💤 Abandono real
(14+ días sin entrenar o nunca entrenaron). Cada uno lleva directo a
su sección al tocarlo, en vez de tener que bajar scrolleando por toda
la página para encontrar qué necesita revisión.

No pide nada nuevo al backend — reusa los mismos datos que ya cargan
`renderAlertas()`, `renderSospechosos()` y `cargarInsightsExtendidos()`
(nueva función `actualizarFranjaAtencion()` que solo pinta lo que ya
llegó). El contador de "Abandono real" usa el mismo dato que ya existía
en la tarjeta de Insight Comercial (14+ días sin entrenar, o nunca
entrenaron) — a propósito no el de "no entrenó hoy", que es un número
mucho más ruidoso y casi siempre alto.

## 24/08/2026 14:04 — Splash de entrada: sacado el ícono, queda solo el texto

A pedido del fundador. En `pwa/index.html`, en el bloque `.splash` (lo
que se ve después de tocar "Empezar" en el cartel de Instagram, antes
de que cargue la app): sacada la línea `<img src="./icons/icon-512.png"
...>`. Queda solo "HUELLA RUNNER" + "Powered by Huella Runner MDQ" + la
barra de carga, sin el ícono arriba.

## 24/08/2026 (mañana, seguimiento 2) — Foto de Nike Alphafly 3 Blueprint

Agregada a `modelImages{}` en `gas/index.html` — el modelo ya estaba
en el desplegable de Nike, sin foto propia (caía en la genérica). Ya
tiene su foto.

## 24/08/2026 (mañana, seguimiento) — Foto de Saucony Endorphin Speed 5

Agregada a `modelImages{}` en `gas/index.html` — el modelo que se
sumó ayer al desplegable ya tiene foto propia, deja de caer en la
genérica de Saucony.

## 24/08/2026 (mañana) — Cartel de Instagram: vuelto al texto de siempre + letra un poco más grande

Esteban pidió volver al texto anterior (antes del 26/8, la fecha
límite que habíamos puesto) — el mensaje del sorteo se sigue
comunicando en el posteo dedicado, no hacía falta duplicarlo en el
cartel de entrada. En `pwa/index.html`:

- Línea chica: vuelta a "Registrate en un minuto, cargá tus zapatillas
  y empezá a sumar los km de cada una."
- Tamaño de esa línea (`.iab-sub`): 0.8rem → 0.92rem, un poco más
  grande a pedido del fundador.

Se sirve directo en `huella-runner.vercel.app`, ya está en vivo.

## 23/08/2026 (noche, seguimiento) — Agregado Saucony Endorphin Speed 5

Sumado "Endorphin Speed 5" al desplegable de Saucony en `catalogo{}`
(`gas/index.html`) — no estaba, solo la "Endorphin Speed 4". Sin foto
propia por ahora, cae en la genérica de Saucony. Pendiente: el
fundador pasa la foto mañana para agregarla a `modelImages{}`.

## 23/08/2026 (noche) — Cartel de Instagram: mención del sorteo, TEMPORAL hasta el 26/8

Esteban lanzó un sorteo (meta: 100 registros de zapatilla + km) para
empujar la conversión de seguidores a usuarios reales — venía de una
racha difícil (1300 seguidores en 22 días, 15 usuarios reales) y en
vez de agrandar el proyecto (llevarlo a otros países) se decidió
primero resolver la conversión acá. El posteo del sorteo ya se publicó
sin anunciar el premio todavía (se revela al llegar a la meta).

Cambio en `pwa/index.html`: la línea chica del cartel de entrada desde
Instagram menciona ahora el sorteo y la fecha límite (26/8) en vez del
texto genérico de siempre — **es TEMPORAL**, queda anotado en el
comentario del código que hay que volver al texto anterior apenas pase
el 26/8, se haya completado la meta o no.

## 20/08/2026 (noche) — Mensaje para la Media Maratón de Buenos Aires (21K)

Nuevo `docs/mensaje-21k-buenos-aires.md`, para postear antes del
domingo. Ángulo: la carrera es solo la excusa, el logro real ya se
hizo en los meses de entrenamiento previo — "huella" aparece recién al
final, como guiño a la marca sin forzarlo antes. Tres versiones:

- Larga (posteo principal).
- Corta (para Historia).
- Una aparte para quienes no corren esta carrera puntual pero salen a
  entrenar igual ese día — para no dejarlos afuera del mensaje.

## 20/08/2026 (tarde) — Nuevo doc: seguimiento de modelos pendientes por tienda

Nuevo `docs/modelos-pendientes-por-agregar.md` — Esteban va a ir
pegando listados de zapatillas de distintos negocios (Todo Trail, Open
Sports, y los que sigan) para comparar contra `catalogo{}`. En vez de
depender de la memoria de la conversación (que se puede perder), cada
comparación queda anotada en este archivo, separada en "nuevos sin
duda", "dudosos" (puede ser el mismo modelo con otro nombre), "baja
prioridad" (generación vieja de un modelo que ya tenemos) y "marca
nueva" (la tienda vende una marca que ni siquiera existe en el
desplegable).

Primera tanda cargada: **Open Sports** (solo las primeras 5 de 24
páginas del sitio, falta terminar de revisar el resto). Nada de esto
se agregó todavía al catálogo real — es solo el registro de qué falta,
a la espera de que Esteban confirme qué suma.

De paso, detectado un posible typo propio: **"Cayano 32" (Asics)
debería decir "Kayano 32"** — Kayano es el nombre real del modelo,
"Cayano" no existe como línea de Asics. Pendiente de confirmar y
corregir (no se tocó el catálogo todavía).

## 19/08/2026 (noche) — Plan de testing de posteos (adaptación del 3:2:2) — guardado sin convencer del todo

Nuevo `docs/plan-testing-posteos-3-2-2.md`. Esteban preguntó cómo
aplicar el método de testing creativo 3:2:2 (de publicidad paga, Meta
Ads) pero con posteos orgánicos en vez de videos pagos. Se armaron 6
combinaciones (3 pares que aíslan copy, creativo y hook por separado)
en vez de las 12 automáticas del método original, ya que sin pago no
hay reparto automático de presupuesto — hay que postear en secuencia y
comparar a mano con las estadísticas de cada posteo.

**Importante:** Esteban pidió guardarlo igual, pero dijo explícitamente
que no lo convenció del todo. Queda documentado como referencia, no
para ejecutar tal cual sin retomar la charla primero.

## 19/08/2026 (tarde, seguimiento) — Versión pulida del pitch de Open Sports (email + DM)

Agregada a `docs/pitch-open-sports.md`: segunda vuelta más formal y
más corta, con dos formatos (email corporativo y DM/WhatsApp), pensada
específicamente para el tono de una empresa grande. Diferencia
principal con la versión anterior: lidera con el valor para Open
Sports desde el primer párrafo, y no menciona la cantidad de usuarios
actual en el primer contacto — no es deshonesto omitirlo (nadie
arranca un pitch con sus puntos débiles), solo no se ofrece ese dato
sin que lo pidan. Sigue siendo borrador, pendiente de que Esteban lo
pula.

## 19/08/2026 (tarde) — Dos pitches nuevos: Open Sports (formal) y tiendas regionales (beneficio como motor de crecimiento)

Borradores, pendientes de que Esteban los pula antes de usarlos.

- **Nuevo `docs/pitch-open-sports.md`**: mensaje específico para Open
  Sports (cadena grande, no una tienda chica). Ángulo: formalizar algo
  que ya pasa sin acuerdo (el botón "Ver en tienda" ya les manda
  tráfico) en vez de arrancar de cero. Incluye 2 preguntas clave para
  hacerles directo: si quieren aparecer a nivel país o solo donde
  tienen sucursal, y si les interesa un código de descuento exclusivo
  aunque hoy haya pocos usuarios.
- **`docs/pitch-tiendas-partnership.md`**: agregada una versión nueva
  ("el beneficio como motor de crecimiento") para tiendas
  regionales/locales sin sponsor hoy (ej. Rosario, Santa Fe). Ángulo
  distinto a las versiones anteriores: en vez de pedir el beneficio
  como premio por usuarios que ya existen, se plantea como lo que
  ayuda a conseguirlos — sigue siendo honesto sobre que hoy son pocos.

Importante: la pregunta de si Open Sports quiere aparecer solo donde
tiene sucursal o a nivel país queda abierta hasta que respondan —
`docs/plan-boton-tienda-por-provincia.md` hoy asume "solo sucursal"
como default, pero es un supuesto nuestro, no confirmado por ellos.

## 19/08/2026 (mediodía) — Plan documentado: botón de tienda por provincia (sin implementar todavía)

Nuevo `docs/plan-boton-tienda-por-provincia.md` — solo documentación,
no se tocó ningún archivo de código. Prepara el siguiente paso después
del DEV de San Luis (PR #152): generalizar el botón de tienda a **todas**
las provincias, no solo San Luis.

Mapeo confirmado por Esteban:
- **Open Sports activo**: Buenos Aires, Chubut, La Pampa, Neuquén, Río
  Negro (las 5 provincias con sucursal, según
  `docs/sucursales-open-sports.md`).
- **Todo Trail activo**: San Luis (ya armado).
- **Resto de las provincias, incluida CABA**: sigue "Próximamente" sin
  cambios — CABA queda afuera a propósito porque ninguna sucursal
  listada está en la Ciudad, todas son de la provincia de Buenos
  Aires.

Quedan sin resolver (documentado en el plan, no bloquean nada): si
Open Sports ofrece envío gratis en provincias sin sucursal (para
eventualmente activarlas igual), y la inconsistencia ya conocida en la
tabla de talles de Todo Trail. El doc también deja el esqueleto de
código (tabla `PROVINCIA_SPONSOR`) para que la implementación sea
rápida cuando se confirme arrancar.

## 19/08/2026 (mañana, seguimiento) — Checkpoint de respaldo + fix visual "SPORTS" corrido

**Checkpoint de respaldo:** Esteban probó el DEV de San Luis (PR #152)
desde la URL `/dev` de Apps Script (vista previa, sin publicar todavía
— nada de esto afectó usuarios reales) y le gustó. Pidió, como
costumbre del proyecto, dejar anotado a qué commit volver si en algún
momento decide que no. El commit de `main` **justo antes** del DEV de
San Luis es:

```
203944f482592c430cbe444405e498be6fbf2f84
```

Si hace falta revertir: pedirlo acá, se hace un `git revert` del PR
#152 (deshace solo ese cambio, sin tocar nada de lo que vino
después) y se abre como PR nuevo. Importante: esto es sobre el
repositorio — no afecta lo que ven los usuarios reales hasta que
Esteban pegue el archivo resultante en Apps Script y publique una
nueva versión.

**Fix visual:** de paso, Esteban notó que "SPORTS" se veía corrido
como un milímetro respecto a "OPEN" en el botón de tienda. Causa: el
emoji 🛒 tiene una caja de línea más alta que el texto solo, y sin un
`line-height` fijo, el `<span>` de "SPORTS" quedaba centrado con una
métrica levemente distinta a la del resto del botón. Agregado
`line-height: 1` a `.cf-btn-opensports` y, preventivamente, a
`.cf-btn-todotrail` (mismo patrón, mismo riesgo).

**Pendiente, no se tocó hoy:** activar el botón de Open Sports para
las provincias donde sí tiene sucursal (ver
`docs/sucursales-open-sports.md`), y definir qué pasa en las
provincias sin sucursal donde la compra sería solo online (¿envío
gratis confirmado? no lo sabemos todavía). Eso es un paso más grande
que este fix, queda para la próxima sesión.

## 19/08/2026 (mañana) — DEV: botones de tienda sponsor para San Luis (Open Sports + Todo Trail)

Charla sobre modelos de negocio con auspiciantes: en vez de migrar todo
a un solo sponsor nacional, Esteban prefiere quedarse dueño de Huella
Runner y sumar sponsors locales en las provincias donde Open Sports no
tiene sucursales (ver `docs/sucursales-open-sports.md` — no cubre
Santa Fe, Córdoba, San Luis, etc.). Primer caso de prueba: **San
Luis**, con Todo Trail como sponsor local.

Cambios en `gas/index.html`:
- Nueva variable `currentUserProvincia`, cargada una vez en
  `loadDashboard()` (vía `getPerfilUsuario`) antes de pintar las
  zapatillas.
- En cada zapatilla: si `currentUserProvincia === 'San Luis'`, se
  muestran **2 botones activos** debajo de Sumar KM/Historial — Open
  Sports y Todo Trail — en vez del botón gris "Próximamente" de
  siempre. Ambos abren la tienda filtrada por género y talle de esa
  zapatilla puntual, usando las funciones `irATiendaSponsor()` e
  `irATodoTrail()` que ya estaban armadas en el código pero apagadas.
- Botón de Todo Trail: tipografía/color de su marca ("TODO" blanco +
  "TRAIL" naranja `#FF7A1A`), sin usar su isotipo de triángulos — a
  pedido del fundador.
- **Para cualquier otra provincia, no cambia nada** — sigue el botón
  "Próximamente" de siempre.

**Pendiente de verificar, no se tocó hoy:** la tabla de conversión de
talle EU→AR/cm que usa `irATodoTrail()` tiene al menos una
inconsistencia con un link real que pasó Esteban (AR 42 figura como
27cm en el código, pero el link real de Todo Trail usaba 28cm para ese
mismo talle) — si el filtro de talle no coincide en la tienda real,
revisar esa tabla completa con Todo Trail.

## 17/08/2026 (noche, seguimiento) — Pantalla de Login: menos texto debajo del botón

Esteban mandó dos capturas de la pantalla de Login real, pidiendo
sacar contenido que quedaba largo antes de llegar a "Próximamente" y
"Ver legales". En `gas/index.html`, dentro de `view-login`, se sacó:

- El párrafo "Solo pedimos tu mail — y podés borrar tu cuenta cuando
  quieras, desde Mi Perfil."
- El bloque completo "Huella Runner · MDQ · ARG" (título + separador)
  y el texto "Gestioná tus zapatillas running y registrá cada
  kilómetro recorrido."

Queda: los campos de Email/Contraseña, "Iniciar Sesión", "¿No tienes
cuenta? Regístrate", "¿Olvidaste tu contraseña?", y directamente
"Próximamente: acceso exclusivo a ofertas y beneficios con marcas
líderes en running." + "Ver legales" — más arriba que antes, sin el
texto de relleno en el medio. Pendiente: Esteban lo pega en Apps
Script mañana.

## 17/08/2026 (noche) — Cartel de Instagram: de "ver" a "probar", con reaseguro de rapidez

Esteban confirmó en el celu que el cambio del cartel del 15/08 ya
estaba en vivo, y pidió una segunda vuelta de texto combinando todo lo
hablado en la sesión (honestidad, foco en la acción, atacar la excusa
de "esto me va a llevar rato"). Cambios en `pwa/index.html`:

- Texto principal: "Un toque y ves cuántos km lleva tu zapatilla" →
  **"Probá Huella Runner"** (invitación en vez de descripción pasiva).
- Agregada una línea chica debajo: **"Registrate en un minuto, cargá
  tus zapatillas y empezá a sumar los km de cada una."** — apunta
  directo a la fricción mental de "esto me va a llevar rato".
- Botón: "Ver mis zapatillas" → **"Empezar"** (ya no asume que la
  persona tiene zapatillas cargadas).
- Se sirve directo en `huella-runner.vercel.app`, no requiere Apps
  Script.

## 15/08/2026 (tarde) — Cartel de Instagram: gancho de valor en vez de aviso técnico

Charlando sobre por qué los 700 seguidores/8,1 mil vistas de Instagram
no se traducen en gente usando la app: el cartel que ve alguien al
entrar desde Instagram ("Estás entrando desde Instagram. Leé tranquilo
y tocá el botón...") es un aviso técnico, no da ningún motivo para
tocar el botón — y encima venía con un bloque extra de "cómo instalar"
que sumaba fricción justo en el peor momento (la entrada).

Cambios en `pwa/index.html`:
- Texto del cartel: de aviso técnico a gancho de valor — *"Un toque y
  ves cuántos km lleva tu zapatilla."* Botón: "Ver mis zapatillas →"
  (antes "Continuar →").
- Sacado el bloque de instrucciones de instalación (2 pasos) — esa
  info se va a comunicar en un posteo de Instagram aparte, no en el
  punto de entrada.
- Este archivo se sirve directo en `huella-runner.vercel.app` — se
  actualiza solo al pushear a `main`, no requiere pegar nada en Apps
  Script.

## 14/08/2026 (tarde) — Fotos para los 4 modelos que no tenían ninguna imagen

Esteban pidió un listado de todo el catálogo marcando qué modelos no
tienen foto propia, para priorizar. De los 151 modelos, 98 tenían foto
propia, 45 sin foto propia caían en la genérica de la marca, y 8
quedaban sin ninguna imagen (ni propia ni genérica) porque Brooks y
Puma no tienen foto genérica de marca cargada — mostraban el cartel
"imagen no disponible". Esteban pasó 4 fotos (Imgur) para las más
fáciles de conseguir, agregadas a `modelImages{}`:

- **Brooks Levitate 5**
- **Puma Deviate Nitro 2**
- **Puma Deviate Nitro 3 Digitokyo**
- **Puma Foreverrun Nitro** (distinto de "Foreverrun Nitro 2", que ya
  tenía foto)

Quedan sin foto, mismo motivo (sin propia ni genérica): Puma Deviate
Nitro 3 Wtr+, Puma Deviate Nitro Elite 3, Puma Electrify Nitro 3, Puma
Velocity Nitro 4 Digitokyo — 4 de los 12 modelos de Puma. Más barato a
futuro: conseguir una foto genérica de marca para Puma (arregla estas
4 de una sola vez) en vez de una por una.

## 14/08/2026 (mediodía, seguimiento) — Fotos (Imgur) para los 3 modelos de hoy

Esteban pasó 3 links de Imgur, uno por modelo, en el mismo orden en que
se habían agregado (confirmado con él antes de cargarlos, porque este
entorno no pudo abrir Imgur para verificar — está bloqueado por la
política de red del sandbox remoto). Agregados a `modelImages{}` en
`gas/index.html`:

- **Hoka Speedgoat 7** → `hoka_speedgoat_7`
- **Nnormal Kjerag 2** → `nnormal_kjerag_2`
- **Salomon Aero Glide 4 GRVL** → `salomon_aero_glide_4_grvl`

Ya no caen en la genérica de marca, tienen foto propia.

## 14/08/2026 (mañana) — 3 modelos nuevos: Hoka Speedgoat 7, Nnormal Kjerag 2, Salomon Aero Glide 4 GRVL

Esteban pasó otra lista larga para filtrar. De todos los modelos, la
mayoría ya estaban en el catálogo (Speedgoat 6, Mafate 5, Mafate X,
Torrent 4, Tomir 2.0, Ultra Glide 4, Ultra Flow 2, Genesis, Prodigio
Pro M/Max/W, Challenger ATR 8, Xodus 4, Libertador). Genuinamente
nuevos, 3, agregados a `catalogo{}` en `gas/index.html` (orden
alfabético, sin foto propia todavía — caen en la genérica de marca):

- **Hoka Speedgoat 7** — generación siguiente al Speedgoat 6 que ya
  estaba.
- **Nnormal Kjerag 2** — versión más nueva del "Kjerag" a secas que ya
  estaba.
- **Salomon Aero Glide 4 GRVL** — combinación nueva; ya existían
  "Aero Glide 4" (ruta) y "Aero Glide 3 GRVL" (gravel) por separado.

Quedó afuera de la lista una bota de trekking (Hoka Anacapa Breeze
Mid) — no es zapatilla de running, no se agregó.

## 13/08/2026 (tarde, seguimiento) — BUG real: "On" no aparecía + todos los desplegables de modelo ordenados alfabéticamente

Esteban ya había pegado y publicado el cambio anterior (que sumaba la
marca "On"), pero "On" seguía sin aparecer para elegir. Causa real
encontrada: la lista de marcas del desplegable
(`<select id="shoe-marca">`) es una lista de `<option>` fija, escrita
directo en el HTML — está separada del objeto `catalogo{}` (que solo
define qué MODELOS tiene cada marca una vez que ya la elegiste).
Agregar "On" a `catalogo{}` no la hacía aparecer como opción elegible,
porque el desplegable de marca ni sabía que "On" existía. Agregada la
opción que faltaba.

De paso, a pedido de Esteban, se ordenaron alfabéticamente los modelos
de **todas** las marcas dentro de `catalogo{}` (Adidas, Nike, Puma,
Asics, Hoka, Saucony, Salomon, Fila, New Balance, Skechers) — antes
estaban en el orden en que se fueron agregando con el tiempo, sin
ningún criterio, lo que hacía más difícil encontrar un modelo
puntual en desplegables largos (Adidas tiene 29 modelos, Nike 23).
Se usó orden alfabético "natural" (Clifton 8 antes que Clifton 10, no
al revés como saldría con orden de texto puro) para que se sienta
intuitivo. Verificado con un chequeo automático que no se perdió
ningún modelo en el reordenamiento.

**No se tocaron** (ya estaban bien, o el orden no es alfabético a
propósito): el desplegable de Provincia y el de Grupos de Running (ya
estaban alfabéticos), el de Talle (orden numérico, correcto así), el
de Nivel de running en el registro (Principiante → Pro, tiene un
orden de progresión que se rompería si se alfabetizara).

## 13/08/2026 (tarde) — 3 modelos de Adidas + marca nueva "On" (Cloudmonster 3)

Esteban pasó una lista larga (scrapeada de runandbike.com.ar) de
zapatillas en venta, pidiendo que se filtren los modelos genuinamente
nuevos. De 24 links, eran solo 11 modelos distintos (el resto, mismo
modelo en otro talle/color) — 7 ya estaban en el catálogo, 4 eran
nuevos. Los 4 se agregaron con foto (Esteban las pasó por Imgur):

- **Adidas Adizero Adios Pro 4**
- **Adidas Hyperboost** (distinto del "Hyperboost Edge" que ya estaba)
- **Adidas Zenboost**
- **On Cloudmonster 3** — primera vez que la marca "On" aparece en el
  catálogo (ya existía el estilo de badge `.badge-on` preparado desde
  antes, pero nunca se había usado ningún modelo de esa marca).

## 13/08/2026 (mañana, seguimiento) — Foto de Adidas Adizero Boston 12

Ya estaba el 13 en el desplegable, faltaba el 12 — agregado el modelo
y la foto que pasó Esteban (Imgur).

## 13/08/2026 (madrugada) — Iframe de pwa/index.html: PROBADO y MERGEADO — ya está en producción

Actualización del experimento de abajo: Esteban lo probó en PC (sin
cartel de Google, perfecto) y en el celu — con un detalle: "Compartir"
no funcionaba dentro del iframe. Causa confirmada: el iframe no tenía
permiso explícito para el Web Share API del celu (se pierde por
default en un iframe de otro origen). Arreglado agregando
`allow="web-share; clipboard-write"` al iframe, mismo PR sin mergear
todavía en ese momento.

Con ese arreglo, probado de nuevo y confirmado por Esteban: sin cartel
de Google, compartir funcionando. **Mergeado** — ya está en
`huella-runner.vercel.app` (el link real de la bio de Instagram), no
solo en el link de preview.

De paso: Esteban registró el dominio propio `huellarunner.com.ar`
(vía NIC Argentina, no fue gratis como se pensaba, costó $8700 ARS)
para en algún momento reemplazar el `.vercel.app` — pendiente de
conectarlo a Vercel cuando esté activo (tarda 24hs desde el registro).
También quedó anotado en `docs/pitch-tiendas-partnership.md`: pasar
Vercel a plan Pro apenas haya un sponsor pagando de verdad (el plan
gratis es para uso no comercial).

## 12/08/2026 (noche) — ⚠️ EXPERIMENTO sin mergear: pwa/index.html envuelve la app en un iframe (sin "script.google.com" en la barra)

**Todavía NO está en producción** — queda como PR abierto (sin mergear)
para que Esteban lo pruebe mañana desde el link de preview de Vercel,
antes de que toque `huella-runner.vercel.app` (el link real de la bio
de Instagram).

**Por qué**: Esteban quiere ofrecerle naming/auspicio a marcas (Open
Sports, Run & Bike, Todo Trail) y le preocupa que un sponsor vea
"script.google.com" en la barra de direcciones al entrar — no se ve
profesional para una negociación así.

**Qué cambia**: antes, `irALaApp()` hacía
`window.location.replace(GAS_URL)` — el navegador pasaba de lleno a la
URL de Google. Ahora la app de Apps Script se muestra "envuelta" en un
`<iframe>` adentro de esta misma página — la barra de direcciones se
queda siempre en `huella-runner.vercel.app`, nunca en Google.

**Riesgo real, sin confirmar todavía** (no se puede probar desde acá,
sin acceso a un celu real): Apps Script podría bloquear que lo
enmarquen desde otro dominio, o algún navegador podría cortar cookies
de un iframe de otro origen y romper el login. Si algo de esto pasa
mañana al probar, se vuelve al redirect de antes — para eso quedó el
checkpoint documentado arriba (commit
`cc9eb0b8a827100d0151432b3d11d49052af9603`).

## 12/08/2026 (noche) — CHECKPOINT de respaldo antes de probar el iframe de Google en pwa/index.html

Esteban confirmó que en este momento todo anda bien (Locker, notificaciones,
panel admin, botón Open Sports apagado, etc.). Antes de tocar
`pwa/index.html` para probar que la app se vea envuelta en un iframe
(así no se ve más "script.google.com" en la barra de direcciones —
pensado para cuando se le muestre la app a un sponsor), queda anotado
este punto como "conocido bueno" para volver si algo sale mal:

**Commit de referencia: `cc9eb0b8a827100d0151432b3d11d49052af9603`**

Para volver a este estado si hiciera falta:
`git show cc9eb0b8a827100d0151432b3d11d49052af9603:pwa/index.html > pwa/index.html`
(mismo mecanismo que se usó para revertir la prueba de Open Sports en
`gas/index.html`, en su momento — no reescribe el historial de git,
solo trae el contenido de ese momento).

No se pudo dejar un tag de git en GitHub (el proxy de este entorno
rechazó el push de tags con error 403) — por eso el respaldo queda
documentado acá en vez de como tag.

## 12/08/2026 (mediodía) — Letra de las notificaciones, ~15% más chica

Esteban vio la pantalla de Notificaciones en el celu y la pidió un
poco más chica. `.notif-mensaje` pasó de `1.27rem` a `1.08rem` (~15%
menos) — el resto de la pantalla (fecha, badge "Aviso", botones) no se
tocó.

## 12/08/2026 (mañana, seguimiento) — "Reactivar zapatilla" del Locker: cartel feo del navegador reemplazado por un modal propio

Esteban reactivó una zapatilla del Locker (después de arreglar lo de
`_kmSeguro`) y se encontró con un cartel de confirmación feo, con texto
técnico raro arriba del mensaje ("Una página insertada en
n-gdd2rh2...script.googleusercontent.com dice"). Eso es el `confirm()`
nativo del navegador — cuando la app corre adentro de Apps Script (un
iframe de `googleusercontent.com`), Chrome le agrega automáticamente
esa URL antes del mensaje, y no hay forma de sacarlo con CSS ni JS, es
parte del navegador.

**Arreglado**: `reactivarZapa()` (`gas/index.html`) ya no usa
`confirm()` — ahora abre un modal propio (mismo estilo que ya se usa
para "Borrar registro" o "Borrar notificación"), con el mensaje corto
y limpio, sin nada del navegador de por medio. Botón "Reactivar" en
dorado (reutiliza el mismo estilo que ya tenía el botón "Archivar").

## 12/08/2026 (mañana) — Cartel de Instagram (pwa/index.html): sin logo, sin ojitos, sin "sin apuro"

Esteban vio el cartel real en el celu ("Estás entrando desde
Instagram") y pidió recortarlo:
- Sacado el logo (ícono HR de 64px) de arriba del cartel.
- Sacado el emoji 👀 antes del título.
- Sacado "Sin apuro —" al principio de la segunda frase — queda "Leé
  tranquilo y tocá el botón cuando quieras seguir." (misma idea, sin
  repetir el concepto de "sin apuro" dos veces con el resto del texto).
- El resto (el botón "Continuar →" y los 2 pasos para instalar) se
  dejó igual.

Cambio en `pwa/index.html`, el archivo que se sirve en
`huella-runner.vercel.app` — se actualiza solo al pushear a `main`, no
hace falta que Esteban pegue nada en Apps Script para este cambio.

## 11/08/2026 (mediodía) — Botón Open Sports "apagado" + arreglado el bug de la fecha de cumpleaños en Mi Perfil

Después de la revisión completa del proyecto, Esteban pidió dos cosas
puntuales de la lista de hallazgos:

**1. Botón "Ver en tienda" (Open Sports), apagado.**
Le gusta el estilo (rojo, "SPORTS" en amarillo, cursiva) y no quería
perderlo, pero tampoco que parezca activo sin tener un sponsor
confirmado. Se guardó el estilo completo en el CSS (`.cf-btn-opensports`,
sin tocar) y se sumó una clase nueva `.cf-btn-opensports-off` que pisa
los colores a gris sobre negro, saca el link (`disabled`, sin
`onclick`) y agrega un "Próximamente" bien chico abajo del texto. Para
reactivarlo el día que haya un sponsor de verdad: sacar la clase
`cf-btn-opensports-off` del botón en `gas/index.html` (buscar
`cf-btn-opensports cf-btn-opensports-off`) — el resto queda igual.

**2. BUG real arreglado: la fecha de cumpleaños no volvía a aparecer en Mi Perfil.**
Ya lo habíamos diagnosticado antes pero nunca se había arreglado.
`getPerfilUsuario()` (`codigo.gs`) hacía `.toString()` directo sobre la
celda `FechaNacimiento` — si Sheets la guardó como fecha nativa (no
texto), tira un texto larguísimo tipo "Wed Jan 15 1995..." que el campo
`<input type="date">` de Mi Perfil no entiende, así que el campo
quedaba vacío aunque el dato estuviera bien guardado en el Sheet.
Arreglado con `_parseFechaNacimiento()` (ya existía, en `admin.gs`) +
`Utilities.formatDate()`, para devolver siempre `yyyy-mm-dd` sin
importar cómo haya quedado guardada la celda.

**Quedó pendiente, no incluido en este cambio — necesita más charla o
confirmación:**
- El misterio del `ID_Entreno` que a veces no se carga: sigue sin
  confirmar, falta que Esteban revise el texto exacto de esa columna en
  el Sheet de Entrenamientos.
- La falta de un token de sesión real (cualquiera que sepa el email de
  otro usuario podría, en teoría, tocar su cuenta desde la consola del
  navegador) — es un cambio de arquitectura más grande, se dejó afuera
  de este arreglo puntual a propósito.

## 11/08/2026 (mediodía, seguimiento) — Foto de Adizero Boston 13, reemplazada por una subida a Imgur

El recorte automático de Cloudinary del cambio anterior no dejó bien
centrada la zapatilla (confirmado por el fundador). En vez de seguir
ajustando parámetros a ciegas, subió una foto nueva ya encuadrada por
su cuenta — esta vez a Imgur (primera vez que se usa esa plataforma en
el proyecto, alternativa a Cloudinary que se está por quedarse sin
cupo gratis). `modelImages["adidas_adizero_boston_13"]` apunta ahora a
`i.imgur.com/mj2PeDc.jpeg`, sin transformación — Imgur no tiene el
motor de recorte automático que sí tiene Cloudinary, así que si en
algún momento queda mal encuadrada de nuevo, la solución sería que el
fundador la recorte él mismo antes de subir (o volver a Cloudinary,
donde si se puede ajustar el recorte por URL sin volver a subir).

No se pudo previsualizar la imagen desde acá antes de aplicarla — el
entorno bloquea el acceso a imgur.com igual que a Cloudinary, así que
se confió en que la subida ya viene bien encuadrada.

## 11/08/2026 (mediodía) — Foto de Adizero Boston 13, recortada y centrada sin volver a subir nada

El fundador subió la foto más alta de lo normal (por error) y en la
tarjeta la zapatilla quedaba recortada/desviada del centro. En vez de
pedirle que suba otra vez, se usó una transformación de Cloudinary
(`c_fill,ar_4:4.4,g_auto`) agregada directo en la URL ya guardada —
recorta la MISMA imagen ya subida, centrada en el objeto principal
(la zapatilla, detectada automáticamente por contraste de color contra
el fondo blanco y negro), sin tocar el archivo original ni gastar
cupo nuevo de Cloudinary.

**Sobre el límite de Cloudinary** (el fundador ya no puede subir más
fotos con su cuenta actual, gratis): no hace falta pagar los USD 29 —
alcanza con crear una segunda cuenta gratis de Cloudinary (mismo
proceso que ya conoce, otro mail) — de hecho el proyecto ya usa 2
cuentas distintas (`dlayzh9ln` y `klxkj07e`), así que sumar una
tercera no cambia nada del lado del código. Alternativa más simple
todavía si no quiere manejar más cuentas: Imgur, que no pide cuenta
para subir una imagen suelta y da un link directo.

## 11/08/2026 (mañana, seguimiento) — Foto de Adidas Adizero Boston 13

Ya estaba en el desplegable de Adidas, le faltaba la foto (mostraba la
genérica). Agregada la foto real que pasó el fundador
(`modelImages["adidas_adizero_boston_13"]`).

## 11/08/2026 (mañana) — Cumpleaños automático: notificación + mail, sin depender de que el fundador se acuerde

El fundador preguntó si había alguna forma de que se le avisara solo
cuando hay un cumpleaños, en vez de tener que entrar al panel a
revisar el segmento "🎂 Cumpleaños esta semana" (que ya existía, pero
era 100% manual: había que entrar, elegir el segmento y apretar
enviar). Se le explicó el estado real:

- Hoy no hay ningún aviso automático al fundador.
- Al usuario solo le llega por notificación in-app (la campanita),
  nunca por mail ni celular, y solo si el fundador lo manda a mano.
- Mail: la herramienta ya existe en el código (`MailApp`, la misma que
  manda el mail de "recuperar contraseña"), solo faltaba conectarla acá.
- Celular (SMS/WhatsApp): no hay nada armado, y no es gratis — pediría
  un servicio pago aparte (Twilio o WhatsApp Business API). Se dejó
  afuera de este cambio.

**Elegido: automatizarlo del todo.** Nueva `enviarCumpleanosDeHoy()`
(`codigo.gs`), pensada para correr sola una vez al día vía un trigger
de tiempo (mismo mecanismo que ya usa el cron nocturno de
`Cache_Modelos`, ver `social-proof.gs`). Cada día que corre:
- Busca usuarios cuyo cumpleaños es HOY (compara mes/día de
  `FechaNacimiento`, con `_parseFechaNacimiento()` que ya existía).
- Le manda a cada uno notificación in-app (reutiliza `enviarNotificacion()`)
  **y** un mail (`MailApp`), con un saludo — sin prometer premio ni
  descuento, porque hoy no hay ninguno armado (mismo criterio de
  honestidad que el resto de la app).
- No le manda nada a la cuenta admin.

**Pendiente, del lado del fundador:** la función ya está en el código,
pero no corre sola hasta que se instale el trigger a mano — mismos
pasos que ya usó antes para el cron nocturno:
**Apps Script → Activadores → "+ Añadir activador" → Función:
`enviarCumpleanosDeHoy` → Tipo: Activador de tiempo → Diario → Entre
7:00 y 8:00 AM → Guardar.**

De paso, el header de `codigo.gs` tenía pendiente el recorte a "últimos
2 cambios" desde hacía rato (se le había aplicado a medias) — se
terminó de aplicar en este mismo cambio. Todo lo que tenía quedó
comprobado que ya está en este archivo, con otras palabras.

## 10/08/2026 (noche) — BUG real: "Usuarios Totales" contaba la cuenta admin

El fundador vio una captura del panel: "Usuarios Totales: 10" — y notó
que ahí adentro estaba contada la cuenta admin (`huellarunner@gmail.com`),
que no es un usuario real. Su propia cuenta (`edragotto@hotmail.com`)
sí es real (la usa de verdad), así que esa debía seguir contando.

**Causa:** `getAdminStats()` calculaba `usuariosTotales` con
`usersSheet.getLastRow() - 1` — un conteo de filas nomás, sin mirar
si alguna era la cuenta admin.

**Arreglado:** ahora recorre la hoja Usuarios y descarta los emails que
están en `ADMIN_EMAILS` (mismo helper `_esEmailAdmin()` que ya usa
`eliminarCuenta()` para no dejar borrar la cuenta admin). El resto de
los números de "Resumen general" (Activos hoy, Zapatillas activas, Km
registrados hoy) no se tocaron — el fundador solo reportó el de
Usuarios Totales.

## 10/08/2026 (mediodía) — Botón "Ver en tienda": cursiva + sin borde amarillo

El fundador ya vio el botón en la app real (capturas del panel/app con
"OPEN SPORTS" andando) y pidió dos ajustes finos:
- Texto en cursiva (`font-style: italic`).
- Sacado el borde amarillo de abajo del botón (quedaba muy cargado con
  el "SPORTS" ya en amarillo).

## 10/08/2026 (mañana, seguimiento) — Foto de Nike Vomero Plus + "SPORTS" en amarillo

- **Nike Vomero Plus** ya estaba en el desplegable de Nike, pero le faltaba
  foto (mostraba la genérica). Agregada la foto real que pasó el fundador
  (`modelImages["nike_vomero_plus"]`).
- Botón "Ver en tienda": el texto "SPORTS" ahora se muestra en amarillo
  (`#FFE600`), "OPEN" se deja blanco — mismo tratamiento de color que el
  logo real de Open Sports (rojo de fondo, "open" blanco + "sports"
  amarillo), sin usar el logo en sí.

## 10/08/2026 (mañana) — BUG real: números gigantes en "Últimas 8 semanas"/"Últimos 6 meses" del panel admin

El fundador mandó una captura del panel admin con números como
"3575340000000 km" en las semanas/meses anteriores al lanzamiento real
(fines de julio) — mientras que las semanas recientes mostraban números
normales (53 km, 17 km, etc.).

**Causa encontrada:** filas viejas de la pestaña Entrenamientos —
generadas por `simulacion.gs` (datos de prueba, de antes de abrir la
Demo al público) — tenían la celda `KM_Sumados` guardada como un
**objeto Date** en vez de un número (Google Sheets a veces interpreta
así una celda, mismo patrón de bug ya visto antes en este proyecto con
fechas de cumpleaños y del Locker). El código sumaba esos valores con
`Number(celda) || 0` — pero `Number()` sobre un Date no da 0, da los
milisegundos desde 1970 (un número de 13 dígitos), así que el `|| 0`
nunca se activaba y ese numerazo se sumaba como si fueran km reales.

**Arreglado:** nuevo helper `_kmSeguro(valor)` en `admin.gs` (trata un
Date como 0 en vez de convertirlo a milisegundos) — reemplaza los 7
`Number(...)` sueltos que sumaban km directo del Sheet: 4 en `admin.gs`
(estadísticas semanales/mensuales, actividad sospechosa, actividad por
día, actividad reciente) y 3 en `codigo.gs` (reactivar zapatilla,
historial de zapatilla, segmentación de notificaciones).

**Lo que el fundador puede hacer, si quiere (opcional):** las filas
viejas de Entrenamientos de antes del 01/08 (los datos de prueba de
`simulacion.gs`) se pueden borrar directo del Sheet — ya estaba anotado
en el propio código que se iban a borrar antes de abrir la Demo, y
parece que quedaron algunas sin borrar. No es necesario para que el
número dejen de verse mal (el código ya no las suma mal), pero limpiaría
el Sheet.

## 09/08/2026 (noche) — Botón "Ver en tienda" activado: link temporal a Open Sports

El botón que decía "🛒 Próximamente" (apagado, sin link) debajo de Sumar
KM / Historial ahora funciona: abre la tienda online de Open Sports,
filtrada por el género y el talle reales de esa zapatilla —
`https://www.opensports.com.ar/{hombre|mujer}/zapatillas/running/talle-calzado-{talle}.html`
(estructura de URL confirmada por el fundador, no inventada).

**Importante — qué es y qué no es esto:**
- Es un link de compra directo a la tienda pública de Open Sports, no
  un cupón ni un descuento — no implica que haya un partnership
  confirmado con ellos (siguen sin ser un partner confirmado, como ya
  estaba anotado en `docs/sucursales-open-sports.md`).
- El botón (`.cf-btn-opensports` en `gas/index.html`) usa colores y
  tipografía al tono de Open Sports (rojo, blanco, detalle amarillo) —
  no su logo.
- Se probó la estructura del link solo con talles enteros (el
  fundador pasó ejemplos con talle 43); para talles con .5, el link se
  arma igual pero no está confirmado que Open Sports lo acepte en ese
  formato exacto — a revisar si algún usuario reporta que no le abre
  bien.
- Quedó documentado en el código (`irATiendaSponsor()`) el punto para
  agregar más adelante un sponsor que cubra una sola provincia/zona —
  hoy no hace falta esa lógica porque Open Sports vende online a todo
  el país, así que es el mismo link para cualquier usuario.
- La función vieja `irATodoTrail()` (otro partner, de antes del
  rebranding a Huella Runner) se dejó intacta sin usar, por si sirve
  de referencia.

## 07/08/2026 (noche) — Typo real: "Supernova Glise" → "Supernova Glide" (Adidas)

El fundador estaba revisando el desplegable de zapatillas y notó el nombre
raro. Se confirmó en el código: el modelo se cargó como "Supernova Glise"
en vez de "Supernova Glide" (el modelo real de Adidas). Corregido el texto
del desplegable y la clave interna que conecta el nombre con su foto
(`adidas_supernova_glise` → `adidas_supernova_glide`) — la foto en sí no
se tocó, sigue siendo la misma ya subida a Cloudinary, solo se corrigió la
referencia para que la siga encontrando.

## 06/08/2026 (noche) — landing/index.html reemplazada: ahora es una vidriera, no la guía de pasos

Pediste algo "espectacular" para la landing, con movimientos tipo dashboard.
Primero armé un preview aparte (Artifact) para que lo vieras sin tocar nada
real, y una vez que dijiste que sí, reemplazamos por completo
`landing/index.html`: antes eran los 12 pasos con captura por captura, ahora
es una landing corta tipo vidriera/showcase, con:

- Título grande animado ("Cada zapatilla tiene un límite") con el mismo
  estilo tipográfico de la app (Bebas Neue inclinada + Montserrat).
- Una medidora de desgaste animada (como un tanque de nafta), que se llena
  sola y va contando los kilómetros — la idea central de la página.
- Las 2 capturas reales que mandaste (carrusel y Mi Perfil), mostradas como
  si fueran fotos de un celular, apareciendo de a una al bajar.
- 3 tarjetas cortas explicando qué hace la app (sin planillas aparte,
  alertas antes de romperse, funciona directo en Instagram).
- Botón final para abrir la app.

**Importante — qué se perdió:** la guía vieja explicaba paso a paso (con
captura de cada pantalla) cómo registrarse, cargar zapatillas, etc. Esa
guía ya NO está en esta página — te avisé del cambio antes de hacerlo y
confirmaste igual que la reemplacemos. El texto y las 13 capturas de la
guía vieja siguen recuperables en el historial de git de
`landing/index.html` (no se borraron, solo dejaron de mostrarse) por si en
algún momento hace falta traerlos de vuelta, enteros o en parte.

Las 2 capturas nuevas se incrustaron directo en el archivo (no tienen URL
de Cloudinary todavía) — pesan poco porque ya estaban comprimidas, pero si
en algún momento las subís a Cloudinary, se pueden reemplazar por el link
para que el archivo pese menos.

**Pendiente:** las capturas usadas ya están un poco viejas (dicen "OPEN
BETA" en vez de "DEMO", y muestran una zapatilla distinta a la actual) —
conviene actualizarlas cuando tengas capturas más frescas.

## 06/08/2026 (tarde, seguimiento) — Fotos nuevas en la landing (carrusel + Mi Perfil)

El fundador subió 2 capturas nuevas a Cloudinary:
- Paso 4 (zapatillas/carrusel): foto actualizada, ahora muestra las
  tarjetas anchas actuales (en vez de la captura vieja del 27/07).
- Paso 11 (Mi Perfil): tenía el paso agregado pero sin foto — ahora sí
  tiene, mostrando la pantalla con "Eliminar mi cuenta".

Pendiente: la foto del Paso 3 (login) todavía muestra "Open Beta" —
se actualiza cuando el fundador publique la versión real con "Demo" y
mande una captura nueva.

---

## 06/08/2026 (tarde) — landing/index.html actualizada al estado actual de la app

La guía de uso (landing/) se había quedado desactualizada — seguía
mencionando "Open Beta", no decía nada de Mi Perfil ni de poder
eliminar la cuenta, y presentaba instalar la app como paso obligatorio.

- "Open Beta" → "Demo" en el badge y el aviso de arriba.
- Nuevo aviso "No hace falta instalar nada": deja claro que la app se
  usa directo desde Instagram sin instalar, e instalar pasa a
  presentarse como opcional (sección "Instalala..." también se
  suavizó en ese sentido).
- Aviso "Tus datos" ahora menciona que se puede eliminar la cuenta
  cuando quieras, desde Mi Perfil.
- Nuevo **Paso 11: Mi Perfil** — completar datos opcionales y cómo
  eliminar la cuenta. Se agregó sin foto (pendiente que el fundador
  suba una captura a Cloudinary).
- **Pendiente**: fotos de los Pasos 3 (login) y 4 (zapatillas) quedaron
  visualmente desactualizadas (login real sigue mostrando "Open Beta"
  hasta que se publique esa versión; las tarjetas del carrusel real
  ahora son más anchas) — se actualizan cuando el fundador suba
  capturas nuevas.
- Aplicada la misma regla de "últimos 2 cambios" en el encabezado del
  archivo — el historial completo de antes queda documentado más abajo
  en este mismo `.md` (entrada del 27/07/2026, sin tocar).

---

## 05/08/2026 (noche) — Tarjetas del carrusel más anchas/bajas + arreglo de "Historial" cortado

- **Tarjetas del carrusel**: el slide pasó de 62% a 72% de ancho (máx.
  240px → 280px — sigue siendo un porcentaje, así que escala
  proporcional en cualquier celu, no es un tamaño fijo). La foto pasó
  de proporción 3:4 a 4:4.4 (más cuadrada), para que la tarjeta
  completa quede más baja sin achicar el texto ni los botones.
- **Arreglado**: la palabra "HISTORIAL" se cortaba en pantallas
  angostas, sobre todo adentro del navegador de Instagram — se le sacó
  espaciado entre letras a los botones "Sumar KM" / "Historial" (0.5px
  → 0.2px, y a 0 en el breakpoint de pantallas chicas ≤390px), y la
  tarjeta más ancha le da más lugar de entrada.
- **Nueva regla de acá en más** (charlada con el fundador): el
  encabezado de cada archivo `.gs`/`.html` va a guardar solo **los
  últimos 2 cambios**, no todo el historial — la razón completa,
  siempre, vive acá en este archivo. Se aplicó por primera vez hoy en
  `index.html`, recortando ~480 líneas de comentario viejo (todo ese
  historial recortado ya está preservado en las entradas anteriores de
  este mismo `.md`, no se perdió nada).

---

## 05/08/2026 (tarde) — Se saca la pantalla de bienvenida, "Open Beta" pasa a ser "Demo"

- **Pantalla de bienvenida (onboarding) eliminada**: la app arranca
  directo en Login. Esa pantalla ya no aportaba nada que el Login no
  tuviera — Login ya tiene Iniciar sesión, Regístrate, "¿Olvidaste tu
  contraseña?" y su propio "VER LEGALES +" al pie. Se borró también
  `cerrarPantallaOnboarding()` y el script que la ocultaba con
  localStorage, código que quedaba sin uso.
- **"OPEN BETA" → "DEMO"**: el badge verde del login y el cartel (i)
  que lo explica. El texto del cartel también se simplificó — antes
  hablaba de carga de servidores y escalabilidad (jerga técnica que no
  le decía nada a un corredor común); ahora dice simplemente que se
  están haciendo mejoras todo el tiempo.

---

## 05/08/2026 (mediodía) — Se descarta la prueba de Naming Rights Open Sports

El fundador decidió no seguir con la prueba de branding de Open Sports
por ahora. `index.html` vuelve exacto al checkpoint
`39f14f9b5410b25d37b5cdd5818b090fb35106fb` — deshace todo lo de las
versiones v1/v2/v3 (#108, #109, #110, #111, #112). No se pierde nada:
esas 5 PRs quedan en el historial de GitHub por si se quiere retomar
la idea más adelante.

---

## 05/08/2026 (mañana, ajuste v3) — Open Beta se muda a la tarjeta, "Powered by opensports" más chico

Sigue prueba — mismo checkpoint: commit
`39f14f9b5410b25d37b5cdd5818b090fb35106fb`. El fundador vio la v2 en
el celu (`/dev`) y pidió 2 ajustes:

- "Powered by opensports" (arriba de "HUELLA RUNNER") un poco más
  chico que en la v2.
- El badge "Open Beta" ya no va debajo del título — se sacó de ahí y
  se movió a la tarjeta de texto, reemplazando "Huella Runner · MDQ ·
  ARG" (arriba de "Gestioná tus zapatillas..."), con un tamaño más
  discreto.

---

## 05/08/2026 (mañana, reinicio) — Naming Rights Open Sports, prueba v2 desde cero

El fundador ya había vuelto a pegar en el `/dev` el código original
(el de antes de las 3 pruebas anteriores de hoy), así que se retomó
desde el checkpoint limpio (commit
`39f14f9b5410b25d37b5cdd5818b090fb35106fb`) en vez de seguir
parchando encima de lo anterior — más simple y menos lugar para
confundirse. **Sigue siendo prueba** — pegar solo con "Probar
implementaciones" (`/dev`), no publicar versión real.

Esta vez sin logo-imagen (se sacó esa idea): todo texto, mismo
mecanismo que ya existía para "Powered by Huella Runner MDQ":

- **Login**: arriba de "HUELLA RUNNER" (donde antes decía "Powered by
  Huella Runner MDQ") ahora dice "Powered by opensports", con los
  colores reales de la marca (blanco "open" + amarillo "sports"), al
  doble de tamaño que la versión que ya estaba probada en el pie del
  carrusel.
- El badge "Open Beta" se queda en su lugar de siempre (debajo del
  título), solo un poco más grande.
- **Pie del carrusel**: mismo texto "Powered by opensports" (esto ya
  se había probado antes y quedó igual).

---

## 05/08/2026 (mañana, corrección) — El badge OPEN BETA (verde), no "Open Sports", va en la tarjeta de texto

Sigue prueba — mismo checkpoint: commit
`39f14f9b5410b25d37b5cdd5818b090fb35106fb`.

Se entendió mal el pedido anterior: donde se había puesto el texto
"Open Sports" (arriba de "Gestioná tus zapatillas...", en el lugar
que antes decía "Huella Runner · MDQ · ARG") en realidad tenía que ir
el **badge verde "OPEN BETA"** — el mismo que se ve debajo del logo
en el header. Corregido: el badge se sacó de ahí arriba y se movió a
la tarjeta de texto, reemplazando el "Open Sports" que se había
puesto por error. El header del login ahora queda solo con el título
y el logo de Open Sports, sin el badge (que se mudó más abajo).

---

## 05/08/2026 (mañana, seguimiento) — Ajustes a la prueba de Naming Rights Open Sports

Sigue siendo prueba — mismo checkpoint de respaldo: commit
`39f14f9b5410b25d37b5cdd5818b090fb35106fb`. El fundador probó el link
`/dev` en el celu y pidió 3 ajustes:

- Logo de Open Sports del Login, 50% más grande.
- La tarjeta de texto de abajo del login decía "Huella Runner · MDQ ·
  ARG" justo arriba de "Gestioná tus zapatillas..." — se cambió a
  "Open Sports".
- Pie del carrusel: se sacó el logo-imagen (quedaba chico ahí) y
  volvió el texto de siempre ("Powered by..."), pero ahora dice
  "Powered by opensports" con los colores reales de la marca (blanco
  + amarillo), misma tipografía que usaba con Huella Runner.

También reportó una palabra "con" flotando sola arriba a la derecha
del login en la captura que mandó — se revisó todo el HTML/CSS tocado
y no aparece ningún texto suelto que la explique. Es probable que sea
un artefacto de tener varias ventanas de Chrome superpuestas en la
captura, no algo del código. Pendiente: confirmar si sigue apareciendo
mirando el `/dev` en una sola ventana, sin nada superpuesto.

---

## 05/08/2026 (mañana) — ⚠️ PRUEBA: Naming Rights Open Sports en Login y carrusel

**Esto es una prueba — NO pegar como "Nueva versión" en Apps Script,
solo como "Probar implementaciones" (link `/dev`, lo ve solo el
fundador).** Checkpoint de referencia antes de este cambio: commit
`39f14f9b5410b25d37b5cdd5818b090fb35106fb` — si la prueba no convence,
volver ahí.

A pedido del fundador, para ver cómo se vería la app con Open Sports
como sponsor (todavía sin acuerdo cerrado — ver
`docs/pitch-tiendas-partnership.md` y el dossier de Naming Rights ya
armado):

- **Login**: se sacó "Powered by Huella Runner MDQ" de arriba del
  título. Debajo de "HUELLA RUNNER" ahora aparece el logo real de
  Open Sports (el mismo PNG recortado a mano — fondo rojo sacado,
  letras "open" blanco / "sports" amarillo intactas — que se usó para
  el dossier de la propuesta). El badge "Open Beta" se corrió para
  abajo, ahora queda debajo del logo de Open Sports.
- **Pie del carrusel** ("Tus zapatillas activas"): mismo cambio,
  "Powered by Huella Runner MDQ" reemplazado por el logo de Open
  Sports.
- El logo va incrustado directo en el HTML en base64 (no en
  Cloudinary) — es lo más simple para una prueba, pero si se decide
  dejarlo en firme hay que pasarlo a una URL de Cloudinary como el
  resto de las fotos de la app, porque duplicado dos veces en base64
  le suma bastante peso al archivo.
- Pantallas de Registro y Recuperar Contraseña quedaron sin tocar
  (siguen con "Powered by Huella Runner MDQ") — el pedido fue puntual
  para Login y carrusel.

---

## 04/08/2026 (tarde) — Botón "Eliminar mi cuenta" + frase de tranquilidad en el login

A pedido del fundador, pensando en alguien que prueba la app, no le
gusta, y quiere irse sin dudas de que no le quedan datos guardados
(hoy solo pedimos el mail, nada más — quería que eso quedara claro y
fuera fácil de resolver por cuenta propia).

Se evaluó ponerlo como acción directa en la pantalla de Login (debajo
de "¿Olvidaste tu contraseña?"), pero ahí no hay forma de confirmar
que quien lo pide es el dueño real de esa cuenta — cualquiera podría
escribir el mail de otra persona y pedir su baja sin loguearse. Se
optó por separar en dos partes:

- **Frase de tranquilidad en el Login** (sin acción, solo texto):
  "Solo pedimos tu mail — y podés borrar tu cuenta cuando quieras,
  desde Mi Perfil."
- **Botón real "Eliminar mi cuenta"**, dentro de Mi Perfil (con el
  usuario ya logueado) — mismo patrón visual de confirmación que ya
  usa "Borrar zapatilla". Nueva `eliminarCuenta(email)` (`codigo.gs`):
  borra la fila de Usuarios y todas las filas asociadas a ese mail en
  Zapatillas, Entrenamientos, Notificaciones y Cupones_Emitidos — es
  un borrado real, no una desactivación. Bloqueada para el mail admin
  (no se puede eliminar la cuenta que abre el panel).

De paso, el texto de "Legales → Tus derechos" (que decía "contactando
a nuestro equipo de soporte") se actualizó para reflejar que ahora es
autoservicio, no por contacto.

---

## 03/08/2026 (tarde) — Revisión de bugs: 2 arreglos (Sospechosa sin revisar, Rechazada fantasma en Historial)

Revisión completa de bugs pedida por el fundador sobre todo el proyecto
(los 7 `.gs`/`.html`, más `pwa/index.html` y `landing/index.html`). Se
encontraron 2 bugs reales que se arreglaron en el momento, más otros
puntos menores que quedan solo anotados (sin tocar código todavía):

- **BUG arreglado — la actividad "Sospechosa" no la veía nadie**
  (`trail-points.gs`): el anti-fraude marca un entrenamiento
  "Sospechosa" cuando el acumulado semanal de la persona supera 180 km
  — a diferencia de "Rechazada", ese entrenamiento SÍ se acredita igual,
  quedando "para revisión". El problema: esa revisión no existía en
  ningún lado del panel admin — la marca quedaba escrita en el Sheet y
  nadie se enteraba nunca. Nueva `getEntrenamientosSospechosos(token)`
  (`admin.gs`) + nueva sección "🕵️ Actividad sospechosa — revisar" en
  el panel (`admin.html`), con los últimos 20 casos, más reciente
  primero.
- **BUG arreglado — un entrenamiento rechazado aparecía como fila
  fantasma de "0 km"** en el Historial del propio usuario
  (`codigo.gs`, `getShoeHistory()`): si alguien tipeaba mal (ej. 300 km
  en vez de 30) y el anti-fraude lo bloqueaba, esa persona igual veía
  una fila rara sin explicación en su propio historial de
  entrenamientos. Ahora esas filas se filtran — un entrenamiento
  rechazado nunca se acreditó, no es un entrenamiento real, no debe
  aparecer en el historial.

**Anotado para más adelante (no se tocó código todavía):**
- `getAdminDashboardData()` (`codigo.gs`) es la única función que
  todavía suma entrenamientos "Rechazada" como si fueran actividad real
  — el mismo bug que se arregló el 28/07 en `admin.gs`, pero esta
  función quedó afuera de esa tanda. Hoy no se nota (los campos que
  arma, `retencion` y `rankingActividad`, no los muestra ningún lado del
  panel), pero conviene parejarlo el día que se use ese dato.
- `landing/index.html` (la guía de 11 pasos) linkea directo a la URL de
  `script.google.com`, no a `huella-runner.vercel.app` — si alguien la
  abre desde Instagram, no tiene el cartel de aviso que sí tiene la
  entrada principal de la app.
- `admin.gs` lee una columna `Pisada` de Usuarios que no existe en
  ningún lado (ni en el registro, ni en el perfil) — queda siempre
  vacía, resto de una versión vieja del formulario.
- El simulador de entrenamientos falsos (`simulacion.gs`) — el fundador
  confirmó que lo desinstala él mismo a mano desde Apps Script
  (Activadores → borrar `simularEntrenamientosFalsos` si sigue ahí).

---

## 02/08/2026 (tarde) — Compartir: opción B (texto quemado en la imagen) + ícono nuevo

Seguimiento del botón de compartir (opción A) de recién: el fundador lo
probó en un celu real y confirmó el comportamiento esperado — en
WhatsApp llegaba la foto con el texto de km, pero en Instagram solo
llegaba la foto, sin el texto (Instagram ignora cualquier texto que
viaje al lado de una imagen compartida desde otra app; no es algo que
se pueda arreglar desde nuestro código).

Se avanzó con la opción B: en vez de mandar foto + texto por separado,
`compartirZapatilla()` arma ahora una sola imagen nueva con
`_armarImagenParaCompartir()` — dibuja la foto real de la zapatilla más
el badge de marca, el modelo, la barra de desgaste (con el mismo código
de colores que el resto de la app) y una marca de agua "HUELLA RUNNER",
todo directo con `<canvas>`, sin sumar ninguna librería nueva (se evaluó
`html2canvas` pero dibujar a mano es más liviano y no depende de
"fotografiar" el diseño real, que tiene gradientes/blur que no siempre
se capturan bien). Esa imagen final es la que se comparte — como el
texto ya es parte de los píxeles, se ve completo sin importar qué app
lo reciba del otro lado.

De paso, a pedido del fundador, se cambió el ícono del botón: de la
carita 📤 a un SVG con el ícono estándar de "compartir" de Android (un
nodo conectado con 2 líneas a otros 2 nodos).

Probado localmente con Playwright: se generó la imagen final completa
con una foto de prueba (sin acceso a Cloudinary desde este entorno) —
salió con todos los elementos bien ubicados y legibles. Confirmar en un
celu real que también funcione bien con las fotos reales de Cloudinary.

---

## 02/08/2026 (mediodía) — Botón "Compartir" en cada zapatilla (opción A)

Un usuario real (el único activo hasta ahora) pidió por Instagram poder
compartir la imagen de su zapatilla sin tener que hacer captura de
pantalla. Se evaluaron 2 caminos — compartir solo la foto (simple,
reutiliza el mecanismo ya armado para el "dato de comunidad") vs.
compartir la tarjeta completa con la barra de desgaste como una imagen
armada (más laborioso, necesita una librería nueva tipo html2canvas y
un respaldo para navegadores que no soporten compartir archivos). Se
avanzó con la opción simple primero.

**Antes de este cambio se guardó un punto de referencia** (commit
`6c2be2374a8d27428dea5f053dce2573364e517c`, el estado justo antes de
esto) para poder volver atrás fácil si la prueba no convence — no se
pudo crear como tag de git por permisos del entorno, pero el commit ya
queda guardado igual en GitHub para siempre.

`gas/index.html`: nuevo botón 📤 en cada tarjeta del carrusel (junto al
de eliminar). `compartirZapatilla()` intenta compartir la foto real de
la zapatilla + un texto armado vía Web Share API; si el navegador no
soporta compartir archivos, cae en compartir solo el texto — mismo
patrón de respaldo que ya usa `compartirSocialProof()`.

Probado localmente con Playwright: el botón aparece bien posicionado en
la tarjeta activa, y el camino de respaldo (compartir solo texto) arma
el mensaje correcto. El camino principal (compartir con foto) no se
pudo probar de punta a punta en este entorno por no tener acceso a
internet para bajar la imagen real de Cloudinary — a confirmar en un
celu real.

---

## 02/08/2026 (mañana) — Agregada marca nueva Joma (modelo R 2000 + foto)

Un usuario ya había cargado "Joma" + "R 2000" a mano vía "Otras..." del
desplegable de marcas, con esos nombres exactos — a diferencia del caso
del Pegasus 42, acá la marca ni siquiera existía todavía en el catálogo.

Se agregó (`gas/index.html`): "Joma" como marca nueva en el desplegable,
"R 2000" como su primer modelo, con foto propia en `modelImages`. Sin
foto genérica de marca todavía — el fundador va a subir una más
adelante, para cuando Joma tenga más de un modelo cargado.

Como la foto se resuelve por Marca+Modelo (no por fila del Sheet), al
usuario que ya lo había cargado le va a aparecer la foto sola apenas se
publique — no hizo falta tocar el Sheet.

---

## 30/07/2026 (mañana, un rato después) — Cartel de Instagram: texto secundario más blanco

Seguimiento del cambio de recién: el texto de los 2 pasos de instalación
se leía poco por el color (`#666`, gris oscuro sobre fondo negro). Se
subió a `#E8E8E8` (el mismo "plata" que usa el resto de la app) — mismo
tamaño de letra, solo más contraste.

---

## 30/07/2026 (mañana, más tarde) — Cartel de Instagram: texto de instalación más claro

El fundador notó que el texto chico ("para instalarla en tu celu... abrí
esto en Chrome") se sentía incompleto — decía "abrí en Chrome" pero no
aclaraba que después, ya en Chrome, todavía hay que tocar "Agregar a
pantalla de inicio" para que quede realmente instalada con ícono y
pantalla completa (abrir en Chrome solo no alcanza).

`pwa/index.html`: texto reescrito en 2 pasos numerados y explícitos:
1) abrir en el navegador real, 2) agregar a pantalla de inicio ya
estando ahí. Solo cambio de texto, sin tocar la lógica del cartel (sigue
sin cronómetro, con el botón "Continuar").

De paso: el fundador reportó que un link lo mandó a una casa de apuestas
(`wfdfffme.life`) — se investigó, pero al volver a probar el link real
de la bio (`huella-runner.vercel.app`) entró perfecto, con el ícono y el
cartel correctos. No parece relacionado con el código ni con los
proyectos de Vercel — probablemente un anuncio o comentario aparte de
Instagram. Sin cambios de código por esto, solo quedó como alerta para
seguir atentos si se repite.

---

## 30/07/2026 (mañana) — Agregado Nike Pegasus 42 (desplegable + foto)

Un usuario ya había cargado "Pegasus 42" (Nike) a mano vía "Otros..."
del desplegable, con exactamente ese nombre. Se agregó al catálogo
(`gas/index.html`): opción nueva en el desplegable de Nike, y su foto
propia en `modelImages` (clave `nike_pegasus_42`).

Como la foto se resuelve por Marca+Modelo (no por usuario ni por fila
del Sheet), a la persona que ya lo había cargado le va a aparecer la
foto sola apenas se publique esta versión — no hizo falta tocar el
Sheet para nada.

---

## 29/07/2026 (noche, último cambio) — Nueva pantalla "Mi Perfil" + saludo sacado del dashboard

Le faltaba una pata al registro más corto de hoy: los 5 campos que
pasaron a "opcional, completalo después" (Fecha de Nacimiento,
Provincia, Ciudad, Celular, Grupo de Running) no tenían ningún lugar
donde volver a completarlos — el fundador preguntó justamente eso.

- `gas/codigo.gs`: nuevas `getPerfilUsuario(email)` y
  `actualizarPerfilUsuario(email, datos)` — leen/escriben esos 5 campos
  en la fila del usuario en la hoja Usuarios.
- `gas/index.html`:
  · Nuevo ícono **👤** en el dashboard, al lado de la campanita de
    notificaciones — abre el modal "Mi Perfil", precargado con lo que
    ya haya guardado el usuario. Reutiliza el mismo mecanismo de
    Provincia→Ciudad (API Georef) y "Grupo: Otro..." que ya tiene
    Registro, pero en campos propios para no tocar esa lógica.
  · Sacado el saludo "Hola, [Nombre]" del dashboard (antes solo se
    ocultaba en pantallas angostas) — a pedido del fundador, ahora que
    el ícono 👤 ya deja claro qué es esa zona. El span `#user-name`
    sigue en el DOM pero oculto (login/registro todavía lo usan).

El fundador aclaró que no hace falta ningún recordatorio automático
para que la gente complete el perfil — cuando lo necesite (ofertas
regionales, etc.) manda un mensaje general desde el panel admin
pidiéndolo, con las herramientas de notificación que ya existen.

Probado localmente con Playwright simulando las respuestas del backend:
el modal precarga bien fecha, provincia, celular y grupo; sin conexión
a la API de Georef en el entorno de prueba no se pudo confirmar la
precarga de ciudad, pero la lógica queda igual conectada que en
Registro (mismo patrón, ya probado ahí).

---

## 29/07/2026 (noche, tercer intento) — Cartel de Instagram: sin cronómetro, con botón

Tercera vuelta sobre el mismo cartel en un rato — el fundador probó la
versión anterior (redirect automático a los 3.5s) en el celu real y no
le daba tiempo ni a leer la primera frase antes de que lo mandara para
adentro. Pidió algo con el espíritu del "¿Estás seguro que querés salir
de Instagram?" que muestran otras apps: sin apuro, que espere a que la
persona lea y decida.

`pwa/index.html`, versión final (por ahora) de este cartel:
- **Sin cronómetro.** Si detecta Instagram/Facebook/TikTok, se queda
  quieto en pantalla completa hasta que la persona toca el botón grande
  **"Continuar →"** — recién ahí entra a la app. Nada se dispara solo.
- El texto principal es corto y tranquilizador; la explicación de "cómo
  instalarla bien" (abrir en Chrome/Safari) queda como texto chico
  secundario, no lo primero que se lee.
- Navegadores normales (fuera de Instagram/Facebook/TikTok): sin
  cambios, siguen entrando solos a los 1.2s como siempre.

Resumen de las 3 versiones que tuvo este cartel en un mismo día, para no
repetir el mismo vaivén: 1) pausaba y pedía elegir entre 2 opciones
(mucha fricción) → 2) entraba solo a los 3.5s (poco tiempo para leer) →
3) esta, sin cronómetro, un solo botón claro, tiempo ilimitado para leer.

Probado localmente con Playwright: confirmado que, sin tocar nada,
sigue mostrando el cartel después de 5 segundos (no navega solo), y que
al tocar "Continuar" recién ahí entra.

---

## 29/07/2026 (noche, más tarde) — Cartel de Instagram: ya no bloquea, y más claro

Seguimiento del cambio de recién (registro más corto). El fundador
confirmó también suavizar el aviso que se agregó para quien entra desde
Instagram — la primera versión frenaba el redirect automático y pedía
elegir algo antes de seguir (salir a Chrome, o tocar "Continuar acá
igual"). Con la conversión de registro ya floja (4 de 500 seguidores),
una decisión extra justo en la entrada podía estar espantando gente sin
necesidad.

`pwa/index.html`:
- El aviso ya **no frena a nadie** — se saca el botón "Continuar acá
  igual" y el estado de pausa. Ahora entra solo para todos, como
  siempre, solo que con un poco más de tiempo en pantalla si viene de
  Instagram/Facebook/TikTok (3.5s en vez de 1.2s) para que alcance a
  leer el aviso antes de irse.
- Texto reescrito para ser más directo: arranca tranquilizando ("la app
  va a andar igual, seguí tranquilo") antes de explicar el paso opcional
  para instalarla bien (ícono, pantalla completa).

Probado localmente con Playwright simulando el user-agent de Instagram:
confirmado que redirige solo a los 3.5s sin necesitar ningún toque.

---

## 29/07/2026 (noche) — Registro más corto: de 10 campos visibles a 6

Con 500 seguidores en Instagram y solo 4 registros reales, el fundador
sospechó que el formulario de registro (10 campos: nombre, apellido,
email, 2 contraseñas, fecha de nacimiento, provincia, ciudad, celular,
nivel, grupo) era parte del problema — mucha fricción para alguien que
recién llega desde la bio de Instagram.

Se separaron los campos en dos grupos:
- **Visibles siempre**: Nombre, Apellido, Email, Contraseña (x2), Nivel
  de Corredor.
- **Colapsados atrás de "👤 Completar perfil (opcional)"**: Fecha de
  Nacimiento, Provincia, Ciudad, Celular, Grupo de Running — cerrado por
  defecto, mismo mecanismo de acordeón que ya usa "VER LEGALES +".

Ninguno de estos 5 campos era obligatorio del lado del servidor
(`registerUser()` en `codigo.gs` no los valida, ya se guardaban vacíos
si faltaban) — el problema era solo visual: se mostraban todos juntos y
obligaban a scrollear de más antes de llegar al botón "Crear Cuenta".
Cambio solo en `gas/index.html` (reordenar + colapsar), sin tocar
backend ni validaciones.

El ícono del botón (👤, silueta neutra) se eligió a propósito en vez de
un emoji de persona con género marcado, a pedido del fundador.

Probado localmente con Playwright: capturas antes/después muestran el
formulario corto entrando sin scroll en una pantalla de celu, y el
acordeón abriendo/cerrando bien.

Quedó pendiente para más adelante (no se tocó todavía, a la espera de
decidir con el fundador): suavizar el cartel de "abrí esto en el
navegador" que se agregó ayer para quien entra desde Instagram — podría
estar sumando fricción justo en el peor momento del embudo (primer
contacto), compitiendo con el objetivo de bajar el abandono.

---

## 29/07/2026 (mañana) — Login: "¿No tienes cuenta?" y "¿Olvidaste tu contraseña?" más arriba

El fundador probó el login desde el navegador in-app de Instagram (con el
aviso nuevo de ayer ya andando) y notó que los links de "¿No tienes
cuenta? Regístrate" y "¿Olvidaste tu contraseña?" quedaban muy abajo —
había que scrollear pasando toda la tarjeta de texto ("Huella Runner ·
MDQ · ARG... Gestioná tus zapatillas...") para encontrarlos.

Se movieron los dos justo debajo del botón "Iniciar Sesión" (en ese
orden: primero "¿No tienes cuenta?", después "¿Olvidaste tu
contraseña?"), antes de la tarjeta de texto. Cambio solo de orden en
`gas/index.html`, sin tocar textos, estilos ni funciones.

---

## 28/07/2026 (noche) — pwa/index.html: aviso al entrar desde Instagram/Facebook

El fundador ya subió el link de Vercel (`huella-runner.vercel.app`) a la
bio de Instagram y notó que "se veía todo un poco más grande" — la causa
real: Instagram (y Facebook, TikTok) abren los links de la bio en su
propio navegador "de adentro" (in-app browser), no en Chrome/Safari de
verdad. Eso explica varias cosas encadenadas:
- El texto puede renderizarse distinto (zoom/tamaño distinto al de un
  navegador normal).
- "Agregar a pantalla de inicio" casi nunca instala bien ahí — puede
  explicar el ícono genérico que había visto antes.
- Nunca se logra pantalla completa real desde ese navegador, por más que
  el código esté bien — es una limitación del navegador in-app, no de la
  app.

No se puede forzar que Instagram abra el link en el navegador real (lo
bloquean a propósito para no perder al usuario). Se agregó en su lugar:
`pwa/index.html` ahora detecta el user-agent de Instagram/Facebook/TikTok
y, si lo encuentra, frena el redirect automático y muestra un cartel
explicando el paso manual ("tocá ⋯ arriba a la derecha → Abrir en el
navegador"), con un botón "Continuar acá igual" para quien prefiera
seguir sin salir. En cualquier otro navegador, el comportamiento no
cambió: sigue entrando derecho después de 1.2s, como siempre.

Probado localmente con Playwright simulando el user-agent de Instagram y
uno normal — el cartel aparece solo en el primer caso.

---

## 28/07/2026 (mañana, más tarde) — Semáforo de desgaste, arreglado para usar % del límite propio

Seguimiento de la revisión de bugs de esta mañana: el fundador pidió
arreglar el semáforo/alertas de desgaste del panel admin para que use
porcentaje en vez de km crudo.

Antes, los colores (verde/naranja/rojo) y las bandas del semáforo
("600-800 km", "> 800 km") usaban un tope fijo de km — un resabio de
cuando todas las zapatillas compartían un solo límite global. Pero
desde que existe el límite de km por zapatilla (`KM_Limite`, cada una
puede tener el suyo), esas bandas fijas ya no significaban nada real:
una zapatilla con límite de 400 km y 420 km encima está bastante más
urgente que una con límite de 1000 km y 750 km encima, aunque el km
crudo de la segunda sea más alto.

- `codigo.gs`: `getAdminDashboardData()` ahora manda `limite` y
  `porcentaje` (km ÷ límite propio) en cada zapatilla de
  `alertasDesgaste`.
- `admin.html`: `_kmBarColor()` colorea por porcentaje (100-119%
  amarillo, 120-149% naranja, ≥150% rojo) en vez de por km. Las
  tarjetas de "Alertas de desgaste" muestran el % como número principal
  (con "km / límite" como detalle chico), y la barra ahora representa
  cuánto se pasó del límite, no una escala fija de 0 a 1000 km. El
  semáforo de Insights ("Estado Zapas") y su detalle por tramo usan el
  mismo criterio.

"Saludables" (verde) no cambió: sigue siendo el total de zapatillas
activas menos las que ya llegaron a su propio límite — eso ya no
dependía de un número de km fijo.

---

## 28/07/2026 (mañana) — Bug real: el panel admin contaba entrenamientos rechazados como actividad

Revisión completa de bugs pedida por el fundador antes de la Open Beta
(repaso línea por línea de todos los `.gs` y los 2 `.html` grandes).

Encontrado en `admin.gs`: cuando el anti-fraude rechaza un entrenamiento
(ej. alguien tipea "300 km" en vez de "30 km" y supera el máximo diario
permitido), ese intento queda guardado en el Sheet con 0 km acreditados —
eso ya estaba bien. El problema era que 4 funciones del panel admin no
distinguían un rechazo de una actividad real, y lo contaban igual:

- `getAdminStats()` — "Activos hoy" y "Registros hoy" del resumen general.
- `getAdminUsuarios()` — el punto verde de "entrenó hoy" en la tabla de usuarios.
- `getActividadReciente()` — podía mostrar "Fulano sumó 0 km" en la lista
  de actividad reciente, como si fuera un evento real.
- `getActividadPorDia()` — el gráfico de barras de los últimos 7 días.

No inflaba los kilómetros totales (esos siempre fueron 0 para un
rechazo), solo los conteos de "cuánta gente entrenó". `getInsightsExtendidos()`
(la función más nueva, la de Constancia/Horario Pico/Abandono) ya
filtraba esto bien desde que se creó — las 4 funciones viejas nunca se
habían actualizado con el mismo criterio. Ahora las 4 excluyen los
entrenamientos con `Estado_Validacion = "Rechazada"`, igual que ya hacía
la más nueva.

Con usuarios reales usando la app (algo que va a pasar seguido con
typos), esto habría inflado los números que el fundador mira en vivo
durante el lanzamiento — no afectaba a los usuarios, solo al panel.

En la misma revisión se miraron también 2 cosas menores, que quedan
anotadas pero sin tocar por ahora (no son urgentes):
- Los colores del semáforo/alertas de desgaste en Insights usan un
  umbral fijo (300/600/800/1000 km) en vez del límite propio de cada
  zapatilla (que ahora puede ser distinto por zapatilla) — el color
  podría no reflejar bien la urgencia real en un caso extremo.
- `gas/social-proof-ui.html` quedó sin uso: el modal "dato de comunidad"
  vive directo en `index.html` desde hace un tiempo. Se puede borrar del
  proyecto de Apps Script sin miedo, no lo llama nadie.

---

## 27/07/2026 (noche) — Fix: "Hola, [Nombre]" se pisaba con el logo en pantallas chicas

El fundador mandó una foto real de un celu más angosto que el suyo: el
saludo "Hola, Esteban" (arriba a la derecha del dashboard, al lado del
logo y los íconos) no entraba, se partía en 2 líneas y quedaba pisando
"HUELLA RUNNER". En su propio celu (más ancho) se veía bien.

Se ocultó el saludo solo por debajo de 400px de ancho de pantalla
(`.saludo-topbar`, nuevo `@media (max-width: 400px)`) — en pantallas
normales sigue ahí como siempre, solo desaparece donde genuinamente no
entra. Los íconos (🔔 🌙 Salir) quedan igual en todos los tamaños.

---

## 27/07/2026 (tarde) — Landing nueva: la guía de uso + fix del botón "atrás"

### `landing/index.html` — ahora es la guía de uso

A pedido del fundador, la landing dejó de ser una página de marketing y
pasó a ser **la explicación de cómo se usa la app**, para acompañar el
lanzamiento de la Open Beta del 1 de agosto. Está armada sobre el guión
de 11 pasos que él escribió, con la estética exacta de la app (mismos
colores, Bebas Neue + Montserrat, el logo inclinado).

Además de los pasos, incluye las 3 cosas que pidió explícitamente:
- **El cartel azul de Google** y cómo cerrarlo (con la ✕ azul), aclarando
  que es normal y no un error.
- **Que esto es una Open Beta** y puede haber errores menores, con un
  pedido de feedback.
- **Cómo instalar la app en la pantalla de inicio**, con los pasos
  separados para Android (Chrome) y iPhone (Safari).

Se sube a Vercel como sitio estático, con **Root Directory = `landing/`**.
Se eliminó el `landing.html` que estaba suelto en la raíz del repo.

De paso resuelve dos cosas que habían quedado marcadas de la landing
vieja (ver más abajo, entrada del 24/07): las **estadísticas sin fuente**
("70% de los runners…") ya no están, y las **capturas viejas** que
apuntaban a `../assets/screenshots/` — ruta que se rompía con Root
Directory = `landing/` — se reemplazaron por las capturas nuevas del
fundador, servidas desde Cloudinary con `f_auto,q_auto,w_700` para que
pesen poco en el celular.

**Pendiente de revisar por el fundador**: las 13 capturas se asignaron
*en el orden en que él las pasó*, siguiendo su propia tabla (Paso 0 lleva
2, Paso 2 lleva 2, el resto 1 cada uno = 13). No se pudieron verificar
una por una porque este entorno no tiene acceso a Cloudinary (da 403).
Si alguna quedó en el paso equivocado, se cambia el link del `<img>` de
esa sección — cada una está marcada con un comentario `<!-- PASO N -->`.

### `pwa/index.html` — un escalón menos donde caer en blanco

El fundador apretó "atrás" del navegador dentro de la app y cayó en una
pantalla en blanco (`userCodeAppPanel`). No es un bug nuestro: Google
sirve las apps de Apps Script dentro de un marco interno suyo, y volver
atrás te deja parado en la dirección de ese marco suelto.

No se puede eliminar del todo, pero la pantalla de bienvenida de Vercel
usaba `window.location.href` para saltar a la app, lo que **agrega** un
paso al historial. Se cambió por `window.location.replace()`, que lo
**reemplaza** — un lugar menos donde caer mal parado.

Mitigación real para los usuarios: que instalen la app en la pantalla de
inicio (se explica en la landing nueva), así se abre a pantalla completa
sin las flechas del navegador.

---

## 27/07/2026 (tarde) — ⓘ que explica el límite de km + cabo suelto del 650

- **Nuevo ⓘ al lado de "Límite de km (opcional)"** en el formulario de
  nueva zapatilla. Abre un cartel corto: cuándo conviene un número más
  bajo (≈650 — un solo par sin rotar, asfalto, ritmos fuertes,
  zapatillas livianas de competencia) y cuándo más alto (≈850–1000 —
  rotación entre pares, tierra o pasto, rodajes tranquilos,
  entrenamiento diario amortiguado). Cierra aclarando que la señal que
  más importa no es el número sino cómo se sienten: pisada más dura,
  molestias nuevas o suela lisa.
  El texto quedó corto a propósito — el fundador preguntó si no era
  mucho, y tenía razón: el cartel no scrolleaba y en un celu chico se
  hubiera cortado.
- **Los carteles ahora scrollean** (`max-height: 85vh` + scroll en
  `.modal-recover-content`), como red de seguridad para cualquier texto
  largo en pantallas chicas. Aplica también a "¿Qué es Open Beta?" y a
  "Recuperar contraseña".
- **Cabo suelto corregido**: el cambio de 650 → 850 de esta mañana
  actualizó las dos constantes del código, pero el formulario seguía
  mostrando 650 en dos lugares visibles (el texto gris del casillero y
  el renglón de ayuda "Si no ponés nada, usamos 650 km"). Ya dicen 850.

---

## 27/07/2026 (mediodía) — BUG DEL LOCKER RESUELTO

**El síntoma**: el Locker mostraba siempre "El Locker está vacío",
aunque las zapatillas estuvieran perfectamente archivadas en el Sheet.
Pasaba con todos los usuarios, con datos viejos y con datos nuevos
(se probó con una cuenta recién creada, 2 zapatillas, 1 archivada).

**La causa**: cuando el servidor le manda datos a la pantalla,
`google.script.run` tiene que "empaquetar" el resultado para el viaje.
Si dentro de ese paquete viaja una fecha nativa de Google Sheets (un
objeto `Date`), el empaquetado falla y al frontend le llega **`null`**
— no una lista vacía, `null` — sin error, sin aviso, sin nada en la
consola. El código recibía ese `null` y mostraba "vacío".

La única columna con fecha es `Fecha_Archivado`, y solo la tienen las
zapatillas archivadas: **por eso fallaba el Locker y no el carrusel de
activas**. Google Sheets convierte solo el texto "27/07/2026" que
escribe `archiveShoe()` en una fecha real, así que el problema aparecía
sin que nadie tocara nada.

**Cómo se encontró** (después de descartar varias pistas falsas):
1. `_diagLocker()` (función de diagnóstico agregada a `codigo.gs`)
   probó que del lado del servidor todo estaba bien — devolvía las 2
   zapatillas correctamente, tanto con la función real como con un
   recuento manual fila por fila.
2. Un `alert()` temporal en el frontend mostró que a la pantalla le
   llegaba `archived=null`. Esa diferencia entre "lista vacía" y
   "null" fue la pista definitiva: el código nunca devuelve `null`, así
   que el dato se estaba perdiendo en el viaje, no en el origen.

**El arreglo** (`codigo.gs`): nueva función `_filaZapaAObjeto()`, que
convierte cualquier celda de fecha a texto `"dd/MM/yyyy"` antes de
devolverla. Se aplica en `getArchivedShoes()` y también en
`getUserShoes()` — una zapatilla reactivada conserva su
`Fecha_Archivado` vieja, así que el mismo problema podía aparecer en el
carrusel de activas. De paso, el Locker ahora muestra "Archivada el
27/07/2026" prolijo en vez de la fecha cruda.

Se sacó el `alert()` de diagnóstico del frontend. `_diagLocker()` quedó
en `codigo.gs` por si sirve más adelante — no la usa ninguna pantalla,
se puede borrar cuando se quiera.

**Descartado en el camino** (queda anotado para no volver a investigar
lo mismo): no era caché del navegador, ni el service worker, ni datos
corruptos por el ordenamiento del Sheet, ni una función duplicada, ni
volumen de datos, ni el simulador de entrenamientos.

---

## 27/07/2026 (mañana) — "Open Beta" + tope de km 650→850

Dos cambios chicos confirmados por el fundador:

1. **"Versión Demo" → "Open Beta"** en la pantalla de bienvenida y de
   login, con un ícono ⓘ al lado que abre un cartel corto explicando
   qué es una beta abierta (texto que mandó el fundador: acceso libre
   antes del lanzamiento oficial, puede haber errores menores, sirve
   para medir carga y recibir feedback masivo). Pensado para el
   lanzamiento del 1 de agosto.
2. **Tope de km por defecto: 650 → 850** (`TP.KM_UMBRAL_CUPON` en
   `trail-points.gs`, y su copia en el frontend `KM_LIMITE_DEFAULT` en
   `index.html`). Sigue siendo solo el valor por defecto — cualquiera
   que ya haya puesto su propio límite en una zapatilla no se ve
   afectado.

**Nota aparte, sin relación de código**: el fundador ordenó sin
querer una selección parcial de columnas en la pestaña "Zapatillas"
del Sheet (en vez de la hoja completa), lo que puede descuadrar filas
si se hace así — lo notó porque un usuario de prueba pareció quedarse
sin zapatillas. Restauró el orden desde el historial de versiones del
Sheet antes de que esto se mergeara. Recordatorio para la próxima:
ordenar siempre con "Datos → Ordenar hoja" (toda la hoja junta) o con
un filtro, nunca seleccionando un rango parcial de columnas a mano.

---

## 26/07/2026 (tarde) — 18 grupos de running nuevos en el registro

El fundador mandó una recopilación de equipos/grupos de running por
zona (Mar del Plata y alrededores, Pinamar/Gesell, Tandil, Necochea, La
Plata/GBA, Rosario) para sumar al desplegable "Grupo de running" del
registro de usuarios, más "Team Pura Vida" (pedido aparte). Solo se
tomó el nombre de cada grupo (no Instagram/Facebook/entrenador, que
también venían en la lista).

Los grupos que no son de Mar del Plata llevan la ciudad o provincia
entre paréntesis (ej. "Halcones La Plata" ya lo dice en el nombre, no
lleva paréntesis extra; "GO Team Pilar (Pilar, Buenos Aires)" sí). De
los grupos de MDQ que ya estaban en la lista de antes, se les agregó
"(MDQ)" a los que no lo decían en el nombre: Forest Run Group, Grupo
Troten, JM Corredores, Malgor Track & Field.

**Quedaron 2 cosas sin confirmar** (el fundador dijo que si algo no
cuadraba, se corrige después):
- "Kuden Group Tandil" (ya existía en la lista) — la recopilación nueva
  dice que "Kuden Group" es de Villa Gesell/Pinamar, no de Tandil. No
  se tocó el nombre por la duda.
- "FC Running Team (La Plata)" — el dato original decía "FC Running
  Team / Runner Callejero", no quedaba claro si es un nombre con
  alternativa o dos grupos distintos. Se eligió "FC Running Team".

---

## 26/07/2026 (mediodía) — Bug real: "Actividad reciente" mostraba mal la hora

El fundador lo notó al probar el simulador nuevo: un entrenamiento
recién cargado al mediodía aparecía como "hace 12h" en "Actividad
reciente" del panel admin.

Causa: la columna "Hora" de Entrenamientos a veces Google Sheets la
detecta sola como un valor de hora (no como el texto "12:08" que
escribe la app), y `_combinarFechaHora()` (`admin.gs`) no contemplaba
ese caso — hacía `horaRaw.toString().split(':')`, que con un objeto
Date da un texto largo y el `split` falla en silencio. Resultado: se
perdía la hora real y quedaba en medianoche, así que "hace cuánto fue"
se calculaba mal. El mismo caso ya estaba resuelto en otra parte del
código (`getShoeHistory()`, `codigo.gs`), pero nunca se había aplicado
acá — se corrigió con el mismo criterio (chequear si es un objeto Date
antes de tratarlo como texto).

---

## 26/07/2026 — Trigger que simula entrenamientos (para antes de la beta abierta)

El fundador recordaba un trigger de otra sesión que simulaba usuarios
cargando entrenamientos — no estaba guardado en el repo, así que se
armó de cero.

**Archivo nuevo `simulacion.gs`**: `simularEntrenamientosFalsos()` —
cada corrida, un puñado al azar (15%) de zapatillas activas (nunca las
del admin, `huellarunner@gmail.com`) suma un entrenamiento entre 3 y 15
km. Usa el mismo camino que un entrenamiento real
(`registrarActividadTrailPoints`, `trail-points.gs`), así que de paso
sirve como prueba de carga real del sistema de km/cupones/anti-fraude,
no solo maquillaje visual para la demo.

Se instala UNA vez a mano desde el editor de Apps Script — elegir
`instalarSimulacionEntrenamientos` en el desplegable de arriba y
apretar "Ejecutar". Deja el trigger corriendo cada 4 horas. Para
frenarlo (correr `desinstalarSimulacionEntrenamientos` una vez).

**Importante, ya charlado con el fundador**: como él va a borrar todos
los datos simulados del Sheet (menos el admin) antes de abrir la beta
al público el 1 de agosto, no hizo falta armar ninguna forma de
distinguir cuentas simuladas de reales — total, hoy todo lo que hay es
simulado. Pero por eso mismo, el trigger de simulación se tiene que
**desinstalar antes de esa fecha**, o le va a inventar entrenamientos
falsos a usuarios reales también.

---

## 25/07/2026 (noche) — Segmentos de notificación: compradores inminentes, cumpleaños e inactivos

El fundador pidió poder avisar a 3 grupos puntuales de usuarios,
calculados directamente de lo que ya hay en el Sheet:

1. **🔥 Compradores inminentes** (zapas en zona crítica) — para
   reforzar avisos publicitarios/comerciales a quien está por necesitar
   zapatillas nuevas ya.
2. **🎂 Cumpleaños de la semana** — para dar un descuento o premio en
   su semana. Nuevo: `getCumpleanosProximos()` en `admin.gs`, compara
   solo mes/día de `FechaNacimiento` contra hoy.
3. **😴 Inactivos / nunca entrenaron** — para mensajearlos con un tono
   suave (reutiliza la plantilla que ya existía, "Recordatorio de
   inactividad").

Se armó como un 4to tab "Segmento" dentro de "Enviar notificación" (panel
admin): elegís la opción, te muestra cuántos usuarios entran y quiénes
son, y mandás con el botón de siempre. Nuevo tipo de destinatario
`'lista'` en `enviarNotificacion()` (`codigo.gs`) para esto — valida que
cada email sea de un usuario real antes de mandar nada, y sigue
pidiendo el token de admin como "todos"/"grupo".

**De paso se encontró y arregló un bug real**: el filtro "Alerta Zapas"
de "Usuarios registrados" nunca mostraba resultados — el panel buscaba
el email de cada alerta (`a.email`) pero `getAdminDashboardData()`
(`codigo.gs`) nunca lo incluía en los datos que mandaba. Se agregó ese
campo. Esto también era necesario para que funcione el segmento de
"compradores inminentes".

**Quedó anotado para más adelante** (no se construyó, fue decisión del
fundador): un aviso de "aniversario de registro" por usuario tiene poco
sentido individual todavía, porque al ser una app recién lanzada va a
haber muchos usuarios cumpliendo el año juntos. Mejor pensarlo como un
sorteo por el aniversario de la app en sí (con inscripciones a carreras
como premio, al estilo de lo que se suele regalar), para cuando se
decida fecha y premio.

---

## 25/07/2026 (tarde, más tarde) — Foto real por zapatilla (columna Foto_URL)

El fundador quiere poder subir la foto real de la zapatilla de un
usuario cuando se la manda (él la retoca y la sube a Cloudinary). Se
agregó soporte para eso sin pantalla nueva:

- **`index.html`**: el carrusel y el Locker ahora muestran la foto de
  la columna `Foto_URL` de esa fila (si está cargada), antes que la
  foto genérica del modelo.

**Paso manual pendiente del fundador** (esto no se puede hacer desde
el código, es directamente en el Google Sheet): agregar una columna
nueva llamada exactamente `Foto_URL` en la pestaña "Zapatillas" — una
sola vez. Después, para cada foto real: pegar el link de Cloudinary en
esa columna, en la fila de la zapatilla puntual de ese usuario (se
identifica por email + cuál zapatilla es).

---

## 25/07/2026 (tarde) — 3 bugs reales encontrados y arreglados en revisión general

El fundador pidió una revisión completa de bugs en todo el código (no
podía navegar la PWA en vivo por una restricción de red de este
entorno). Se leyeron los 7 archivos `.gs`/`.html` completos (~9500
líneas). Se encontraron 8 cosas en total; se arreglaron las 3 que el
fundador priorizó, quedan 5 menores anotadas para más adelante (no
rompen nada hoy):

1. **`admin.html`** — El gráfico "Perfil Comunidad" (pestaña Insights)
   contaba mal a los usuarios principiantes: esperaba 5 niveles
   separados pero el registro solo guarda 4 (el nivel inicial es un
   único valor combinado, `"Principiante/Recreativo"`). Esos usuarios
   entraban al total pero no aparecían en ninguna barra, y los
   porcentajes no cerraban en 100%. `NIVELES_ORDER`/`NIVELES_COLORS`
   ahora usan las 4 categorías reales.
2. **`index.html`** — Doble-toque en "Guardar" podía duplicar datos:
   los botones de login, crear cuenta, definir contraseña nueva,
   agregar zapatilla y cargar kilómetros no se deshabilitaban mientras
   esperaban al servidor (a diferencia de "archivar"/"eliminar"/
   "recuperar contraseña", que sí lo hacían). Con mala señal, un
   segundo toque podía disparar la acción dos veces. Ahora todos se
   deshabilitan hasta tener respuesta. De paso, "Guardar Entrenamiento"
   no tenía manejo de error de conexión — ahora sí.
3. **`index.html`** — Una comilla doble (`"`) en un modelo de
   zapatilla cargado a mano ("Otra marca/Otro modelo") podía romper el
   botón "Eliminar" de esa tarjeta y el "Reactivar" del Locker (el
   escapado solo cubría la comilla simple). Nueva función
   `escInlineJs()` que escapa ambas.

Quedan pendientes (menores, sin apuro): un cálculo sin terminar de
"usuarios nuevos esta semana" en `admin.gs` que no se usa en ningún
lado; el orden de "usuarios inactivos" en insights puede salir
desprolijo entre los que nunca entrenaron; "actividad reciente" asume
que las filas del Sheet están en orden cronológico (podría fallar si
se cargan entrenamientos simulados fuera de orden); un detalle interno
sin impacto visible en `_labelDia()`; y en el panel admin, tocar el
filtro "Alerta Zapas" muy rápido apenas entrás puede decir "sin
resultados" por error hasta que lo tocás de nuevo.

---

## 25/07/2026 (mediodía) — Paginado, orden y filtros nuevos en "Usuarios registrados"

Después de simular 50 y probar con más, el fundador notó que la tabla
de usuarios del panel se hacía interminable de scrollear (no era un
bug — la tabla mostraba todo de una, sin paginar). Se armaron 3
mejoras juntas:

1. **Paginado de a 25** — botones "Anterior/Siguiente" abajo de la
   tabla en vez de mostrar todo junto.
2. **Orden por defecto: más nuevos primero** — antes no tenía ningún
   orden definido. Usa una fecha de registro que ya se guardaba
   (`Fecha_Registro`) pero el panel no usaba.
3. **Filtros por Provincia y por Grupo** — se suman a los que ya había
   (Todos / Alerta Zapas / Inactivos / Top Performers). Se arman
   solos con las provincias/grupos que hay cargados, no son una lista
   fija a mantener a mano.

`getAdminUsuarios()` (admin.gs) ahora devuelve también `provincia`,
`fechaRegistro` y `fechaRegistroTs` por usuario.

---

## 25/07/2026 — Plantillas de mensaje en el panel + letra del panel otro 10% más grande

De la charla sobre mensajes de "invitame un cafecito runner" (agua/
banana/gel con link de Mercado Pago) surgió la idea de tener textos
pre-armados para no escribirlos cada vez. Se agregó a "Enviar
notificación" (panel de admin) 10 botones de plantilla:

- 4 de "invitame": agua, banana, combo, sumate — con `[link]` de
  Mercado Pago para completar antes de mandar (no hay forma de que la
  app sepa el link real, hay que pegarlo a mano cada vez).
- 6 de uso general: recordatorio de inactividad, rotar zapatillas
  (para el que tiene varias activas), catálogo nuevo, motivación,
  pedir sugerencias, prevención de lesiones para principiantes.

Tocar un botón completa el cuadro de mensaje — se puede editar antes
de enviar, no manda solo. Fácil de sumar más plantillas más adelante
(quedan en un objeto `PLANTILLAS_MSG` en `admin.html`).

De paso, la letra base del panel subió otro 10% (16,2px → 17,82px),
sobre el +10% de la vez pasada.

---

## 24/07/2026 (noche, más tarde) — Envío de notificaciones más rápido + letra otro 10% más grande

El fundador notó (mandando una prueba a los 53 usuarios simulados) que
enviar a "todos" tardaba mucho más que mandar a 1-3 usuarios, y
preguntó de qué depende la velocidad de la app. Causa real encontrada
en `enviarNotificacion()` (`gas/codigo.gs`): escribía la hoja
Notificaciones fila por fila, con un guardado completo
(`SpreadsheetApp.flush()`) por cada destinatario — no es el teléfono
del usuario ni el tamaño del Sheet en general, es esta función
puntual. Se cambió para armar todas las filas en memoria y escribirlas
de una sola vez, sin importar si son 3 o 300 destinatarios. No hace
falta dividir envíos en tandas por grupo/ciudad como alternativa — con
este arreglo no debería hacer falta.

De paso, el texto de los mensajes de notificaciones subió otro 10%
(1.15rem → 1.27rem, sobre el +40% de antes).

---

## 24/07/2026 (noche) — Letra de los mensajes de notificaciones, 40% más grande

El texto del mensaje dentro de cada notificación (`.notif-mensaje`, en
`gas/index.html`) pasó de 0.82rem a 1.15rem, a pedido del fundador.

Nota aparte: se había preparado una renovación de `landing.html`
(colores actualizados al dorado/plata actual, logo con el mismo
tratamiento inclinado, y un bug real corregido — el botón de esa
página apuntaba a una URL de Apps Script vieja/distinta a la actual).
El fundador pidió dejarlo para después — queda preparado en una
carpeta `landing/` nueva (separada de `pwa/`, mismo criterio de
carpetas), sin commitear todavía.

---

## 24/07/2026 (tarde) — Letra más grande en el panel de admin

El fundador pidió agrandar la letra del panel (14px → 16,2px) — se le
hacía chico, sobre todo cuando lo abre en el celu en vez de
notebook/PC. Como el panel usa `rem` en casi todos los tamaños de
texto (115 de 116 usos), este único cambio en la base agranda todo en
cascada: títulos, tablas, botones, tarjetas.

Quedó pendiente, sin resolver: la lista de usuarios pareció "no
terminar" cuando el fundador simuló 50 usuarios. Se revisó el código
(backend `getAdminUsuarios` y el render de la tabla) y no hay ningún
límite que corte la lista — puede haber sido que se vio a mitad de
carga, o que hacía falta scrollear. Se le pidió una captura para
confirmar antes de tocar nada ahí.

---

## 24/07/2026 (mediodía, más tarde) — 3 modelos más de Puma

Deviate Nitro Elite 3, Foreverrun Nitro, Electrify Nitro 3 — sin foto
propia todavía. Se resolvió una duda vieja: "Foreverrun Nitro" (sin el
"2") resultó ser un modelo real, no el nombre cortado de un link
anterior — se agrega como modelo aparte de "Foreverrun Nitro 2".

Total: 141 modelos en 16 marcas. Sigue pendiente, sin tocar: "Deviate
Nitro 4 Hombre/Mujer" vs el "Deviate Nitro 4" genérico ya cargado.

---

## 24/07/2026 (mediodía) — Marca nueva Brooks + 10 modelos más (solo nombres)

Continuación del relevamiento de Run&Bike Online:

- **Brooks** (marca nueva, primer modelo): Levitate 5. El badge de
  color para Brooks ya estaba en el código sin usarse — se activó
  solo. Todavía sin foto genérica de marca: hasta que se suba una,
  muestra "imagen no disponible" en vez de la genérica (a diferencia
  de Fila/Skechers, que sí tenían genérica lista cuando se agregaron).
- **Adidas**: Pureboost 5, Switch FWD, Ultraboost 5, Adizero SL2,
  Supernova Prima
- **Under Armour**: Infinite Elite
- **Nike**: Invincible 3, Infinity RN 4 Blueprint, Alphafly 3
  Blueprint, Pegasus 40

Total: 138 modelos en 16 marcas.

Sin resolver, a pedido del fundador ("las dos dudas no hagas nada"):
"Asics Sonicblast" vs "Soniblast", y "Nike Air Zoom Pegasus" (sin
número) como posible variante de "Pegasus 41".

De paso, se avisó de un detalle raro en uno de los links pegados
(`product_list_order=evilcorp_discount_amount`) — no era una
instrucción ni afectó nada, solo un parámetro de URL con un nombre
inusual.

---

## 24/07/2026 (mañana) — Bug real: textos invisibles en modo claro

El fundador mandó capturas en modo claro y oscuro pidiendo opinión
sobre legibilidad. En modo oscuro todo bien, pero en modo claro
aparecieron 2 problemas reales — causados por cambios de ayer que
dejaron colores fijos en vez de adaptables al tema:

- El logo "HUELLA" de arriba a la izquierda: blanco fijo (#ffffff),
  invisible sobre el fondo claro.
- "Powered by Huella Runner MDQ" (4 lugares: pie del carrusel y las 3
  pantallas de login/registro) y "Gestioná tus zapatillas...": gris
  fijo (#aaaaaa), casi ilegible sobre fondo claro.

Arreglado con `var(--plata)` (ya existía, se adapta sola) y una
variable nueva `var(--gris-powered)` (#aaaaaa en oscuro — igual que
antes — y #555555 en claro). El modo oscuro queda exactamente igual a
como estaba; el pedido explícito del fundador fue "no tocar el modo
oscuro".

---

## 23/07/2026 (noche, cierre) — Lista de pendientes de foto

Nuevo `docs/pendientes-fotos-modelos.md`: checklist de los 37 modelos
cargados hoy (relevamiento de Run&Bike Online) que todavía muestran la
genérica de su marca. Para ir tildando a medida que el fundador suba
cada foto real a Cloudinary. No toca ningún archivo `.gs`/`.html`, no
requiere publicar nada.

---

## 23/07/2026 (noche, todavía la última) — 7 modelos más de la misma tanda

Siguiendo con el relevamiento de Run&Bike Online: Nike Vaporfly 4,
Nike Pegasus Premium, Nike Pegasus Premium QS, Nike Vomero Plus,
Adidas Adizero Pro 4, Adidas Hyperboost Edge, Asics Superblast 2 — sin
foto propia todavía, misma lógica que la tanda anterior.

Ya estaban cargados (no se duplicaron): Asics Megablast, Hoka Cielo
X1 2.0.

Queda una duda pendiente: la tienda lista "Asics Sonicblast" (con C),
muy parecido a "Soniblast" (sin C) que ya está en el catálogo — no se
tocó hasta saber si es un typo de alguno de los dos lados o son
modelos distintos de verdad.

Total: 127 modelos en 15 marcas.

---

## 23/07/2026 (noche, la última) — 30 modelos nuevos (solo nombres, sacados de Run&Bike Online)

El fundador empezó a pasar un relevamiento de Run&Bike Online (copiado
y pegado del sitio, no scraping automático — no pude entrar yo mismo,
el dominio está bloqueado por la política de red de mi entorno). Se
sacaron los nombres únicos, se compararon contra el catálogo actual
(90 modelos) para no duplicar, y se cargaron 30 nuevos **solo con
nombre**, sin foto propia todavía — usan la genérica de su marca hasta
que el fundador baje las fotos reales, las retoque con IA y las suba a
Cloudinary (mismo flujo de siempre).

Nuevos por marca:
- **Saucony**: Endorphin Pro 4, Axon 3, Endorphin Speed 4
- **Adidas**: Adizero Evo SL, Adizero Boston 13, Adizero Evo SL ATR,
  Adizero Evo SL Exo, Supernova Ease 2, Runfalcon 6 Kids, Boost Run
- **Puma**: Deviate Nitro 3 Wtr+, Velocity Nitro 4 Digitokyo, Deviate
  Nitro 3 Digitokyo, Deviate Nitro 2
- **Salomon**: Aero Blaze 3 GRVL, Aero Glide 3, Aero Glide 3 GRVL, DRX
  Defy GRVL
- **Skechers** (primeros modelos, antes solo genérica): Glide Step
  Altus, Max Cushioning Propulsion, Aero Burst, Aero Spark
- **Fila** (primeros modelos, antes solo genérica): Racer Carbon 3,
  Racer Carbon 2, Float Maxxi 2 Pro
- **New Balance**: Fresh Foam X 1080 v14, Fresh Foam X 1080 v13, Fresh
  Foam X Evoz v3, FuelCell Rebel v5, FuelCell Supercomp Trainer v4

Total: 120 modelos en 15 marcas (antes 90). Quedaron afuera, a pedido
del fundador: "Deviate Nitro 4 Mujer/Hombre" (ambiguo — ya existía un
"Deviate Nitro 4" genérico sin distinguir género) y un link de "Puma
Foreverrun Nitro" con el nombre cortado en el texto pegado.

---

## 23/07/2026 (noche, más tarde) — Sucursales de Open Sports (dato guardado, sin usar todavía)

A raíz de la charla sobre enrutar el botón "Próximamente" de cada
zapatilla según provincia/ciudad del usuario, el fundador pasó la lista
completa de sucursales de Open Sports (Run & Bike). Se guardó en
`docs/sucursales-open-sports.md` (57 sucursales: 46 Buenos Aires, 5 Río
Negro, 4 La Pampa, 1 Chubut, 1 Neuquén) para tenerla lista el día que
se decida armar esa función — todavía no se construyó nada, es solo
acopio de datos. Open Sports no es (todavía) un partner confirmado.
No toca ningún archivo `.gs`/`.html`, no requiere publicar nada.

---

## 23/07/2026 (noche) — Texto del login más grande y más claro

A partir de una captura, el fundador pidió aclarar y agrandar un poco
el texto de la tarjeta informativa de la pantalla de login
("Gestioná tus zapatillas running..." y "acceso exclusivo a ofertas y
beneficios..."). Se subió el tamaño de 0.82rem a 0.86rem y el color de
gris #888888 a #aaaaaa. Una sola clase CSS (`.intro-body`), un solo uso
en todo el archivo — cambio acotado, no afecta nada más.

---

## 23/07/2026 (tarde, más tarde) — Ícono nuevo de la PWA: "HR"

El fundador seguía viendo el ícono genérico (gris, con la letra "G")
al agregar la app a la pantalla de inicio. En vez de seguir
depurando el ícono viejo, se armó uno nuevo desde cero: "HR" con la
misma tipografía del logo de la app (Bebas Neue), H blanca + R dorada,
ambas inclinadas igual que el resto del logo, fondo negro. Se generó acá
mismo (sin depender de Canva) y el fundador lo subió a su Cloudinary.

Se actualizaron los 3 lugares del código que apuntaban al ícono
anterior (`<link rel="icon">`, `<link rel="apple-touch-icon">`, y los
dos tamaños 192/512 del manifest) para que usen las nuevas imágenes.

**Importante:** aunque el código quede bien, Android suele guardar una
copia del ícono viejo en los accesos directos ya instalados — si
después de publicar el celu sigue mostrando el ícono gris, hay que
borrar el acceso directo de "Huella Runner" de la pantalla de inicio y
agregarlo de nuevo (no alcanza con esperar a que se actualice solo).

---

## 23/07/2026 (tarde) — Selección múltiple en notificaciones + historial en el panel, y 2 ajustes visuales chicos

A partir de una captura del panel de admin (con los viejos mensajes de
"Dato de comunidad" que ya no se generan más, pero seguían visibles) el
fundador pidió 4 cosas. Confirmado con él: el aviso de cupón por
desgaste ("tu zapatilla llegó a su límite...") se deja como está, no es
un mensaje genérico de comunidad, es información sobre la zapatilla
propia del usuario.

1. **Selección múltiple en notificaciones** (`gas/index.html`): botón
   "Seleccionar" en la pantalla de notificaciones — al activarlo,
   aparece un círculo en cada mensaje para tildarlo (estilo Google
   Fotos) y una barra abajo con "Borrar" para las tildadas. El borrado
   de a una (el tacho de siempre) sigue funcionando igual. No se tocó
   el backend: `deleteNotificacion()` ya hacía un borrado "de mentira"
   (solo oculta del lado del usuario, marcando "Oculto" en la fila,
   sin borrar nada del Sheet) — eso ya cumplía el pedido de que quede
   historial.

2. **Historial de mensajes en el panel** (`gas/admin.gs` +
   `gas/admin.html`): nuevo "Ver historial completo" dentro de
   "Notificaciones leídas" (Salud del Sistema) — lista cada mensaje
   enviado, a quién, cuándo, y si se leyó o si el usuario lo ocultó de
   su lado. Nueva función `getHistorialNotificaciones()`.

3. **"Powered by Huella Runner MDQ"** de las 3 pantallas de login/
   registro/onboarding: mismo estilo que el del pie del carrusel (más
   chico, "Huella Runner" en cursiva, "Runner" en dorado).

4. **"Tus zapatillas activas"** (subtítulo del carrusel): un poco más
   chico, con la palabra "zapatillas" en dorado.

---

## 23/07/2026 (mediodía) — "Huella Runner" en cursiva dentro del "Powered by"

El fundador vio el "POWERED BY HUELLA RUNNER MDQ" del pie del carrusel
(mandó una captura de la app real) y pidió que "Huella Runner" ahí
también esté en cursiva, y que "Runner" tenga el mismo dorado que el
resto de la app. "Powered by" y "MDQ" quedan como estaban. Como esta
frase usa Montserrat (no Bebas Neue), acá sí se pudo usar cursiva real
en vez del inclinado por CSS.

---

## 23/07/2026 (mañana, todavía más tarde) — Logo de arriba a la izquierda + "Powered by" más legible

Última pata del logo: el que aparece arriba a la izquierda dentro de la
app (dashboard) también se actualizó — "Huella" ahora en blanco puro
(antes plata), "Runner" queda dorado como estaba, y las dos palabras se
inclinan igual que en los otros 4 logos. Se mantuvo la tipografía
(Bebas Neue) sin cambios, a pedido del fundador.

De paso, el "Powered by Huella Runner MDQ" que aparece al pie del
carrusel se aclaró un poco (de un gris #888888 a #aaaaaa) para que se
lea mejor — cambio puntual solo en esa frase, no afecta al resto de
textos secundarios de la app que comparten el mismo gris.

---

## 23/07/2026 (mañana, más tarde) — "HUELLA" también en cursiva

El fundador pidió que "HUELLA" se incline igual que "RUNNER" (no solo
una de las dos palabras). Aplicado en los mismos 6 lugares que se
tocaron antes: los 4 logos de login/registro/contraseña
(`gas/index.html`, mismo `skewX`) y los 2 correos (`gas/codigo.gs`,
cursiva real). El logo de adentro de la app sigue sin tocar.

---

## 23/07/2026 (mañana) — RUNNER en cursiva + correos unificados

Dos cambios pedidos por el fundador:

1. **"RUNNER" con una leve inclinación hacia la derecha** en los 4
   logos de login/registro/contraseña (`gas/index.html`). Se usa un
   inclinado por CSS (`transform:skewX`) en vez de cursiva real porque
   Bebas Neue no tiene una variante itálica. El logo de adentro de la
   app (arriba a la izquierda) no se tocó — queda pendiente si se
   quiere igual ahí.

2. **Correos de bienvenida y recuperación de contraseña**
   (`gas/codigo.gs`) — tenían un tercer esquema de color que había
   quedado suelto: verde lima (#dcfd8b) + plata, ni el verde del login
   viejo ni el dorado del resto de la app. Se unificó a plata + dorado
   (#C5B358), con "RUNNER" en cursiva real esta vez (font-style:italic,
   más confiable en Gmail/Outlook que un inclinado por CSS). También se
   pasó a dorado la contraseña temporal resaltada y la mención de
   "Huella Runner" en el correo de bienvenida, que usaban el mismo
   verde lima viejo.

---

## 23/07/2026 (madrugada, más tarde) — Logo unificado en login/registro

El fundador notó (con capturas) que el logo "HUELLA RUNNER" se veía
distinto en el login (verde + blanco/plata, tipografía Montserrat) que
adentro de la app (plata + dorado, tipografía Bebas Neue). Eran dos
diseños que quedaron desincronizados — el de adentro de la app es el
que coincide con el resto de la paleta (dorado en botones, acentos,
etc.), así que se unificaron las 4 pantallas de login/registro/
contraseña a ese mismo estilo. También se sacaron 3 clases CSS que
habían quedado de un diseño viejo sin usar en ningún lado.

Como la gorra que se está por imprimir es DTF (no bordada), no hace
falta una versión "plana" sin degradé — la que ya usa la app funciona
igual para eso.

---

## 23/07/2026 (madrugada) — 12 modelos nuevos, marcas varias

Agregados con foto propia: Hoka Mafate Speed 4, Hoka Match 6, Hoka
Solimar, Saucony Endorphin Azura, Adidas Terrex Agravic 4, Asics
Novablast 5 Tokyo, New Balance FuelCell Rebel v3, New Balance Fresh
Foam X Vongo v6 (primeros modelos de New Balance — antes la marca no
tenía ninguno cargado), Nike Pegasus 39, Nike Structure 25, Nike
Winflo 9, Under Armour Hovr Synergy (primer modelo de Under Armour,
antes sin ninguno). Ver `docs/cloudinarys-zapatillas.md`.

De los 13 links que llegaron, uno quedó afuera: "Nike Air Zoom Pegasus
41" es la misma zapatilla que "Pegasus 41" (ya cargada) — Nike sacó el
"Air Zoom" del nombre hace unas versiones, es la misma. Queda pendiente
confirmar con el fundador si quería reemplazar esa foto por la nueva.

---

## 22/07/2026 (noche, la última de hoy) — Marca nueva: Puma

Se agrega Puma al desplegable de marcas (entre Osx y Salomon,
alfabético) con 5 modelos y foto propia cada uno: Magnify Nitro 3,
Foreverrun Nitro 2, Deviate Nitro 3, Deviate Nitro 4, Velocity Nitro 4.
Ver `docs/cloudinarys-zapatillas.md`.

---

## 22/07/2026 (noche, todavía más tarde) — 1 modelo más de Saucony

Agregado "Endorphin" (modelo base de esa línea, distinto de "Endorphin
Pro 5" que se había cargado en la tanda anterior).

---

## 22/07/2026 (noche, más tarde) — 7 modelos de Saucony nuevos

Agregados al catálogo con foto propia: Kinvara Pro, Triumph 23, Triumph
21, Triumph 22, Kinvara 14, Ride 16, Endorphin Pro 5. Ver
`docs/cloudinarys-zapatillas.md`. De los 8 links enviados, el 8vo era en
realidad la foto de Nike Revolution 7 (ya cargada antes) — no se
duplicó.

---

## 22/07/2026 (noche) — Respaldo automático diario del Sheet

Después de que una pestaña del Sheet se borrara o se corriera de lugar
por error (y con eso desaparecieran zapatillas de dos usuarios — se
arregló a mano con el historial de versiones de Google Sheets), se
agrega una red de seguridad extra: archivo nuevo `gas/backup.gs`.

- `respaldarSheetDiario()`: hace una copia completa del Sheet todos los
  días y la guarda en una carpeta de Drive ("Huella Runner — Backups"),
  con fecha y hora en el nombre. Copias de más de 30 días se borran
  solas para no acumular basura en Drive.
- `instalarBackupDiario()`: hay que correrla UNA sola vez a mano desde
  el editor de Apps Script (elegir la función → Ejecutar) para que
  quede programado el respaldo diario a las 4 AM. Después no hace falta
  tocar nada más.

Esto es una copia extra, independiente del historial de versiones que
ya trae Google Sheets — sirve sobre todo si el error se nota muchos
días después y el historial normal ya no alcanza.

---

## 22/07/2026 (tarde, todavía más) — Barra de km casi invisible cuando el uso es bajo

El fundador notó que la barrita de progreso de km (debajo de cada
zapatilla, ej. "57 km / 800 km") casi no se veía hasta que empezaba a
rellenarse de amarillo. Causa: el fondo de esa barra era negro puro
(`#000`), igual que el resto de la tarjeta, así que sin relleno era
invisible. Se le agregó un contorno finito gris al 50% de opacidad para
que el "track" completo se vea siempre, tenga poco o mucho uso.
Archivo: `gas/index.html` (`.cf-bar-wrap`).

---

## 22/07/2026 (tarde, aún más tarde) — Bug real: "Actividad Reciente" mostraba mal la hora

El fundador cargó 21km a las 16:15 y el panel mostró "hace 16h" para
ese mismo registro — y las entradas más viejas mostraban solo la fecha,
sin hora. Causa encontrada: la hoja Entrenamientos guarda "Fecha" y
"Hora" en columnas separadas, y `getActividadReciente()` solo leía
"Fecha" — como esa columna no tiene hora, cada evento quedaba fijado a
medianoche (00:00), y "hace cuánto" se calculaba desde ahí, no desde el
momento real de la carga. A las 16:15, "tiempo desde medianoche" da
justo ~16h — coincidencia que confirmó la causa.

Arreglado con una función nueva (`_combinarFechaHora()`) que junta las
dos columnas antes de calcular la hora real. Se aplicó tanto en
`getActividadReciente()` como en `getInsightsExtendidos()` (agregada
hoy mismo, tenía el mismo problema de fondo, aunque no se notaba porque
ahí solo se usan días completos).

## 22/07/2026 (tarde, más tarde) — 6 secciones nuevas en el panel admin

El fundador mandó capturas del panel admin (celu) y pidió un análisis a
fondo + ideas nuevas para recopilar/agrupar datos. Antes de construir
nada, se descubrió que el panel ya tenía **8 pestañas** en "Insights del
Negocio" (el celu solo mostraba 3 por scroll horizontal) — varias de
las ideas pedidas ya existían, parcial o totalmente:

- "Actividad por grupos" → ya existía (pestaña Grupos).
- "Franja horaria" y "vida útil antes de archivar" → ya existían como
  pestañas con texto "Próximamente", sin conectar.
- "Distribución geográfica" → el backend ya la calculaba
  (`rankingProvincia`) pero nunca se mostraba en ningún lado.

Con eso aclarado, se construyó lo que faltaba de verdad — nueva función
`getInsightsExtendidos()` en `admin.gs` + 6 secciones nuevas/renovadas
en `Admin.html`:

1. **Constancia** — ranking de quién entrena más seguido (días
   distintos con actividad en 30 días), no solo quién suma más km.
2. **Geografía** — distribución de la comunidad por provincia (dato ya
   calculado, solo faltaba mostrarlo).
3. **Horario Pico** — dejó de ser un stub, ahora usa la hora real de
   cada entrenamiento (mañana/tarde/noche).
4. **Tendencia Semanal extendida** — semana actual vs. anterior,
   últimas 8 semanas y últimos 6 meses (antes solo últimos 7 días).
5. **Insight Comercial — abandono real** — nueva tarjeta con lista de
   quién no entrena hace 14+ días (o nunca), con botón de notificar por
   persona. Reemplaza la señal débil de "no entrenó hoy" (que marca a
   casi todo el mundo cualquier día).
6. **Salud del Sistema — tasa de lectura de notificaciones**.

De paso, dos arreglos chicos que salieron de la misma revisión:
- "Actividad Reciente" ahora muestra 5 eventos, no 10.
- Texto "El mensaje llegará a 3 los usuarios registrados" tenía las
  palabras en el orden equivocado — ahora dice "a los 3 usuarios".

**Bug real evitado en el camino:** al conectar Horario Pico de verdad,
había dos funciones (la vieja stub y la nueva) escribiendo en el mismo
lugar sin orden garantizado — se sacó la vieja para no correr el riesgo
de que la tapara con datos falsos. Mismo cuidado con la Tendencia
Semanal (se le dio un contenedor propio a la parte nueva para que no
compita con la que ya existía).

Sigue pendiente (no tocado, fuera del pedido de esta tanda): terminar
"Vida Útil" (km promedio antes de archivar una zapatilla).

## 22/07/2026 (tarde) — Texto chico del panel admin, más legible

El fundador no veía bien las letras chicas grises del panel (etiquetas,
subtítulos, horarios). Causa: casi todo ese texto usa una sola variable
de color (`--metal`), que estaba en un gris apagado (#808080) sobre
fondo negro. Se subió a `#E8E8E8` (mismo "plata" que usa el resto de la
app) — un solo cambio arregla decenas de lugares a la vez, porque todos
dependen de la misma variable. También se charló la posibilidad de
modo claro/oscuro para el panel admin (como tiene el resto de la app);
se dejó pendiente — es factible pero no trivial (~30 colores
hardcodeados para revisar), y como el panel lo usa solo el fundador, no
es tan prioritario como en la app de los corredores.

## 22/07/2026 (mediodía) — Mensaje del cupón, más honesto

El fundador notó que todavía no tiene un auspiciante/marca asociada
para que el cupón de desgaste (`HR-DESGASTE-...`) se pueda canjear de
verdad — y el mensaje automático decía "usalo en tu próxima compra",
prometiendo algo que hoy no se puede cumplir (están en fase demo). Se
cambió el texto: ahora avisa que la zapatilla llegó a su límite y que
el código sirve "para cuando sumemos marcas asociadas", sin prometer un
canje inmediato. Mismo mecanismo de siempre (mensaje automático en la
campanita cuando se llega al límite), solo cambió la redacción.

## 22/07/2026 — Ícono de la PWA, segunda vuelta (la buena)

El arreglo del 21/07 (abajo) tocó un manifest que en realidad no se
estaba usando — el que sí manda es uno metido directo en `Index.html`
(línea 172, como "data URI"). Se agregó un `<link rel="icon">` estándar
ahí (apuntando al mismo ícono "HR" de Cloudinary), para el caso de que
el navegador arme un acceso directo simple en vez de instalar la PWA
completa — ese camino usa el favicon de la página, y no había ninguno
declarado. De paso se actualizó el color del manifest real (seguía en
neón lima viejo). Mismo recordatorio de siempre: borrar el acceso
directo del celu y agregarlo de nuevo para ver el ícono nuevo.

## 21/07/2026 (noche, más tarde) — Ícono de la PWA en el celu

El fundador notó que al agregar la app a la pantalla de inicio del
celu, aparecía un ícono genérico (el de respaldo de Brave) en vez del
logo de Huella Runner. Causa real: `codigo.gs` generaba el ícono como
un dibujo (SVG) pero lo devolvía como texto plano, no como imagen — el
celu no podía usarlo. Se arregló apuntando el manifest directo a los
PNG reales que ya están en Vercel (`icons/icon-192.png` y
`icon-512.png`, el logo "HR" amarillo con la zapatilla que ya se usaba
en la pantalla de bienvenida). Se sacó el generador de ícono roto. De
paso se actualizaron los colores del manifest (fondo/tema), que
seguían en el negro+neón lima viejo en vez del negro+dorado actual.

**Importante:** este cambio no se ve hasta borrar el acceso directo
viejo del celu y volver a agregarlo — el ícono se descarga una sola vez
al instalar, no se actualiza solo.

## 21/07/2026 (noche) — Desplegable de marcas alfabético

El `<select>` de "Marca" en Nueva Zapatilla estaba ordenado por
categoría (trail primero, calle después). Se pasó a orden alfabético
puro, que es más fácil de escanear a medida que se siguen agregando
marcas. "Otras..." se mantiene siempre al final.

## 21/07/2026 (tarde) — 11 modelos nuevos de Nike

Agregados al catálogo (`gas/index.html`) con foto propia: Vomero 17,
Run Defy, Winflo 11, Revolution 7, Revolution 8, Renew Run 3, Pegasus
Plus, LunarSpider, Pegasus 41, Downshifter 13, Quest 5. Llegaron 12
links pero dos tenían el mismo nombre de modelo ("Renew Run 3") — se
usó uno solo, ver nota en `docs/cloudinarys-zapatillas.md` por si el
segundo era un modelo o color distinto. Nike pasa a tener modelos
propios (antes solo ofrecía "Otros..." en el desplegable).

## 21/07/2026 (mediodía, más tarde) — "Ver legales" también en Login

El acordeón de "Privacidad y Tratamiento de Datos" solo vivía en la
pantalla de onboarding, que solo se muestra la primera vez (después
queda guardado en el celu y ya no vuelve a aparecer). No había forma de
volver a leer ese texto sin borrar datos del navegador. Se agregó el
mismo botón "VER LEGALES +" con el mismo acordeón al final de la
pantalla de Login (id de acordeón distinto para no chocar con el del
onboarding).

## 21/07/2026 (mediodía) — Revisión de bugs + 3 arreglos

Pedido explícito del fundador: revisión estricta de todo el proyecto,
de adelante para atrás y al revés, buscando bugs sin arreglar nada
hasta comentarlo primero. Se usó un agente para leer los 6 archivos
completos y cruzar cada función/ID/columna, y cada hallazgo se
verificó a mano antes de reportarlo (no todo lo que el agente marcó
resultó ser un bug real).

1. **Alertas de desgaste del panel admin desincronizadas del límite
   por zapatilla.** `getAdminDashboardData()` (codigo.gs) seguía
   comparando el km de cada zapatilla contra el umbral global fijo
   (650) en vez del `KM_Limite` propio que se agregó en el Paso 1 del
   20/07 — quedó un lugar sin actualizar cuando se hizo esa feature.
   Efecto real: una zapatilla con límite bajo (ej. 400) llegaba a
   "Crítico" para el usuario y el cupón, pero no aparecía como alerta
   en el admin; y una con límite alto podía aparecer como alerta falsa
   sin estar realmente gastada. Arreglado — ahora usa el límite propio
   de cada fila, con el mismo fallback a 650 que el resto del sistema.
2. **Fecha de notificaciones, parseo ambiguo.** El buzón de
   notificaciones (Index.html) parseaba la fecha con `new Date(raw)`
   sobre un string en formato argentino ("dd/MM/yyyy"), que JS puede
   confundir con MM/dd/yyyy. No se pudo confirmar al 100% que esté
   fallando en producción (depende de si Google Sheets devuelve esa
   celda como texto o como fecha real), pero se corrigió de todos
   modos parseándola a mano, mismo criterio que ya usa `_formatFecha`
   en Admin.html.
3. **Botones rápidos de km invisibles en modo claro.** Los botones
   5K/10K/21K/42K (modal Registrar KM) tenían el fondo oscuro
   hardcodeado y el texto con la variable `--plata` — en modo claro esa
   variable pasa a ser un color oscuro también, así que quedaba texto
   oscuro sobre fondo oscuro, invisible. Ahora el fondo usa las
   variables de tema (`--card-bg`/`--borde`), visibles en los dos
   modos. Se revisó el resto del archivo por el mismo patrón (fondo
   fijo + `--plata`) y no había otro caso igual.

Hallazgos menores, sin arreglar por ahora (no son bugs urgentes): el
sistema de cupón de desgaste no tiene pantalla propia en la app (hoy
solo se avisa por el texto de la notificación); una métrica interna de
`social-proof.gs` tiene un comentario que no coincide del todo con lo
que calcula, pero no se muestra en ningún lado hoy; y sobra un poco de
CSS sin usar (`.detail-model`).

## 20/07/2026 (tarde) — 5 modelos nuevos de Hoka

Agregados al catálogo (`gas/index.html`) con foto propia: Cielo X1 2.0,
Arahi 7, Clifton 8, Clifton 10, Rocket X2. También se actualizó la foto
de Hoka Bondi 9 (mismo modelo, el fundador mandó un link nuevo). Detalle
de links en `docs/cloudinarys-zapatillas.md`. De paso se documentó el
flujo fijo para agregar zapatillas en `docs/como-agregar-zapatillas.md`,
para no tener que re-explicarlo cada vez.

## 20/07/2026 (madrugada) — Límite de km por zapatilla (Paso 1)

Primer paso de la idea de "cada zapatilla con su propio límite de km",
propuesta por el fundador. Sin categorías por material todavía (eso queda
para más adelante, cuando haya datos de uso reales para validarlo) — por
ahora es solo un número opcional que cada uno puede poner al cargar una
zapatilla.

- **"Nueva Zapatilla"** tiene un campo nuevo opcional, "Límite de km". Si
  se deja vacío, se usa 650 km (el mismo número de siempre).
- Ese límite se guarda por zapatilla (columna nueva `KM_Limite` en la hoja
  Zapatillas, se crea sola la primera vez que se usa).
- El estado de desgaste (Normal/Positivo/Bajo/Crítico) y el cupón por
  desgaste (`HR-DESGASTE-`) ahora se calculan contra el límite propio de
  cada zapatilla, no contra un número fijo para todas. Las zapatillas que
  ya existían (sin este dato guardado) siguen funcionando igual que
  antes, con 650 km de límite por defecto.
- **De paso, un arreglo real:** la barra de progreso del carrusel usaba un
  número fijo distinto (`MAX_KM = 900`) al que usaba todo lo demás para
  "zapatilla gastada" (650). Convivían dos límites distintos sin que
  nadie lo hubiera decidido así. Ahora la barra usa el mismo límite que
  el resto de la app (el de cada zapatilla, con 650 de default).

## 19/07/2026 (noche) — Los 4 bugs de la revisión completa

Resumen de la tanda grande: se sacaron los 4 problemas reales que encontró
la revisión pantalla por pantalla, más el ojito de mostrar/ocultar
contraseña en Login, Registro y la pantalla nueva. Detalle en cada sección
de abajo (codigo.gs, Index.html, admin.html).

1. **Panel admin chico eliminado.** Vivía adentro de la app normal
   (`view-admin-notif`), duplicaba al panel completo (Admin.html) con una
   variable de admin distinta (`ADMIN_EMAIL` vs `ADMIN_EMAILS`), y había
   quedado roto por el candado de seguridad de hace unos días. Ahora hay
   un solo camino de admin: login normal → redirección automática si el
   email está en `ADMIN_EMAILS`.
2. **Voucher/Open Sports eliminado.** Badge "Premio", tarjeta de código,
   checkbox "¿Es un Premio?", pestaña "Premio / Promo" en Admin.html,
   `_generarCodigoVoucher()`. El sistema de cupones por desgaste
   (`trail-points.gs`, prefijo `HR-DESGASTE-`) es independiente y no se
   tocó — sigue funcionando igual, manda el código dentro del mensaje de
   texto, no por la tarjeta de voucher que se sacó.
3. **Flujo de contraseña temporal → definitiva.** "Olvidé mi contraseña"
   ahora marca la cuenta (columna nueva `Requiere_Cambio_Password`). En el
   próximo login con esa temporal, antes de dejar pasar a cualquier lado
   (dashboard o panel admin), la app muestra una pantalla nueva ("Elegí tu
   contraseña nueva") pidiendo la contraseña definitiva dos veces — mismo
   patrón que ya tenía Registro. De paso, se sumó un botón de
   mostrar/ocultar contraseña (👁️) en Login, Registro y esta pantalla
   nueva.
4. **Bienvenida ya no se repite.** Antes tapaba toda la pantalla en cada
   visita a la app, sin excepción, incluso ya logueado. Ahora se guarda en
   el celu (localStorage) que ya se vio, y va directo al login.

## 19/07/2026 (noche) — Tanda 2 de la revisión completa

- **Agregar zapatilla — miniatura en vivo.** Al elegir marca (y después
  modelo) en el formulario de nueva zapatilla, aparece una foto de vista
  previa que se actualiza sola — usa `getShoeImage()`, la misma función
  que ya arma la tarjeta final, así que lo que ves acá es exactamente lo
  que vas a tener después.
- El resto de la Tanda 2 (login, registro, notificaciones, panel chico)
  ya había quedado resuelto dentro de los 4 bugs de arriba — Registro ya
  tenía doble ingreso de contraseña desde antes, y "marcar todas como
  leídas" en Notificaciones ya pasa sola al abrir el buzón (no hacía
  falta un botón nuevo).

## 19/07/2026 (noche) — Tanda 3 de la revisión completa (modales)

- **Registrar KM**: botones rápidos 5K/10K/21K/42K junto al campo libre.
- **Historial**: botón ✏️ nuevo para corregir el km de un registro sin
  borrarlo (nueva función `editarEntrenamiento()` en `codigo.gs`, ajusta
  el km de la zapatilla por la diferencia). Usa un prompt nativo simple,
  no un modal aparte — si en algún momento se quiere algo más prolijo,
  se puede reemplazar después.
- **Confirmar eliminar zapatilla**: "Eliminar para siempre" ahora avisa
  cuántos km de historial se pierden, si la zapatilla tiene alguno.
- **Locker**: cada zapatilla archivada muestra desde cuándo está guardada
  (`archiveShoe()` ahora guarda `Fecha_Archivado`).
- **Modal de voz**: más ejemplos de frases válidas en el texto de ayuda.
- **Modal "dato de comunidad"**: botón "📤 Compartir" — usa el selector
  nativo del celu (WhatsApp, Instagram, etc. según lo que tenga
  instalado) y cae a un link de WhatsApp si el navegador no lo soporta
  (típico en desktop).
- **Confirmar borrar entrenamiento**: ya mostraba fecha y km específico
  del registro — se revisó y no hacía falta tocarlo.
- **Confirmar borrar notificación**: se deja como está, a pedido del
  fundador — es el modal menos crítico del proyecto.

## 19/07/2026 (noche) — Tanda 4 de la revisión completa (carrusel + panel admin)

- **Carrusel de zapatillas activas**: indicador numérico "2 de 5" debajo
  de los puntitos, contando solo zapatillas reales (no la tarjeta de
  "agregar" al final).
- **Panel admin — paleta unificada**: el acento del panel era negro +
  neón lima (`#CCFF00`), ahora usa el mismo dorado apagado (`#C5B358`)
  que la app y la PWA. El fondo negro se mantiene — es la identidad
  propia del panel, no una inconsistencia. La escala de colores por
  nivel de corredor (verde→lima→amarillo→naranja→rojo en Insights) no
  se tocó — es una paleta categórica con su propio significado, no el
  acento de marca.
- **Panel admin — sección "Salud del sistema" nueva**: cupones emitidos
  (total, disponibles, usados) y última corrida del cron nocturno de
  `Cache_Modelos`. Ojo: la idea original también incluía "notificaciones
  fallidas", pero no hay ningún mecanismo que registre fallos de envío
  hoy (las notificaciones se escriben directo a la hoja, no hay entrega
  asincrónica que pueda fallar después) — se dejó afuera en vez de
  inventar un dato falso.

## 19/07/2026 (noche) — BUG REAL: miniatura de "Nueva Zapatilla" pesada

El fundador notó que la pantalla de "Nueva Zapatilla" tardaba más en
aparecer desde que se agregó la miniatura (Tanda 2). Causa: la miniatura
bajaba la foto **original completa** de Cloudinary (las fotos genéricas
son editoriales, pesan bastante) y recién ahí la achicaba a 120x120 con
CSS — o sea, gastaba el mismo ancho de banda que si se mostrara gigante.
Arreglado con `_cloudinaryChica()`: le pide a Cloudinary una versión ya
redimensionada (240px) y comprimida (`q_auto,f_auto`) directo en la URL,
en vez de bajar el archivo entero.

**Extendido (mismo día, más tarde)**: a pedido del fundador, el mismo
arreglo se aplicó también a las fotos grandes del carrusel principal
(480px) y del Locker (400px) — antes solo estaba en la miniatura. Se
confirmó antes de aplicarlo que no hay pérdida de calidad visible
(`c_limit` nunca agranda una foto más chica que el original) ni riesgo
de romper nada (si la URL no es de Cloudinary o no matchea el patrón
esperado, la función devuelve la imagen original tal cual). Pendiente:
probar en la calle con datos móviles (4G/5G), no solo con wifi.

---

## codigo.gs

- SHEET_ID corregido para apuntar al sheet real ("Huella Runner Final 1407").
- `Fecha_Registro` agregado a Usuarios — antes no se guardaba.
- `appendDataByHeader()`: si falta una columna en el sheet, la crea sola en
  vez de descartar el dato en silencio.
- `TRAIN_HEADERS` unificado (Fecha + Hora combinadas correctamente, ya no
  se pierde el horario real del entrenamiento).
- `Email_Usuario` agregado a Notificaciones.
- `loginUser()` / `registerUser()`: manejo de errores con try/catch (antes
  un error se colgaba en "INICIANDO..."/"CREANDO..." para siempre, sin
  aviso).
- Alertas de desgaste crítico usan `TP.KM_UMBRAL_CUPON` en vez de un
  número fijo (700) pisado a mano.
- `loginUser()`: ahora también devuelve `esAdmin: true` si el email está
  en `ADMIN_EMAILS` (ver admin.gs), sin depender de la columna Rol.
- `getAppUrl()`: nueva función, devuelve la URL de la app principal (sin
  `?page=admin`). La usa el botón "Salir" del panel admin.
- BUG REAL arreglado: las notificaciones diferidas de Social Proof
  quedaban encoladas en `Notif_Diferidas` para siempre y nunca llegaban
  a la app (dependían de un trigger horario configurado a mano en Apps
  Script para `procesarNotificacionesDiferidas()`, que nunca se conectó
  como respaldo). Ahora `getNotificacionesUsuario()` y `contarNoLeidas()`
  la llaman solas cada vez que alguien abre o revisa su buzón.
- Sacado "trail" del mail de bienvenida (catálogo, comunidad, desgaste,
  despedida) y de la descripción del manifest PWA. Emojis de montaña 🏔️
  cambiados por 🏃.
- **BUG DE SEGURIDAD arreglado (19/07/2026)**: `getAdminDashboardData()`
  y `enviarNotificacion()` (envíos a "todos"/"grupo") no revisaban
  ningún token — cualquiera que abriera la app normal podía llamarlas
  directo desde la consola del navegador, sin loguearse como admin.
  Ahora las dos piden el token y lo validan con `_adminAutorizado()`.
  Detalle completo abajo, en `admin.gs`.
- **BUG DE SEGURIDAD arreglado (19/07/2026)**: las contraseñas se
  guardaban y se reenviaban por mail en texto plano. Ahora se guardan
  hasheadas (`_hashPassword()`, formato `salt$hash`, SHA-256). Los
  usuarios que ya estaban registrados se migran solos al formato nuevo
  la próxima vez que inicien sesión — no hace falta tocar la planilla
  a mano ni avisarles nada. "Olvidé mi contraseña" ya no puede reenviar
  la contraseña vieja (un hash no se puede leer para atrás): ahora
  genera una nueva al azar, la guarda hasheada, y la manda por mail —
  mismo botón, mismo flujo de siempre, solo cambia el contenido del mail.
- `getAdminUrl()` ahora arma el link con el token leído de Propiedades
  del script (ver `_getAdminToken()` en `admin.gs`), no de una
  constante escrita en el código.

## admin.gs

- `_adminAutorizado(token)`: acceso al panel admin vía `?page=admin&token=...`.
- `ADMIN_EMAILS`: lista de emails que son admin automáticamente al hacer
  login (sin depender de la columna Rol del sheet). Hoy incluye
  `huellarunner@gmail.com`.
- `_esEmailAdmin(email)`: helper que usa `loginUser()` en codigo.gs.
- **BUG DE SEGURIDAD arreglado (19/07/2026)**: `_adminAutorizado(token)`
  solo se usaba para decidir qué *pantalla* mostrar (`?page=admin`),
  pero en Apps Script todas las funciones del proyecto quedan
  accesibles desde cualquier página del mismo proyecto — o sea,
  `getAdminStats`, `getAdminUsuarios`, `getRankingUsuarios`,
  `getActividadReciente` y `getActividadPorDia` se podían llamar
  directo desde la consola del navegador (`google.script.run...`) sin
  pasar por el candado de la pantalla. Ahora las 5 piden el token como
  primer/último parámetro y lo validan igual que la pantalla; si no es
  válido devuelven vacío/error, no explotan.
- `ADMIN_TOKEN` ya no está escrito en este archivo (que está en
  GitHub, público) — se movió a **Propiedades del script** de Apps
  Script (`PropertiesService`), leído por la nueva `_getAdminToken()`.
  Sin esa propiedad configurada, `_adminAutorizado()` rechaza todo
  (falla "cerrado", no "abierto"). El token viejo (`huella-admin-2024`)
  quedaba expuesto en el código público — el nuevo lo generó Claude y
  se lo pasó al fundador solo por chat, nunca se subió a git.
- Panel admin (`Admin.html`): al abrirse, `doGet()` (en `codigo.gs`)
  le pasa el token ya validado como variable de plantilla
  (`tpl.adminToken`), así el panel lo tiene disponible para mandarlo
  de vuelta en cada pedido de datos — no hace falta ningún login nuevo
  ni pantalla extra, la entrada al panel (login normal → redirección
  automática si sos admin) sigue exactamente igual que antes.

## trail-points.gs

- Se sacó por completo el descuento del 85% en km cargados a mano
  (`FACTOR_MANUAL`). Los km se acreditan al 100%.
- Sin requisito de hora obligatoria para cargar km manual (antes, si no
  había hora exacta, rechazaba la carga).
- `_guardarEntrenamiento()` usa `appendDataByHeader()` (auto-reparación de
  columnas) en vez de escribir directo a celdas fijas.
- Sacado "km de trail" del mensaje del cupón (quedaba "de trail" colgado
  sin sentido).
- Prefijo del código de cupón cambiado de `TT-DESGASTE-` a
  `HR-DESGASTE-` (el "TT" era un resto de Todo Trail; los cupones ya
  emitidos con el prefijo viejo quedan como están, solo cambian los
  nuevos).

## social-proof.gs

- **CAMBIO DE DISEÑO (19/07/2026, tarde)**: el dato de comunidad dejó
  de mandarse como notificación (ni al buzón, ni diferida) — ahora
  `addShoe()` devuelve `obtenerDataSocialProof()` directo en la
  respuesta, y `Index.html` lo muestra al toque en una ventanita
  (modal) al registrar la zapatilla. `_notificarDatoComunidadSiHayDatos()`
  se sacó (quedó un rato usándose, ver entrada de abajo, pero duró
  poco: el fundador se acordó de que ya existía un diseño de ventanita
  hecho hace tiempo — `social-proof-ui.html` — que nunca se había
  integrado, y quedaba mejor que mandarlo al buzón). Ver `Index.html`
  para el detalle del modal.
- **CAMBIO DE DISEÑO (19/07/2026, mediodía)**: se sacó la cola de "notificación
  diferida 24hs" (`_encolarNotificacionDiferida` /
  `procesarNotificacionesDiferidas`, ambas eliminadas). Motivo: el
  fundador notó en el celu que estas notificaciones ("¡Dato de
  comunidad! Las X duran en promedio 750 km...") le llegaban todas
  juntas con la misma hora, y siempre con el mismo "750 km" — dos
  problemas reales, no cosmética:
  - El delay de 24hs no cumplía su función sin una notificación push
    real (el celu no avisa solo) — la notificación quedaba esperando
    en la hoja `Notif_Diferidas` hasta la próxima vez que el usuario
    abría la pantalla de Notificaciones, momento en el que todas las
    pendientes se disparaban juntas, pareciendo spam.
  - El "750 km" es un valor de relleno que se usa cuando **no hay
    ningún dato real de comunidad todavía** para esa marca/modelo —
    se estaba mostrando como si fuera un dato real cuando no lo era.
  - Reemplazado por `_notificarDatoComunidadSiHayDatos()`: manda el
    mensaje al toque, al registrar la zapa, y **solo si ya hay datos
    reales** (`proof.esNuevo === false`). Si el modelo es nuevo sin
    comunidad detrás, no se manda nada — ya no se inventa un número.
  - Si tenías un trigger horario configurado en Apps Script para
    `procesarNotificacionesDiferidas`, se puede borrar (Activadores →
    buscarlo → ✕) — la función ya no existe.
  - La hoja `Notif_Diferidas` queda como está (con historial viejo),
    no se borra sola; se puede limpiar a mano si molesta, no es
    obligatorio.
- `_encolarNotificacionDiferida()` (HISTÓRICO, ya eliminada — ver
  arriba): notificación de "dato de comunidad"
  (ej. "las X duran en promedio Y km") se manda 24hs después de agregar
  una zapatilla, vía la hoja `Notif_Diferidas`.
- Se sacó una función muerta (`registrarZapatillaConProof`, firma rota,
  no se usaba).
- `procesarNotificacionesDiferidas()` ya no depende únicamente del
  trigger horario manual — codigo.gs la llama sola como respaldo (ver
  arriba). El trigger sigue siendo válido si lo tenés configurado, pero
  ya no es obligatorio para que las notificaciones lleguen.
- Nota (actualizada 19/07/2026): `gas/social-proof-ui.html` tenía dos
  piezas de diseño sin integrar — el **banner** (ventanita al
  registrar zapatilla) y un **acordeón** ("¿Cómo rinde esta zapatilla
  en la comunidad?") para cada tarjeta. El banner **ya se integró** en
  Index.html (ver esa sección abajo). El acordeón sigue sin integrar,
  el archivo queda como referencia para eso si se quiere sumar más
  adelante.
- `procesarNotificacionesDiferidas()` ahora usa `LockService` para que
  dos visitas casi simultáneas no manden la misma notificación diferida
  dos veces (podía pasar porque ahora se llama desde 2 lugares distintos
  en cada visita, ver codigo.gs arriba).

## Index.html (app principal)

- **10 modelos de Asics (street) agregados (20/07/2026)**: Gel Nimbus 26,
  Soniblast, Cayano 32, Gel Rocket 11, Megablast, Gel Trebuco 13, Gel
  Cumulus 27, Cayano 32 W, Novablast, Novablast 5 Lite — cada uno con
  foto propia (no la genérica). Se verificó que ningún nombre se repita
  con lo que ya existía (Asics no tenía modelos cargados todavía, solo
  la genérica de marca). Ver `docs/cloudinarys-zapatillas.md`.
- **Modal "dato de comunidad" integrado (19/07/2026)**: al registrar
  una zapatilla, si ya hay datos reales de otros usuarios con esa
  marca/modelo, se abre una ventanita — "¡Zapatilla registrada!",
  cuántos runners más la usan, km globales acumulados, botón
  "¡A entrenar! 🏃" — antes de volver al dashboard. Si el modelo es
  nuevo sin comunidad detrás, no se abre nada (no se inventa un dato).
  Es el diseño que ya existía en `social-proof-ui.html` desde hace
  tiempo pero nunca se había pegado; el fundador se acordó de que
  existía y pidió integrarlo en vez de mandar el dato al buzón de
  notificaciones (que fue el paso intermedio de hoy a la mañana).
  Colores adaptados a la paleta actual de la app (dorado apagado
  `#C5B358`, no el amarillo brillante del diseño original).

- Agregados 11 modelos de Adidas (street) al `catalogo` y `modelImages`,
  cada uno con foto propia (no la genérica): Adizero Evo, Ultrarun 5,
  Duramo SL2, Supernova Glise, Supernova Rise 3, Duramo Speed, Adistar
  ByD, Supernova 2, Questar 3, Adizero Drive, Response 2 (17/07/2026).
  Se verificó que ningún nombre se repita con modelos ya existentes
  (todos los demás son marcas trail, sin superposición). Ver
  `docs/cloudinarys-zapatillas.md` para el detalle y los links.
- "VERSIÓN DEMO" agrandada (0.6rem → 0.85rem) en la pantalla de bienvenida,
  y agregada también en la pantalla de login (antes solo estaba en la
  bienvenida) — a pedido del fundador (17/07/2026).
- Todo el branding "Todo Trail" reemplazado por "Huella Runner", incluyendo
  dos casos escondidos que no agarró la primera limpieza:
  - Subtítulo grande "TODO TRAIL" partido en dos `<span>` separados,
    debajo del logo en bienvenida/login/registro.
  - Logo del dashboard, que decía "Todo"/"Trail" en minúsculas (la primera
    búsqueda solo miraba texto en mayúsculas).
  - Los 2 párrafos de la pantalla de bienvenida (onboarding) también
    decían "trail" ("zapatillas trail", "comunidad trail").
- Recuperados: acordeón legal "VER LEGALES +" y toggle de tema 🌙/☀️
  (existían en el GAS en vivo pero no en GitHub).
- `doLogin()` / `doRegister()`: ahora atrapan cualquier error antes de
  llegar al servidor y lo muestran en pantalla — antes, si algo fallaba en
  esa parte, no pasaba absolutamente nada al tocar el botón.
- `doLogin()`: si dejás email o contraseña vacíos, ahora avisa en vez de
  no hacer nada.
- Historial de zapatilla: ya no muestra "00:00" falso cuando no hay hora
  real cargada.
- Sacado el título grande "MIS ZAPAS" de la pantalla del armario —
  "Tus zapatillas activas" ahora es más grande y hace de título.
- Sacado el campo "Apodo" del formulario de agregar zapatilla.
- Botón "Ver en tienda" de cada zapatilla: sacado el link a
  `todotrail.com.ar` y el texto "todo trail". Ahora dice
  "🛒 Próximamente" sin acción (deshabilitado), hasta que haya un destino
  real. `irATodoTrail()` queda sin usar, lista para reactivar con un link
  real cuando lo haya.
- Agregadas 7 marcas street al desplegable de zapatillas: Adidas, Asics,
  Fila, New Balance, Nike, Skechers, Under Armour — con su foto
  genérica de Cloudinary. Todavía sin modelos específicos cargados (el
  desplegable de modelo para estas marcas ofrece solo "Otros...", carga
  manual). Ver `docs/cloudinarys-zapatillas.md` para el detalle.
- Arreglada la genérica de Saucony: usaba por error una foto de la
  Peregrine 16 (una zapatilla específica) como si fuera la genérica de
  marca. Ahora usa una foto genérica real. La Peregrine 16 ya estaba
  bien puesta como modelo específico, no se tocó.
- Ninguna de las marcas/fotos trail existentes se tocó — se verificó
  cada una contra lo que ya había antes de agregar nada.

## Admin.html (panel de administración)

- Todo el branding "Todo Trail" reemplazado por "Huella Runner" (logo,
  ranking, insights).
- Botón "⏻ Salir" agregado al lado de "↺ Actualizar", para volver al login.
  - Primera versión no funcionaba: Apps Script muestra el panel dentro de
    un iframe de otro dominio, y el navegador bloquea en silencio el
    acceso directo a `window.top` por seguridad. Arreglado pidiendo la URL
    real al backend (`getAppUrl()`) y navegando con un link
    `target="_top"`, igual que ya usa el login para entrar al panel.
- Sacado "calzado trail" de un texto de insights (ahora dice "calzado
  running").

## landing.html

- Branding "Todo Trail" reemplazado por "Huella Runner" (título, tag,
  texto de instalación en el footer).
- Capturas de pantalla actualizadas — varias de las que se usaban en la
  landing eran de antes de las correcciones de marca y todavía mostraban
  "TODO TRAIL" bien legible (logo, botón de tienda, un mensaje de prueba
  en notificaciones):
  - `dashboard.jpg` y `login.jpg` se borraron (ya no se usan, eran las que
    mostraban la marca vieja más grande y visible).
  - Nueva captura `desgaste-zapatilla.jpg` (limpia) las reemplaza en el
    header y en la sección "comunidad".
  - `onboarding.jpg`, `nueva-zapatilla.jpg` y `notificaciones.jpg` se
    recortaron o reemplazaron para sacar el texto viejo.
  - `historial.jpg`, `locker.jpg`, `archivar.jpg` y `registrar-km.jpg` no
    hacía falta tocarlas: el logo queda borroso de fondo ahí, no se lee.
- **Pendiente / diferido a pedido explícito del fundador**: la sección
  `<span class="tag">Para Todo Trail</span>` y el texto "inteligencia
  comercial para Todo Trail" del pitch a sponsors siguen como están.
- **Pendiente**: al fundador le quedaron 2 capturas del teléfono con la
  versión vieja de la app todavía pegada en el GAS (pantalla "Mis Zapas"
  vacía y el formulario "Nueva Zapatilla" con el campo Apodo) — no se
  usaron acá porque ya no reflejan el código actual. Cuando repegue el
  Index.html nuevo y saque fotos frescas, se pueden sumar más capturas
  reales (login, notificaciones completas, etc.) para variar un poco las
  que se repiten.

## pwa/ (antes estaba todo esto suelto en la raíz del repo)

- Se movieron `index.html`, `manifest.json`, `service-worker.js` e
  `icons/` a una carpeta `pwa/` propia, para que quede clarísimo qué se
  sube a Vercel/Netlify (esta carpeta, apuntando el "Root Directory" del
  deploy acá) y qué no (todo lo demás, sobre todo `gas/` y
  `landing.html`). Los paths internos son todos relativos, así que
  funcionan igual después de moverlos. Ver `pwa/README.md`.
- Es la "cascarita" PWA (pantalla de bienvenida + redirección a la app
  de Apps Script) — no tiene lógica de negocio, es un sitio estático.
- URL del GAS en `pwa/index.html` actualizada a la del deployment
  actual confirmado por el fundador (16/07/2026).
- BUG REAL arreglado: `service-worker.js` guardaba la página en caché
  y la servía siempre de memoria, sin importar si había una versión
  nueva en el servidor — por eso una actualización recién publicada en
  Vercel no le llegaba a quien ya había visitado la PWA antes (quedaba
  viendo la URL del GAS vieja para siempre, aunque el código ya
  estuviera arreglado). Cambiado a "red primero, caché de respaldo":
  ahora siempre busca la versión más nueva cuando hay conexión, y solo
  usa la copia guardada si no hay internet. Con esto, de acá en más,
  cada actualización que se suba llega sola, sin que nadie tenga que
  borrar caché ni reinstalar la app.
- Pendiente/experimental (no confirmado que funcione): probar si
  meter la app de Apps Script en un iframe en vez de redirigir con
  `window.location.href` saca el cartel de "creado por un usuario de
  Google Apps Script" — ese cartel pertenece a la página real de
  script.google.com, no a esta cascarita, así que redirigiendo (como
  está ahora) sigue apareciendo.
- BUG REAL arreglado: el redirect a la app (`window.location.href = GAS_URL`)
  siempre apuntaba a la misma URL exacta, así que el navegador del celular
  (sobre todo en modo "ícono de pantalla de inicio") podía servir una copia
  vieja de esa página desde su caché normal en vez de pedirla de nuevo —
  por eso un celular llegó a mostrar "imagen no disponible" en una
  zapatilla Adidas mientras la PC (que sí volvía a pedir la página) la
  mostraba bien. Ahora el redirect agrega `?v=` + un número que cambia en
  cada carga (`Date.now()`), así cada visita es una URL "nueva" para el
  navegador y siempre trae la versión más reciente del GAS.
- CAUSA REAL de fondo del bug de arriba (no era solo caché): la URL de
  GAS guardada en `pwa/index.html` (`AKfycbz6jPZr...`) apuntaba a una
  **implementación vieja** de Apps Script, de antes de agregar Adidas —
  se había creado una implementación nueva (con otra URL,
  `AKfycbwxh1GR...`) en vez de actualizar la existente, y Vercel se quedó
  con la dirección vieja anotada. Corregido: `GAS_URL` actualizada a
  `AKfycbwxh1GR...` (17/07/2026). Para que esto no se repita: en Apps
  Script, siempre usar **Implementar → Administrar implementaciones →
  Editar (lápiz) → Nueva versión → Implementar** sobre la implementación
  ya existente, nunca "Nueva implementación" (eso genera una URL
  distinta y hay que volver a actualizar `pwa/index.html`).
- Unificado el color de acento dorado con el de la app real: la PWA
  (splash, `theme-color`, `manifest.json`) usaba `#FFD700` (amarillo
  brillante, resto de la etapa Open Sports), pero `gas/index.html` ya
  usa `#C5B358` (dorado apagado, tipo champagne) desde antes. Cambiado
  en `pwa/index.html` (meta theme-color, título, barra de carga) y
  `pwa/manifest.json` (`theme_color`) — ahora los tres coinciden:
  fondo `#080808`, dorado `#C5B358`, plata `#E8E8E8` (17/07/2026).
- **Pendiente**: el ícono de la PWA (`icons/icon-192.png` e
  `icon-512.png`) sigue con el amarillo brillante viejo de fondo —
  es una imagen ya armada, no un color de CSS, así que no se puede
  unificar solo con código. Hay que regenerar/exportar un ícono nuevo
  con el dorado `#C5B358` desde el diseño original (Canva/Photoshop/etc.)
  y reemplazar esos dos archivos.

## Otros

- Sheet: se revisaron las pestañas Usuarios, Notif_Diferidas, Zapatillas,
  Entrenamientos, Notificaciones, Cupones_Emitidos y Catálogo.
- Se corrigió el `SHEET_ID` que apuntaba a un spreadsheet viejo.
- Se borró `TAREAS.md`: quedó obsoleto (bugs que ya se arreglaron, URL de
  GAS vieja, branch que ya no existe). Lo que hacía falta ya está acá.
- Sheet: pestaña "Entrenamiento" (singular, vacía) duplicada de
  "Entrenamientos" — ningún código la usa, se puede borrar directamente
  en el Sheet sin miedo.
