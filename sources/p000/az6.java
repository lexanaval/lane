package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class az6 {

    /* JADX INFO: renamed from: a */
    public final jz6 f1879a;

    /* JADX INFO: renamed from: b */
    public final String f1880b;

    /* JADX INFO: renamed from: c */
    public final wz6 f1881c;

    /* JADX INFO: renamed from: d */
    public final long f1882d;

    public /* synthetic */ az6(jz6 jz6Var, long j, int i) {
        this((i & 1) != 0 ? null : jz6Var, "", new wz6(), (i & 8) != 0 ? 0L : j);
    }

    /* JADX INFO: renamed from: a */
    public static az6 m718a(az6 az6Var, jz6 jz6Var, String str, wz6 wz6Var, int i) {
        if ((i & 1) != 0) {
            jz6Var = az6Var.f1879a;
        }
        jz6 jz6Var2 = jz6Var;
        if ((i & 2) != 0) {
            str = az6Var.f1880b;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            wz6Var = az6Var.f1881c;
        }
        wz6 wz6Var2 = wz6Var;
        long j = az6Var.f1882d;
        az6Var.getClass();
        str2.getClass();
        wz6Var2.getClass();
        return new az6(jz6Var2, str2, wz6Var2, j);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m719b() {
        if (this.f1879a == null) {
            return false;
        }
        wz6 wz6Var = this.f1881c;
        return (wz6Var.f39478a || wz6Var.f39481d || !wz6Var.f39480c.m9040a(wz6Var.f39479b)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof az6)) {
            return false;
        }
        az6 az6Var = (az6) obj;
        return z14.m12812k(this.f1879a, az6Var.f1879a) && z14.m12812k(this.f1880b, az6Var.f1880b) && z14.m12812k(this.f1881c, az6Var.f1881c) && this.f1882d == az6Var.f1882d;
    }

    public final int hashCode() {
        jz6 jz6Var = this.f1879a;
        return Long.hashCode(this.f1882d) + ((this.f1881c.hashCode() + wv8.m11684c((jz6Var == null ? 0 : jz6Var.hashCode()) * 31, this.f1880b, 31)) * 31);
    }

    public final String toString() {
        return "PremiumGiftPurchaseUiState(recipient=" + this.f1879a + ", message=" + this.f1880b + ", checkout=" + this.f1881c + ", draftRevision=" + this.f1882d + ")";
    }

    public az6(jz6 jz6Var, String str, wz6 wz6Var, long j) {
        this.f1879a = jz6Var;
        this.f1880b = str;
        this.f1881c = wz6Var;
        this.f1882d = j;
    }
}
