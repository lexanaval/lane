package p000;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ic8 {
    /* JADX INFO: renamed from: a */
    public static final gc8 m4969a(gc8 gc8Var) {
        if (!(gc8Var instanceof gc8)) {
            gc8Var = null;
        }
        if (gc8Var != null) {
            return gc8Var;
        }
        xi1.m12178b("Inconsistent composition");
        fr2.m3617p();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final int m4970b(ArrayList arrayList, int i, int i2) {
        int iM4971c = m4971c(arrayList, i, i2);
        return iM4971c >= 0 ? iM4971c : -(iM4971c + 1);
    }

    /* JADX INFO: renamed from: c */
    public static final int m4971c(ArrayList arrayList, int i, int i2) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int i5 = ((e93) arrayList.get(i4)).f7356a;
            if (i5 < 0) {
                i5 += i2;
            }
            int iM12820t = z14.m12820t(i5, i);
            if (iM12820t < 0) {
                i3 = i4 + 1;
            } else {
                if (iM12820t <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    /* JADX INFO: renamed from: d */
    public static final int m4972d(int[] iArr, int i) {
        int i2 = i * 5;
        return Integer.bitCount(iArr[i2 + 1] >> 28) + iArr[i2 + 4];
    }

    /* JADX INFO: renamed from: e */
    public static final void m4973e() {
        throw new ConcurrentModificationException();
    }

    /* JADX INFO: renamed from: f */
    public static final void m4974f(int i, int i2, int[] iArr) {
        int i3 = (i * 5) + 1;
        iArr[i3] = (iArr[i3] & (-67108864)) | i2;
    }
}
