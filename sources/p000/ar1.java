package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ar1 {
    public static final zq1 Companion = new zq1();

    /* JADX INFO: renamed from: a */
    public final String f1501a;

    /* JADX INFO: renamed from: b */
    public final String f1502b;

    /* JADX INFO: renamed from: c */
    public final String f1503c;

    /* JADX INFO: renamed from: d */
    public final String f1504d;

    /* JADX INFO: renamed from: e */
    public final long f1505e;

    /* JADX INFO: renamed from: f */
    public final String f1506f;

    /* JADX INFO: renamed from: g */
    public final ng0 f1507g;

    /* JADX INFO: renamed from: h */
    public final Long f1508h;

    static {
        mg0 mg0Var = ng0.Companion;
    }

    public /* synthetic */ ar1(int i, String str, String str2, String str3, String str4, long j, String str5, ng0 ng0Var, Long l) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, yq1.f42222a.mo24e());
            throw null;
        }
        this.f1501a = str;
        this.f1502b = str2;
        this.f1503c = str3;
        this.f1504d = str4;
        this.f1505e = j;
        if ((i & 32) == 0) {
            this.f1506f = null;
        } else {
            this.f1506f = str5;
        }
        if ((i & 64) == 0) {
            this.f1507g = null;
        } else {
            this.f1507g = ng0Var;
        }
        if ((i & 128) == 0) {
            this.f1508h = null;
        } else {
            this.f1508h = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ar1)) {
            return false;
        }
        ar1 ar1Var = (ar1) obj;
        return z14.m12812k(this.f1501a, ar1Var.f1501a) && z14.m12812k(this.f1502b, ar1Var.f1502b) && z14.m12812k(this.f1503c, ar1Var.f1503c) && z14.m12812k(this.f1504d, ar1Var.f1504d) && this.f1505e == ar1Var.f1505e && z14.m12812k(this.f1506f, ar1Var.f1506f) && z14.m12812k(this.f1507g, ar1Var.f1507g) && z14.m12812k(this.f1508h, ar1Var.f1508h);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f1501a.hashCode() * 31, this.f1502b, 31), this.f1503c, 31), this.f1504d, 31), 31, this.f1505e);
        String str = this.f1506f;
        int iHashCode = (iM10161d + (str == null ? 0 : str.hashCode())) * 31;
        ng0 ng0Var = this.f1507g;
        int iHashCode2 = (iHashCode + (ng0Var == null ? 0 : ng0Var.hashCode())) * 31;
        Long l = this.f1508h;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("CreatedCommentResponse(id=", this.f1501a, ", laneId=", this.f1502b, ", text=");
        ml1.m7235w(sbM7228p, this.f1503c, ", trackId=", this.f1504d, ", timestamp=");
        tc5.m10181x(sbM7228p, this.f1505e, ", attachment=", this.f1506f);
        sbM7228p.append(", userAppearance=");
        sbM7228p.append(this.f1507g);
        sbM7228p.append(", premiumExpiresIn=");
        sbM7228p.append(this.f1508h);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
