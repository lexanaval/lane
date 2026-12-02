package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m77 {

    /* JADX INFO: renamed from: p */
    public static final byte f20971p = j39.f15649n;

    /* JADX INFO: renamed from: a */
    public final String f20972a;

    /* JADX INFO: renamed from: b */
    public final String f20973b;

    /* JADX INFO: renamed from: c */
    public final String f20974c;

    /* JADX INFO: renamed from: d */
    public final String f20975d;

    /* JADX INFO: renamed from: e */
    public final String f20976e;

    /* JADX INFO: renamed from: f */
    public final String f20977f;

    /* JADX INFO: renamed from: g */
    public final Long f20978g;

    /* JADX INFO: renamed from: h */
    public final Long f20979h;

    /* JADX INFO: renamed from: i */
    public final o97 f20980i;

    /* JADX INFO: renamed from: j */
    public final boolean f20981j;

    /* JADX INFO: renamed from: k */
    public final boolean f20982k;

    /* JADX INFO: renamed from: l */
    public final boolean f20983l;

    /* JADX INFO: renamed from: m */
    public final boolean f20984m;

    /* JADX INFO: renamed from: n */
    public final List f20985n;

    /* JADX INFO: renamed from: o */
    public final Long f20986o;

    public /* synthetic */ m77(String str, String str2, String str3, String str4, String str5, String str6, Long l, Long l2, o97 o97Var, boolean z, boolean z2, boolean z3, boolean z4, ArrayList arrayList, Long l3, int i) {
        this(str, str2, str3, str4, str5, str6, l, l2, o97Var, z, z2, z3, z4, (i & 8192) != 0 ? wn2.f38991i : arrayList, (i & 16384) != 0 ? null : l3);
    }

    /* JADX INFO: renamed from: a */
    public static m77 m7114a(m77 m77Var, String str, String str2, String str3, String str4, String str5, Long l, o97 o97Var, boolean z, boolean z2, Long l2, int i) {
        String str6 = m77Var.f20972a;
        String str7 = (i & 2) != 0 ? m77Var.f20973b : str;
        String str8 = (i & 4) != 0 ? m77Var.f20974c : str2;
        String str9 = (i & 8) != 0 ? m77Var.f20975d : str3;
        String str10 = (i & 16) != 0 ? m77Var.f20976e : str4;
        String str11 = (i & 32) != 0 ? m77Var.f20977f : str5;
        Long l3 = (i & 64) != 0 ? m77Var.f20978g : l;
        Long l4 = m77Var.f20979h;
        o97 o97Var2 = (i & 256) != 0 ? m77Var.f20980i : o97Var;
        boolean z3 = m77Var.f20981j;
        boolean z4 = (i & 1024) != 0 ? m77Var.f20982k : z;
        boolean z5 = (i & 2048) != 0 ? m77Var.f20983l : z2;
        boolean z6 = m77Var.f20984m;
        String str12 = str7;
        String str13 = str8;
        String str14 = str9;
        String str15 = str10;
        String str16 = str11;
        Long l5 = l3;
        o97 o97Var3 = o97Var2;
        boolean z7 = z4;
        boolean z8 = z5;
        List list = m77Var.f20985n;
        Long l6 = (i & 16384) != 0 ? m77Var.f20986o : l2;
        m77Var.getClass();
        str6.getClass();
        str12.getClass();
        str13.getClass();
        str14.getClass();
        list.getClass();
        return new m77(str6, str12, str13, str14, str15, str16, l5, l4, o97Var3, z3, z7, z8, z6, list, l6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m77)) {
            return false;
        }
        m77 m77Var = (m77) obj;
        return z14.m12812k(this.f20972a, m77Var.f20972a) && z14.m12812k(this.f20973b, m77Var.f20973b) && z14.m12812k(this.f20974c, m77Var.f20974c) && z14.m12812k(this.f20975d, m77Var.f20975d) && z14.m12812k(this.f20976e, m77Var.f20976e) && z14.m12812k(this.f20977f, m77Var.f20977f) && z14.m12812k(this.f20978g, m77Var.f20978g) && z14.m12812k(this.f20979h, m77Var.f20979h) && z14.m12812k(this.f20980i, m77Var.f20980i) && this.f20981j == m77Var.f20981j && this.f20982k == m77Var.f20982k && this.f20983l == m77Var.f20983l && this.f20984m == m77Var.f20984m && z14.m12812k(this.f20985n, m77Var.f20985n) && z14.m12812k(this.f20986o, m77Var.f20986o);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f20972a.hashCode() * 31, this.f20973b, 31), this.f20974c, 31), this.f20975d, 31);
        String str = this.f20976e;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f20977f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.f20978g;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f20979h;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        o97 o97Var = this.f20980i;
        int iM11682a = wv8.m11682a(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b((iHashCode4 + (o97Var == null ? 0 : o97Var.hashCode())) * 31, 31, this.f20981j), 31, this.f20982k), 31, this.f20983l), 31, this.f20984m), 31, this.f20985n);
        Long l3 = this.f20986o;
        return iM11682a + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ProfileContent(laneId=", this.f20972a, ", displayedName=", this.f20973b, ", userName=");
        ml1.m7235w(sbM7228p, this.f20974c, ", avatarUrl=", this.f20975d, ", headerUrl=");
        ml1.m7235w(sbM7228p, this.f20976e, ", statusText=", this.f20977f, ", followersCount=");
        sbM7228p.append(this.f20978g);
        sbM7228p.append(", followingCount=");
        sbM7228p.append(this.f20979h);
        sbM7228p.append(", statusTrack=");
        sbM7228p.append(this.f20980i);
        sbM7228p.append(", isSelf=");
        sbM7228p.append(this.f20981j);
        sbM7228p.append(", isFollowing=");
        tc5.m10157B(sbM7228p, this.f20982k, ", isPremium=", this.f20983l, ", verified=");
        sbM7228p.append(this.f20984m);
        sbM7228p.append(", publicPlaylists=");
        sbM7228p.append(this.f20985n);
        sbM7228p.append(", premiumExpiresIn=");
        sbM7228p.append(this.f20986o);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public m77(String str, String str2, String str3, String str4, String str5, String str6, Long l, Long l2, o97 o97Var, boolean z, boolean z2, boolean z3, boolean z4, List list, Long l3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f20972a = str;
        this.f20973b = str2;
        this.f20974c = str3;
        this.f20975d = str4;
        this.f20976e = str5;
        this.f20977f = str6;
        this.f20978g = l;
        this.f20979h = l2;
        this.f20980i = o97Var;
        this.f20981j = z;
        this.f20982k = z2;
        this.f20983l = z3;
        this.f20984m = z4;
        this.f20985n = list;
        this.f20986o = l3;
    }
}
