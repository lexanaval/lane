package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class f96 implements g96 {
    public static final e96 Companion = new e96();

    /* JADX INFO: renamed from: i */
    public static final kf4[] f9013i = {null, null, null, null, null, null, null, o99.m7840K(hj4.f12910j, new ci5((byte) 27))};

    /* JADX INFO: renamed from: a */
    public final String f9014a;

    /* JADX INFO: renamed from: b */
    public final int f9015b;

    /* JADX INFO: renamed from: c */
    public final int f9016c;

    /* JADX INFO: renamed from: d */
    public final boolean f9017d;

    /* JADX INFO: renamed from: e */
    public final String f9018e;

    /* JADX INFO: renamed from: f */
    public final String f9019f;

    /* JADX INFO: renamed from: g */
    public final int f9020g;

    /* JADX INFO: renamed from: h */
    public final es6 f9021h;

    public /* synthetic */ f96(int i, String str, int i2, int i3, boolean z, String str2, String str3, int i4, es6 es6Var) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, d96.f5738a.mo24e());
            throw null;
        }
        this.f9014a = str;
        this.f9015b = i2;
        this.f9016c = i3;
        if ((i & 8) == 0) {
            this.f9017d = false;
        } else {
            this.f9017d = z;
        }
        if ((i & 16) == 0) {
            this.f9018e = null;
        } else {
            this.f9018e = str2;
        }
        if ((i & 32) == 0) {
            this.f9019f = null;
        } else {
            this.f9019f = str3;
        }
        if ((i & 64) == 0) {
            this.f9020g = 20;
        } else {
            this.f9020g = i4;
        }
        if ((i & 128) == 0) {
            this.f9021h = es6.f8336k;
        } else {
            this.f9021h = es6Var;
        }
    }

    /* JADX INFO: renamed from: a */
    public static f96 m3359a(f96 f96Var, int i, int i2) {
        String str = f96Var.f9014a;
        boolean z = f96Var.f9017d;
        String str2 = f96Var.f9018e;
        String str3 = f96Var.f9019f;
        int i3 = f96Var.f9020g;
        es6 es6Var = f96Var.f9021h;
        str.getClass();
        es6Var.getClass();
        return new f96(str, i, i2, z, str2, str3, i3, es6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f96)) {
            return false;
        }
        f96 f96Var = (f96) obj;
        return z14.m12812k(this.f9014a, f96Var.f9014a) && this.f9015b == f96Var.f9015b && this.f9016c == f96Var.f9016c && this.f9017d == f96Var.f9017d && z14.m12812k(this.f9018e, f96Var.f9018e) && z14.m12812k(this.f9019f, f96Var.f9019f) && this.f9020g == f96Var.f9020g && this.f9021h == f96Var.f9021h;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(tc5.m10160c(this.f9016c, tc5.m10160c(this.f9015b, this.f9014a.hashCode() * 31, 31), 31), 31, this.f9017d);
        String str = this.f9018e;
        int iHashCode = (iM11683b + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f9019f;
        return this.f9021h.hashCode() + tc5.m10160c(this.f9020g, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Playlist(id=");
        sb.append(this.f9014a);
        sb.append(", nextPage=");
        sb.append(this.f9015b);
        sb.append(", totalPages=");
        sb.append(this.f9016c);
        sb.append(", shufflePages=");
        sb.append(this.f9017d);
        sb.append(", searchQuery=");
        ml1.m7235w(sb, this.f9018e, ", platform=", this.f9019f, ", pageSize=");
        sb.append(this.f9020g);
        sb.append(", sort=");
        sb.append(this.f9021h);
        sb.append(")");
        return sb.toString();
    }

    public f96(String str, int i, int i2, boolean z, String str2, String str3, int i3, es6 es6Var) {
        str.getClass();
        es6Var.getClass();
        this.f9014a = str;
        this.f9015b = i;
        this.f9016c = i2;
        this.f9017d = z;
        this.f9018e = str2;
        this.f9019f = str3;
        this.f9020g = i3;
        this.f9021h = es6Var;
    }
}
