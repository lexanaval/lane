package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m79 {

    /* JADX INFO: renamed from: a */
    public final C0699st f20992a;

    /* JADX INFO: renamed from: b */
    public final wq5 f20993b;

    public m79(C0699st c0699st, wq5 wq5Var) {
        this.f20992a = c0699st;
        this.f20993b = wq5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m79)) {
            return false;
        }
        m79 m79Var = (m79) obj;
        return z14.m12812k(this.f20992a, m79Var.f20992a) && this.f20993b.equals(m79Var.f20993b);
    }

    public final int hashCode() {
        return this.f20993b.hashCode() + (this.f20992a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f20992a) + ", offsetMapping=" + this.f20993b + ")";
    }
}
