package com.google.android.filament.gltfio;

import p000.fr2;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class Animator {

    /* JADX INFO: renamed from: a */
    public long f4729a;

    private static native void nApplyAnimation(long j, int i, float f);

    private static native int nGetAnimationCount(long j);

    private static native float nGetAnimationDuration(long j, int i);

    private static native void nUpdateBoneMatrices(long j);

    /* JADX INFO: renamed from: a */
    public final void m1905a(int i, float f) {
        nApplyAnimation(m1908d(), i, f);
    }

    /* JADX INFO: renamed from: b */
    public final int m1906b() {
        return nGetAnimationCount(m1908d());
    }

    /* JADX INFO: renamed from: c */
    public final float m1907c(int i) {
        return nGetAnimationDuration(m1908d(), i);
    }

    /* JADX INFO: renamed from: d */
    public final long m1908d() {
        long j = this.f4729a;
        if (j != 0) {
            return j;
        }
        fr2.m3619r("Using Animator on destroyed asset");
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public final void m1909e() {
        nUpdateBoneMatrices(m1908d());
    }
}
