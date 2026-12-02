package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wv6 {

    /* JADX INFO: renamed from: a */
    public final uw6 f39344a;

    /* JADX INFO: renamed from: b */
    public final pz6 f39345b;

    /* JADX INFO: renamed from: c */
    public final boolean f39346c;

    /* JADX INFO: renamed from: d */
    public final boolean f39347d;

    /* JADX INFO: renamed from: e */
    public final uk5 f39348e;

    public wv6(uw6 uw6Var, pz6 pz6Var, boolean z, boolean z2, uk5 uk5Var) {
        this.f39344a = uw6Var;
        this.f39345b = pz6Var;
        this.f39346c = z;
        this.f39347d = z2;
        this.f39348e = uk5Var;
    }

    /* JADX INFO: renamed from: a */
    public static wv6 m11681a(wv6 wv6Var, uw6 uw6Var, pz6 pz6Var, boolean z, uk5 uk5Var, int i) {
        if ((i & 1) != 0) {
            uw6Var = wv6Var.f39344a;
        }
        uw6 uw6Var2 = uw6Var;
        if ((i & 2) != 0) {
            pz6Var = wv6Var.f39345b;
        }
        pz6 pz6Var2 = pz6Var;
        if ((i & 4) != 0) {
            z = wv6Var.f39346c;
        }
        boolean z2 = z;
        boolean z3 = (i & 8) != 0 ? wv6Var.f39347d : true;
        if ((i & 16) != 0) {
            uk5Var = wv6Var.f39348e;
        }
        wv6Var.getClass();
        pz6Var2.getClass();
        return new wv6(uw6Var2, pz6Var2, z2, z3, uk5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wv6)) {
            return false;
        }
        wv6 wv6Var = (wv6) obj;
        return z14.m12812k(this.f39344a, wv6Var.f39344a) && this.f39345b == wv6Var.f39345b && this.f39346c == wv6Var.f39346c && this.f39347d == wv6Var.f39347d && z14.m12812k(this.f39348e, wv6Var.f39348e);
    }

    public final int hashCode() {
        uw6 uw6Var = this.f39344a;
        int iM11683b = wv8.m11683b(wv8.m11683b((this.f39345b.hashCode() + ((uw6Var == null ? 0 : uw6Var.hashCode()) * 31)) * 31, 31, this.f39346c), 31, this.f39347d);
        uk5 uk5Var = this.f39348e;
        return iM11683b + (uk5Var != null ? uk5Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PremiumAccountSyncState(activation=");
        sb.append(this.f39344a);
        sb.append(", verification=");
        sb.append(this.f39345b);
        sb.append(", refreshing=");
        tc5.m10157B(sb, this.f39346c, ", hasSynced=", this.f39347d, ", lastError=");
        sb.append(this.f39348e);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ wv6() {
        this(null, pz6.f28157i, false, false, null);
    }
}
