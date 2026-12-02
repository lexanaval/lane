package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iw5 implements gw5 {

    /* JADX INFO: renamed from: a */
    public final float f15306a;

    /* JADX INFO: renamed from: b */
    public final float f15307b;

    /* JADX INFO: renamed from: c */
    public final float f15308c;

    /* JADX INFO: renamed from: d */
    public final float f15309d;

    public iw5(float f, float f2, float f3, float f4) {
        this.f15306a = f;
        this.f15307b = f2;
        this.f15308c = f3;
        this.f15309d = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            qy3.m9032a("Padding must be non-negative");
        }
    }

    @Override // p000.gw5
    /* JADX INFO: renamed from: a */
    public final float mo1367a() {
        return this.f15309d;
    }

    @Override // p000.gw5
    /* JADX INFO: renamed from: b */
    public final float mo1368b(ce4 ce4Var) {
        return ce4Var == ce4.f4130i ? this.f15306a : this.f15308c;
    }

    @Override // p000.gw5
    /* JADX INFO: renamed from: c */
    public final float mo1369c(ce4 ce4Var) {
        return ce4Var == ce4.f4130i ? this.f15308c : this.f15306a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof iw5)) {
            return false;
        }
        iw5 iw5Var = (iw5) obj;
        return gb2.m3991c(this.f15306a, iw5Var.f15306a) && gb2.m3991c(this.f15307b, iw5Var.f15307b) && gb2.m3991c(this.f15308c, iw5Var.f15308c) && gb2.m3991c(this.f15309d, iw5Var.f15309d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f15309d) + ml1.m7213a(this.f15308c, ml1.m7213a(this.f15307b, Float.hashCode(this.f15306a) * 31, 31), 31);
    }

    public final String toString() {
        String strM3992d = gb2.m3992d(this.f15306a);
        String strM3992d2 = gb2.m3992d(this.f15307b);
        return ml1.m7225m(ml1.m7228p("PaddingValues(start=", strM3992d, ", top=", strM3992d2, ", end="), gb2.m3992d(this.f15308c), ", bottom=", gb2.m3992d(this.f15309d), ")");
    }
}
