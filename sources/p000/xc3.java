package p000;

import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.SweepGradient;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xc3 {

    /* JADX INFO: renamed from: a */
    public static final xc3 f40099a = new xc3();

    /* JADX INFO: renamed from: a */
    public final LinearGradient m12085a(long j, long j2, long[] jArr, float[] fArr, int i) {
        return y61.m12461c(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), jArr, fArr, ni0.m7557k0(i));
    }

    /* JADX INFO: renamed from: b */
    public final RadialGradient m12086b(long j, float f, long[] jArr, float[] fArr, int i) {
        return y61.m12462d(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), f, jArr, fArr, ni0.m7557k0(i));
    }

    /* JADX INFO: renamed from: c */
    public final SweepGradient m12087c(long j, long[] jArr, float[] fArr) {
        return y61.m12464f(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), jArr, fArr);
    }
}
