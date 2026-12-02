package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lz6 {

    /* JADX INFO: renamed from: g */
    public static final byte f20603g = iy6.f15371j;

    /* JADX INFO: renamed from: a */
    public final iy6 f20604a;

    /* JADX INFO: renamed from: b */
    public final boolean f20605b;

    /* JADX INFO: renamed from: c */
    public final boolean f20606c;

    /* JADX INFO: renamed from: d */
    public final String f20607d;

    /* JADX INFO: renamed from: e */
    public final String f20608e;

    /* JADX INFO: renamed from: f */
    public final Long f20609f;

    public lz6(iy6 iy6Var, boolean z, boolean z2, String str, String str2, Long l) {
        this.f20604a = iy6Var;
        this.f20605b = z;
        this.f20606c = z2;
        this.f20607d = str;
        this.f20608e = str2;
        this.f20609f = l;
    }

    /* JADX INFO: renamed from: a */
    public static lz6 m7030a(lz6 lz6Var, iy6 iy6Var, boolean z, boolean z2, String str, String str2, Long l, int i) {
        if ((i & 1) != 0) {
            iy6Var = lz6Var.f20604a;
        }
        iy6 iy6Var2 = iy6Var;
        if ((i & 2) != 0) {
            z = lz6Var.f20605b;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            z2 = lz6Var.f20606c;
        }
        boolean z4 = z2;
        if ((i & 8) != 0) {
            str = lz6Var.f20607d;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            str2 = lz6Var.f20608e;
        }
        String str4 = str2;
        if ((i & 32) != 0) {
            l = lz6Var.f20609f;
        }
        lz6Var.getClass();
        return new lz6(iy6Var2, z3, z4, str3, str4, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lz6)) {
            return false;
        }
        lz6 lz6Var = (lz6) obj;
        return z14.m12812k(this.f20604a, lz6Var.f20604a) && this.f20605b == lz6Var.f20605b && this.f20606c == lz6Var.f20606c && z14.m12812k(this.f20607d, lz6Var.f20607d) && z14.m12812k(this.f20608e, lz6Var.f20608e) && z14.m12812k(this.f20609f, lz6Var.f20609f);
    }

    public final int hashCode() {
        iy6 iy6Var = this.f20604a;
        int iM11683b = wv8.m11683b(wv8.m11683b((iy6Var == null ? 0 : iy6Var.hashCode()) * 31, 31, this.f20605b), 31, this.f20606c);
        String str = this.f20607d;
        int iHashCode = (iM11683b + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f20608e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f20609f;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PremiumGiftState(gift=");
        sb.append(this.f20604a);
        sb.append(", preview=");
        sb.append(this.f20605b);
        sb.append(", claiming=");
        tc5.m10156A(sb, this.f20606c, ", error=", this.f20607d, ", ownerKey=");
        sb.append(this.f20608e);
        sb.append(", ownerRevision=");
        sb.append(this.f20609f);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ lz6() {
        this(null, false, false, null, null, null);
    }
}
