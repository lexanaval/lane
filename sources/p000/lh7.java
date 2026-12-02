package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lh7 {

    /* JADX INFO: renamed from: a */
    public final kh7 f19769a;

    /* JADX INFO: renamed from: b */
    public final nh7 f19770b;

    /* JADX INFO: renamed from: c */
    public final boolean f19771c;

    /* JADX INFO: renamed from: d */
    public final String f19772d;

    /* JADX INFO: renamed from: e */
    public final boolean f19773e;

    /* JADX INFO: renamed from: f */
    public final boolean f19774f;

    public /* synthetic */ lh7(kh7 kh7Var, nh7 nh7Var, boolean z, int i) {
        this((i & 1) != 0 ? null : kh7Var, (i & 2) != 0 ? null : nh7Var, false, null, false, (i & 32) != 0 ? false : z);
    }

    /* JADX INFO: renamed from: a */
    public static lh7 m6822a(lh7 lh7Var, nh7 nh7Var, boolean z, String str, boolean z2, boolean z3, int i) {
        nh7 nh7Var2 = nh7Var;
        kh7 kh7Var = lh7Var.f19769a;
        if ((i & 2) != 0) {
            nh7Var2 = lh7Var.f19770b;
        }
        if ((i & 4) != 0) {
            z = lh7Var.f19771c;
        }
        if ((i & 8) != 0) {
            str = lh7Var.f19772d;
        }
        if ((i & 16) != 0) {
            z2 = lh7Var.f19773e;
        }
        if ((i & 32) != 0) {
            z3 = lh7Var.f19774f;
        }
        boolean z4 = z3;
        lh7Var.getClass();
        boolean z5 = z2;
        String str2 = str;
        return new lh7(kh7Var, nh7Var2, z, str2, z5, z4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lh7)) {
            return false;
        }
        lh7 lh7Var = (lh7) obj;
        return z14.m12812k(this.f19769a, lh7Var.f19769a) && this.f19770b == lh7Var.f19770b && this.f19771c == lh7Var.f19771c && z14.m12812k(this.f19772d, lh7Var.f19772d) && this.f19773e == lh7Var.f19773e && this.f19774f == lh7Var.f19774f;
    }

    public final int hashCode() {
        kh7 kh7Var = this.f19769a;
        int iHashCode = (kh7Var == null ? 0 : kh7Var.hashCode()) * 31;
        nh7 nh7Var = this.f19770b;
        int iM11683b = wv8.m11683b((iHashCode + (nh7Var == null ? 0 : nh7Var.hashCode())) * 31, 31, this.f19771c);
        String str = this.f19772d;
        return Boolean.hashCode(this.f19774f) + wv8.m11683b((iM11683b + (str != null ? str.hashCode() : 0)) * 31, 31, this.f19773e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecommendationFeedbackUiState(target=");
        sb.append(this.f19769a);
        sb.append(", value=");
        sb.append(this.f19770b);
        sb.append(", isSaving=");
        tc5.m10156A(sb, this.f19771c, ", error=", this.f19772d, ", savedSuccessfully=");
        sb.append(this.f19773e);
        sb.append(", canReset=");
        sb.append(this.f19774f);
        sb.append(")");
        return sb.toString();
    }

    public lh7(kh7 kh7Var, nh7 nh7Var, boolean z, String str, boolean z2, boolean z3) {
        this.f19769a = kh7Var;
        this.f19770b = nh7Var;
        this.f19771c = z;
        this.f19772d = str;
        this.f19773e = z2;
        this.f19774f = z3;
    }
}
