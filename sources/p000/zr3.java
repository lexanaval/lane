package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zr3 {

    /* JADX INFO: renamed from: g */
    public static final zr3 f43805g = new zr3(false, 0, true, 1, 1, bt4.f3227k);

    /* JADX INFO: renamed from: a */
    public final boolean f43806a;

    /* JADX INFO: renamed from: b */
    public final int f43807b;

    /* JADX INFO: renamed from: c */
    public final boolean f43808c;

    /* JADX INFO: renamed from: d */
    public final int f43809d;

    /* JADX INFO: renamed from: e */
    public final int f43810e;

    /* JADX INFO: renamed from: f */
    public final bt4 f43811f;

    public zr3(boolean z, int i, boolean z2, int i2, int i3, bt4 bt4Var) {
        this.f43806a = z;
        this.f43807b = i;
        this.f43808c = z2;
        this.f43809d = i2;
        this.f43810e = i3;
        this.f43811f = bt4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zr3)) {
            return false;
        }
        zr3 zr3Var = (zr3) obj;
        return this.f43806a == zr3Var.f43806a && this.f43807b == zr3Var.f43807b && this.f43808c == zr3Var.f43808c && this.f43809d == zr3Var.f43809d && this.f43810e == zr3Var.f43810e && z14.m12812k(this.f43811f, zr3Var.f43811f);
    }

    public final int hashCode() {
        return this.f43811f.f3228i.hashCode() + tc5.m10160c(this.f43810e, tc5.m10160c(this.f43809d, wv8.m11683b(tc5.m10160c(this.f43807b, Boolean.hashCode(this.f43806a) * 31, 31), 31, this.f43808c), 31), 961);
    }

    public final String toString() {
        String strM10096a = t74.m10096a(this.f43807b);
        String strM10967a = v74.m10967a(this.f43809d);
        String strM10360a = tr3.m10360a(this.f43810e);
        StringBuilder sb = new StringBuilder("ImeOptions(singleLine=");
        sb.append(this.f43806a);
        sb.append(", capitalization=");
        sb.append(strM10096a);
        sb.append(", autoCorrect=");
        tc5.m10156A(sb, this.f43808c, ", keyboardType=", strM10967a, ", imeAction=");
        sb.append(strM10360a);
        sb.append(", platformImeOptions=null, hintLocales=");
        sb.append(this.f43811f);
        sb.append(")");
        return sb.toString();
    }
}
