package p000;

import java.util.List;

/* JADX INFO: renamed from: p3 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0561p3 {
    public static final C0524o3 Companion = new C0524o3();

    /* JADX INFO: renamed from: x */
    public static final byte f26704x;

    /* JADX INFO: renamed from: y */
    public static final kf4[] f26705y;

    /* JADX INFO: renamed from: a */
    public final String f26706a;

    /* JADX INFO: renamed from: b */
    public final String f26707b;

    /* JADX INFO: renamed from: c */
    public final String f26708c;

    /* JADX INFO: renamed from: d */
    public final String f26709d;

    /* JADX INFO: renamed from: e */
    public final List f26710e;

    /* JADX INFO: renamed from: f */
    public final List f26711f;

    /* JADX INFO: renamed from: g */
    public final List f26712g;

    /* JADX INFO: renamed from: h */
    public final long f26713h;

    /* JADX INFO: renamed from: i */
    public final String f26714i;

    /* JADX INFO: renamed from: j */
    public final long f26715j;

    /* JADX INFO: renamed from: k */
    public final String f26716k;

    /* JADX INFO: renamed from: l */
    public final String f26717l;

    /* JADX INFO: renamed from: m */
    public final String f26718m;

    /* JADX INFO: renamed from: n */
    public final String f26719n;

    /* JADX INFO: renamed from: o */
    public final String f26720o;

    /* JADX INFO: renamed from: p */
    public final String f26721p;

    /* JADX INFO: renamed from: q */
    public final String f26722q;

    /* JADX INFO: renamed from: r */
    public final String f26723r;

    /* JADX INFO: renamed from: s */
    public final boolean f26724s;

    /* JADX INFO: renamed from: t */
    public final Long f26725t;

    /* JADX INFO: renamed from: u */
    public final af9 f26726u;

    /* JADX INFO: renamed from: v */
    public final boolean f26727v;

    /* JADX INFO: renamed from: w */
    public final h07 f26728w;

    static {
        g07 g07Var = h07.Companion;
        ze9 ze9Var = af9.Companion;
        f26704x = (byte) 8;
        C0450m3 c0450m3 = new C0450m3((byte) 0);
        hj4 hj4Var = hj4.f12910j;
        f26705y = new kf4[]{null, null, null, null, o99.m7840K(hj4Var, c0450m3), o99.m7840K(hj4Var, new C0450m3((byte) 1)), o99.m7840K(hj4Var, new C0450m3((byte) 2)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    }

    public /* synthetic */ C0561p3(int i, String str, String str2, String str3, String str4, List list, List list2, List list3, long j, String str5, long j2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, Long l, af9 af9Var, boolean z2, h07 h07Var) {
        if (127 != (i & 127)) {
            s85.m9651F(i, 127, C0487n3.f23161a.mo24e());
            throw null;
        }
        this.f26706a = str;
        this.f26707b = str2;
        this.f26708c = str3;
        this.f26709d = str4;
        this.f26710e = list;
        this.f26711f = list2;
        this.f26712g = list3;
        if ((i & 128) == 0) {
            this.f26713h = 0L;
        } else {
            this.f26713h = j;
        }
        if ((i & 256) == 0) {
            this.f26714i = "";
        } else {
            this.f26714i = str5;
        }
        if ((i & 512) == 0) {
            this.f26715j = 0L;
        } else {
            this.f26715j = j2;
        }
        if ((i & 1024) == 0) {
            this.f26716k = null;
        } else {
            this.f26716k = str6;
        }
        if ((i & 2048) == 0) {
            this.f26717l = null;
        } else {
            this.f26717l = str7;
        }
        if ((i & 4096) == 0) {
            this.f26718m = null;
        } else {
            this.f26718m = str8;
        }
        this.f26719n = (i & 8192) == 0 ? "en" : str9;
        this.f26720o = (i & 16384) == 0 ? "XX" : str10;
        if ((32768 & i) == 0) {
            this.f26721p = null;
        } else {
            this.f26721p = str11;
        }
        if ((65536 & i) == 0) {
            this.f26722q = null;
        } else {
            this.f26722q = str12;
        }
        if ((131072 & i) == 0) {
            this.f26723r = null;
        } else {
            this.f26723r = str13;
        }
        this.f26724s = (262144 & i) == 0 ? true : z;
        if ((524288 & i) == 0) {
            this.f26725t = null;
        } else {
            this.f26725t = l;
        }
        this.f26726u = (1048576 & i) == 0 ? new af9() : af9Var;
        this.f26727v = (2097152 & i) == 0 ? false : z2;
        if ((i & 4194304) == 0) {
            this.f26728w = null;
        } else {
            this.f26728w = h07Var;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0561p3 m8299a(C0561p3 c0561p3, String str, String str2, String str3, String str4, String str5, String str6, af9 af9Var, int i) {
        String str7 = (i & 1) != 0 ? c0561p3.f26706a : str;
        String str8 = (i & 2) != 0 ? c0561p3.f26707b : str2;
        String str9 = c0561p3.f26708c;
        String str10 = (i & 8) != 0 ? c0561p3.f26709d : str3;
        List list = c0561p3.f26710e;
        List list2 = c0561p3.f26711f;
        List list3 = c0561p3.f26712g;
        long j = c0561p3.f26713h;
        String str11 = c0561p3.f26714i;
        long j2 = c0561p3.f26715j;
        String str12 = (i & 1024) != 0 ? c0561p3.f26716k : str4;
        String str13 = c0561p3.f26717l;
        String str14 = c0561p3.f26718m;
        String str15 = c0561p3.f26719n;
        String str16 = c0561p3.f26720o;
        String str17 = (i & 32768) != 0 ? c0561p3.f26721p : str5;
        String str18 = (i & 65536) != 0 ? c0561p3.f26722q : str6;
        String str19 = c0561p3.f26723r;
        boolean z = c0561p3.f26724s;
        Long l = c0561p3.f26725t;
        af9 af9Var2 = (i & 1048576) != 0 ? c0561p3.f26726u : af9Var;
        boolean z2 = c0561p3.f26727v;
        h07 h07Var = c0561p3.f26728w;
        c0561p3.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        str11.getClass();
        str15.getClass();
        str16.getClass();
        af9Var2.getClass();
        return new C0561p3(str7, str8, str9, str10, list, list2, list3, j, str11, j2, str12, str13, str14, str15, str16, str17, str18, str19, z, l, af9Var2, z2, h07Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0561p3)) {
            return false;
        }
        C0561p3 c0561p3 = (C0561p3) obj;
        return z14.m12812k(this.f26706a, c0561p3.f26706a) && z14.m12812k(this.f26707b, c0561p3.f26707b) && z14.m12812k(this.f26708c, c0561p3.f26708c) && z14.m12812k(this.f26709d, c0561p3.f26709d) && z14.m12812k(this.f26710e, c0561p3.f26710e) && z14.m12812k(this.f26711f, c0561p3.f26711f) && z14.m12812k(this.f26712g, c0561p3.f26712g) && this.f26713h == c0561p3.f26713h && z14.m12812k(this.f26714i, c0561p3.f26714i) && this.f26715j == c0561p3.f26715j && z14.m12812k(this.f26716k, c0561p3.f26716k) && z14.m12812k(this.f26717l, c0561p3.f26717l) && z14.m12812k(this.f26718m, c0561p3.f26718m) && z14.m12812k(this.f26719n, c0561p3.f26719n) && z14.m12812k(this.f26720o, c0561p3.f26720o) && z14.m12812k(this.f26721p, c0561p3.f26721p) && z14.m12812k(this.f26722q, c0561p3.f26722q) && z14.m12812k(this.f26723r, c0561p3.f26723r) && this.f26724s == c0561p3.f26724s && z14.m12812k(this.f26725t, c0561p3.f26725t) && z14.m12812k(this.f26726u, c0561p3.f26726u) && this.f26727v == c0561p3.f26727v && z14.m12812k(this.f26728w, c0561p3.f26728w);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(wv8.m11684c(tc5.m10161d(wv8.m11682a(wv8.m11682a(wv8.m11682a(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f26706a.hashCode() * 31, this.f26707b, 31), this.f26708c, 31), this.f26709d, 31), 31, this.f26710e), 31, this.f26711f), 31, this.f26712g), 31, this.f26713h), this.f26714i, 31), 31, this.f26715j);
        String str = this.f26716k;
        int iHashCode = (iM10161d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26717l;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f26718m;
        int iM11684c = wv8.m11684c(wv8.m11684c((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, this.f26719n, 31), this.f26720o, 31);
        String str4 = this.f26721p;
        int iHashCode3 = (iM11684c + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f26722q;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f26723r;
        int iM11683b = wv8.m11683b((iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31, 31, this.f26724s);
        Long l = this.f26725t;
        int iM11683b2 = wv8.m11683b((this.f26726u.hashCode() + ((iM11683b + (l == null ? 0 : l.hashCode())) * 31)) * 31, 31, this.f26727v);
        h07 h07Var = this.f26728w;
        return iM11683b2 + (h07Var != null ? h07Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("AccountDto(displayedName=", this.f26706a, ", userName=", this.f26707b, ", laneId=");
        ml1.m7235w(sbM7228p, this.f26708c, ", avatarUrl=", this.f26709d, ", deviceIds=");
        sbM7228p.append(this.f26710e);
        sbM7228p.append(", userPlaylists=");
        sbM7228p.append(this.f26711f);
        sbM7228p.append(", searchHistory=");
        sbM7228p.append(this.f26712g);
        sbM7228p.append(", telegramId=");
        sbM7228p.append(this.f26713h);
        sbM7228p.append(", email=");
        sbM7228p.append(this.f26714i);
        sbM7228p.append(", premiumExpiresIn=");
        tc5.m10181x(sbM7228p, this.f26715j, ", headerUrl=", this.f26716k);
        ml1.m7235w(sbM7228p, ", fcmToken=", this.f26717l, ", timezone=", this.f26718m);
        ml1.m7235w(sbM7228p, ", interfaceLanguage=", this.f26719n, ", countryCode=", this.f26720o);
        ml1.m7235w(sbM7228p, ", statusTrackId=", this.f26721p, ", statusText=", this.f26722q);
        sbM7228p.append(", monobankCardToken=");
        sbM7228p.append(this.f26723r);
        sbM7228p.append(", isAutoRenewalActive=");
        sbM7228p.append(this.f26724s);
        sbM7228p.append(", lastAutoRenewAttempt=");
        sbM7228p.append(this.f26725t);
        sbM7228p.append(", privacySettings=");
        sbM7228p.append(this.f26726u);
        sbM7228p.append(", verified=");
        sbM7228p.append(this.f26727v);
        sbM7228p.append(", premiumSubscription=");
        sbM7228p.append(this.f26728w);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public C0561p3(String str, String str2, String str3, String str4, List list, List list2, List list3, long j, String str5, long j2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z, Long l, af9 af9Var, boolean z2, h07 h07Var) {
        this.f26706a = str;
        this.f26707b = str2;
        this.f26708c = str3;
        this.f26709d = str4;
        this.f26710e = list;
        this.f26711f = list2;
        this.f26712g = list3;
        this.f26713h = j;
        this.f26714i = str5;
        this.f26715j = j2;
        this.f26716k = str6;
        this.f26717l = str7;
        this.f26718m = str8;
        this.f26719n = str9;
        this.f26720o = str10;
        this.f26721p = str11;
        this.f26722q = str12;
        this.f26723r = str13;
        this.f26724s = z;
        this.f26725t = l;
        this.f26726u = af9Var;
        this.f26727v = z2;
        this.f26728w = h07Var;
    }
}
