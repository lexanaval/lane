package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class jk4 {
    public static final ik4 Companion = new ik4();

    /* JADX INFO: renamed from: r */
    public static final byte f16349r = re9.f30381p;

    /* JADX INFO: renamed from: s */
    public static final kf4[] f16350s;

    /* JADX INFO: renamed from: a */
    public final String f16351a;

    /* JADX INFO: renamed from: b */
    public final String f16352b;

    /* JADX INFO: renamed from: c */
    public final String f16353c;

    /* JADX INFO: renamed from: d */
    public final String f16354d;

    /* JADX INFO: renamed from: e */
    public final List f16355e;

    /* JADX INFO: renamed from: f */
    public final List f16356f;

    /* JADX INFO: renamed from: g */
    public final String f16357g;

    /* JADX INFO: renamed from: h */
    public final String f16358h;

    /* JADX INFO: renamed from: i */
    public final int f16359i;

    /* JADX INFO: renamed from: j */
    public final long f16360j;

    /* JADX INFO: renamed from: k */
    public final String f16361k;

    /* JADX INFO: renamed from: l */
    public final long f16362l;

    /* JADX INFO: renamed from: m */
    public final re9 f16363m;

    /* JADX INFO: renamed from: n */
    public final List f16364n;

    /* JADX INFO: renamed from: o */
    public final lk4 f16365o;

    /* JADX INFO: renamed from: p */
    public final gk4 f16366p;

    /* JADX INFO: renamed from: q */
    public final boolean f16367q;

    static {
        dc4 dc4Var = new dc4((byte) 12);
        hj4 hj4Var = hj4.f12910j;
        f16350s = new kf4[]{null, null, null, null, o99.m7840K(hj4Var, dc4Var), o99.m7840K(hj4Var, new dc4((byte) 13)), null, null, null, null, null, null, null, o99.m7840K(hj4Var, new dc4((byte) 14)), o99.m7840K(hj4Var, new dc4((byte) 15)), null, null};
    }

    public /* synthetic */ jk4(int i, String str, String str2, String str3, String str4, List list, List list2, String str5, String str6, int i2, long j, String str7, long j2, re9 re9Var, List list3, lk4 lk4Var, gk4 gk4Var, boolean z) {
        if (49152 != (i & 49152)) {
            s85.m9651F(i, 49152, hk4.f12951a.mo24e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f16351a = "";
        } else {
            this.f16351a = str;
        }
        if ((i & 2) == 0) {
            this.f16352b = "";
        } else {
            this.f16352b = str2;
        }
        if ((i & 4) == 0) {
            this.f16353c = "";
        } else {
            this.f16353c = str3;
        }
        if ((i & 8) == 0) {
            this.f16354d = "";
        } else {
            this.f16354d = str4;
        }
        int i3 = i & 16;
        wn2 wn2Var = wn2.f38991i;
        if (i3 == 0) {
            this.f16355e = wn2Var;
        } else {
            this.f16355e = list;
        }
        if ((i & 32) == 0) {
            this.f16356f = wn2Var;
        } else {
            this.f16356f = list2;
        }
        if ((i & 64) == 0) {
            this.f16357g = "";
        } else {
            this.f16357g = str5;
        }
        if ((i & 128) == 0) {
            this.f16358h = "";
        } else {
            this.f16358h = str6;
        }
        if ((i & 256) == 0) {
            this.f16359i = 0;
        } else {
            this.f16359i = i2;
        }
        if ((i & 512) == 0) {
            this.f16360j = 0L;
        } else {
            this.f16360j = j;
        }
        this.f16361k = (i & 1024) == 0 ? "public" : str7;
        this.f16362l = (i & 2048) != 0 ? j2 : 0L;
        if ((i & 4096) == 0) {
            this.f16363m = null;
        } else {
            this.f16363m = re9Var;
        }
        if ((i & 8192) == 0) {
            this.f16364n = wn2Var;
        } else {
            this.f16364n = list3;
        }
        this.f16365o = lk4Var;
        this.f16366p = gk4Var;
        if ((i & 65536) == 0) {
            this.f16367q = false;
        } else {
            this.f16367q = z;
        }
    }

    /* JADX INFO: renamed from: a */
    public static jk4 m5723a(jk4 jk4Var, String str, String str2, String str3, List list, List list2, String str4, int i, long j, String str5, re9 re9Var, List list3, gk4 gk4Var, boolean z, int i2) {
        String str6 = (i2 & 1) != 0 ? jk4Var.f16351a : "lane_likes";
        String str7 = (i2 & 2) != 0 ? jk4Var.f16352b : str;
        String str8 = (i2 & 4) != 0 ? jk4Var.f16353c : str2;
        String str9 = (i2 & 8) != 0 ? jk4Var.f16354d : str3;
        List list4 = (i2 & 16) != 0 ? jk4Var.f16355e : list;
        List list5 = (i2 & 32) != 0 ? jk4Var.f16356f : list2;
        String str10 = (i2 & 64) != 0 ? jk4Var.f16357g : str4;
        String str11 = jk4Var.f16358h;
        int i3 = (i2 & 256) != 0 ? jk4Var.f16359i : i;
        long j2 = (i2 & 512) != 0 ? jk4Var.f16360j : j;
        String str12 = (i2 & 1024) != 0 ? jk4Var.f16361k : str5;
        long j3 = jk4Var.f16362l;
        re9 re9Var2 = (i2 & 4096) != 0 ? jk4Var.f16363m : re9Var;
        List list6 = (i2 & 8192) != 0 ? jk4Var.f16364n : list3;
        lk4 lk4Var = jk4Var.f16365o;
        gk4 gk4Var2 = (32768 & i2) != 0 ? jk4Var.f16366p : gk4Var;
        boolean z2 = (i2 & 65536) != 0 ? jk4Var.f16367q : z;
        jk4Var.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        list4.getClass();
        str10.getClass();
        str11.getClass();
        str12.getClass();
        list6.getClass();
        lk4Var.getClass();
        gk4Var2.getClass();
        return new jk4(str6, str7, str8, str9, list4, list5, str10, str11, i3, j2, str12, j3, re9Var2, list6, lk4Var, gk4Var2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jk4)) {
            return false;
        }
        jk4 jk4Var = (jk4) obj;
        return z14.m12812k(this.f16351a, jk4Var.f16351a) && z14.m12812k(this.f16352b, jk4Var.f16352b) && z14.m12812k(this.f16353c, jk4Var.f16353c) && z14.m12812k(this.f16354d, jk4Var.f16354d) && z14.m12812k(this.f16355e, jk4Var.f16355e) && z14.m12812k(this.f16356f, jk4Var.f16356f) && z14.m12812k(this.f16357g, jk4Var.f16357g) && z14.m12812k(this.f16358h, jk4Var.f16358h) && this.f16359i == jk4Var.f16359i && this.f16360j == jk4Var.f16360j && z14.m12812k(this.f16361k, jk4Var.f16361k) && this.f16362l == jk4Var.f16362l && z14.m12812k(this.f16363m, jk4Var.f16363m) && z14.m12812k(this.f16364n, jk4Var.f16364n) && this.f16365o == jk4Var.f16365o && z14.m12812k(this.f16366p, jk4Var.f16366p) && this.f16367q == jk4Var.f16367q;
    }

    public final int hashCode() {
        String str = this.f16351a;
        int iM11682a = wv8.m11682a(wv8.m11684c(wv8.m11684c(wv8.m11684c((str == null ? 0 : str.hashCode()) * 31, this.f16352b, 31), this.f16353c, 31), this.f16354d, 31), 31, this.f16355e);
        List list = this.f16356f;
        int iM10161d = tc5.m10161d(wv8.m11684c(tc5.m10161d(tc5.m10160c(this.f16359i, wv8.m11684c(wv8.m11684c((iM11682a + (list == null ? 0 : list.hashCode())) * 31, this.f16357g, 31), this.f16358h, 31), 31), 31, this.f16360j), this.f16361k, 31), 31, this.f16362l);
        re9 re9Var = this.f16363m;
        return Boolean.hashCode(this.f16367q) + ((this.f16366p.hashCode() + ((this.f16365o.hashCode() + wv8.m11682a((iM10161d + (re9Var != null ? re9Var.hashCode() : 0)) * 31, 31, this.f16364n)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("LibraryCollectionItem(playlistId=", this.f16351a, ", playlistImageUrl=", this.f16352b, ", playlistName=");
        ml1.m7235w(sbM7228p, this.f16353c, ", playlistDescription=", this.f16354d, ", playlistTracksIds=");
        sbM7228p.append(this.f16355e);
        sbM7228p.append(", playlistTracks=");
        sbM7228p.append(this.f16356f);
        sbM7228p.append(", creatorLid=");
        ml1.m7235w(sbM7228p, this.f16357g, ", platform=", this.f16358h, ", tracksCount=");
        sbM7228p.append(this.f16359i);
        sbM7228p.append(", tracksVersion=");
        sbM7228p.append(this.f16360j);
        sbM7228p.append(", visibility=");
        sbM7228p.append(this.f16361k);
        sbM7228p.append(", lastPrefetchTime=");
        sbM7228p.append(this.f16362l);
        sbM7228p.append(", userInfo=");
        sbM7228p.append(this.f16363m);
        sbM7228p.append(", collaboratorIds=");
        sbM7228p.append(this.f16364n);
        sbM7228p.append(", kind=");
        sbM7228p.append(this.f16365o);
        sbM7228p.append(", capabilities=");
        sbM7228p.append(this.f16366p);
        sbM7228p.append(", allowCollaboratorInvites=");
        sbM7228p.append(this.f16367q);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public jk4(String str, String str2, String str3, String str4, List list, List list2, String str5, String str6, int i, long j, String str7, long j2, re9 re9Var, List list3, lk4 lk4Var, gk4 gk4Var, boolean z) {
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str6.getClass();
        this.f16351a = str;
        this.f16352b = str2;
        this.f16353c = str3;
        this.f16354d = str4;
        this.f16355e = list;
        this.f16356f = list2;
        this.f16357g = str5;
        this.f16358h = str6;
        this.f16359i = i;
        this.f16360j = j;
        this.f16361k = str7;
        this.f16362l = j2;
        this.f16363m = re9Var;
        this.f16364n = list3;
        this.f16365o = lk4Var;
        this.f16366p = gk4Var;
        this.f16367q = z;
    }
}
