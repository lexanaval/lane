package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class re9 {
    public static final qe9 Companion = new qe9();

    /* JADX INFO: renamed from: p */
    public static final byte f30381p;

    /* JADX INFO: renamed from: q */
    public static final kf4[] f30382q;

    /* JADX INFO: renamed from: a */
    public final String f30383a;

    /* JADX INFO: renamed from: b */
    public final long f30384b;

    /* JADX INFO: renamed from: c */
    public final String f30385c;

    /* JADX INFO: renamed from: d */
    public final String f30386d;

    /* JADX INFO: renamed from: e */
    public final String f30387e;

    /* JADX INFO: renamed from: f */
    public final String f30388f;

    /* JADX INFO: renamed from: g */
    public final String f30389g;

    /* JADX INFO: renamed from: h */
    public final j39 f30390h;

    /* JADX INFO: renamed from: i */
    public final String f30391i;

    /* JADX INFO: renamed from: j */
    public final List f30392j;

    /* JADX INFO: renamed from: k */
    public final long f30393k;

    /* JADX INFO: renamed from: l */
    public final long f30394l;

    /* JADX INFO: renamed from: m */
    public final boolean f30395m;

    /* JADX INFO: renamed from: n */
    public final String f30396n;

    /* JADX INFO: renamed from: o */
    public final af9 f30397o;

    static {
        ze9 ze9Var = af9.Companion;
        f30381p = j39.f15649n;
        f30382q = new kf4[]{null, null, null, null, null, null, null, null, null, o99.m7840K(hj4.f12910j, new w39((byte) 22)), null, null, null, null, null};
    }

    public /* synthetic */ re9(int i, String str, long j, String str2, String str3, String str4, String str5, String str6, j39 j39Var, String str7, List list, long j2, long j3, boolean z, String str8, af9 af9Var) {
        if (599 != (i & 599)) {
            s85.m9651F(i, 599, pe9.f27205a.mo24e());
            throw null;
        }
        this.f30383a = str;
        this.f30384b = j;
        this.f30385c = str2;
        if ((i & 8) == 0) {
            this.f30386d = "Lane";
        } else {
            this.f30386d = str3;
        }
        this.f30387e = str4;
        if ((i & 32) == 0) {
            this.f30388f = null;
        } else {
            this.f30388f = str5;
        }
        this.f30389g = str6;
        if ((i & 128) == 0) {
            this.f30390h = null;
        } else {
            this.f30390h = j39Var;
        }
        if ((i & 256) == 0) {
            this.f30391i = null;
        } else {
            this.f30391i = str7;
        }
        this.f30392j = list;
        if ((i & 1024) == 0) {
            this.f30393k = 0L;
        } else {
            this.f30393k = j2;
        }
        if ((i & 2048) == 0) {
            this.f30394l = 0L;
        } else {
            this.f30394l = j3;
        }
        this.f30395m = (i & 4096) == 0 ? false : z;
        if ((i & 8192) == 0) {
            this.f30396n = null;
        } else {
            this.f30396n = str8;
        }
        this.f30397o = (i & 16384) == 0 ? new af9() : af9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof re9)) {
            return false;
        }
        re9 re9Var = (re9) obj;
        return z14.m12812k(this.f30383a, re9Var.f30383a) && this.f30384b == re9Var.f30384b && z14.m12812k(this.f30385c, re9Var.f30385c) && z14.m12812k(this.f30386d, re9Var.f30386d) && z14.m12812k(this.f30387e, re9Var.f30387e) && z14.m12812k(this.f30388f, re9Var.f30388f) && z14.m12812k(this.f30389g, re9Var.f30389g) && z14.m12812k(this.f30390h, re9Var.f30390h) && z14.m12812k(this.f30391i, re9Var.f30391i) && z14.m12812k(this.f30392j, re9Var.f30392j) && this.f30393k == re9Var.f30393k && this.f30394l == re9Var.f30394l && this.f30395m == re9Var.f30395m && z14.m12812k(this.f30396n, re9Var.f30396n) && z14.m12812k(this.f30397o, re9Var.f30397o);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(tc5.m10161d(this.f30383a.hashCode() * 31, 31, this.f30384b), this.f30385c, 31), this.f30386d, 31), this.f30387e, 31);
        String str = this.f30388f;
        int iM11684c2 = wv8.m11684c((iM11684c + (str == null ? 0 : str.hashCode())) * 31, this.f30389g, 31);
        j39 j39Var = this.f30390h;
        int iHashCode = (iM11684c2 + (j39Var == null ? 0 : j39Var.hashCode())) * 31;
        String str2 = this.f30391i;
        int iM11683b = wv8.m11683b(tc5.m10161d(tc5.m10161d(wv8.m11682a((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f30392j), 31, this.f30393k), 31, this.f30394l), 31, this.f30395m);
        String str3 = this.f30396n;
        return this.f30397o.hashCode() + ((iM11683b + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f30384b, "UserInfo(displayedName=", this.f30383a, ", premiumExpiresIn=");
        ml1.m7235w(sbM10177t, ", userName=", this.f30385c, ", platform=", this.f30386d);
        ml1.m7235w(sbM10177t, ", avatarUrl=", this.f30387e, ", headerUrl=", this.f30388f);
        sbM10177t.append(", laneId=");
        sbM10177t.append(this.f30389g);
        sbM10177t.append(", statusTrack=");
        sbM10177t.append(this.f30390h);
        sbM10177t.append(", statusTrackId=");
        sbM10177t.append(this.f30391i);
        sbM10177t.append(", publicPlaylists=");
        sbM10177t.append(this.f30392j);
        tc5.m10182y(sbM10177t, ", followersCount=", this.f30393k, ", followingCount=");
        sbM10177t.append(this.f30394l);
        sbM10177t.append(", isFollowing=");
        sbM10177t.append(this.f30395m);
        sbM10177t.append(", statusText=");
        sbM10177t.append(this.f30396n);
        sbM10177t.append(", privacySettings=");
        sbM10177t.append(this.f30397o);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
