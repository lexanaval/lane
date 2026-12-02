package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xk4 {

    /* JADX INFO: renamed from: a */
    public final um4 f40513a;

    /* JADX INFO: renamed from: b */
    public final String f40514b;

    public /* synthetic */ xk4(um4 um4Var, String str, int i) {
        this((i & 1) != 0 ? null : um4Var, (i & 2) != 0 ? null : str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xk4)) {
            return false;
        }
        xk4 xk4Var = (xk4) obj;
        return z14.m12812k(this.f40513a, xk4Var.f40513a) && z14.m12812k(this.f40514b, xk4Var.f40514b);
    }

    public final int hashCode() {
        um4 um4Var = this.f40513a;
        int iHashCode = (um4Var == null ? 0 : um4Var.hashCode()) * 31;
        String str = this.f40514b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "LibraryMutationState(busyItem=" + this.f40513a + ", errorMessage=" + this.f40514b + ")";
    }

    public xk4(um4 um4Var, String str) {
        this.f40513a = um4Var;
        this.f40514b = str;
    }
}
