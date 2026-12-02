package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s78 {

    /* JADX INFO: renamed from: a */
    public final boolean f31760a;

    /* JADX INFO: renamed from: b */
    public final String f31761b;

    public /* synthetic */ s78(int i, String str) {
        this((i & 1) == 0, (i & 2) != 0 ? null : str);
    }

    /* JADX INFO: renamed from: a */
    public static s78 m9644a(s78 s78Var, int i) {
        boolean z = (i & 1) != 0 ? s78Var.f31760a : false;
        String str = (i & 2) != 0 ? s78Var.f31761b : null;
        s78Var.getClass();
        return new s78(z, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s78)) {
            return false;
        }
        s78 s78Var = (s78) obj;
        return this.f31760a == s78Var.f31760a && z14.m12812k(this.f31761b, s78Var.f31761b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f31760a) * 31;
        String str = this.f31761b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ShareLinkUiState(isLoading=" + this.f31760a + ", error=" + this.f31761b + ")";
    }

    public s78(boolean z, String str) {
        this.f31760a = z;
        this.f31761b = str;
    }
}
