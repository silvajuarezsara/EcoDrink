package com.example.ecodrink.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.ecodrink.R

/**
 * Las 8 frutas que maneja EcoDrink, con su nombre y su dibujo.
 */
enum class Fruta(@StringRes val nombre: Int, @DrawableRes val imagen: Int) {
    PLATANO(R.string.platano, R.drawable.fruta_platano),
    MANZANA(R.string.manzana, R.drawable.fruta_manzana),
    MANGO(R.string.mango, R.drawable.fruta_mango),
    SANDIA(R.string.sandia, R.drawable.fruta_sandia),
    NARANJA(R.string.naranja, R.drawable.fruta_naranja),
    UVA(R.string.uva, R.drawable.fruta_uva),
    LIMON(R.string.limon, R.drawable.fruta_limon),
    PERA(R.string.pera, R.drawable.fruta_pera)
}
