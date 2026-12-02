package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class h07 {
    public static final g07 Companion = new g07();

    /* JADX INFO: renamed from: g */
    public static final kf4[] f11993g = {null, null, null, null, null, o99.m7840K(hj4.f12910j, new ct6((byte) 12))};

    /* JADX INFO: renamed from: a */
    public final long f11994a;

    /* JADX INFO: renamed from: b */
    public final String f11995b;

    /* JADX INFO: renamed from: c */
    public final String f11996c;

    /* JADX INFO: renamed from: d */
    public final boolean f11997d;

    /* JADX INFO: renamed from: e */
    public final boolean f11998e;

    /* JADX INFO: renamed from: f */
    public final List f11999f;

    public /* synthetic */ h07(int i, long j, String str, String str2, boolean z, boolean z2, List list) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, f07.f8669a.mo24e());
            throw null;
        }
        this.f11994a = j;
        if ((i & 2) == 0) {
            this.f11995b = null;
        } else {
            this.f11995b = str;
        }
        if ((i & 4) == 0) {
            this.f11996c = "unknown";
        } else {
            this.f11996c = str2;
        }
        if ((i & 8) == 0) {
            this.f11997d = false;
        } else {
            this.f11997d = z;
        }
        if ((i & 16) == 0) {
            this.f11998e = false;
        } else {
            this.f11998e = z2;
        }
        if ((i & 32) == 0) {
            this.f11999f = wn2.f38991i;
        } else {
            this.f11999f = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h07)) {
            return false;
        }
        h07 h07Var = (h07) obj;
        return this.f11994a == h07Var.f11994a && z14.m12812k(this.f11995b, h07Var.f11995b) && z14.m12812k(this.f11996c, h07Var.f11996c) && this.f11997d == h07Var.f11997d && this.f11998e == h07Var.f11998e && z14.m12812k(this.f11999f, h07Var.f11999f);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f11994a) * 31;
        String str = this.f11995b;
        return this.f11999f.hashCode() + wv8.m11683b(wv8.m11683b(wv8.m11684c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, this.f11996c, 31), 31, this.f11997d), 31, this.f11998e);
    }

    public final String toString() {
        return "PremiumSubscriptionDetails(revision=" + this.f11994a + ", plan=" + this.f11995b + ", autoRenewal=" + this.f11996c + ", canCancel=" + this.f11997d + ", canRenew=" + this.f11998e + ", changePlans=" + this.f11999f + ")";
    }
}
