package com.google.android.filament;

import p000.fr2;
import p000.ov6;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class Camera {

    /* JADX INFO: renamed from: a */
    public long f4712a;

    private static native void nLookAt(long j, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9);

    private static native void nSetExposure(long j, float f, float f2, float f3);

    private static native void nSetProjectionFov(long j, double d, double d2, double d3, double d4, int i);

    /* JADX INFO: renamed from: a */
    public final long m1831a() {
        long j = this.f4712a;
        if (j != 0) {
            return j;
        }
        fr2.m3619r("Calling method on destroyed Camera");
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public final void m1832b(double d, double d2, double d3, double d4, double d5, double d6) {
        nLookAt(m1831a(), d, d2, d3, d4, d5, d6, 0.0d, 1.0d, 0.0d);
    }

    /* JADX INFO: renamed from: c */
    public final void m1833c(float f) {
        nSetExposure(m1831a(), 16.0f, 0.008f, f);
    }

    /* JADX INFO: renamed from: d */
    public final void m1834d(double d, double d2, double d3, double d4) {
        nSetProjectionFov(m1831a(), d, d2, d3, d4, ov6.m8171B(1));
    }
}
