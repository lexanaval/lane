package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nj9 {

    /* JADX INFO: renamed from: d */
    public static final nj9 f23951d = new nj9(1.0f, 0, 0);

    /* JADX INFO: renamed from: e */
    public static final String f23952e;

    /* JADX INFO: renamed from: f */
    public static final String f23953f;

    /* JADX INFO: renamed from: g */
    public static final String f23954g;

    /* JADX INFO: renamed from: a */
    public final int f23955a;

    /* JADX INFO: renamed from: b */
    public final int f23956b;

    /* JADX INFO: renamed from: c */
    public final float f23957c;

    static {
        String str = fh9.f9454a;
        f23952e = "0";
        f23953f = "1";
        f23954g = "3";
    }

    public nj9(float f, int i, int i2) {
        this.f23955a = i;
        this.f23956b = i2;
        this.f23957c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nj9) {
            nj9 nj9Var = (nj9) obj;
            if (this.f23955a == nj9Var.f23955a && this.f23956b == nj9Var.f23956b && this.f23957c == nj9Var.f23957c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f23957c) + ((((217 + this.f23955a) * 31) + this.f23956b) * 31);
    }
}
