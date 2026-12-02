package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qf3 {

    /* JADX INFO: renamed from: a */
    public static final int[] f28703a;

    /* JADX INFO: renamed from: b */
    public static final int[] f28704b;

    /* JADX INFO: renamed from: c */
    public static final long[] f28705c;

    static {
        int[] iArr = new int[256];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = ("0123456789abcdef".charAt(i2 >> 4) << '\b') | "0123456789abcdef".charAt(i2 & 15);
        }
        f28703a = iArr;
        int[] iArr2 = new int[256];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr2[i3] = ("0123456789ABCDEF".charAt(i3 >> 4) << '\b') | "0123456789ABCDEF".charAt(i3 & 15);
        }
        f28704b = iArr2;
        int[] iArr3 = new int[256];
        for (int i4 = 0; i4 < 256; i4++) {
            iArr3[i4] = -1;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i5)] = i6;
            i5++;
            i6++;
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i7)] = i8;
            i7++;
            i8++;
        }
        long[] jArr = new long[256];
        for (int i9 = 0; i9 < 256; i9++) {
            jArr[i9] = -1;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i10)] = i11;
            i10++;
            i11++;
        }
        int i12 = 0;
        while (i < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i)] = i12;
            i++;
            i12++;
        }
        f28705c = jArr;
    }

    /* JADX INFO: renamed from: a */
    public static final int m8711a(long j) {
        if (0 <= j && j <= 2147483647L) {
            return (int) j;
        }
        throw new IllegalArgumentException("The resulting string length is too big: " + ((Object) jt4.m5874v(10, j)));
    }

    /* JADX INFO: renamed from: b */
    public static final int m8712b(byte[] bArr, int i, int[] iArr, char[] cArr, int i2) {
        int i3 = iArr[bArr[i] & 255];
        cArr[i2] = (char) (i3 >> 8);
        cArr[i2 + 1] = (char) (i3 & 255);
        return i2 + 2;
    }

    /* JADX INFO: renamed from: c */
    public static final int m8713c(String str, char[] cArr, int i) {
        int length = str.length();
        if (length != 0) {
            if (length != 1) {
                str.getChars(0, str.length(), cArr, i);
            } else {
                cArr[i] = str.charAt(0);
            }
        }
        return str.length() + i;
    }

    /* JADX INFO: renamed from: d */
    public static String m8714d(byte[] bArr) {
        tf3 tf3Var = tf3.f33885d;
        bArr.getClass();
        tf3Var.getClass();
        int length = bArr.length;
        C0823w5.m11377m(0, length, bArr.length);
        if (length == 0) {
            return "";
        }
        int[] iArr = tf3Var.f33886a ? f28704b : f28703a;
        rf3 rf3Var = tf3Var.f33887b;
        if (rf3Var.f30404a) {
            if (rf3Var.f30405b) {
                char[] cArr = new char[m8711a(((long) length) << 1)];
                int iM8712b = 0;
                for (int i = 0; i < length; i++) {
                    iM8712b = m8712b(bArr, i, iArr, cArr, iM8712b);
                }
                return new String(cArr);
            }
            if (length <= 0) {
                fr2.m3618q("Failed requirement.");
                return null;
            }
            char[] cArr2 = new char[m8711a(((long) length) << 1)];
            int iM8713c = m8713c("", cArr2, m8712b(bArr, 0, iArr, cArr2, m8713c("", cArr2, 0)));
            for (int i2 = 1; i2 < length; i2++) {
                iM8713c = m8713c("", cArr2, m8712b(bArr, i2, iArr, cArr2, m8713c("", cArr2, m8713c("", cArr2, iM8713c))));
            }
            return new String(cArr2);
        }
        if (length <= 0) {
            fr2.m3618q("Failed requirement.");
            return null;
        }
        int i3 = (length - 1) / Integer.MAX_VALUE;
        int i4 = length % Integer.MAX_VALUE;
        if (i4 == 0) {
            i4 = Integer.MAX_VALUE;
        }
        int iM8711a = m8711a((((long) length) << 1) + (((long) ((i4 - 1) / Integer.MAX_VALUE)) << 1) + ((long) i3));
        char[] cArr3 = new char[iM8711a];
        int iM8713c2 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            if (i5 == Integer.MAX_VALUE) {
                cArr3[iM8713c2] = '\n';
                i6 = 0;
                iM8713c2++;
                i5 = 0;
            } else if (i6 == Integer.MAX_VALUE) {
                iM8713c2 = m8713c("  ", cArr3, iM8713c2);
                i6 = 0;
            }
            if (i6 != 0) {
                iM8713c2 = m8713c("", cArr3, iM8713c2);
            }
            iM8713c2 = m8713c("", cArr3, m8712b(bArr, i7, iArr, cArr3, m8713c("", cArr3, iM8713c2)));
            i6++;
            i5++;
        }
        if (iM8713c2 == iM8711a) {
            return new String(cArr3);
        }
        fr2.m3619r("Check failed.");
        return null;
    }
}
