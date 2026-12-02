package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ii2 {

    /* JADX INFO: renamed from: a */
    public final t07 f14614a;

    /* JADX INFO: renamed from: b */
    public final long f14615b;

    /* JADX INFO: renamed from: c */
    public final int f14616c;

    /* JADX INFO: renamed from: d */
    public final String f14617d;

    /* JADX INFO: renamed from: e */
    public final String f14618e;

    /* JADX INFO: renamed from: f */
    public final ih2 f14619f;

    public ii2(t07 t07Var, long j, int i, String str, String str2, ih2 ih2Var) {
        t07Var.getClass();
        str.getClass();
        str2.getClass();
        this.f14614a = t07Var;
        this.f14615b = j;
        this.f14616c = i;
        this.f14617d = str;
        this.f14618e = str2;
        this.f14619f = ih2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ii2)) {
            return false;
        }
        ii2 ii2Var = (ii2) obj;
        return z14.m12812k(this.f14614a, ii2Var.f14614a) && this.f14615b == ii2Var.f14615b && this.f14616c == ii2Var.f14616c && z14.m12812k(this.f14617d, ii2Var.f14617d) && z14.m12812k(this.f14618e, ii2Var.f14618e) && z14.m12812k(this.f14619f, ii2Var.f14619f);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(tc5.m10160c(this.f14616c, tc5.m10161d(this.f14614a.hashCode() * 31, 31, this.f14615b), 31), this.f14617d, 31), this.f14618e, 31);
        ih2 ih2Var = this.f14619f;
        return iM11684c + (ih2Var == null ? 0 : ih2Var.hashCode());
    }

    public final String toString() {
        return "Key(owner=" + this.f14614a + ", route=" + this.f14615b + ", year=" + this.f14616c + ", snapshot=" + this.f14617d + ", revision=" + this.f14618e + ", candidates=" + this.f14619f + ")";
    }
}
