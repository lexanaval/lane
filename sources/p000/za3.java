package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class za3 {

    /* JADX INFO: renamed from: a */
    public final ua3 f43067a;

    /* JADX INFO: renamed from: b */
    public final String f43068b;

    /* JADX INFO: renamed from: c */
    public final boolean f43069c;

    /* JADX INFO: renamed from: d */
    public final String f43070d;

    public za3(ua3 ua3Var, String str, boolean z, String str2) {
        ua3Var.getClass();
        this.f43067a = ua3Var;
        this.f43068b = str;
        this.f43069c = z;
        this.f43070d = str2;
    }

    /* JADX INFO: renamed from: a */
    public static za3 m12905a(za3 za3Var, ua3 ua3Var, String str, boolean z, String str2, int i) {
        if ((i & 1) != 0) {
            ua3Var = za3Var.f43067a;
        }
        if ((i & 2) != 0) {
            str = za3Var.f43068b;
        }
        if ((i & 4) != 0) {
            z = za3Var.f43069c;
        }
        if ((i & 8) != 0) {
            str2 = za3Var.f43070d;
        }
        ua3Var.getClass();
        return new za3(ua3Var, str, z, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za3)) {
            return false;
        }
        za3 za3Var = (za3) obj;
        return z14.m12812k(this.f43067a, za3Var.f43067a) && z14.m12812k(this.f43068b, za3Var.f43068b) && this.f43069c == za3Var.f43069c && z14.m12812k(this.f43070d, za3Var.f43070d);
    }

    public final int hashCode() {
        int iHashCode = this.f43067a.hashCode() * 31;
        String str = this.f43068b;
        int iM11683b = wv8.m11683b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f43069c);
        String str2 = this.f43070d;
        return iM11683b + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "GifPaywallUiState(request=" + this.f43067a + ", priceText=" + this.f43068b + ", isLoadingPrice=" + this.f43069c + ", errorMessage=" + this.f43070d + ")";
    }
}
