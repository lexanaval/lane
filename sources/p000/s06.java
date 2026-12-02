package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class s06 implements t06 {
    public static final r06 Companion = new r06();

    /* JADX INFO: renamed from: a */
    public final String f31384a;

    /* JADX INFO: renamed from: b */
    public final String f31385b;

    /* JADX INFO: renamed from: c */
    public final long f31386c;

    /* JADX INFO: renamed from: d */
    public final String f31387d;

    /* JADX INFO: renamed from: e */
    public final String f31388e;

    /* JADX INFO: renamed from: f */
    public final Long f31389f;

    /* JADX INFO: renamed from: g */
    public final Long f31390g;

    /* JADX INFO: renamed from: h */
    public final String f31391h;

    /* JADX INFO: renamed from: i */
    public final Long f31392i;

    public /* synthetic */ s06(int i, String str, String str2, long j, String str3, String str4, Long l, Long l2, String str5, Long l3) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, q06.f28188a.mo24e());
            throw null;
        }
        this.f31384a = str;
        this.f31385b = str2;
        this.f31386c = j;
        this.f31387d = str3;
        this.f31388e = str4;
        if ((i & 32) == 0) {
            this.f31389f = null;
        } else {
            this.f31389f = l;
        }
        if ((i & 64) == 0) {
            this.f31390g = null;
        } else {
            this.f31390g = l2;
        }
        if ((i & 128) == 0) {
            this.f31391h = null;
        } else {
            this.f31391h = str5;
        }
        if ((i & 256) == 0) {
            this.f31392i = null;
        } else {
            this.f31392i = l3;
        }
    }

    /* JADX INFO: renamed from: c */
    public static s06 m9528c(s06 s06Var, Long l, Long l2, int i) {
        String str = s06Var.f31384a;
        String str2 = s06Var.f31385b;
        long j = s06Var.f31386c;
        String str3 = s06Var.f31387d;
        String str4 = s06Var.f31388e;
        Long l3 = s06Var.f31389f;
        String str5 = s06Var.f31391h;
        if ((i & 256) != 0) {
            l2 = s06Var.f31392i;
        }
        s06Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return new s06(str, str2, j, str3, str4, l3, l, str5, l2);
    }

    @Override // p000.t06
    /* JADX INFO: renamed from: a */
    public final long mo7031a() {
        return this.f31386c;
    }

    @Override // p000.t06
    /* JADX INFO: renamed from: b */
    public final String mo7032b() {
        return this.f31384a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s06)) {
            return false;
        }
        s06 s06Var = (s06) obj;
        return z14.m12812k(this.f31384a, s06Var.f31384a) && z14.m12812k(this.f31385b, s06Var.f31385b) && this.f31386c == s06Var.f31386c && z14.m12812k(this.f31387d, s06Var.f31387d) && z14.m12812k(this.f31388e, s06Var.f31388e) && z14.m12812k(this.f31389f, s06Var.f31389f) && z14.m12812k(this.f31390g, s06Var.f31390g) && z14.m12812k(this.f31391h, s06Var.f31391h) && z14.m12812k(this.f31392i, s06Var.f31392i);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(tc5.m10161d(wv8.m11684c(this.f31384a.hashCode() * 31, this.f31385b, 31), 31, this.f31386c), this.f31387d, 31), this.f31388e, 31);
        Long l = this.f31389f;
        int iHashCode = (iM11684c + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f31390g;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.f31391h;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l3 = this.f31392i;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("VerifiedListen(eventId=", this.f31384a, ", sessionId=", this.f31385b, ", occurredAt=");
        tc5.m10181x(sbM7228p, this.f31386c, ", trackId=", this.f31387d);
        sbM7228p.append(", playbackToken=");
        sbM7228p.append(this.f31388e);
        sbM7228p.append(", tokenReceivedAtMs=");
        sbM7228p.append(this.f31389f);
        sbM7228p.append(", firstAttemptAtMs=");
        sbM7228p.append(this.f31390g);
        sbM7228p.append(", apiOrigin=");
        sbM7228p.append(this.f31391h);
        sbM7228p.append(", retryNotBeforeMs=");
        sbM7228p.append(this.f31392i);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public s06(String str, String str2, long j, String str3, String str4, Long l, Long l2, String str5, Long l3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f31384a = str;
        this.f31385b = str2;
        this.f31386c = j;
        this.f31387d = str3;
        this.f31388e = str4;
        this.f31389f = l;
        this.f31390g = l2;
        this.f31391h = str5;
        this.f31392i = l3;
    }
}
