package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class gr1 {
    public static final fr1 Companion = new fr1();

    /* JADX INFO: renamed from: a */
    public final String f11663a;

    /* JADX INFO: renamed from: b */
    public final String f11664b;

    /* JADX INFO: renamed from: c */
    public final String f11665c;

    /* JADX INFO: renamed from: d */
    public final String f11666d;

    /* JADX INFO: renamed from: e */
    public final long f11667e;

    /* JADX INFO: renamed from: f */
    public final String f11668f;

    /* JADX INFO: renamed from: g */
    public final String f11669g;

    /* JADX INFO: renamed from: h */
    public final String f11670h;

    /* JADX INFO: renamed from: i */
    public final ng0 f11671i;

    /* JADX INFO: renamed from: j */
    public final Long f11672j;

    static {
        mg0 mg0Var = ng0.Companion;
    }

    public /* synthetic */ gr1(int i, String str, String str2, String str3, String str4, long j, String str5, String str6, String str7, ng0 ng0Var, Long l) {
        if (223 != (i & 223)) {
            s85.m9651F(i, 223, er1.f8255a.mo24e());
            throw null;
        }
        this.f11663a = str;
        this.f11664b = str2;
        this.f11665c = str3;
        this.f11666d = str4;
        this.f11667e = j;
        if ((i & 32) == 0) {
            this.f11668f = null;
        } else {
            this.f11668f = str5;
        }
        this.f11669g = str6;
        this.f11670h = str7;
        if ((i & 256) == 0) {
            this.f11671i = null;
        } else {
            this.f11671i = ng0Var;
        }
        if ((i & 512) == 0) {
            this.f11672j = null;
        } else {
            this.f11672j = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr1)) {
            return false;
        }
        gr1 gr1Var = (gr1) obj;
        return z14.m12812k(this.f11663a, gr1Var.f11663a) && z14.m12812k(this.f11664b, gr1Var.f11664b) && z14.m12812k(this.f11665c, gr1Var.f11665c) && z14.m12812k(this.f11666d, gr1Var.f11666d) && this.f11667e == gr1Var.f11667e && z14.m12812k(this.f11668f, gr1Var.f11668f) && z14.m12812k(this.f11669g, gr1Var.f11669g) && z14.m12812k(this.f11670h, gr1Var.f11670h) && z14.m12812k(this.f11671i, gr1Var.f11671i) && z14.m12812k(this.f11672j, gr1Var.f11672j);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f11663a.hashCode() * 31, this.f11664b, 31), this.f11665c, 31), this.f11666d, 31), 31, this.f11667e);
        String str = this.f11668f;
        int iM11684c = wv8.m11684c(wv8.m11684c((iM10161d + (str == null ? 0 : str.hashCode())) * 31, this.f11669g, 31), this.f11670h, 31);
        ng0 ng0Var = this.f11671i;
        int iHashCode = (iM11684c + (ng0Var == null ? 0 : ng0Var.hashCode())) * 31;
        Long l = this.f11672j;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("CreatedReplyResponse(id=", this.f11663a, ", parentCommentId=", this.f11664b, ", laneId=");
        ml1.m7235w(sbM7228p, this.f11665c, ", text=", this.f11666d, ", timestamp=");
        tc5.m10181x(sbM7228p, this.f11667e, ", attachment=", this.f11668f);
        ml1.m7235w(sbM7228p, ", replyToLaneId=", this.f11669g, ", replyToUserName=", this.f11670h);
        sbM7228p.append(", userAppearance=");
        sbM7228p.append(this.f11671i);
        sbM7228p.append(", premiumExpiresIn=");
        sbM7228p.append(this.f11672j);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
