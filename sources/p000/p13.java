package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p13 implements Comparable {

    /* JADX INFO: renamed from: j */
    public static final p13 f26598j;

    /* JADX INFO: renamed from: k */
    public static final p13 f26599k;

    /* JADX INFO: renamed from: l */
    public static final p13 f26600l;

    /* JADX INFO: renamed from: m */
    public static final p13 f26601m;

    /* JADX INFO: renamed from: n */
    public static final p13 f26602n;

    /* JADX INFO: renamed from: o */
    public static final p13 f26603o;

    /* JADX INFO: renamed from: p */
    public static final p13 f26604p;

    /* JADX INFO: renamed from: q */
    public static final p13 f26605q;

    /* JADX INFO: renamed from: r */
    public static final p13 f26606r;

    /* JADX INFO: renamed from: i */
    public final int f26607i;

    static {
        p13 p13Var = new p13(100);
        p13 p13Var2 = new p13(200);
        p13 p13Var3 = new p13(300);
        p13 p13Var4 = new p13(400);
        f26598j = p13Var4;
        p13 p13Var5 = new p13(500);
        f26599k = p13Var5;
        p13 p13Var6 = new p13(600);
        f26600l = p13Var6;
        p13 p13Var7 = new p13(700);
        p13 p13Var8 = new p13(800);
        p13 p13Var9 = new p13(900);
        f26601m = p13Var4;
        f26602n = p13Var5;
        f26603o = p13Var6;
        f26604p = p13Var7;
        f26605q = p13Var8;
        f26606r = p13Var9;
        zl5.m13005E(p13Var, p13Var2, p13Var3, p13Var4, p13Var5, p13Var6, p13Var7, p13Var8, p13Var9);
    }

    public p13(int i) {
        this.f26607i = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        ty3.m10581a("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(p13 p13Var) {
        return z14.m12820t(this.f26607i, p13Var.f26607i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p13) {
            return this.f26607i == ((p13) obj).f26607i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f26607i;
    }

    public final String toString() {
        return tc5.m10168k(this.f26607i, "FontWeight(weight=", ")");
    }
}
