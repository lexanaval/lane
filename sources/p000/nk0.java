package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nk0 {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f23961h = 0;

    /* JADX INFO: renamed from: a */
    public final t07 f23962a;

    /* JADX INFO: renamed from: b */
    public final long f23963b;

    /* JADX INFO: renamed from: c */
    public final oj0 f23964c;

    /* JADX INFO: renamed from: d */
    public final fj0 f23965d;

    /* JADX INFO: renamed from: e */
    public final boolean f23966e;

    /* JADX INFO: renamed from: f */
    public final String f23967f;

    /* JADX INFO: renamed from: g */
    public final boolean f23968g;

    static {
        ej0 ej0Var = fj0.Companion;
    }

    public /* synthetic */ nk0(t07 t07Var, long j, oj0 oj0Var, int i) {
        this((i & 1) != 0 ? null : t07Var, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? null : oj0Var, null, false, null, false);
    }

    /* JADX INFO: renamed from: a */
    public static nk0 m7593a(nk0 nk0Var, long j, oj0 oj0Var, fj0 fj0Var, boolean z, String str, boolean z2, int i) {
        long j2 = j;
        t07 t07Var = nk0Var.f23962a;
        if ((i & 2) != 0) {
            j2 = nk0Var.f23963b;
        }
        if ((i & 4) != 0) {
            oj0Var = nk0Var.f23964c;
        }
        if ((i & 8) != 0) {
            fj0Var = nk0Var.f23965d;
        }
        if ((i & 16) != 0) {
            z = nk0Var.f23966e;
        }
        if ((i & 32) != 0) {
            str = nk0Var.f23967f;
        }
        if ((i & 64) != 0) {
            z2 = nk0Var.f23968g;
        }
        boolean z3 = z2;
        nk0Var.getClass();
        String str2 = str;
        boolean z4 = z;
        return new nk0(t07Var, j2, oj0Var, fj0Var, z4, str2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nk0)) {
            return false;
        }
        nk0 nk0Var = (nk0) obj;
        return z14.m12812k(this.f23962a, nk0Var.f23962a) && this.f23963b == nk0Var.f23963b && z14.m12812k(this.f23964c, nk0Var.f23964c) && z14.m12812k(this.f23965d, nk0Var.f23965d) && this.f23966e == nk0Var.f23966e && z14.m12812k(this.f23967f, nk0Var.f23967f) && this.f23968g == nk0Var.f23968g;
    }

    public final int hashCode() {
        t07 t07Var = this.f23962a;
        int iM10161d = tc5.m10161d((t07Var == null ? 0 : t07Var.hashCode()) * 31, 31, this.f23963b);
        oj0 oj0Var = this.f23964c;
        int iHashCode = (iM10161d + (oj0Var == null ? 0 : oj0Var.hashCode())) * 31;
        fj0 fj0Var = this.f23965d;
        int iM11683b = wv8.m11683b((iHashCode + (fj0Var == null ? 0 : fj0Var.hashCode())) * 31, 31, this.f23966e);
        String str = this.f23967f;
        return Boolean.hashCode(this.f23968g) + ((iM11683b + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "BadgeAwardState(identity=" + this.f23962a + ", requestId=" + this.f23963b + ", award=" + this.f23964c + ", manifest=" + this.f23965d + ", isLoading=" + this.f23966e + ", error=" + this.f23967f + ", isModelUnavailable=" + this.f23968g + ")";
    }

    public nk0(t07 t07Var, long j, oj0 oj0Var, fj0 fj0Var, boolean z, String str, boolean z2) {
        this.f23962a = t07Var;
        this.f23963b = j;
        this.f23964c = oj0Var;
        this.f23965d = fj0Var;
        this.f23966e = z;
        this.f23967f = str;
        this.f23968g = z2;
    }
}
