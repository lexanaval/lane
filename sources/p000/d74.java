package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d74 {

    /* JADX INFO: renamed from: c */
    public static final d74 f5629c = new d74(null, null);

    /* JADX INFO: renamed from: a */
    public final f74 f5630a;

    /* JADX INFO: renamed from: b */
    public final r99 f5631b;

    public d74(f74 f74Var, r99 r99Var) {
        String str;
        this.f5630a = f74Var;
        this.f5631b = r99Var;
        if ((f74Var == null) == (r99Var == null)) {
            return;
        }
        if (f74Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + f74Var + " requires type to be specified.";
        }
        fr2.m3611j(str);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d74)) {
            return false;
        }
        d74 d74Var = (d74) obj;
        return this.f5630a == d74Var.f5630a && z14.m12812k(this.f5631b, d74Var.f5631b);
    }

    public final int hashCode() {
        f74 f74Var = this.f5630a;
        int iHashCode = (f74Var == null ? 0 : f74Var.hashCode()) * 31;
        r99 r99Var = this.f5631b;
        return iHashCode + (r99Var != null ? r99Var.hashCode() : 0);
    }

    public final String toString() {
        f74 f74Var = this.f5630a;
        int i = f74Var == null ? -1 : c74.f3809a[f74Var.ordinal()];
        if (i == -1) {
            return "*";
        }
        r99 r99Var = this.f5631b;
        if (i == 1) {
            return String.valueOf(r99Var);
        }
        if (i == 2) {
            return "in " + r99Var;
        }
        if (i != 3) {
            fr2.m3615n();
            return null;
        }
        return "out " + r99Var;
    }
}
