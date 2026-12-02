package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class df9 {
    public static final cf9 Companion = new cf9();

    /* JADX INFO: renamed from: r */
    public static final kf4[] f6068r;

    /* JADX INFO: renamed from: a */
    public final String f6069a;

    /* JADX INFO: renamed from: b */
    public final String f6070b;

    /* JADX INFO: renamed from: c */
    public final String f6071c;

    /* JADX INFO: renamed from: d */
    public final String f6072d;

    /* JADX INFO: renamed from: e */
    public final String f6073e;

    /* JADX INFO: renamed from: f */
    public final j39 f6074f;

    /* JADX INFO: renamed from: g */
    public final List f6075g;

    /* JADX INFO: renamed from: h */
    public final long f6076h;

    /* JADX INFO: renamed from: i */
    public final long f6077i;

    /* JADX INFO: renamed from: j */
    public final boolean f6078j;

    /* JADX INFO: renamed from: k */
    public final boolean f6079k;

    /* JADX INFO: renamed from: l */
    public final boolean f6080l;

    /* JADX INFO: renamed from: m */
    public final String f6081m;

    /* JADX INFO: renamed from: n */
    public final String f6082n;

    /* JADX INFO: renamed from: o */
    public final ue9 f6083o;

    /* JADX INFO: renamed from: p */
    public final boolean f6084p;

    /* JADX INFO: renamed from: q */
    public final Long f6085q;

    static {
        byte b = j39.f15649n;
        f6068r = new kf4[]{null, null, null, null, null, null, o99.m7840K(hj4.f12910j, new w39((byte) 28)), null, null, null, null, null, null, null, null, null, null};
    }

    public /* synthetic */ df9(int i, String str, String str2, String str3, String str4, String str5, j39 j39Var, List list, long j, long j2, boolean z, boolean z2, boolean z3, String str6, String str7, ue9 ue9Var, boolean z4, Long l) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, bf9.f2591a.mo24e());
            throw null;
        }
        this.f6069a = str;
        this.f6070b = str2;
        this.f6071c = str3;
        this.f6072d = str4;
        if ((i & 16) == 0) {
            this.f6073e = null;
        } else {
            this.f6073e = str5;
        }
        if ((i & 32) == 0) {
            this.f6074f = null;
        } else {
            this.f6074f = j39Var;
        }
        if ((i & 64) == 0) {
            this.f6075g = wn2.f38991i;
        } else {
            this.f6075g = list;
        }
        if ((i & 128) == 0) {
            this.f6076h = 0L;
        } else {
            this.f6076h = j;
        }
        if ((i & 256) == 0) {
            this.f6077i = 0L;
        } else {
            this.f6077i = j2;
        }
        if ((i & 512) == 0) {
            this.f6078j = false;
        } else {
            this.f6078j = z;
        }
        if ((i & 1024) == 0) {
            this.f6079k = false;
        } else {
            this.f6079k = z2;
        }
        if ((i & 2048) == 0) {
            this.f6080l = false;
        } else {
            this.f6080l = z3;
        }
        if ((i & 4096) == 0) {
            this.f6081m = null;
        } else {
            this.f6081m = str6;
        }
        if ((i & 8192) == 0) {
            this.f6082n = null;
        } else {
            this.f6082n = str7;
        }
        if ((i & 16384) == 0) {
            this.f6083o = null;
        } else {
            this.f6083o = ue9Var;
        }
        if ((32768 & i) == 0) {
            this.f6084p = false;
        } else {
            this.f6084p = z4;
        }
        if ((i & 65536) == 0) {
            this.f6085q = null;
        } else {
            this.f6085q = l;
        }
    }

    /* JADX INFO: renamed from: a */
    public static df9 m2384a(df9 df9Var, long j, long j2, boolean z, int i) {
        String str = df9Var.f6069a;
        String str2 = df9Var.f6070b;
        String str3 = df9Var.f6071c;
        String str4 = df9Var.f6072d;
        String str5 = df9Var.f6073e;
        j39 j39Var = df9Var.f6074f;
        List list = df9Var.f6075g;
        long j3 = (i & 128) != 0 ? df9Var.f6076h : j;
        long j4 = (i & 256) != 0 ? df9Var.f6077i : j2;
        boolean z2 = (i & 512) != 0 ? df9Var.f6078j : z;
        boolean z3 = df9Var.f6079k;
        boolean z4 = df9Var.f6080l;
        String str6 = df9Var.f6081m;
        boolean z5 = z2;
        String str7 = df9Var.f6082n;
        ue9 ue9Var = df9Var.f6083o;
        boolean z6 = df9Var.f6084p;
        Long l = df9Var.f6085q;
        df9Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        return new df9(str, str2, str3, str4, str5, j39Var, list, j3, j4, z5, z3, z4, str6, str7, ue9Var, z6, l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof df9)) {
            return false;
        }
        df9 df9Var = (df9) obj;
        return z14.m12812k(this.f6069a, df9Var.f6069a) && z14.m12812k(this.f6070b, df9Var.f6070b) && z14.m12812k(this.f6071c, df9Var.f6071c) && z14.m12812k(this.f6072d, df9Var.f6072d) && z14.m12812k(this.f6073e, df9Var.f6073e) && z14.m12812k(this.f6074f, df9Var.f6074f) && z14.m12812k(this.f6075g, df9Var.f6075g) && this.f6076h == df9Var.f6076h && this.f6077i == df9Var.f6077i && this.f6078j == df9Var.f6078j && this.f6079k == df9Var.f6079k && this.f6080l == df9Var.f6080l && z14.m12812k(this.f6081m, df9Var.f6081m) && z14.m12812k(this.f6082n, df9Var.f6082n) && z14.m12812k(this.f6083o, df9Var.f6083o) && this.f6084p == df9Var.f6084p && z14.m12812k(this.f6085q, df9Var.f6085q);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f6069a.hashCode() * 31, this.f6070b, 31), this.f6071c, 31), this.f6072d, 31);
        String str = this.f6073e;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        j39 j39Var = this.f6074f;
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(tc5.m10161d(tc5.m10161d(wv8.m11682a((iHashCode + (j39Var == null ? 0 : j39Var.hashCode())) * 31, 31, this.f6075g), 31, this.f6076h), 31, this.f6077i), 31, this.f6078j), 31, this.f6079k), 31, this.f6080l);
        String str2 = this.f6081m;
        int iHashCode2 = (iM11683b + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f6082n;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ue9 ue9Var = this.f6083o;
        int iM11683b2 = wv8.m11683b((iHashCode3 + (ue9Var == null ? 0 : ue9Var.hashCode())) * 31, 31, this.f6084p);
        Long l = this.f6085q;
        return iM11683b2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("UserProfile(displayedName=", this.f6069a, ", userName=", this.f6070b, ", avatarUrl=");
        ml1.m7235w(sbM7228p, this.f6071c, ", laneId=", this.f6072d, ", headerUrl=");
        sbM7228p.append(this.f6073e);
        sbM7228p.append(", statusTrack=");
        sbM7228p.append(this.f6074f);
        sbM7228p.append(", publicPlaylists=");
        sbM7228p.append(this.f6075g);
        sbM7228p.append(", followersCount=");
        sbM7228p.append(this.f6076h);
        tc5.m10182y(sbM7228p, ", followingCount=", this.f6077i, ", isFollowing=");
        tc5.m10157B(sbM7228p, this.f6078j, ", isSelf=", this.f6079k, ", isPremium=");
        tc5.m10156A(sbM7228p, this.f6080l, ", equippedBadgeInstanceId=", this.f6081m, ", statusText=");
        sbM7228p.append(this.f6082n);
        sbM7228p.append(", presence=");
        sbM7228p.append(this.f6083o);
        sbM7228p.append(", verified=");
        sbM7228p.append(this.f6084p);
        sbM7228p.append(", premiumExpiresIn=");
        sbM7228p.append(this.f6085q);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public df9(String str, String str2, String str3, String str4, String str5, j39 j39Var, List list, long j, long j2, boolean z, boolean z2, boolean z3, String str6, String str7, ue9 ue9Var, boolean z4, Long l) {
        this.f6069a = str;
        this.f6070b = str2;
        this.f6071c = str3;
        this.f6072d = str4;
        this.f6073e = str5;
        this.f6074f = j39Var;
        this.f6075g = list;
        this.f6076h = j;
        this.f6077i = j2;
        this.f6078j = z;
        this.f6079k = z2;
        this.f6080l = z3;
        this.f6081m = str6;
        this.f6082n = str7;
        this.f6083o = ue9Var;
        this.f6084p = z4;
        this.f6085q = l;
    }
}
