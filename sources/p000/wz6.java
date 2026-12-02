package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wz6 {

    /* JADX INFO: renamed from: a */
    public final boolean f39478a;

    /* JADX INFO: renamed from: b */
    public final xe9 f39479b;

    /* JADX INFO: renamed from: c */
    public final qz6 f39480c;

    /* JADX INFO: renamed from: d */
    public final boolean f39481d;

    /* JADX INFO: renamed from: e */
    public final String f39482e;

    public wz6(boolean z, xe9 xe9Var, qz6 qz6Var, boolean z2, String str) {
        this.f39478a = z;
        this.f39479b = xe9Var;
        this.f39480c = qz6Var;
        this.f39481d = z2;
        this.f39482e = str;
    }

    /* JADX INFO: renamed from: a */
    public static wz6 m11730a(wz6 wz6Var, boolean z, xe9 xe9Var, qz6 qz6Var, boolean z2, String str, int i) {
        if ((i & 1) != 0) {
            z = wz6Var.f39478a;
        }
        boolean z3 = z;
        if ((i & 2) != 0) {
            xe9Var = wz6Var.f39479b;
        }
        xe9 xe9Var2 = xe9Var;
        if ((i & 4) != 0) {
            qz6Var = wz6Var.f39480c;
        }
        qz6 qz6Var2 = qz6Var;
        if ((i & 8) != 0) {
            z2 = wz6Var.f39481d;
        }
        wz6Var.getClass();
        qz6Var2.getClass();
        return new wz6(z3, xe9Var2, qz6Var2, z2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wz6)) {
            return false;
        }
        wz6 wz6Var = (wz6) obj;
        return this.f39478a == wz6Var.f39478a && z14.m12812k(this.f39479b, wz6Var.f39479b) && this.f39480c == wz6Var.f39480c && this.f39481d == wz6Var.f39481d && z14.m12812k(this.f39482e, wz6Var.f39482e);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f39478a) * 31;
        xe9 xe9Var = this.f39479b;
        int iM11683b = wv8.m11683b((this.f39480c.hashCode() + ((iHashCode + (xe9Var == null ? 0 : xe9Var.hashCode())) * 31)) * 31, 31, this.f39481d);
        String str = this.f39482e;
        return iM11683b + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PremiumPlansUiState(loading=");
        sb.append(this.f39478a);
        sb.append(", pricing=");
        sb.append(this.f39479b);
        sb.append(", selectedPlan=");
        sb.append(this.f39480c);
        sb.append(", creating=");
        sb.append(this.f39481d);
        sb.append(", error=");
        return ov6.m8187o(sb, this.f39482e, ")");
    }

    public /* synthetic */ wz6() {
        this(true, null, qz6.f29609l, false, null);
    }
}
