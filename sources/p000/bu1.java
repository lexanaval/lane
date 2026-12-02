package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bu1 {

    /* JADX INFO: renamed from: a */
    public final C0561p3 f3239a;

    /* JADX INFO: renamed from: b */
    public final du1 f3240b;

    static {
        C0524o3 c0524o3 = C0561p3.Companion;
    }

    public bu1(C0561p3 c0561p3, du1 du1Var) {
        c0561p3.getClass();
        this.f3239a = c0561p3;
        this.f3240b = du1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bu1)) {
            return false;
        }
        bu1 bu1Var = (bu1) obj;
        return z14.m12812k(this.f3239a, bu1Var.f3239a) && this.f3240b == bu1Var.f3240b;
    }

    public final int hashCode() {
        return this.f3240b.hashCode() + (this.f3239a.hashCode() * 31);
    }

    public final String toString() {
        return "CurrentUserLoad(account=" + this.f3239a + ", source=" + this.f3240b + ")";
    }
}
