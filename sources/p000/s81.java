package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s81 {

    /* JADX INFO: renamed from: a */
    public static final char[] f31772a = new char[117];

    /* JADX INFO: renamed from: b */
    public static final byte[] f31773b = new byte[126];

    static {
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
        }
        m9645a('b', 8);
        m9645a('t', 9);
        m9645a('n', 10);
        m9645a('f', 12);
        m9645a('r', 13);
        m9645a('/', 47);
        m9645a('\"', 34);
        m9645a('\\', 92);
        while (true) {
            byte[] bArr = f31773b;
            if (i >= 33) {
                bArr[9] = 3;
                bArr[10] = 3;
                bArr[13] = 3;
                bArr[32] = 3;
                bArr[44] = 4;
                bArr[58] = 5;
                bArr[123] = 6;
                bArr[125] = 7;
                bArr[91] = 8;
                bArr[93] = 9;
                bArr[34] = 1;
                bArr[92] = 2;
                return;
            }
            bArr[i] = 127;
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m9645a(char c, int i) {
        if (c != 'u') {
            f31772a[c] = (char) i;
        }
    }
}
