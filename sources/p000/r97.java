package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r97 implements v97 {

    /* JADX INFO: renamed from: a */
    public final m77 f30182a;

    /* JADX INFO: renamed from: b */
    public final boolean f30183b;

    /* JADX INFO: renamed from: c */
    public final v27 f30184c;

    /* JADX INFO: renamed from: d */
    public final boolean f30185d;

    /* JADX INFO: renamed from: e */
    public final uk5 f30186e;

    static {
        i39 i39Var = j39.Companion;
    }

    public r97(m77 m77Var, boolean z, v27 v27Var, boolean z2, uk5 uk5Var) {
        m77Var.getClass();
        this.f30182a = m77Var;
        this.f30183b = z;
        this.f30184c = v27Var;
        this.f30185d = z2;
        this.f30186e = uk5Var;
    }

    /* JADX INFO: renamed from: a */
    public static r97 m9215a(r97 r97Var, m77 m77Var, boolean z, v27 v27Var, boolean z2, uk5 uk5Var, int i) {
        if ((i & 1) != 0) {
            m77Var = r97Var.f30182a;
        }
        m77 m77Var2 = m77Var;
        if ((i & 2) != 0) {
            z = r97Var.f30183b;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            v27Var = r97Var.f30184c;
        }
        v27 v27Var2 = v27Var;
        if ((i & 8) != 0) {
            z2 = r97Var.f30185d;
        }
        boolean z4 = z2;
        if ((i & 16) != 0) {
            uk5Var = r97Var.f30186e;
        }
        r97Var.getClass();
        m77Var2.getClass();
        return new r97(m77Var2, z3, v27Var2, z4, uk5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r97)) {
            return false;
        }
        r97 r97Var = (r97) obj;
        return z14.m12812k(this.f30182a, r97Var.f30182a) && this.f30183b == r97Var.f30183b && z14.m12812k(this.f30184c, r97Var.f30184c) && this.f30185d == r97Var.f30185d && z14.m12812k(this.f30186e, r97Var.f30186e);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(this.f30182a.hashCode() * 31, 31, this.f30183b);
        v27 v27Var = this.f30184c;
        int iM11683b2 = wv8.m11683b((iM11683b + (v27Var == null ? 0 : v27Var.hashCode())) * 31, 31, this.f30185d);
        uk5 uk5Var = this.f30186e;
        return iM11683b2 + (uk5Var != null ? uk5Var.hashCode() : 0);
    }

    public final String toString() {
        return "Ready(profile=" + this.f30182a + ", isOffline=" + this.f30183b + ", presence=" + this.f30184c + ", followInProgress=" + this.f30185d + ", followError=" + this.f30186e + ")";
    }
}
