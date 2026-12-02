package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class md4 {
    public static final ld4 Companion = new ld4();

    /* JADX INFO: renamed from: a */
    public final String f22065a;

    /* JADX INFO: renamed from: b */
    public final boolean f22066b;

    /* JADX INFO: renamed from: c */
    public final ae9 f22067c;

    /* JADX INFO: renamed from: d */
    public final n52 f22068d;

    /* JADX INFO: renamed from: e */
    public final Long f22069e;

    /* JADX INFO: renamed from: f */
    public final String f22070f;

    /* JADX INFO: renamed from: g */
    public final Long f22071g;

    /* JADX INFO: renamed from: h */
    public final jk7 f22072h;

    static {
        ze9 ze9Var = af9.Companion;
    }

    public /* synthetic */ md4(int i, String str, boolean z, ae9 ae9Var, n52 n52Var, Long l, String str2, Long l2, jk7 jk7Var) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, kd4.f17674a.mo24e());
            throw null;
        }
        this.f22065a = str;
        this.f22066b = z;
        this.f22067c = ae9Var;
        if ((i & 8) == 0) {
            this.f22068d = null;
        } else {
            this.f22068d = n52Var;
        }
        if ((i & 16) == 0) {
            this.f22069e = null;
        } else {
            this.f22069e = l;
        }
        if ((i & 32) == 0) {
            this.f22070f = null;
        } else {
            this.f22070f = str2;
        }
        if ((i & 64) == 0) {
            this.f22071g = null;
        } else {
            this.f22071g = l2;
        }
        if ((i & 128) == 0) {
            this.f22072h = null;
        } else {
            this.f22072h = jk7Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md4)) {
            return false;
        }
        md4 md4Var = (md4) obj;
        return z14.m12812k(this.f22065a, md4Var.f22065a) && this.f22066b == md4Var.f22066b && z14.m12812k(this.f22067c, md4Var.f22067c) && z14.m12812k(this.f22068d, md4Var.f22068d) && z14.m12812k(this.f22069e, md4Var.f22069e) && z14.m12812k(this.f22070f, md4Var.f22070f) && z14.m12812k(this.f22071g, md4Var.f22071g) && z14.m12812k(this.f22072h, md4Var.f22072h);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(this.f22065a.hashCode() * 31, 31, this.f22066b);
        ae9 ae9Var = this.f22067c;
        int iHashCode = (iM11683b + (ae9Var == null ? 0 : ae9Var.hashCode())) * 31;
        n52 n52Var = this.f22068d;
        int iHashCode2 = (iHashCode + (n52Var == null ? 0 : n52Var.hashCode())) * 31;
        Long l = this.f22069e;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.f22070f;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.f22071g;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        jk7 jk7Var = this.f22072h;
        return iHashCode5 + (jk7Var != null ? Integer.hashCode(jk7Var.f16376a) : 0);
    }

    public final String toString() {
        return "LaneTokenResponse(token=" + this.f22065a + ", isFirstAuth=" + this.f22066b + ", user=" + this.f22067c + ", session=" + this.f22068d + ", tokenExpiresAt=" + this.f22069e + ", refreshToken=" + this.f22070f + ", refreshTokenExpiresAt=" + this.f22071g + ", refreshRecovery=" + this.f22072h + ")";
    }
}
