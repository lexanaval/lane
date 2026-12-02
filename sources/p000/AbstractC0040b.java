package p000;

import java.io.EOFException;

/* JADX INFO: renamed from: b */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0040b {

    /* JADX INFO: renamed from: a */
    public static final byte[] f1883a;

    /* JADX INFO: renamed from: b */
    public static final long[] f1884b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(z81.f43002a);
        bytes.getClass();
        f1883a = bytes;
        f1884b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    /* JADX INFO: renamed from: a */
    public static final long m721a(s01 s01Var, k41 k41Var, long j, long j2, int i) {
        x18 x18Var;
        long j3 = j;
        long j4 = j2;
        k41Var.getClass();
        long j5 = i;
        ni0.m7575w(k41Var.mo1486d(), 0L, j5);
        if (i <= 0) {
            fr2.m3618q("byteCount == 0");
            return 0L;
        }
        if (j3 < 0) {
            fr2.m3611j(ml1.m7221i(j3, "fromIndex < 0: "));
            return 0L;
        }
        if (j3 > j4) {
            StringBuilder sbM10176s = tc5.m10176s(j3, "fromIndex > toIndex: ", " > ");
            sbM10176s.append(j4);
            throw new IllegalArgumentException(sbM10176s.toString().toString());
        }
        long j6 = s01Var.f31374j;
        if (j4 > j6) {
            j4 = j6;
        }
        if (j3 == j4 || (x18Var = s01Var.f31373i) == null) {
            return -1L;
        }
        long j7 = 0;
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                x18Var = x18Var.f39594g;
                x18Var.getClass();
                j6 -= (long) (x18Var.f39590c - x18Var.f39589b);
            }
            byte[] bArrMo1489h = k41Var.mo1489h();
            byte b = bArrMo1489h[0];
            long jMin = Math.min(j4, (s01Var.f31374j - j5) + 1);
            while (j6 < jMin) {
                byte[] bArr = x18Var.f39588a;
                int iMin = (int) Math.min(x18Var.f39590c, (((long) x18Var.f39589b) + jMin) - j6);
                for (int i2 = (int) ((((long) x18Var.f39589b) + j3) - j6); i2 < iMin; i2++) {
                    if (bArr[i2] == b && m722b(x18Var, i2 + 1, bArrMo1489h, 1, i)) {
                        return ((long) (i2 - x18Var.f39589b)) + j6;
                    }
                }
                j6 += (long) (x18Var.f39590c - x18Var.f39589b);
                x18Var = x18Var.f39593f;
                x18Var.getClass();
                j3 = j6;
            }
            return -1L;
        }
        while (true) {
            long j8 = j7 + ((long) (x18Var.f39590c - x18Var.f39589b));
            if (j8 > j3) {
                break;
            }
            x18Var = x18Var.f39593f;
            x18Var.getClass();
            j7 = j8;
        }
        byte[] bArrMo1489h2 = k41Var.mo1489h();
        byte b2 = bArrMo1489h2[0];
        long jMin2 = Math.min(j4, (s01Var.f31374j - j5) + 1);
        while (j7 < jMin2) {
            byte[] bArr2 = x18Var.f39588a;
            int iMin2 = (int) Math.min(x18Var.f39590c, (((long) x18Var.f39589b) + jMin2) - j7);
            for (int i3 = (int) ((((long) x18Var.f39589b) + j3) - j7); i3 < iMin2; i3++) {
                if (bArr2[i3] == b2 && m722b(x18Var, i3 + 1, bArrMo1489h2, 1, i)) {
                    return ((long) (i3 - x18Var.f39589b)) + j7;
                }
            }
            j7 += (long) (x18Var.f39590c - x18Var.f39589b);
            x18Var = x18Var.f39593f;
            x18Var.getClass();
            j3 = j7;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m722b(x18 x18Var, int i, byte[] bArr, int i2, int i3) {
        x18Var.getClass();
        int i4 = x18Var.f39590c;
        byte[] bArr2 = x18Var.f39588a;
        while (i2 < i3) {
            if (i == i4) {
                x18Var = x18Var.f39593f;
                x18Var.getClass();
                byte[] bArr3 = x18Var.f39588a;
                bArr2 = bArr3;
                i = x18Var.f39589b;
                i4 = x18Var.f39590c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static final String m723c(long j, s01 s01Var) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (s01Var.m9475i(j2) == 13) {
                String strM9459H = s01Var.m9459H(j2, z81.f43002a);
                s01Var.m9461K(2L);
                return strM9459H;
            }
        }
        String strM9459H2 = s01Var.m9459H(j, z81.f43002a);
        s01Var.m9461K(1L);
        return strM9459H2;
    }
}
