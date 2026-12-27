package com.example.cheers.data

import androidx.compose.runtime.mutableStateListOf
import com.example.cheers.model.Cocktail
import com.example.cheers.model.Ingredient

val categories = listOf("Voćni", "Klasični", "Osvježavajući", "Bezalkoholni")

val cocktails = mutableStateListOf(
    Cocktail(
        1, "Mojito", "Osvježavajući",
        listOf(
            Ingredient("Bijeli rum", "50 ml"),
            Ingredient("Svježa metvica", "10 listova"),
            Ingredient("Limeta", "1/2 kom"),
            Ingredient("Šećerni sirup", "20 ml"),
            Ingredient("Gazirana voda", "dolijevanje")
        ),
        "Lagano izgnječi metvicu sa sirupom i sokom limete u čaši. Dodaj led i rum, promiješaj i dolij gaziranu vodu."
    ),
    Cocktail(
        2, "Aperol Spritz", "Osvježavajući",
        listOf(
            Ingredient("Prosecco", "90 ml"),
            Ingredient("Aperol", "60 ml"),
            Ingredient("Gazirana voda", "30 ml"),
            Ingredient("Kriška naranče", "1 kom")
        ),
        "U veliku čašu s ledom ulij prosecco, zatim Aperol i gaziranu vodu. Lagano promiješaj i ukrasi narančom."
    ),
    Cocktail(
        3, "Old Fashioned", "Klasični",
        listOf(
            Ingredient("Bourbon", "60 ml"),
            Ingredient("Kockica šećera", "1 kom"),
            Ingredient("Angostura bitter", "2-3 kapi"),
            Ingredient("Korica naranče", "1 traka")
        ),
        "U čaši razmuti šećer s bitterom i malo vode. Dodaj led i bourbon te dobro promiješaj. Ukrasi koricom naranče."
    ),
    Cocktail(
        4, "Margarita", "Klasični",
        listOf(
            Ingredient("Tekila", "50 ml"),
            Ingredient("Triple sec", "25 ml"),
            Ingredient("Sok limete", "25 ml"),
            Ingredient("Sol", "za rub čaše")
        ),
        "Navlaži rub čaše limetom i uroni ga u sol. Sastojke protresi u shakeru s ledom i procijedi u čašu."
    ),
    Cocktail(
        5, "Piña Colada", "Voćni",
        listOf(
            Ingredient("Bijeli rum", "50 ml"),
            Ingredient("Kokosova krema", "30 ml"),
            Ingredient("Sok od ananasa", "90 ml"),
            Ingredient("Led", "1 šaka")
        ),
        "Sve sastojke miksaj u blenderu dok smjesa ne postane glatka. Prelij u visoku čašu i ukrasi kriškom ananasa."
    ),
    Cocktail(
        6, "Strawberry Daiquiri", "Voćni",
        listOf(
            Ingredient("Bijeli rum", "50 ml"),
            Ingredient("Jagode", "6 kom"),
            Ingredient("Sok limete", "25 ml"),
            Ingredient("Šećerni sirup", "15 ml")
        ),
        "Jagode, rum, sok limete i sirup miksaj s ledom do glatke teksture. Poslužiti u ohlađenoj čaši."
    ),
    Cocktail(
        7, "Virgin Mojito", "Bezalkoholni",
        listOf(
            Ingredient("Svježa metvica", "10 listova"),
            Ingredient("Limeta", "1/2 kom"),
            Ingredient("Šećerni sirup", "20 ml"),
            Ingredient("Gazirana voda", "150 ml")
        ),
        "Izgnječi metvicu sa sirupom i limetom, dodaj led i dolij gaziranu vodu. Promiješaj i posluži."
    ),
    Cocktail(
        8, "Shirley Temple", "Bezalkoholni",
        listOf(
            Ingredient("Ginger ale", "150 ml"),
            Ingredient("Grenadin sirup", "15 ml"),
            Ingredient("Sok limete", "10 ml"),
            Ingredient("Maraschino trešnja", "1 kom")
        ),
        "U čašu s ledom ulij ginger ale, dodaj grenadin i sok limete. Lagano promiješaj i ukrasi trešnjom."
    )
)