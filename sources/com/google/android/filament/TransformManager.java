package com.google.android.filament;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class TransformManager {

    /* JADX INFO: renamed from: a */
    public long f4726a;

    private static native int nGetInstance(long j, int i);

    private static native void nSetTransform(long j, int i, float[] fArr);

    /* JADX INFO: renamed from: a */
    public final int m1898a(int i) {
        return nGetInstance(this.f4726a, i);
    }

    /* JADX INFO: renamed from: b */
    public final void m1899b(int i, float[] fArr) {
        if (fArr.length < 16) {
            throw new ArrayIndexOutOfBoundsException("Array length must be at least 16");
        }
        nSetTransform(this.f4726a, i, fArr);
    }
}
