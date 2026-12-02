package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p67 {

    /* JADX INFO: renamed from: a */
    public final yp0 f26877a;

    /* JADX INFO: renamed from: b */
    public final String f26878b;

    /* JADX INFO: renamed from: c */
    public final long f26879c;

    /* JADX INFO: renamed from: d */
    public final fj0 f26880d;

    /* JADX INFO: renamed from: e */
    public final boolean f26881e;

    /* JADX INFO: renamed from: f */
    public final String f26882f;

    /* JADX INFO: renamed from: g */
    public final boolean f26883g;

    static {
        ej0 ej0Var = fj0.Companion;
    }

    public p67(yp0 yp0Var, String str, long j, fj0 fj0Var, boolean z, String str2, boolean z2) {
        str.getClass();
        this.f26877a = yp0Var;
        this.f26878b = str;
        this.f26879c = j;
        this.f26880d = fj0Var;
        this.f26881e = z;
        this.f26882f = str2;
        this.f26883g = z2;
    }

    /* JADX INFO: renamed from: a */
    public static p67 m8316a(p67 p67Var, yp0 yp0Var, String str, fj0 fj0Var, String str2, int i) {
        if ((i & 1) != 0) {
            yp0Var = p67Var.f26877a;
        }
        yp0 yp0Var2 = yp0Var;
        if ((i & 2) != 0) {
            str = p67Var.f26878b;
        }
        String str3 = str;
        long j = p67Var.f26879c;
        p67Var.getClass();
        if ((i & 16) != 0) {
            fj0Var = p67Var.f26880d;
        }
        fj0 fj0Var2 = fj0Var;
        boolean z = (i & 32) != 0 ? p67Var.f26881e : false;
        if ((i & 64) != 0) {
            str2 = p67Var.f26882f;
        }
        String str4 = str2;
        boolean z2 = (i & 128) != 0 ? p67Var.f26883g : true;
        p67Var.getClass();
        yp0Var2.getClass();
        str3.getClass();
        return new p67(yp0Var2, str3, j, fj0Var2, z, str4, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p67)) {
            return false;
        }
        p67 p67Var = (p67) obj;
        return this.f26877a.equals(p67Var.f26877a) && z14.m12812k(this.f26878b, p67Var.f26878b) && this.f26879c == p67Var.f26879c && z14.m12812k(this.f26880d, p67Var.f26880d) && this.f26881e == p67Var.f26881e && z14.m12812k(this.f26882f, p67Var.f26882f) && this.f26883g == p67Var.f26883g;
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(wv8.m11684c(this.f26877a.hashCode() * 31, this.f26878b, 31), 961, this.f26879c);
        fj0 fj0Var = this.f26880d;
        int iM11683b = wv8.m11683b((iM10161d + (fj0Var == null ? 0 : fj0Var.hashCode())) * 31, 31, this.f26881e);
        String str = this.f26882f;
        return Boolean.hashCode(this.f26883g) + ((iM11683b + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ProfileBadgeDetailsUiState(badge=" + this.f26877a + ", ownerName=" + this.f26878b + ", requestId=" + this.f26879c + ", subjectArtistName=null, manifest=" + this.f26880d + ", isLoading=" + this.f26881e + ", error=" + this.f26882f + ", isModelUnavailable=" + this.f26883g + ")";
    }
}
