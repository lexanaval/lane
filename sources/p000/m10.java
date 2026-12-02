package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m10 {

    /* JADX INFO: renamed from: a */
    public final fb4 f20659a;

    /* JADX INFO: renamed from: b */
    public final boolean f20660b;

    static {
        eb4 eb4Var = fb4.Companion;
    }

    public m10(fb4 fb4Var, boolean z) {
        fb4Var.getClass();
        this.f20659a = fb4Var;
        this.f20660b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m10)) {
            return false;
        }
        m10 m10Var = (m10) obj;
        return z14.m12812k(this.f20659a, m10Var.f20659a) && this.f20660b == m10Var.f20660b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20660b) + (this.f20659a.hashCode() * 31);
    }

    public final String toString() {
        return "ArtistLoad(artist=" + this.f20659a + ", isOffline=" + this.f20660b + ")";
    }
}
