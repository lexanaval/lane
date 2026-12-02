package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m69 {

    /* JADX INFO: renamed from: a */
    public final l69 f20946a;

    /* JADX INFO: renamed from: b */
    public final long f20947b;

    public m69(l69 l69Var, long j) {
        l69Var.getClass();
        this.f20946a = l69Var;
        this.f20947b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m69)) {
            return false;
        }
        m69 m69Var = (m69) obj;
        return z14.m12812k(this.f20946a, m69Var.f20946a) && this.f20947b == m69Var.f20947b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f20947b) + (this.f20946a.hashCode() * 31);
    }

    public final String toString() {
        return "Entry(stats=" + this.f20946a + ", fetchedAtSeconds=" + this.f20947b + ")";
    }
}
