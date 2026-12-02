package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m28 {

    /* JADX INFO: renamed from: a */
    public final l28 f20750a;

    /* JADX INFO: renamed from: b */
    public final l28 f20751b;

    /* JADX INFO: renamed from: c */
    public final boolean f20752c;

    public m28(l28 l28Var, l28 l28Var2, boolean z) {
        this.f20750a = l28Var;
        this.f20751b = l28Var2;
        this.f20752c = z;
    }

    /* JADX INFO: renamed from: a */
    public static m28 m7077a(m28 m28Var, l28 l28Var, l28 l28Var2, boolean z, int i) {
        if ((i & 1) != 0) {
            l28Var = m28Var.f20750a;
        }
        if ((i & 2) != 0) {
            l28Var2 = m28Var.f20751b;
        }
        m28Var.getClass();
        return new m28(l28Var, l28Var2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m28)) {
            return false;
        }
        m28 m28Var = (m28) obj;
        return z14.m12812k(this.f20750a, m28Var.f20750a) && z14.m12812k(this.f20751b, m28Var.f20751b) && this.f20752c == m28Var.f20752c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20752c) + ((this.f20751b.hashCode() + (this.f20750a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selection(start=");
        sb.append(this.f20750a);
        sb.append(", end=");
        sb.append(this.f20751b);
        sb.append(", handlesCrossed=");
        return tc5.m10174q(sb, this.f20752c, ")");
    }
}
