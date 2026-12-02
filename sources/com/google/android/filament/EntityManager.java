package com.google.android.filament;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class EntityManager {

    /* JADX INFO: renamed from: a */
    public final long f4715a;

    public EntityManager() {
        this.f4715a = nGetEntityManager();
    }

    private static native int nCreate(long j);

    private static native void nDestroy(long j, int i);

    private static native long nGetEntityManager();

    /* JADX INFO: renamed from: a */
    public final int m1858a() {
        return nCreate(this.f4715a);
    }

    /* JADX INFO: renamed from: b */
    public final void m1859b(int i) {
        nDestroy(this.f4715a, i);
    }

    public long getNativeObject() {
        return this.f4715a;
    }

    public EntityManager(long j) {
        nGetEntityManager();
        this.f4715a = j;
    }
}
