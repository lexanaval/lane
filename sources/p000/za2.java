package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class za2 {

    /* JADX INFO: renamed from: a */
    public final boolean f43064a;

    /* JADX INFO: renamed from: b */
    public final String f43065b;

    /* JADX INFO: renamed from: c */
    public final String f43066c;

    public za2(String str, String str2, boolean z) {
        this.f43064a = z;
        this.f43065b = str;
        this.f43066c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za2)) {
            return false;
        }
        za2 za2Var = (za2) obj;
        return this.f43064a == za2Var.f43064a && z14.m12812k(this.f43065b, za2Var.f43065b) && z14.m12812k(this.f43066c, za2Var.f43066c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f43064a) * 31;
        String str = this.f43065b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f43066c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DownloadPaywallUiState(isLoadingPrice=");
        sb.append(this.f43064a);
        sb.append(", priceText=");
        sb.append(this.f43065b);
        sb.append(", errorMessage=");
        return ov6.m8187o(sb, this.f43066c, ")");
    }
}
