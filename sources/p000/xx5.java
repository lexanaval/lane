package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xx5 implements InterfaceC0550ot {

    /* JADX INFO: renamed from: a */
    public final int f41016a;

    /* JADX INFO: renamed from: b */
    public final int f41017b;

    /* JADX INFO: renamed from: c */
    public final long f41018c;

    /* JADX INFO: renamed from: d */
    public final hw8 f41019d;

    /* JADX INFO: renamed from: e */
    public final t46 f41020e;

    /* JADX INFO: renamed from: f */
    public final lo4 f41021f;

    /* JADX INFO: renamed from: g */
    public final int f41022g;

    /* JADX INFO: renamed from: h */
    public final int f41023h;

    /* JADX INFO: renamed from: i */
    public final bx8 f41024i;

    public xx5(int i, int i2, long j, hw8 hw8Var, t46 t46Var, lo4 lo4Var, int i3, int i4, bx8 bx8Var) {
        this.f41016a = i;
        this.f41017b = i2;
        this.f41018c = j;
        this.f41019d = hw8Var;
        this.f41020e = t46Var;
        this.f41021f = lo4Var;
        this.f41022g = i3;
        this.f41023h = i4;
        this.f41024i = bx8Var;
        sx8[] sx8VarArr = rx8.f31289b;
        if (rx8.m9444a(j, rx8.f31290c)) {
            return;
        }
        if (rx8.m9446c(j) >= 0.0f) {
            return;
        }
        ty3.m10582b("lineHeight can't be negative (" + rx8.m9446c(j) + ")");
    }

    /* JADX INFO: renamed from: a */
    public final xx5 m12340a(xx5 xx5Var) {
        return xx5Var == null ? this : yx5.m12743a(this, xx5Var.f41016a, xx5Var.f41017b, xx5Var.f41018c, xx5Var.f41019d, xx5Var.f41020e, xx5Var.f41021f, xx5Var.f41022g, xx5Var.f41023h, xx5Var.f41024i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xx5)) {
            return false;
        }
        xx5 xx5Var = (xx5) obj;
        return this.f41016a == xx5Var.f41016a && this.f41017b == xx5Var.f41017b && rx8.m9444a(this.f41018c, xx5Var.f41018c) && z14.m12812k(this.f41019d, xx5Var.f41019d) && z14.m12812k(this.f41020e, xx5Var.f41020e) && z14.m12812k(this.f41021f, xx5Var.f41021f) && this.f41022g == xx5Var.f41022g && this.f41023h == xx5Var.f41023h && z14.m12812k(this.f41024i, xx5Var.f41024i);
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f41017b, Integer.hashCode(this.f41016a) * 31, 31);
        sx8[] sx8VarArr = rx8.f31289b;
        int iM10161d = tc5.m10161d(iM10160c, 31, this.f41018c);
        hw8 hw8Var = this.f41019d;
        int iHashCode = (iM10161d + (hw8Var != null ? hw8Var.hashCode() : 0)) * 31;
        t46 t46Var = this.f41020e;
        int iHashCode2 = (iHashCode + (t46Var != null ? t46Var.hashCode() : 0)) * 31;
        lo4 lo4Var = this.f41021f;
        int iM10160c2 = tc5.m10160c(this.f41023h, tc5.m10160c(this.f41022g, (iHashCode2 + (lo4Var != null ? lo4Var.hashCode() : 0)) * 31, 31), 31);
        bx8 bx8Var = this.f41024i;
        return iM10160c2 + (bx8Var != null ? bx8Var.hashCode() : 0);
    }

    public final String toString() {
        String strM5256a = ir8.m5256a(this.f41016a);
        String strM8928a = qs8.m8928a(this.f41017b);
        String strM9448e = rx8.m9448e(this.f41018c);
        String strM3596a = fo4.m3596a(this.f41022g);
        String strM8831a = qp3.m8831a(this.f41023h);
        StringBuilder sbM7228p = ml1.m7228p("ParagraphStyle(textAlign=", strM5256a, ", textDirection=", strM8928a, ", lineHeight=");
        sbM7228p.append(strM9448e);
        sbM7228p.append(", textIndent=");
        sbM7228p.append(this.f41019d);
        sbM7228p.append(", platformStyle=");
        sbM7228p.append(this.f41020e);
        sbM7228p.append(", lineHeightStyle=");
        sbM7228p.append(this.f41021f);
        sbM7228p.append(", lineBreak=");
        ml1.m7235w(sbM7228p, strM3596a, ", hyphens=", strM8831a, ", textMotion=");
        sbM7228p.append(this.f41024i);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
