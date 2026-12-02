package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xt3 {

    /* JADX INFO: renamed from: a */
    public final boolean f40872a;

    /* JADX INFO: renamed from: b */
    public final bu3 f40873b;

    /* JADX INFO: renamed from: c */
    public final String f40874c;

    public /* synthetic */ xt3(bu3 bu3Var, String str, int i) {
        this((i & 1) == 0, (i & 2) != 0 ? null : bu3Var, (i & 4) != 0 ? null : str);
    }

    /* JADX INFO: renamed from: a */
    public static xt3 m12316a(xt3 xt3Var, bu3 bu3Var) {
        boolean z = xt3Var.f40872a;
        String str = xt3Var.f40874c;
        xt3Var.getClass();
        return new xt3(z, bu3Var, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xt3)) {
            return false;
        }
        xt3 xt3Var = (xt3) obj;
        return this.f40872a == xt3Var.f40872a && z14.m12812k(this.f40873b, xt3Var.f40873b) && z14.m12812k(this.f40874c, xt3Var.f40874c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f40872a) * 31;
        bu3 bu3Var = this.f40873b;
        int iHashCode2 = (iHashCode + (bu3Var == null ? 0 : bu3Var.hashCode())) * 31;
        String str = this.f40874c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImportPaywallFlowState(isCheckingAccess=");
        sb.append(this.f40872a);
        sb.append(", paywall=");
        sb.append(this.f40873b);
        sb.append(", accessErrorMessage=");
        return ov6.m8187o(sb, this.f40874c, ")");
    }

    public xt3(boolean z, bu3 bu3Var, String str) {
        this.f40872a = z;
        this.f40873b = bu3Var;
        this.f40874c = str;
    }
}
