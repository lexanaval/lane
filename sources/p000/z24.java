package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z24 {

    /* JADX INFO: renamed from: a */
    public final String f42740a;

    /* JADX INFO: renamed from: b */
    public final String f42741b;

    /* JADX INFO: renamed from: c */
    public final List f42742c;

    /* JADX INFO: renamed from: d */
    public final Set f42743d;

    /* JADX INFO: renamed from: e */
    public final String f42744e;

    /* JADX INFO: renamed from: f */
    public final Set f42745f;

    /* JADX INFO: renamed from: g */
    public final Set f42746g;

    /* JADX INFO: renamed from: h */
    public final Map f42747h;

    /* JADX INFO: renamed from: i */
    public final boolean f42748i;

    /* JADX INFO: renamed from: j */
    public final boolean f42749j;

    /* JADX INFO: renamed from: k */
    public final boolean f42750k;

    /* JADX INFO: renamed from: l */
    public final boolean f42751l;

    /* JADX INFO: renamed from: m */
    public final String f42752m;

    /* JADX INFO: renamed from: n */
    public final String f42753n;

    /* JADX INFO: renamed from: o */
    public final boolean f42754o;

    /* JADX INFO: renamed from: p */
    public final Map f42755p;

    /* JADX INFO: renamed from: q */
    public final String f42756q;

    /* JADX INFO: renamed from: r */
    public final Set f42757r;

    /* JADX INFO: renamed from: s */
    public final String f42758s;

    /* JADX INFO: renamed from: t */
    public final boolean f42759t;

    /* JADX INFO: renamed from: u */
    public final String f42760u;

    /* JADX INFO: renamed from: v */
    public final String f42761v;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ z24(String str, String str2, Set set, String str3, int i) {
        String str4 = (i & 1) != 0 ? "" : str;
        String str5 = (i & 2) != 0 ? "" : str2;
        int i2 = i & 32;
        co2 co2Var = co2.f4694i;
        Set set2 = i2 != 0 ? co2Var : set;
        boolean z = (i & 256) != 0;
        String str6 = (i & 4096) != 0 ? null : str3;
        boolean z2 = (i & 16384) == 0;
        wn2 wn2Var = wn2.f38991i;
        xn2 xn2Var = xn2.f40641i;
        this(str4, str5, wn2Var, co2Var, null, set2, co2Var, xn2Var, z, false, false, false, str6, null, z2, xn2Var, null, co2Var, null, false, null, null);
    }

    /* JADX INFO: renamed from: b */
    public static z24 m12867b(z24 z24Var, String str, List list, LinkedHashSet linkedHashSet, String str2, Set set, LinkedHashSet linkedHashSet2, Map map, boolean z, boolean z2, boolean z3, boolean z4, String str3, String str4, Map map2, String str5, LinkedHashSet linkedHashSet3, String str6, boolean z5, String str7, String str8, int i) {
        String str9 = z24Var.f42740a;
        String str10 = (i & 2) != 0 ? z24Var.f42741b : str;
        List list2 = (i & 4) != 0 ? z24Var.f42742c : list;
        Set set2 = (i & 8) != 0 ? z24Var.f42743d : linkedHashSet;
        String str11 = (i & 16) != 0 ? z24Var.f42744e : str2;
        Set set3 = (i & 32) != 0 ? z24Var.f42745f : set;
        Set set4 = (i & 64) != 0 ? z24Var.f42746g : linkedHashSet2;
        Map map3 = (i & 128) != 0 ? z24Var.f42747h : map;
        boolean z6 = (i & 256) != 0 ? z24Var.f42748i : z;
        boolean z7 = (i & 512) != 0 ? z24Var.f42749j : z2;
        boolean z8 = (i & 1024) != 0 ? z24Var.f42750k : z3;
        boolean z9 = (i & 2048) != 0 ? z24Var.f42751l : z4;
        String str12 = (i & 4096) != 0 ? z24Var.f42752m : str3;
        String str13 = (i & 8192) != 0 ? z24Var.f42753n : str4;
        boolean z10 = z24Var.f42754o;
        Map map4 = (i & 32768) != 0 ? z24Var.f42755p : map2;
        String str14 = (i & 65536) != 0 ? z24Var.f42756q : str5;
        Set set5 = (i & 131072) != 0 ? z24Var.f42757r : linkedHashSet3;
        String str15 = (i & 262144) != 0 ? z24Var.f42758s : str6;
        boolean z11 = (i & 524288) != 0 ? z24Var.f42759t : z5;
        String str16 = (i & 1048576) != 0 ? z24Var.f42760u : str7;
        String str17 = (i & 2097152) != 0 ? z24Var.f42761v : str8;
        z24Var.getClass();
        str9.getClass();
        str10.getClass();
        list2.getClass();
        set2.getClass();
        set3.getClass();
        set4.getClass();
        map3.getClass();
        map4.getClass();
        set5.getClass();
        return new z24(str9, str10, list2, set2, str11, set3, set4, map3, z6, z7, z8, z9, str12, str13, z10, map4, str14, set5, str15, z11, str16, str17);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12868a(String str) {
        str.getClass();
        if (!this.f42751l || this.f42754o || nl8.m7654p0(str) || str.equals(this.f42744e) || this.f42743d.contains(str) || this.f42745f.contains(str) || this.f42746g.contains(str)) {
            return false;
        }
        List list = this.f42742c;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (z14.m12812k(((re9) it.next()).f30389g, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m12869c() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f42742c) {
            re9 re9Var = (re9) obj;
            if (!z14.m12812k(re9Var.f30389g, this.f42744e) && !this.f42743d.contains(re9Var.f30389g)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z24)) {
            return false;
        }
        z24 z24Var = (z24) obj;
        return z14.m12812k(this.f42740a, z24Var.f42740a) && z14.m12812k(this.f42741b, z24Var.f42741b) && z14.m12812k(this.f42742c, z24Var.f42742c) && z14.m12812k(this.f42743d, z24Var.f42743d) && z14.m12812k(this.f42744e, z24Var.f42744e) && z14.m12812k(this.f42745f, z24Var.f42745f) && z14.m12812k(this.f42746g, z24Var.f42746g) && z14.m12812k(this.f42747h, z24Var.f42747h) && this.f42748i == z24Var.f42748i && this.f42749j == z24Var.f42749j && this.f42750k == z24Var.f42750k && this.f42751l == z24Var.f42751l && z14.m12812k(this.f42752m, z24Var.f42752m) && z14.m12812k(this.f42753n, z24Var.f42753n) && this.f42754o == z24Var.f42754o && z14.m12812k(this.f42755p, z24Var.f42755p) && z14.m12812k(this.f42756q, z24Var.f42756q) && z14.m12812k(this.f42757r, z24Var.f42757r) && z14.m12812k(this.f42758s, z24Var.f42758s) && this.f42759t == z24Var.f42759t && z14.m12812k(this.f42760u, z24Var.f42760u) && z14.m12812k(this.f42761v, z24Var.f42761v);
    }

    public final int hashCode() {
        int iM8175c = ov6.m8175c(this.f42743d, wv8.m11682a(wv8.m11684c(this.f42740a.hashCode() * 31, this.f42741b, 31), 31, this.f42742c), 31);
        String str = this.f42744e;
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(tc5.m10162e(this.f42747h, ov6.m8175c(this.f42746g, ov6.m8175c(this.f42745f, (iM8175c + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31, this.f42748i), 31, this.f42749j), 31, this.f42750k), 31, this.f42751l);
        String str2 = this.f42752m;
        int iHashCode = (iM11683b + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f42753n;
        int iM10162e = tc5.m10162e(this.f42755p, wv8.m11683b((iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f42754o), 31);
        String str4 = this.f42756q;
        int iM8175c2 = ov6.m8175c(this.f42757r, (iM10162e + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.f42758s;
        int iM11683b2 = wv8.m11683b((iM8175c2 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.f42759t);
        String str6 = this.f42760u;
        int iHashCode2 = (iM11683b2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f42761v;
        return iHashCode2 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("InvitePlaylistFriendsUiState(playlistId=", this.f42740a, ", query=", this.f42741b, ", friends=");
        sbM7228p.append(this.f42742c);
        sbM7228p.append(", memberIds=");
        sbM7228p.append(this.f42743d);
        sbM7228p.append(", viewerId=");
        sbM7228p.append(this.f42744e);
        sbM7228p.append(", sentIds=");
        sbM7228p.append(this.f42745f);
        sbM7228p.append(", sendingIds=");
        sbM7228p.append(this.f42746g);
        sbM7228p.append(", invitationErrors=");
        sbM7228p.append(this.f42747h);
        sbM7228p.append(", isLoading=");
        tc5.m10157B(sbM7228p, this.f42748i, ", isLoadingMore=", this.f42749j, ", hasMore=");
        tc5.m10157B(sbM7228p, this.f42750k, ", canInvite=", this.f42751l, ", errorMessage=");
        ml1.m7235w(sbM7228p, this.f42752m, ", loadMoreError=", this.f42753n, ", accessRevoked=");
        sbM7228p.append(this.f42754o);
        sbM7228p.append(", invitationIdsByUser=");
        sbM7228p.append(this.f42755p);
        sbM7228p.append(", lastInvitationId=");
        sbM7228p.append(this.f42756q);
        sbM7228p.append(", cancellingInvitationIds=");
        sbM7228p.append(this.f42757r);
        sbM7228p.append(", cancelError=");
        tc5.m10183z(sbM7228p, this.f42758s, ", isCreatingLink=", this.f42759t, ", shareUrl=");
        return ml1.m7225m(sbM7228p, this.f42760u, ", linkError=", this.f42761v, ")");
    }

    public z24(String str, String str2, List list, Set set, String str3, Set set2, Set set3, Map map, boolean z, boolean z2, boolean z3, boolean z4, String str4, String str5, boolean z5, Map map2, String str6, Set set4, String str7, boolean z6, String str8, String str9) {
        str.getClass();
        str2.getClass();
        this.f42740a = str;
        this.f42741b = str2;
        this.f42742c = list;
        this.f42743d = set;
        this.f42744e = str3;
        this.f42745f = set2;
        this.f42746g = set3;
        this.f42747h = map;
        this.f42748i = z;
        this.f42749j = z2;
        this.f42750k = z3;
        this.f42751l = z4;
        this.f42752m = str4;
        this.f42753n = str5;
        this.f42754o = z5;
        this.f42755p = map2;
        this.f42756q = str6;
        this.f42757r = set4;
        this.f42758s = str7;
        this.f42759t = z6;
        this.f42760u = str8;
        this.f42761v = str9;
    }
}
