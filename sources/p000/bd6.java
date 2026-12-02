package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bd6 implements dd6 {

    /* JADX INFO: renamed from: a */
    public final t07 f2526a;

    /* JADX INFO: renamed from: b */
    public final long f2527b;

    /* JADX INFO: renamed from: c */
    public final String f2528c;

    /* JADX INFO: renamed from: d */
    public final e19 f2529d;

    public bd6(t07 t07Var, long j, String str, e19 e19Var) {
        str.getClass();
        e19Var.getClass();
        this.f2526a = t07Var;
        this.f2527b = j;
        this.f2528c = str;
        this.f2529d = e19Var;
    }

    @Override // p000.dd6
    /* JADX INFO: renamed from: a */
    public final t07 mo1115a() {
        return this.f2526a;
    }

    @Override // p000.dd6
    /* JADX INFO: renamed from: b */
    public final String mo1116b() {
        return this.f2528c;
    }

    @Override // p000.dd6
    /* JADX INFO: renamed from: c */
    public final e19 mo1117c() {
        return this.f2529d;
    }

    @Override // p000.dd6
    /* JADX INFO: renamed from: d */
    public final long mo1118d() {
        return this.f2527b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd6)) {
            return false;
        }
        bd6 bd6Var = (bd6) obj;
        return this.f2526a.equals(bd6Var.f2526a) && this.f2527b == bd6Var.f2527b && z14.m12812k(this.f2528c, bd6Var.f2528c) && this.f2529d == bd6Var.f2529d;
    }

    public final int hashCode() {
        return this.f2529d.hashCode() + wv8.m11684c(tc5.m10161d(this.f2526a.hashCode() * 31, 31, this.f2527b), this.f2528c, 31);
    }

    public final String toString() {
        return "OpenPremiumBenefits(owner=" + this.f2526a + ", generation=" + this.f2527b + ", trackId=" + this.f2528c + ", effect=" + this.f2529d + ")";
    }
}
