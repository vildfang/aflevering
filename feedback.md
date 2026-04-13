# Feedback på Dictionary implementering

Flot arbejde med at få de grundlæggende mekanismer i åben adressering på plads. Du har forstået vigtigheden af linear probing og brugen af en sentinel-værdi (`DELETED`) til at håndtere sletninger.

## Fokusområder til forbedring

### 1. Håndtering af `null` og NullPointerException (Kritisk)
I metoderne `put`, `get` og `remove` opstår der en `NullPointerException`, hvis nøglen ikke findes med det samme.
*   **Problem:** Når din løkke rammer en tom plads (`null`), forsøger du at kalde `entry.key.equals(key)`. Da `entry` er null, går programmet ned.
*   **Læring:** I åben adressering markerer `null` afslutningen på en søgesti. Du skal tjekke for `entry == null` og afbryde søgningen med det samme.

### 2. Logik i `put` metoden
Din `put` metode har et par logiske udfordringer:
*   **Manglende exit:** Når du indsætter et nyt element (`entry == null`), skal du returnere `null` og stoppe metoden. Lige nu fortsætter løkken.
*   **Genbrug af plads:** Du leder kun efter `null` til nye elementer. For at optimere din hash-tabel bør du også kunne indsætte et nyt element på en plads, der er markeret som `DELETED`.

### 3. Den "farlige" Math.abs()
Vær opmærksom på, at `Math.abs(key.hashCode())` kan returnere et negativt tal, hvis hash-koden er præcis `Integer.MIN_VALUE`. En mere robust løsning i Java er at bruge bitwise AND: `(key.hashCode() & 0x7fffffff) % capacity`.

### 4. Kontrakten med interfacet
Husk at læse kommentarerne i interfacet grundigt. Der står, at hverken `key` eller `value` må være `null`. Det er god praksis at validere dette som det første i dine metoder.

## Konklusion
Du har fat i de sværeste koncepter (probing og slet-markører). Hvis du får styr på dine null-checks og sikrer, at metoderne returnerer korrekt, har du en rigtig stærk implementering.

**Godt kæmpet!**
