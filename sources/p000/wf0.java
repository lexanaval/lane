package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wf0 extends ok5 {

    /* JADX INFO: renamed from: a */
    public final nk5 f38626a;

    /* JADX INFO: renamed from: b */
    public final mk5 f38627b;

    public wf0(nk5 nk5Var, mk5 mk5Var) {
        this.f38626a = nk5Var;
        this.f38627b = mk5Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ok5) {
            ok5 ok5Var = (ok5) obj;
            nk5 nk5Var = this.f38626a;
            if (nk5Var != null ? nk5Var.equals(((wf0) ok5Var).f38626a) : ((wf0) ok5Var).f38626a == null) {
                mk5 mk5Var = this.f38627b;
                wf0 wf0Var = (wf0) ok5Var;
                if (mk5Var != null ? mk5Var.equals(wf0Var.f38627b) : wf0Var.f38627b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        nk5 nk5Var = this.f38626a;
        int iHashCode = ((nk5Var == null ? 0 : nk5Var.hashCode()) ^ 1000003) * 1000003;
        mk5 mk5Var = this.f38627b;
        return iHashCode ^ (mk5Var != null ? mk5Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f38626a + ", mobileSubtype=" + this.f38627b + "}";
    }
}
