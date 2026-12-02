package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ef9 {

    /* JADX INFO: renamed from: a */
    public final df9 f7630a;

    /* JADX INFO: renamed from: b */
    public final ff9 f7631b;

    static {
        cf9 cf9Var = df9.Companion;
    }

    public ef9(df9 df9Var, ff9 ff9Var) {
        df9Var.getClass();
        this.f7630a = df9Var;
        this.f7631b = ff9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef9)) {
            return false;
        }
        ef9 ef9Var = (ef9) obj;
        return z14.m12812k(this.f7630a, ef9Var.f7630a) && this.f7631b == ef9Var.f7631b;
    }

    public final int hashCode() {
        return this.f7631b.hashCode() + (this.f7630a.hashCode() * 31);
    }

    public final String toString() {
        return "UserProfileLoad(profile=" + this.f7630a + ", source=" + this.f7631b + ")";
    }
}
