package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ax2 {

    /* JADX INFO: renamed from: a */
    public static final float[] f1802a;

    static {
        long[] jArr = gx7.f11914a;
        int iM4321d = gx7.m4321d(0);
        int iMax = iM4321d > 0 ? Math.max(7, gx7.m4320c(iM4321d)) : 0;
        if (iMax != 0) {
            int i = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i];
            Arrays.fill(jArr2, 0, i, -9187201950435737472L);
            jArr = jArr2;
        }
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j)) | j;
        float[] fArr = new float[iMax];
        f1802a = new float[0];
    }
}
