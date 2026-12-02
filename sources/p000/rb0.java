package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class rb0 {
    public static final qb0 Companion = new qb0();

    /* JADX INFO: renamed from: a */
    public final String f30247a;

    /* JADX INFO: renamed from: b */
    public final Long f30248b;

    /* JADX INFO: renamed from: c */
    public final String f30249c;

    /* JADX INFO: renamed from: d */
    public final Long f30250d;

    /* JADX INFO: renamed from: e */
    public final String f30251e;

    /* JADX INFO: renamed from: f */
    public final String f30252f;

    /* JADX INFO: renamed from: g */
    public final ec0 f30253g;

    /* JADX INFO: renamed from: h */
    public final boolean f30254h;

    /* JADX INFO: renamed from: i */
    public final ae9 f30255i;

    /* JADX INFO: renamed from: j */
    public final long f30256j;

    /* JADX INFO: renamed from: k */
    public final jk7 f30257k;

    /* JADX INFO: renamed from: l */
    public final n52 f30258l;

    /* JADX INFO: renamed from: m */
    public final boolean f30259m;

    static {
        zd9 zd9Var = ae9.Companion;
    }

    public /* synthetic */ rb0(int i, String str, Long l, String str2, Long l2, String str3, String str4, ec0 ec0Var, boolean z, ae9 ae9Var, long j, jk7 jk7Var, n52 n52Var, boolean z2) {
        if (33 != (i & 33)) {
            s85.m9651F(i, 33, pb0.f27055a.mo24e());
            throw null;
        }
        this.f30247a = str;
        if ((i & 2) == 0) {
            this.f30248b = null;
        } else {
            this.f30248b = l;
        }
        if ((i & 4) == 0) {
            this.f30249c = null;
        } else {
            this.f30249c = str2;
        }
        if ((i & 8) == 0) {
            this.f30250d = null;
        } else {
            this.f30250d = l2;
        }
        if ((i & 16) == 0) {
            this.f30251e = null;
        } else {
            this.f30251e = str3;
        }
        this.f30252f = str4;
        if ((i & 64) == 0) {
            this.f30253g = null;
        } else {
            this.f30253g = ec0Var;
        }
        if ((i & 128) == 0) {
            this.f30254h = false;
        } else {
            this.f30254h = z;
        }
        if ((i & 256) == 0) {
            this.f30255i = null;
        } else {
            this.f30255i = ae9Var;
        }
        if ((i & 512) == 0) {
            this.f30256j = 0L;
        } else {
            this.f30256j = j;
        }
        if ((i & 1024) == 0) {
            this.f30257k = null;
        } else {
            this.f30257k = jk7Var;
        }
        if ((i & 2048) == 0) {
            this.f30258l = null;
        } else {
            this.f30258l = n52Var;
        }
        if ((i & 4096) == 0) {
            this.f30259m = false;
        } else {
            this.f30259m = z2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static rb0 m9229a(rb0 rb0Var, String str, Long l, String str2, Long l2, String str3, ec0 ec0Var, long j, jk7 jk7Var, n52 n52Var, boolean z, int i) {
        String str4 = (i & 1) != 0 ? rb0Var.f30247a : str;
        Long l3 = (i & 2) != 0 ? rb0Var.f30248b : l;
        String str5 = (i & 4) != 0 ? rb0Var.f30249c : str2;
        Long l4 = (i & 8) != 0 ? rb0Var.f30250d : l2;
        String str6 = (i & 16) != 0 ? rb0Var.f30251e : str3;
        String str7 = rb0Var.f30252f;
        ec0 ec0Var2 = (i & 64) != 0 ? rb0Var.f30253g : ec0Var;
        boolean z2 = (i & 128) != 0 ? rb0Var.f30254h : false;
        ae9 ae9Var = (i & 256) != 0 ? rb0Var.f30255i : null;
        long j2 = (i & 512) != 0 ? rb0Var.f30256j : j;
        jk7 jk7Var2 = (i & 1024) != 0 ? rb0Var.f30257k : jk7Var;
        n52 n52Var2 = (i & 2048) != 0 ? rb0Var.f30258l : n52Var;
        boolean z3 = (i & 4096) != 0 ? rb0Var.f30259m : z;
        rb0Var.getClass();
        str4.getClass();
        str7.getClass();
        return new rb0(str4, l3, str5, l4, str6, str7, ec0Var2, z2, ae9Var, j2, jk7Var2, n52Var2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rb0)) {
            return false;
        }
        rb0 rb0Var = (rb0) obj;
        return z14.m12812k(this.f30247a, rb0Var.f30247a) && z14.m12812k(this.f30248b, rb0Var.f30248b) && z14.m12812k(this.f30249c, rb0Var.f30249c) && z14.m12812k(this.f30250d, rb0Var.f30250d) && z14.m12812k(this.f30251e, rb0Var.f30251e) && z14.m12812k(this.f30252f, rb0Var.f30252f) && z14.m12812k(this.f30253g, rb0Var.f30253g) && this.f30254h == rb0Var.f30254h && z14.m12812k(this.f30255i, rb0Var.f30255i) && this.f30256j == rb0Var.f30256j && z14.m12812k(this.f30257k, rb0Var.f30257k) && z14.m12812k(this.f30258l, rb0Var.f30258l) && this.f30259m == rb0Var.f30259m;
    }

    public final int hashCode() {
        int iHashCode = this.f30247a.hashCode() * 31;
        Long l = this.f30248b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.f30249c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.f30250d;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.f30251e;
        int iM11684c = wv8.m11684c((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, this.f30252f, 31);
        ec0 ec0Var = this.f30253g;
        int iM11683b = wv8.m11683b((iM11684c + (ec0Var == null ? 0 : ec0Var.hashCode())) * 31, 31, this.f30254h);
        ae9 ae9Var = this.f30255i;
        int iM10161d = tc5.m10161d((iM11683b + (ae9Var == null ? 0 : ae9Var.hashCode())) * 31, 31, this.f30256j);
        jk7 jk7Var = this.f30257k;
        int iHashCode5 = (iM10161d + (jk7Var == null ? 0 : Integer.hashCode(jk7Var.f16376a))) * 31;
        n52 n52Var = this.f30258l;
        return Boolean.hashCode(this.f30259m) + ((iHashCode5 + (n52Var != null ? n52Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AuthCredentials(token=");
        sb.append(this.f30247a);
        sb.append(", tokenExpiresAt=");
        sb.append(this.f30248b);
        sb.append(", refreshToken=");
        sb.append(this.f30249c);
        sb.append(", refreshTokenExpiresAt=");
        sb.append(this.f30250d);
        sb.append(", sessionId=");
        ml1.m7235w(sb, this.f30251e, ", sessionKey=", this.f30252f, ", pendingRefreshAttempt=");
        sb.append(this.f30253g);
        sb.append(", isOnboarding=");
        sb.append(this.f30254h);
        sb.append(", onboardingUser=");
        sb.append(this.f30255i);
        sb.append(", generation=");
        sb.append(this.f30256j);
        sb.append(", refreshRecovery=");
        sb.append(this.f30257k);
        sb.append(", session=");
        sb.append(this.f30258l);
        sb.append(", accessRefreshRequired=");
        sb.append(this.f30259m);
        sb.append(")");
        return sb.toString();
    }

    public rb0(String str, Long l, String str2, Long l2, String str3, String str4, ec0 ec0Var, boolean z, ae9 ae9Var, long j, jk7 jk7Var, n52 n52Var, boolean z2) {
        str.getClass();
        str4.getClass();
        this.f30247a = str;
        this.f30248b = l;
        this.f30249c = str2;
        this.f30250d = l2;
        this.f30251e = str3;
        this.f30252f = str4;
        this.f30253g = ec0Var;
        this.f30254h = z;
        this.f30255i = ae9Var;
        this.f30256j = j;
        this.f30257k = jk7Var;
        this.f30258l = n52Var;
        this.f30259m = z2;
    }

    public /* synthetic */ rb0(String str, Long l, String str2, Long l2, String str3, String str4, boolean z, ae9 ae9Var, jk7 jk7Var, n52 n52Var, int i) {
        this(str, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : l2, (i & 16) != 0 ? null : str3, str4, null, (i & 128) != 0 ? false : z, (i & 256) != 0 ? null : ae9Var, 0L, (i & 1024) != 0 ? null : jk7Var, (i & 2048) != 0 ? null : n52Var, false);
    }
}
