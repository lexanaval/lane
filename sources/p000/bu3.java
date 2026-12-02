package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bu3 {

    /* JADX INFO: renamed from: a */
    public final long f3243a;

    /* JADX INFO: renamed from: b */
    public final List f3244b;

    /* JADX INFO: renamed from: c */
    public final String f3245c;

    /* JADX INFO: renamed from: d */
    public final String f3246d;

    /* JADX INFO: renamed from: e */
    public final boolean f3247e;

    /* JADX INFO: renamed from: f */
    public final boolean f3248f;

    /* JADX INFO: renamed from: g */
    public final String f3249g;

    public bu3(long j, List list, String str, String str2, boolean z, boolean z2, String str3) {
        this.f3243a = j;
        this.f3244b = list;
        this.f3245c = str;
        this.f3246d = str2;
        this.f3247e = z;
        this.f3248f = z2;
        this.f3249g = str3;
    }

    /* JADX INFO: renamed from: a */
    public static bu3 m1320a(bu3 bu3Var, String str, String str2, boolean z, boolean z2, String str3, int i) {
        long j = bu3Var.f3243a;
        bu3Var.getClass();
        List list = bu3Var.f3244b;
        if ((i & 8) != 0) {
            str = bu3Var.f3245c;
        }
        String str4 = str;
        if ((i & 16) != 0) {
            str2 = bu3Var.f3246d;
        }
        String str5 = str2;
        if ((i & 32) != 0) {
            z = bu3Var.f3247e;
        }
        boolean z3 = z;
        if ((i & 64) != 0) {
            z2 = bu3Var.f3248f;
        }
        bu3Var.getClass();
        bu3Var.getClass();
        return new bu3(j, list, str4, str5, z3, z2, str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bu3)) {
            return false;
        }
        bu3 bu3Var = (bu3) obj;
        return this.f3243a == bu3Var.f3243a && this.f3244b.equals(bu3Var.f3244b) && z14.m12812k(this.f3245c, bu3Var.f3245c) && z14.m12812k(this.f3246d, bu3Var.f3246d) && this.f3247e == bu3Var.f3247e && this.f3248f == bu3Var.f3248f && z14.m12812k(this.f3249g, bu3Var.f3249g);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(((Long.hashCode(this.f3243a) * 31) + 15) * 31, 31, this.f3244b);
        String str = this.f3245c;
        int iHashCode = (iM11682a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f3246d;
        int iHashCode2 = (((Boolean.hashCode(this.f3248f) + wv8.m11683b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f3247e)) * 31) + 1237) * 31;
        String str3 = this.f3249g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImportPaywallUiState(totalTracks=");
        sb.append(this.f3243a);
        sb.append(", freeTrackLimit=15, coverUrls=");
        sb.append(this.f3244b);
        ml1.m7235w(sb, ", priceText=", this.f3245c, ", billingPeriodText=", this.f3246d);
        sb.append(", isLoadingPrice=");
        sb.append(this.f3247e);
        sb.append(", isStartingPayment=");
        sb.append(this.f3248f);
        return tc5.m10173p(sb, ", isAwaitingPayment=false, errorMessage=", this.f3249g, ")");
    }
}
