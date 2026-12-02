package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hd6 {

    /* JADX INFO: renamed from: a */
    public final byte f12574a;

    /* JADX INFO: renamed from: b */
    public final byte f12575b;

    /* JADX INFO: renamed from: c */
    public final String f12576c;

    /* JADX INFO: renamed from: d */
    public final boolean f12577d;

    /* JADX INFO: renamed from: e */
    public final boolean f12578e;

    /* JADX INFO: renamed from: f */
    public final String f12579f;

    /* JADX INFO: renamed from: g */
    public final e19 f12580g;

    /* JADX WARN: Multi-variable type inference failed */
    public hd6(int i, int i2, String str, boolean z, boolean z2, String str2, e19 e19Var) {
        this.f12574a = i;
        this.f12575b = i2;
        this.f12576c = str;
        this.f12577d = z;
        this.f12578e = z2;
        this.f12579f = str2;
        this.f12580g = e19Var;
    }

    /* JADX INFO: renamed from: a */
    public static hd6 m4475a(hd6 hd6Var, String str, boolean z, boolean z2, String str2, int i) {
        byte b = hd6Var.f12574a;
        byte b2 = hd6Var.f12575b;
        if ((i & 4) != 0) {
            str = hd6Var.f12576c;
        }
        String str3 = str;
        if ((i & 8) != 0) {
            z = hd6Var.f12577d;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = hd6Var.f12578e;
        }
        return new hd6(b, b2, str3, z3, z2, str2, hd6Var.f12580g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hd6)) {
            return false;
        }
        hd6 hd6Var = (hd6) obj;
        return this.f12574a == hd6Var.f12574a && this.f12575b == hd6Var.f12575b && z14.m12812k(this.f12576c, hd6Var.f12576c) && this.f12577d == hd6Var.f12577d && this.f12578e == hd6Var.f12578e && z14.m12812k(this.f12579f, hd6Var.f12579f) && this.f12580g == hd6Var.f12580g;
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f12575b, Integer.hashCode(this.f12574a) * 31, 31);
        String str = this.f12576c;
        int iHashCode = (((Boolean.hashCode(this.f12578e) + wv8.m11683b((iM10160c + (str == null ? 0 : str.hashCode())) * 31, 31, this.f12577d)) * 31) + 1237) * 31;
        String str2 = this.f12579f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        e19 e19Var = this.f12580g;
        return iHashCode2 + (e19Var != null ? e19Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM10178u = tc5.m10178u("PlayerEffectsPaywallUiState(used=", this.f12574a, ", dailyLimit=", this.f12575b, ", priceText=");
        tc5.m10183z(sbM10178u, this.f12576c, ", isLoadingPrice=", this.f12577d, ", isStartingPayment=");
        tc5.m10156A(sbM10178u, this.f12578e, ", isAwaitingPayment=false, errorMessage=", this.f12579f, ", effect=");
        sbM10178u.append(this.f12580g);
        sbM10178u.append(")");
        return sbM10178u.toString();
    }

    public /* synthetic */ hd6(e19 e19Var) {
        this(3, 3, null, true, false, null, e19Var);
    }
}
