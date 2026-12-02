package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class pd4 {
    public static final od4 Companion = new od4();

    /* JADX INFO: renamed from: q */
    public static final byte f27137q = ng0.f23771f;

    /* JADX INFO: renamed from: a */
    public final String f27138a;

    /* JADX INFO: renamed from: b */
    public final String f27139b;

    /* JADX INFO: renamed from: c */
    public final String f27140c;

    /* JADX INFO: renamed from: d */
    public final String f27141d;

    /* JADX INFO: renamed from: e */
    public final String f27142e;

    /* JADX INFO: renamed from: f */
    public final long f27143f;

    /* JADX INFO: renamed from: g */
    public final long f27144g;

    /* JADX INFO: renamed from: h */
    public final boolean f27145h;

    /* JADX INFO: renamed from: i */
    public final String f27146i;

    /* JADX INFO: renamed from: j */
    public final long f27147j;

    /* JADX INFO: renamed from: k */
    public final String f27148k;

    /* JADX INFO: renamed from: l */
    public final String f27149l;

    /* JADX INFO: renamed from: m */
    public final String f27150m;

    /* JADX INFO: renamed from: n */
    public final boolean f27151n;

    /* JADX INFO: renamed from: o */
    public final ng0 f27152o;

    /* JADX INFO: renamed from: p */
    public final Long f27153p;

    public /* synthetic */ pd4(int i, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z, String str6, long j3, String str7, String str8, String str9, boolean z2, ng0 ng0Var, Long l) {
        if (1023 != (i & 1023)) {
            s85.m9651F(i, 1023, nd4.f23688a.mo24e());
            throw null;
        }
        this.f27138a = str;
        this.f27139b = str2;
        this.f27140c = str3;
        this.f27141d = str4;
        this.f27142e = str5;
        this.f27143f = j;
        this.f27144g = j2;
        this.f27145h = z;
        this.f27146i = str6;
        this.f27147j = j3;
        if ((i & 1024) == 0) {
            this.f27148k = null;
        } else {
            this.f27148k = str7;
        }
        if ((i & 2048) == 0) {
            this.f27149l = null;
        } else {
            this.f27149l = str8;
        }
        if ((i & 4096) == 0) {
            this.f27150m = null;
        } else {
            this.f27150m = str9;
        }
        this.f27151n = (i & 8192) == 0 ? false : z2;
        if ((i & 16384) == 0) {
            this.f27152o = null;
        } else {
            this.f27152o = ng0Var;
        }
        if ((i & 32768) == 0) {
            this.f27153p = null;
        } else {
            this.f27153p = l;
        }
    }

    /* JADX INFO: renamed from: a */
    public static pd4 m8383a(pd4 pd4Var, long j, long j2, boolean z, int i) {
        String str = pd4Var.f27138a;
        String str2 = pd4Var.f27139b;
        String str3 = pd4Var.f27140c;
        String str4 = pd4Var.f27141d;
        String str5 = pd4Var.f27142e;
        long j3 = (i & 32) != 0 ? pd4Var.f27143f : j;
        long j4 = (i & 64) != 0 ? pd4Var.f27144g : j2;
        boolean z2 = (i & 128) != 0 ? pd4Var.f27145h : z;
        String str6 = pd4Var.f27146i;
        long j5 = pd4Var.f27147j;
        String str7 = pd4Var.f27148k;
        String str8 = pd4Var.f27149l;
        boolean z3 = z2;
        String str9 = pd4Var.f27150m;
        boolean z4 = pd4Var.f27151n;
        ng0 ng0Var = pd4Var.f27152o;
        Long l = pd4Var.f27153p;
        pd4Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        return new pd4(str, str2, str3, str4, str5, j3, j4, z3, str6, j5, str7, str8, str9, z4, ng0Var, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pd4)) {
            return false;
        }
        pd4 pd4Var = (pd4) obj;
        return z14.m12812k(this.f27138a, pd4Var.f27138a) && z14.m12812k(this.f27139b, pd4Var.f27139b) && z14.m12812k(this.f27140c, pd4Var.f27140c) && z14.m12812k(this.f27141d, pd4Var.f27141d) && z14.m12812k(this.f27142e, pd4Var.f27142e) && this.f27143f == pd4Var.f27143f && this.f27144g == pd4Var.f27144g && this.f27145h == pd4Var.f27145h && z14.m12812k(this.f27146i, pd4Var.f27146i) && this.f27147j == pd4Var.f27147j && z14.m12812k(this.f27148k, pd4Var.f27148k) && z14.m12812k(this.f27149l, pd4Var.f27149l) && z14.m12812k(this.f27150m, pd4Var.f27150m) && this.f27151n == pd4Var.f27151n && z14.m12812k(this.f27152o, pd4Var.f27152o) && z14.m12812k(this.f27153p, pd4Var.f27153p);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(tc5.m10161d(tc5.m10161d(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f27138a.hashCode() * 31, this.f27139b, 31), this.f27140c, 31), this.f27141d, 31), this.f27142e, 31), 31, this.f27143f), 31, this.f27144g), 31, this.f27145h);
        String str = this.f27146i;
        int iM10161d = tc5.m10161d((iM11683b + (str == null ? 0 : str.hashCode())) * 31, 31, this.f27147j);
        String str2 = this.f27148k;
        int iHashCode = (iM10161d + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f27149l;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f27150m;
        int iM11683b2 = wv8.m11683b((iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f27151n);
        ng0 ng0Var = this.f27152o;
        int iHashCode3 = (iM11683b2 + (ng0Var == null ? 0 : ng0Var.hashCode())) * 31;
        Long l = this.f27153p;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("LaneTrackComment(id=", this.f27138a, ", userName=", this.f27139b, ", userAvatar=");
        ml1.m7235w(sbM7228p, this.f27140c, ", userId=", this.f27141d, ", text=");
        sbM7228p.append(this.f27142e);
        sbM7228p.append(", likesCount=");
        sbM7228p.append(this.f27143f);
        tc5.m10182y(sbM7228p, ", repliesCount=", this.f27144g, ", isLiked=");
        tc5.m10156A(sbM7228p, this.f27145h, ", attachment=", this.f27146i, ", timestamp=");
        tc5.m10181x(sbM7228p, this.f27147j, ", parentId=", this.f27148k);
        ml1.m7235w(sbM7228p, ", replyToUserId=", this.f27149l, ", replyToUserName=", this.f27150m);
        sbM7228p.append(", isMyComment=");
        sbM7228p.append(this.f27151n);
        sbM7228p.append(", userAppearance=");
        sbM7228p.append(this.f27152o);
        sbM7228p.append(", premiumExpiresIn=");
        sbM7228p.append(this.f27153p);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public pd4(String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z, String str6, long j3, String str7, String str8, String str9, boolean z2, ng0 ng0Var, Long l) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.f27138a = str;
        this.f27139b = str2;
        this.f27140c = str3;
        this.f27141d = str4;
        this.f27142e = str5;
        this.f27143f = j;
        this.f27144g = j2;
        this.f27145h = z;
        this.f27146i = str6;
        this.f27147j = j3;
        this.f27148k = str7;
        this.f27149l = str8;
        this.f27150m = str9;
        this.f27151n = z2;
        this.f27152o = ng0Var;
        this.f27153p = l;
    }
}
