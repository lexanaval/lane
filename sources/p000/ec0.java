package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ec0 {
    public static final dc0 Companion = new dc0();

    /* JADX INFO: renamed from: a */
    public final String f7448a;

    /* JADX INFO: renamed from: b */
    public final String f7449b;

    /* JADX INFO: renamed from: c */
    public final Long f7450c;

    /* JADX INFO: renamed from: d */
    public final String f7451d;

    /* JADX INFO: renamed from: e */
    public final String f7452e;

    /* JADX INFO: renamed from: f */
    public final Long f7453f;

    /* JADX INFO: renamed from: g */
    public final Integer f7454g;

    public /* synthetic */ ec0(int i, String str, String str2, Long l, String str3, String str4, Long l2, Integer num) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, cc0.f4052a.mo24e());
            throw null;
        }
        this.f7448a = str;
        this.f7449b = str2;
        if ((i & 4) == 0) {
            this.f7450c = null;
        } else {
            this.f7450c = l;
        }
        if ((i & 8) == 0) {
            this.f7451d = null;
        } else {
            this.f7451d = str3;
        }
        if ((i & 16) == 0) {
            this.f7452e = null;
        } else {
            this.f7452e = str4;
        }
        if ((i & 32) == 0) {
            this.f7453f = null;
        } else {
            this.f7453f = l2;
        }
        if ((i & 64) == 0) {
            this.f7454g = null;
        } else {
            this.f7454g = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec0)) {
            return false;
        }
        ec0 ec0Var = (ec0) obj;
        return z14.m12812k(this.f7448a, ec0Var.f7448a) && z14.m12812k(this.f7449b, ec0Var.f7449b) && z14.m12812k(this.f7450c, ec0Var.f7450c) && z14.m12812k(this.f7451d, ec0Var.f7451d) && z14.m12812k(this.f7452e, ec0Var.f7452e) && z14.m12812k(this.f7453f, ec0Var.f7453f) && z14.m12812k(this.f7454g, ec0Var.f7454g);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f7448a.hashCode() * 31, this.f7449b, 31);
        Long l = this.f7450c;
        int iHashCode = (iM11684c + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.f7451d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f7452e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.f7453f;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.f7454g;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("AuthRefreshAttempt(refreshToken=", this.f7448a, ", requestId=", this.f7449b, ", startedAtMs=");
        sbM7228p.append(this.f7450c);
        sbM7228p.append(", deviceId=");
        sbM7228p.append(this.f7451d);
        sbM7228p.append(", sessionKey=");
        sbM7228p.append(this.f7452e);
        sbM7228p.append(", sessionRevision=");
        sbM7228p.append(this.f7453f);
        sbM7228p.append(", refreshRecoveryVersion=");
        sbM7228p.append(this.f7454g);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public ec0(String str, String str2, Long l, String str3, String str4, Long l2, Integer num) {
        str.getClass();
        str2.getClass();
        this.f7448a = str;
        this.f7449b = str2;
        this.f7450c = l;
        this.f7451d = str3;
        this.f7452e = str4;
        this.f7453f = l2;
        this.f7454g = num;
    }
}
