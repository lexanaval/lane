package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s26 {

    /* JADX INFO: renamed from: a */
    public final String f31463a;

    /* JADX INFO: renamed from: b */
    public final String f31464b;

    /* JADX INFO: renamed from: c */
    public final String f31465c;

    /* JADX INFO: renamed from: d */
    public final String f31466d;

    /* JADX INFO: renamed from: e */
    public final String f31467e;

    /* JADX INFO: renamed from: f */
    public final Long f31468f;

    /* JADX INFO: renamed from: g */
    public final long f31469g;

    /* JADX INFO: renamed from: h */
    public final String f31470h;

    /* JADX INFO: renamed from: i */
    public final int f31471i;

    /* JADX INFO: renamed from: j */
    public final long f31472j;

    /* JADX INFO: renamed from: k */
    public final long f31473k;

    /* JADX INFO: renamed from: l */
    public final boolean f31474l;

    public s26(String str, String str2, String str3, String str4, String str5, Long l, long j, String str6, int i, long j2, long j3, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        this.f31463a = str;
        this.f31464b = str2;
        this.f31465c = str3;
        this.f31466d = str4;
        this.f31467e = str5;
        this.f31468f = l;
        this.f31469g = j;
        this.f31470h = str6;
        this.f31471i = i;
        this.f31472j = j2;
        this.f31473k = j3;
        this.f31474l = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s26)) {
            return false;
        }
        s26 s26Var = (s26) obj;
        return z14.m12812k(this.f31463a, s26Var.f31463a) && z14.m12812k(this.f31464b, s26Var.f31464b) && z14.m12812k(this.f31465c, s26Var.f31465c) && z14.m12812k(this.f31466d, s26Var.f31466d) && z14.m12812k(this.f31467e, s26Var.f31467e) && z14.m12812k(this.f31468f, s26Var.f31468f) && this.f31469g == s26Var.f31469g && z14.m12812k(this.f31470h, s26Var.f31470h) && this.f31471i == s26Var.f31471i && this.f31472j == s26Var.f31472j && this.f31473k == s26Var.f31473k && this.f31474l == s26Var.f31474l;
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f31463a.hashCode() * 31, this.f31464b, 31), this.f31465c, 31), this.f31466d, 31), this.f31467e, 31);
        Long l = this.f31468f;
        return Boolean.hashCode(this.f31474l) + tc5.m10161d(tc5.m10161d(tc5.m10160c(this.f31471i, wv8.m11684c(tc5.m10161d((iM11684c + (l == null ? 0 : l.hashCode())) * 31, 31, this.f31469g), this.f31470h, 31), 31), 31, this.f31472j), 31, this.f31473k);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PersonalWaveSessionEntity(ownerKey=", this.f31463a, ", sourceId=", this.f31464b, ", timezone=");
        ml1.m7235w(sbM7228p, this.f31465c, ", mode=", this.f31466d, ", requestId=");
        sbM7228p.append(this.f31467e);
        sbM7228p.append(", expiresAt=");
        sbM7228p.append(this.f31468f);
        sbM7228p.append(", createdAt=");
        tc5.m10181x(sbM7228p, this.f31469g, ", payload=", this.f31470h);
        sbM7228p.append(", currentIndex=");
        sbM7228p.append(this.f31471i);
        sbM7228p.append(", positionMs=");
        sbM7228p.append(this.f31472j);
        tc5.m10182y(sbM7228p, ", durationMs=", this.f31473k, ", ended=");
        return tc5.m10174q(sbM7228p, this.f31474l, ")");
    }
}
