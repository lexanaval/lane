package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cm0 {

    /* JADX INFO: renamed from: i */
    public static final byte f4635i;

    /* JADX INFO: renamed from: a */
    public final lo0 f4636a;

    /* JADX INFO: renamed from: b */
    public final long f4637b;

    /* JADX INFO: renamed from: c */
    public final fj0 f4638c;

    /* JADX INFO: renamed from: d */
    public final boolean f4639d;

    /* JADX INFO: renamed from: e */
    public final String f4640e;

    /* JADX INFO: renamed from: f */
    public final boolean f4641f;

    /* JADX INFO: renamed from: g */
    public final or0 f4642g;

    /* JADX INFO: renamed from: h */
    public final boolean f4643h;

    static {
        nr0 nr0Var = or0.Companion;
        ej0 ej0Var = fj0.Companion;
        f4635i = (byte) 8;
    }

    public cm0(lo0 lo0Var, long j, fj0 fj0Var, boolean z, String str, boolean z2, or0 or0Var, boolean z3) {
        this.f4636a = lo0Var;
        this.f4637b = j;
        this.f4638c = fj0Var;
        this.f4639d = z;
        this.f4640e = str;
        this.f4641f = z2;
        this.f4642g = or0Var;
        this.f4643h = z3;
    }

    /* JADX INFO: renamed from: a */
    public static cm0 m1815a(cm0 cm0Var, lo0 lo0Var, fj0 fj0Var, String str, or0 or0Var, int i) {
        if ((i & 1) != 0) {
            lo0Var = cm0Var.f4636a;
        }
        lo0 lo0Var2 = lo0Var;
        long j = cm0Var.f4637b;
        if ((i & 4) != 0) {
            fj0Var = cm0Var.f4638c;
        }
        fj0 fj0Var2 = fj0Var;
        boolean z = (i & 8) != 0 ? cm0Var.f4639d : false;
        if ((i & 16) != 0) {
            str = cm0Var.f4640e;
        }
        String str2 = str;
        boolean z2 = (i & 32) != 0 ? cm0Var.f4641f : true;
        if ((i & 64) != 0) {
            or0Var = cm0Var.f4642g;
        }
        or0 or0Var2 = or0Var;
        boolean z3 = (i & 128) != 0 ? cm0Var.f4643h : true;
        cm0Var.getClass();
        lo0Var2.getClass();
        return new cm0(lo0Var2, j, fj0Var2, z, str2, z2, or0Var2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cm0)) {
            return false;
        }
        cm0 cm0Var = (cm0) obj;
        return this.f4636a.equals(cm0Var.f4636a) && this.f4637b == cm0Var.f4637b && z14.m12812k(this.f4638c, cm0Var.f4638c) && this.f4639d == cm0Var.f4639d && z14.m12812k(this.f4640e, cm0Var.f4640e) && this.f4641f == cm0Var.f4641f && z14.m12812k(this.f4642g, cm0Var.f4642g) && this.f4643h == cm0Var.f4643h;
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(this.f4636a.hashCode() * 31, 31, this.f4637b);
        fj0 fj0Var = this.f4638c;
        int iM11683b = wv8.m11683b((iM10161d + (fj0Var == null ? 0 : fj0Var.hashCode())) * 31, 31, this.f4639d);
        String str = this.f4640e;
        int iM11683b2 = wv8.m11683b((iM11683b + (str == null ? 0 : str.hashCode())) * 31, 31, this.f4641f);
        or0 or0Var = this.f4642g;
        return Boolean.hashCode(this.f4643h) + ((iM11683b2 + (or0Var != null ? or0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "BadgeCatalogDropUiState(drop=" + this.f4636a + ", requestId=" + this.f4637b + ", manifest=" + this.f4638c + ", isLoading=" + this.f4639d + ", error=" + this.f4640e + ", isModelUnavailable=" + this.f4641f + ", ownersPreview=" + this.f4642g + ", returnedFromOwners=" + this.f4643h + ")";
    }
}
