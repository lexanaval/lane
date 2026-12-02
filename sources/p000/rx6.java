package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rx6 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f31284d = 0;

    /* JADX INFO: renamed from: a */
    public final a07 f31285a;

    /* JADX INFO: renamed from: b */
    public final fx6 f31286b;

    /* JADX INFO: renamed from: c */
    public final dy6 f31287c;

    static {
        int i = fx6.f10192e;
    }

    public /* synthetic */ rx6() {
        this(new a07(0, null, 15), new fx6(null, null, 15), new dy6(null, null, null, jd4.m5641b(mc4.f21789me, new Object[0])));
    }

    /* JADX INFO: renamed from: a */
    public static rx6 m9442a(rx6 rx6Var, a07 a07Var, fx6 fx6Var, dy6 dy6Var, int i) {
        if ((i & 1) != 0) {
            a07Var = rx6Var.f31285a;
        }
        if ((i & 2) != 0) {
            fx6Var = rx6Var.f31286b;
        }
        if ((i & 4) != 0) {
            dy6Var = rx6Var.f31287c;
        }
        rx6Var.getClass();
        a07Var.getClass();
        fx6Var.getClass();
        dy6Var.getClass();
        return new rx6(a07Var, fx6Var, dy6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rx6)) {
            return false;
        }
        rx6 rx6Var = (rx6) obj;
        return z14.m12812k(this.f31285a, rx6Var.f31285a) && z14.m12812k(this.f31286b, rx6Var.f31286b) && z14.m12812k(this.f31287c, rx6Var.f31287c);
    }

    public final int hashCode() {
        return this.f31287c.hashCode() + ((this.f31286b.hashCode() + (this.f31285a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PremiumBenefitsUiState(playlist=" + this.f31285a + ", badge=" + this.f31286b + ", customization=" + this.f31287c + ")";
    }

    public rx6(a07 a07Var, fx6 fx6Var, dy6 dy6Var) {
        this.f31285a = a07Var;
        this.f31286b = fx6Var;
        this.f31287c = dy6Var;
    }
}
