package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fx6 {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f10192e = 0;

    /* JADX INFO: renamed from: a */
    public final boolean f10193a;

    /* JADX INFO: renamed from: b */
    public final fj0 f10194b;

    /* JADX INFO: renamed from: c */
    public final String f10195c;

    /* JADX INFO: renamed from: d */
    public final boolean f10196d;

    static {
        ej0 ej0Var = fj0.Companion;
    }

    public /* synthetic */ fx6(fj0 fj0Var, String str, int i) {
        this((i & 1) == 0, (i & 2) != 0 ? null : fj0Var, (i & 4) != 0 ? null : str, (i & 8) == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fx6)) {
            return false;
        }
        fx6 fx6Var = (fx6) obj;
        return this.f10193a == fx6Var.f10193a && z14.m12812k(this.f10194b, fx6Var.f10194b) && z14.m12812k(this.f10195c, fx6Var.f10195c) && this.f10196d == fx6Var.f10196d;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f10193a) * 31;
        fj0 fj0Var = this.f10194b;
        int iHashCode2 = (iHashCode + (fj0Var == null ? 0 : fj0Var.hashCode())) * 31;
        String str = this.f10195c;
        return Boolean.hashCode(this.f10196d) + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "PremiumBadgeUiState(isLoading=" + this.f10193a + ", manifest=" + this.f10194b + ", posterUrl=" + this.f10195c + ", failed=" + this.f10196d + ")";
    }

    public fx6(boolean z, fj0 fj0Var, String str, boolean z2) {
        this.f10193a = z;
        this.f10194b = fj0Var;
        this.f10195c = str;
        this.f10196d = z2;
    }
}
