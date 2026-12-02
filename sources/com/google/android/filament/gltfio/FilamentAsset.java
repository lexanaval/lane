package com.google.android.filament.gltfio;

import p000.d65;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class FilamentAsset {

    /* JADX INFO: renamed from: a */
    public long f4731a;

    /* JADX INFO: renamed from: b */
    public FilamentInstance f4732b;

    private static native void nGetBoundingBox(long j, float[] fArr);

    private static native void nGetEntities(long j, int[] iArr);

    private static native int nGetEntityCount(long j);

    private static native long nGetInstance(long j);

    private static native int nGetRoot(long j);

    private static native int nPopRenderables(long j, int[] iArr);

    private static native void nReleaseSourceData(long j);

    /* JADX INFO: renamed from: a */
    public final d65 m1913a() {
        float[] fArr = new float[6];
        nGetBoundingBox(this.f4731a, fArr);
        return new d65(fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5]);
    }

    /* JADX INFO: renamed from: b */
    public final int[] m1914b() {
        int[] iArr = new int[nGetEntityCount(this.f4731a)];
        nGetEntities(this.f4731a, iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: c */
    public final FilamentInstance m1915c() {
        FilamentInstance filamentInstance = this.f4732b;
        if (filamentInstance != null) {
            return filamentInstance;
        }
        long jNGetInstance = nGetInstance(this.f4731a);
        FilamentInstance filamentInstance2 = new FilamentInstance();
        filamentInstance2.f4733a = jNGetInstance;
        filamentInstance2.f4734b = null;
        this.f4732b = filamentInstance2;
        return filamentInstance2;
    }

    /* JADX INFO: renamed from: d */
    public final int m1916d() {
        return nGetRoot(this.f4731a);
    }

    /* JADX INFO: renamed from: e */
    public final int m1917e(int[] iArr) {
        return nPopRenderables(this.f4731a, iArr);
    }

    /* JADX INFO: renamed from: f */
    public final void m1918f() {
        nReleaseSourceData(this.f4731a);
    }
}
