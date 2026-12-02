package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class h45 {

    /* JADX INFO: renamed from: i */
    public static final h45 f12147i = new h45(new g45());

    /* JADX INFO: renamed from: j */
    public static final String f12148j = "0";

    /* JADX INFO: renamed from: k */
    public static final String f12149k = "1";

    /* JADX INFO: renamed from: l */
    public static final String f12150l = "2";

    /* JADX INFO: renamed from: m */
    public static final String f12151m = "3";

    /* JADX INFO: renamed from: n */
    public static final String f12152n = "4";

    /* JADX INFO: renamed from: o */
    public static final String f12153o = "5";

    /* JADX INFO: renamed from: p */
    public static final String f12154p = "6";

    /* JADX INFO: renamed from: q */
    public static final String f12155q = "7";

    /* JADX INFO: renamed from: a */
    public final long f12156a;

    /* JADX INFO: renamed from: b */
    public final long f12157b;

    /* JADX INFO: renamed from: c */
    public final long f12158c;

    /* JADX INFO: renamed from: d */
    public final long f12159d;

    /* JADX INFO: renamed from: e */
    public final boolean f12160e;

    /* JADX INFO: renamed from: f */
    public final boolean f12161f;

    /* JADX INFO: renamed from: g */
    public final boolean f12162g;

    /* JADX INFO: renamed from: h */
    public final boolean f12163h;

    public h45(g45 g45Var) {
        this.f12156a = fh9.m3535j(g45Var.f10487a);
        this.f12158c = fh9.m3535j(g45Var.f10488b);
        this.f12157b = g45Var.f10487a;
        this.f12159d = g45Var.f10488b;
        this.f12160e = g45Var.f10489c;
        this.f12161f = g45Var.f10490d;
        this.f12162g = g45Var.f10491e;
        this.f12163h = g45Var.f10492f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h45)) {
            return false;
        }
        h45 h45Var = (h45) obj;
        return this.f12157b == h45Var.f12157b && this.f12159d == h45Var.f12159d && this.f12160e == h45Var.f12160e && this.f12161f == h45Var.f12161f && this.f12162g == h45Var.f12162g && this.f12163h == h45Var.f12163h;
    }

    public final int hashCode() {
        long j = this.f12157b;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.f12159d;
        return ((((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f12160e ? 1 : 0)) * 31) + (this.f12161f ? 1 : 0)) * 31) + (this.f12162g ? 1 : 0)) * 31) + (this.f12163h ? 1 : 0);
    }
}
