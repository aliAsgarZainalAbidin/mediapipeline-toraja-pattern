package id.co.deval.torajapattern.util

import android.graphics.Bitmap

data class PatternType(
    val name : String,
    val desc : String?,
    val conf : String? = null,
    val bitmap: Bitmap? =null
)

enum class PatternToraja {
    PA_BARRE_ALLO,
    PA_KAPU_BAKA,
    PA_TANGKE_LUMU,
    PA_TEDONG,
    PA_ULU_KARUA,
    PAKADANG_PAO,
    PAQ_PAPAN_KANDAURE
}
