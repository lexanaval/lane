package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n79 {

    /* JADX INFO: renamed from: a */
    public final vs8 f23404a;

    /* JADX INFO: renamed from: b */
    public final y04 f23405b;

    public n79(vs8 vs8Var, y04 y04Var) {
        this.f23404a = vs8Var;
        this.f23405b = y04Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n79) {
            n79 n79Var = (n79) obj;
            return this.f23404a.equals(n79Var.f23404a) && this.f23405b == n79Var.f23405b;
        }
        return false;
    }

    public final int hashCode() {
        return this.f23405b.hashCode() + (this.f23404a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f23404a) + ", offsetMapping=" + this.f23405b + ")";
    }
}
