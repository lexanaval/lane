package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ic7 {

    /* JADX INFO: renamed from: a */
    public static final k41 f14293a;

    static {
        k41 k41Var = k41.f17258l;
        f14293a = C0769up.m10779s("xn--");
    }

    /* JADX INFO: renamed from: a */
    public static int m4967a(int i, int i2, boolean z) {
        int i3 = z ? i / 700 : i / 2;
        int i4 = (i3 / i2) + i3;
        int i5 = 0;
        while (i4 > 455) {
            i4 /= 35;
            i5 += 36;
        }
        return ((i4 * 36) / (i4 + 38)) + i5;
    }

    /* JADX INFO: renamed from: b */
    public static int m4968b(int i) {
        if (i < 26) {
            return i + 97;
        }
        if (i < 36) {
            return i + 22;
        }
        b85.m945o(i, "unexpected digit: ");
        return 0;
    }
}
