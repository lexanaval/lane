package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u17 implements i27 {

    /* JADX INFO: renamed from: a */
    public final t07 f34969a;

    /* JADX INFO: renamed from: b */
    public final String f34970b;

    public u17(t07 t07Var, String str) {
        this.f34969a = t07Var;
        this.f34970b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u17)) {
            return false;
        }
        u17 u17Var = (u17) obj;
        return z14.m12812k(this.f34969a, u17Var.f34969a) && z14.m12812k(this.f34970b, u17Var.f34970b);
    }

    public final int hashCode() {
        t07 t07Var = this.f34969a;
        int iHashCode = (t07Var == null ? 0 : t07Var.hashCode()) * 31;
        String str = this.f34970b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "AccessToken(identity=" + this.f34969a + ", value=" + this.f34970b + ")";
    }
}
