package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class n52 {
    public static final m52 Companion = new m52();

    /* JADX INFO: renamed from: a */
    public final String f23252a;

    /* JADX INFO: renamed from: b */
    public final String f23253b;

    /* JADX INFO: renamed from: c */
    public final String f23254c;

    /* JADX INFO: renamed from: d */
    public final String f23255d;

    /* JADX INFO: renamed from: e */
    public final String f23256e;

    /* JADX INFO: renamed from: f */
    public final String f23257f;

    /* JADX INFO: renamed from: g */
    public final String f23258g;

    /* JADX INFO: renamed from: h */
    public final long f23259h;

    /* JADX INFO: renamed from: i */
    public final long f23260i;

    /* JADX INFO: renamed from: j */
    public final long f23261j;

    /* JADX INFO: renamed from: k */
    public final boolean f23262k;

    /* JADX INFO: renamed from: l */
    public final boolean f23263l;

    public /* synthetic */ n52(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, long j2, long j3, boolean z, boolean z2) {
        if (4047 != (i & 4047)) {
            s85.m9651F(i, 4047, l52.f19146a.mo24e());
            throw null;
        }
        this.f23252a = str;
        this.f23253b = str2;
        this.f23254c = str3;
        this.f23255d = str4;
        if ((i & 16) == 0) {
            this.f23256e = null;
        } else {
            this.f23256e = str5;
        }
        if ((i & 32) == 0) {
            this.f23257f = null;
        } else {
            this.f23257f = str6;
        }
        this.f23258g = str7;
        this.f23259h = j;
        this.f23260i = j2;
        this.f23261j = j3;
        this.f23262k = z;
        this.f23263l = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n52)) {
            return false;
        }
        n52 n52Var = (n52) obj;
        return z14.m12812k(this.f23252a, n52Var.f23252a) && z14.m12812k(this.f23253b, n52Var.f23253b) && z14.m12812k(this.f23254c, n52Var.f23254c) && z14.m12812k(this.f23255d, n52Var.f23255d) && z14.m12812k(this.f23256e, n52Var.f23256e) && z14.m12812k(this.f23257f, n52Var.f23257f) && z14.m12812k(this.f23258g, n52Var.f23258g) && this.f23259h == n52Var.f23259h && this.f23260i == n52Var.f23260i && this.f23261j == n52Var.f23261j && this.f23262k == n52Var.f23262k && this.f23263l == n52Var.f23263l;
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f23252a.hashCode() * 31, this.f23253b, 31), this.f23254c, 31), this.f23255d, 31);
        String str = this.f23256e;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f23257f;
        return Boolean.hashCode(this.f23263l) + wv8.m11683b(tc5.m10161d(tc5.m10161d(tc5.m10161d(wv8.m11684c((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, this.f23258g, 31), 31, this.f23259h), 31, this.f23260i), 31, this.f23261j), 31, this.f23262k);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("DeviceSession(sessionId=", this.f23252a, ", deviceId=", this.f23253b, ", deviceName=");
        ml1.m7235w(sbM7228p, this.f23254c, ", platform=", this.f23255d, ", osVersion=");
        ml1.m7235w(sbM7228p, this.f23256e, ", appVersion=", this.f23257f, ", countryCode=");
        sbM7228p.append(this.f23258g);
        sbM7228p.append(", createdAt=");
        sbM7228p.append(this.f23259h);
        tc5.m10182y(sbM7228p, ", lastSeenAt=", this.f23260i, ", expiresAt=");
        sbM7228p.append(this.f23261j);
        sbM7228p.append(", isCurrent=");
        sbM7228p.append(this.f23262k);
        sbM7228p.append(", isOnline=");
        sbM7228p.append(this.f23263l);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
