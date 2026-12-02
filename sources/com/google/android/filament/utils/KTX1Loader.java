package com.google.android.filament.utils;

import java.nio.Buffer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class KTX1Loader {
    private final native long nCreateIndirectLight(long j, Buffer buffer, int i, boolean z);

    private final native long nCreateKTXTexture(long j, Buffer buffer, int i, boolean z);

    private final native long nCreateSkybox(long j, Buffer buffer, int i, boolean z);

    private final native boolean nGetSphericalHarmonics(Buffer buffer, int i, float[] fArr);
}
