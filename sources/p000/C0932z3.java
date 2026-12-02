package p000;

/* JADX INFO: renamed from: z3 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0932z3 {

    /* JADX INFO: renamed from: d */
    public static final byte f42774d = C0561p3.f26704x;

    /* JADX INFO: renamed from: a */
    public final C0561p3 f42775a;

    /* JADX INFO: renamed from: b */
    public final boolean f42776b;

    /* JADX INFO: renamed from: c */
    public final uk5 f42777c;

    public /* synthetic */ C0932z3(C0561p3 c0561p3, uk5 uk5Var, int i) {
        this((i & 1) != 0 ? null : c0561p3, (i & 2) != 0, (i & 4) != 0 ? null : uk5Var);
    }

    /* JADX INFO: renamed from: a */
    public static C0932z3 m12870a(C0932z3 c0932z3, boolean z, int i) {
        C0561p3 c0561p3 = c0932z3.f42775a;
        uk5 uk5Var = (i & 4) != 0 ? c0932z3.f42777c : null;
        c0932z3.getClass();
        return new C0932z3(c0561p3, z, uk5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0932z3)) {
            return false;
        }
        C0932z3 c0932z3 = (C0932z3) obj;
        return z14.m12812k(this.f42775a, c0932z3.f42775a) && this.f42776b == c0932z3.f42776b && z14.m12812k(this.f42777c, c0932z3.f42777c);
    }

    public final int hashCode() {
        C0561p3 c0561p3 = this.f42775a;
        int iM11683b = wv8.m11683b((c0561p3 == null ? 0 : c0561p3.hashCode()) * 31, 31, this.f42776b);
        uk5 uk5Var = this.f42777c;
        return iM11683b + (uk5Var != null ? uk5Var.hashCode() : 0);
    }

    public final String toString() {
        return "AccountSettingsUiState(account=" + this.f42775a + ", isLoading=" + this.f42776b + ", error=" + this.f42777c + ")";
    }

    public C0932z3(C0561p3 c0561p3, boolean z, uk5 uk5Var) {
        this.f42775a = c0561p3;
        this.f42776b = z;
        this.f42777c = uk5Var;
    }
}
