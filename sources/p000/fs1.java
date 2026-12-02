package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fs1 {

    /* JADX INFO: renamed from: a */
    public final long f9908a;

    /* JADX INFO: renamed from: b */
    public final uj7 f9909b;

    /* JADX INFO: renamed from: c */
    public final float f9910c;

    /* JADX INFO: renamed from: d */
    public final cs1 f9911d;

    /* JADX INFO: renamed from: e */
    public final float f9912e;

    /* JADX INFO: renamed from: f */
    public final long f9913f;

    public fs1(long j, uj7 uj7Var, float f, cs1 cs1Var, float f2, long j2) {
        cs1Var.getClass();
        this.f9908a = j;
        this.f9909b = uj7Var;
        this.f9910c = f;
        this.f9911d = cs1Var;
        this.f9912e = f2;
        this.f9913f = j2;
    }

    /* JADX INFO: renamed from: a */
    public static fs1 m3646a(fs1 fs1Var, uj7 uj7Var, float f, float f2, long j, int i) {
        long j2 = fs1Var.f9908a;
        if ((i & 2) != 0) {
            uj7Var = fs1Var.f9909b;
        }
        uj7 uj7Var2 = uj7Var;
        if ((i & 4) != 0) {
            f = fs1Var.f9910c;
        }
        float f3 = f;
        cs1 cs1Var = fs1Var.f9911d;
        if ((i & 16) != 0) {
            f2 = fs1Var.f9912e;
        }
        float f4 = f2;
        if ((i & 32) != 0) {
            j = fs1Var.f9913f;
        }
        cs1Var.getClass();
        return new fs1(j2, uj7Var2, f3, cs1Var, f4, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs1)) {
            return false;
        }
        fs1 fs1Var = (fs1) obj;
        return ib8.m4952a(this.f9908a, fs1Var.f9908a) && this.f9909b.equals(fs1Var.f9909b) && Float.compare(this.f9910c, fs1Var.f9910c) == 0 && this.f9911d == fs1Var.f9911d && Float.compare(this.f9912e, fs1Var.f9912e) == 0 && nq5.m7691c(this.f9913f, fs1Var.f9913f);
    }

    public final int hashCode() {
        return Long.hashCode(this.f9913f) + ml1.m7213a(this.f9912e, (this.f9911d.hashCode() + ml1.m7213a(this.f9910c, (this.f9909b.hashCode() + (Long.hashCode(this.f9908a) * 31)) * 31, 31)) * 31, 31);
    }

    public final String toString() {
        return "CropSelection(viewport=" + ib8.m4958g(this.f9908a) + ", frame=" + this.f9909b + ", rotation=" + this.f9910c + ", aspect=" + this.f9911d + ", scale=" + this.f9912e + ", offset=" + nq5.m7697i(this.f9913f) + ")";
    }
}
