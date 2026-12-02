package p000;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sn8 {

    /* JADX INFO: renamed from: a */
    public final ex6 f32606a;

    /* JADX INFO: renamed from: b */
    public final String f32607b;

    /* JADX INFO: renamed from: c */
    public final qz6 f32608c;

    /* JADX INFO: renamed from: d */
    public final xe9 f32609d;

    /* JADX INFO: renamed from: e */
    public final boolean f32610e;

    /* JADX INFO: renamed from: f */
    public final String f32611f;

    /* JADX INFO: renamed from: g */
    public final boolean f32612g;

    /* JADX INFO: renamed from: h */
    public final String f32613h;

    /* JADX INFO: renamed from: i */
    public final boolean f32614i;

    /* JADX INFO: renamed from: j */
    public final boolean f32615j;

    /* JADX INFO: renamed from: k */
    public final boolean f32616k;

    /* JADX INFO: renamed from: l */
    public final LinkedHashSet f32617l;

    /* JADX INFO: renamed from: m */
    public final boolean f32618m;

    /* JADX INFO: renamed from: n */
    public final boolean f32619n;

    /* JADX INFO: renamed from: o */
    public final String f32620o;

    /* JADX INFO: renamed from: p */
    public final boolean f32621p;

    /* JADX INFO: renamed from: q */
    public final long f32622q;

    public sn8(ex6 ex6Var, String str, qz6 qz6Var, xe9 xe9Var, boolean z, String str2, boolean z2, String str3, boolean z3, boolean z4, boolean z5, LinkedHashSet linkedHashSet, boolean z6, boolean z7, String str4, boolean z8, long j) {
        this.f32606a = ex6Var;
        this.f32607b = str;
        this.f32608c = qz6Var;
        this.f32609d = xe9Var;
        this.f32610e = z;
        this.f32611f = str2;
        this.f32612g = z2;
        this.f32613h = str3;
        this.f32614i = z3;
        this.f32615j = z4;
        this.f32616k = z5;
        this.f32617l = linkedHashSet;
        this.f32618m = z6;
        this.f32619n = z7;
        this.f32620o = str4;
        this.f32621p = z8;
        this.f32622q = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sn8)) {
            return false;
        }
        sn8 sn8Var = (sn8) obj;
        return this.f32606a == sn8Var.f32606a && z14.m12812k(this.f32607b, sn8Var.f32607b) && this.f32608c == sn8Var.f32608c && z14.m12812k(this.f32609d, sn8Var.f32609d) && this.f32610e == sn8Var.f32610e && z14.m12812k(this.f32611f, sn8Var.f32611f) && this.f32612g == sn8Var.f32612g && z14.m12812k(this.f32613h, sn8Var.f32613h) && this.f32614i == sn8Var.f32614i && this.f32615j == sn8Var.f32615j && this.f32616k == sn8Var.f32616k && this.f32617l.equals(sn8Var.f32617l) && this.f32618m == sn8Var.f32618m && this.f32619n == sn8Var.f32619n && z14.m12812k(this.f32620o, sn8Var.f32620o) && this.f32621p == sn8Var.f32621p && this.f32622q == sn8Var.f32622q;
    }

    public final int hashCode() {
        ex6 ex6Var = this.f32606a;
        int iHashCode = (ex6Var == null ? 0 : ex6Var.hashCode()) * 31;
        String str = this.f32607b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        qz6 qz6Var = this.f32608c;
        int iHashCode3 = (iHashCode2 + (qz6Var == null ? 0 : qz6Var.hashCode())) * 31;
        xe9 xe9Var = this.f32609d;
        int iM11683b = wv8.m11683b((iHashCode3 + (xe9Var == null ? 0 : xe9Var.hashCode())) * 31, 31, this.f32610e);
        String str2 = this.f32611f;
        int iM11683b2 = wv8.m11683b((iM11683b + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f32612g);
        String str3 = this.f32613h;
        int iM11683b3 = wv8.m11683b(wv8.m11683b((this.f32617l.hashCode() + wv8.m11683b(wv8.m11683b(wv8.m11683b((iM11683b2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f32614i), 31, this.f32615j), 31, this.f32616k)) * 31, 31, this.f32618m), 31, this.f32619n);
        String str4 = this.f32620o;
        return Long.hashCode(this.f32622q) + wv8.m11683b((iM11683b3 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.f32621p);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubscriptionUiState(tier=");
        sb.append(this.f32606a);
        sb.append(", expiryLabel=");
        sb.append(this.f32607b);
        sb.append(", currentPlan=");
        sb.append(this.f32608c);
        sb.append(", pricing=");
        sb.append(this.f32609d);
        sb.append(", loadingPricing=");
        tc5.m10156A(sb, this.f32610e, ", pricingError=", this.f32611f, ", isCheckingOut=");
        tc5.m10156A(sb, this.f32612g, ", checkoutError=", this.f32613h, ", canRenew=");
        tc5.m10157B(sb, this.f32614i, ", canChangePlan=", this.f32615j, ", canBuyLifetime=");
        sb.append(this.f32616k);
        sb.append(", changePlans=");
        sb.append(this.f32617l);
        sb.append(", autoRenewalDisabled=");
        tc5.m10157B(sb, this.f32618m, ", isCancelling=", this.f32619n, ", cancelError=");
        tc5.m10183z(sb, this.f32620o, ", accountError=", this.f32621p, ", checkoutCompleted=");
        return ml1.m7223k(this.f32622q, ")", sb);
    }
}
