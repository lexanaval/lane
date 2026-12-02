package com.google.android.filament;

import p000.fr2;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class Scene {

    /* JADX INFO: renamed from: a */
    public long f4721a;

    /* JADX INFO: renamed from: b */
    public IndirectLight f4722b;

    private static native void nAddEntities(long j, int[] iArr);

    private static native void nAddEntity(long j, int i);

    private static native void nRemove(long j, int i);

    private static native void nRemoveEntities(long j, int[] iArr);

    private static native void nSetIndirectLight(long j, long j2);

    /* JADX INFO: renamed from: a */
    public final void m1883a(int[] iArr) {
        nAddEntities(m1885c(), iArr);
    }

    /* JADX INFO: renamed from: b */
    public final void m1884b(int i) {
        nAddEntity(m1885c(), i);
    }

    /* JADX INFO: renamed from: c */
    public final long m1885c() {
        long j = this.f4721a;
        if (j != 0) {
            return j;
        }
        fr2.m3619r("Calling method on destroyed Scene");
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public final void m1886d(int[] iArr) {
        nRemoveEntities(m1885c(), iArr);
    }

    /* JADX INFO: renamed from: e */
    public final void m1887e(int i) {
        nRemove(m1885c(), i);
    }

    /* JADX INFO: renamed from: f */
    public final void m1888f(IndirectLight indirectLight) {
        this.f4722b = indirectLight;
        long jM1885c = m1885c();
        IndirectLight indirectLight2 = this.f4722b;
        long j = 0;
        if (indirectLight2 != null) {
            long j2 = indirectLight2.f4717a;
            if (j2 == 0) {
                fr2.m3619r("Calling method on destroyed IndirectLight");
                return;
            }
            j = j2;
        }
        nSetIndirectLight(jM1885c, j);
    }
}
