package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xf6 {

    /* JADX INFO: renamed from: a */
    public final bf6 f40242a;

    /* JADX INFO: renamed from: b */
    public final String f40243b;

    /* JADX INFO: renamed from: c */
    public final String f40244c;

    /* JADX INFO: renamed from: d */
    public final boolean f40245d;

    /* JADX INFO: renamed from: e */
    public final boolean f40246e;

    /* JADX INFO: renamed from: f */
    public final uk5 f40247f;

    /* JADX INFO: renamed from: g */
    public final pe6 f40248g;

    public /* synthetic */ xf6(int i, String str, String str2) {
        this(bf6.f2585i, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, false, false, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static xf6 m12125a(xf6 xf6Var, bf6 bf6Var, boolean z, boolean z2, uk5 uk5Var, pe6 pe6Var, int i) {
        if ((i & 1) != 0) {
            bf6Var = xf6Var.f40242a;
        }
        bf6 bf6Var2 = bf6Var;
        String str = xf6Var.f40243b;
        String str2 = xf6Var.f40244c;
        if ((i & 8) != 0) {
            z = xf6Var.f40245d;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = xf6Var.f40246e;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            uk5Var = xf6Var.f40247f;
        }
        uk5 uk5Var2 = uk5Var;
        if ((i & 64) != 0) {
            pe6Var = xf6Var.f40248g;
        }
        xf6Var.getClass();
        bf6Var2.getClass();
        return new xf6(bf6Var2, str, str2, z3, z4, uk5Var2, pe6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xf6)) {
            return false;
        }
        xf6 xf6Var = (xf6) obj;
        return this.f40242a == xf6Var.f40242a && z14.m12812k(this.f40243b, xf6Var.f40243b) && z14.m12812k(this.f40244c, xf6Var.f40244c) && this.f40245d == xf6Var.f40245d && this.f40246e == xf6Var.f40246e && z14.m12812k(this.f40247f, xf6Var.f40247f) && z14.m12812k(this.f40248g, xf6Var.f40248g);
    }

    public final int hashCode() {
        int iHashCode = this.f40242a.hashCode() * 31;
        String str = this.f40243b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f40244c;
        int iM11683b = wv8.m11683b(wv8.m11683b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f40245d), 31, this.f40246e);
        uk5 uk5Var = this.f40247f;
        int iHashCode3 = (iM11683b + (uk5Var == null ? 0 : uk5Var.hashCode())) * 31;
        pe6 pe6Var = this.f40248g;
        return iHashCode3 + (pe6Var != null ? pe6Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayerLyricsUiState(mode=");
        sb.append(this.f40242a);
        sb.append(", trackId=");
        sb.append(this.f40243b);
        sb.append(", platform=");
        tc5.m10183z(sb, this.f40244c, ", isAvailable=", this.f40245d, ", isLoading=");
        sb.append(this.f40246e);
        sb.append(", error=");
        sb.append(this.f40247f);
        sb.append(", document=");
        sb.append(this.f40248g);
        sb.append(")");
        return sb.toString();
    }

    public xf6(bf6 bf6Var, String str, String str2, boolean z, boolean z2, uk5 uk5Var, pe6 pe6Var) {
        this.f40242a = bf6Var;
        this.f40243b = str;
        this.f40244c = str2;
        this.f40245d = z;
        this.f40246e = z2;
        this.f40247f = uk5Var;
        this.f40248g = pe6Var;
    }
}
