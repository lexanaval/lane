package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class e70 {
    public static final d70 Companion = new d70();

    /* JADX INFO: renamed from: a */
    public final double f7235a;

    /* JADX INFO: renamed from: b */
    public final double f7236b;

    /* JADX INFO: renamed from: c */
    public final double f7237c;

    /* JADX INFO: renamed from: d */
    public final double f7238d;

    /* JADX INFO: renamed from: e */
    public final double f7239e;

    /* JADX INFO: renamed from: f */
    public final double f7240f;

    /* JADX INFO: renamed from: g */
    public final double f7241g;

    /* JADX INFO: renamed from: h */
    public final double f7242h;

    public /* synthetic */ e70(int i, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        if (255 != (i & 255)) {
            s85.m9651F(i, 255, c70.f3792a.mo24e());
            throw null;
        }
        this.f7235a = d;
        this.f7236b = d2;
        this.f7237c = d3;
        this.f7238d = d4;
        this.f7239e = d5;
        this.f7240f = d6;
        this.f7241g = d7;
        this.f7242h = d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e70)) {
            return false;
        }
        e70 e70Var = (e70) obj;
        return Double.compare(this.f7235a, e70Var.f7235a) == 0 && Double.compare(this.f7236b, e70Var.f7236b) == 0 && Double.compare(this.f7237c, e70Var.f7237c) == 0 && Double.compare(this.f7238d, e70Var.f7238d) == 0 && Double.compare(this.f7239e, e70Var.f7239e) == 0 && Double.compare(this.f7240f, e70Var.f7240f) == 0 && Double.compare(this.f7241g, e70Var.f7241g) == 0 && Double.compare(this.f7242h, e70Var.f7242h) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f7242h) + ((Double.hashCode(this.f7241g) + ((Double.hashCode(this.f7240f) + ((Double.hashCode(this.f7239e) + ((Double.hashCode(this.f7238d) + ((Double.hashCode(this.f7237c) + ((Double.hashCode(this.f7236b) + (Double.hashCode(this.f7235a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ArtworkColorRegion(l=" + this.f7235a + ", a=" + this.f7236b + ", b=" + this.f7237c + ", weight=" + this.f7238d + ", x=" + this.f7239e + ", y=" + this.f7240f + ", sx=" + this.f7241g + ", sy=" + this.f7242h + ")";
    }

    public e70(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        this.f7235a = d;
        this.f7236b = d2;
        this.f7237c = d3;
        this.f7238d = d4;
        this.f7239e = d5;
        this.f7240f = d6;
        this.f7241g = d7;
        this.f7242h = d8;
    }
}
