package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fq4 {

    /* JADX INFO: renamed from: c */
    public static final byte f9801c = eq4.f8197g;

    /* JADX INFO: renamed from: a */
    public final eq4 f9802a;

    /* JADX INFO: renamed from: b */
    public final String f9803b;

    public fq4(eq4 eq4Var, String str) {
        this.f9802a = eq4Var;
        this.f9803b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fq4)) {
            return false;
        }
        fq4 fq4Var = (fq4) obj;
        return this.f9802a.equals(fq4Var.f9802a) && this.f9803b.equals(fq4Var.f9803b);
    }

    public final int hashCode() {
        return this.f9803b.hashCode() + (this.f9802a.hashCode() * 31);
    }

    public final String toString() {
        return "ListeningHistoryMoment(entry=" + this.f9802a + ", time=" + this.f9803b + ")";
    }
}
