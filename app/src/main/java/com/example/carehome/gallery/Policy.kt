package com.example.carehome.gallery

import com.facesdk.facerecognitionsdk.kit.FaceLimits

/**
 * Care home visitor log: the numbers that decide what counts as a pass.
 * These are starting points. Tune them on photos from the devices you will really use.
 */
object Policy {
    const val MATCH = 0.80f
    const val LIVENESS = 0.50f
    const val COOLDOWN_SEC = 20
    const val MAX_FAILS = 3
    const val FRAME_GAP_MS = 600L
    const val NOUN = "visitor"
    const val ID_LABEL = "resident visited"

    val limits = FaceLimits(match = MATCH, liveness = LIVENESS)
}
