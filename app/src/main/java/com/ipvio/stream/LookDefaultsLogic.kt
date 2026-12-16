package com.ipvio.stream

/**
 * T-126: which background a start gets (no Android imports, so a JVM test can cover it).
 * Only a fresh install (no look setting stored at all) gets the new default; an install that already has a choice, or an old
 * one without a stored background, keeps the former one. The stored choice is user data (CLAUDE.md section 5).
 */
object LookDefaultsLogic {
    /** Index of "VORTEX TV" (#080A12) in `Look.BGS`. */
    const val NEW_DEFAULT_BG = 0
    /** Index of "VORTEX TV" (#080A12), default fallback for legacy installs. */
    const val LEGACY_BG = 0

    fun isFreshInstall(hasAccent: Boolean, hasBg: Boolean, hasVersion: Boolean): Boolean = !hasAccent && !hasBg && !hasVersion

    fun startBg(fresh: Boolean): Int = if (fresh) NEW_DEFAULT_BG else LEGACY_BG
}
