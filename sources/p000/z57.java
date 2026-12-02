package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z57 {

    /* JADX INFO: renamed from: u */
    public static final byte f42930u;

    /* JADX INFO: renamed from: a */
    public final boolean f42931a;

    /* JADX INFO: renamed from: b */
    public final boolean f42932b;

    /* JADX INFO: renamed from: c */
    public final String f42933c;

    /* JADX INFO: renamed from: d */
    public final String f42934d;

    /* JADX INFO: renamed from: e */
    public final String f42935e;

    /* JADX INFO: renamed from: f */
    public final boolean f42936f;

    /* JADX INFO: renamed from: g */
    public final ch0 f42937g;

    /* JADX INFO: renamed from: h */
    public final List f42938h;

    /* JADX INFO: renamed from: i */
    public final f57 f42939i;

    /* JADX INFO: renamed from: j */
    public final int f42940j;

    /* JADX INFO: renamed from: k */
    public final String f42941k;

    /* JADX INFO: renamed from: l */
    public final List f42942l;

    /* JADX INFO: renamed from: m */
    public final boolean f42943m;

    /* JADX INFO: renamed from: n */
    public final boolean f42944n;

    /* JADX INFO: renamed from: o */
    public final String f42945o;

    /* JADX INFO: renamed from: p */
    public final String f42946p;

    /* JADX INFO: renamed from: q */
    public final boolean f42947q;

    /* JADX INFO: renamed from: r */
    public final boolean f42948r;

    /* JADX INFO: renamed from: s */
    public final boolean f42949s;

    /* JADX INFO: renamed from: t */
    public final boolean f42950t;

    static {
        bh0 bh0Var = ch0.Companion;
        f42930u = (byte) 8;
    }

    public /* synthetic */ z57(int i, String str) {
        boolean z = (i & 1) != 0;
        ch0 ch0Var = new ch0((eh0) null, (List) null, 7);
        String str2 = (i & 32768) != 0 ? null : str;
        wn2 wn2Var = wn2.f38991i;
        this(z, false, "", "", "", false, ch0Var, wn2Var, f57.f8850i, 1, "", wn2Var, false, false, null, str2, false, false, false, true);
    }

    /* JADX INFO: renamed from: a */
    public static z57 m12890a(z57 z57Var, boolean z, boolean z2, String str, String str2, String str3, boolean z3, ch0 ch0Var, List list, f57 f57Var, int i, String str4, ArrayList arrayList, boolean z4, boolean z5, String str5, String str6, boolean z6, boolean z7, boolean z8, boolean z9, int i2) {
        boolean z10 = (i2 & 1) != 0 ? z57Var.f42931a : z;
        boolean z11 = (i2 & 2) != 0 ? z57Var.f42932b : z2;
        String str7 = (i2 & 4) != 0 ? z57Var.f42933c : str;
        String str8 = (i2 & 8) != 0 ? z57Var.f42934d : str2;
        String str9 = (i2 & 16) != 0 ? z57Var.f42935e : str3;
        boolean z12 = (i2 & 32) != 0 ? z57Var.f42936f : z3;
        ch0 ch0Var2 = (i2 & 64) != 0 ? z57Var.f42937g : ch0Var;
        List list2 = (i2 & 128) != 0 ? z57Var.f42938h : list;
        f57 f57Var2 = (i2 & 256) != 0 ? z57Var.f42939i : f57Var;
        int i3 = (i2 & 512) != 0 ? z57Var.f42940j : i;
        String str10 = (i2 & 1024) != 0 ? z57Var.f42941k : str4;
        List list3 = (i2 & 2048) != 0 ? z57Var.f42942l : arrayList;
        boolean z13 = (i2 & 4096) != 0 ? z57Var.f42943m : z4;
        boolean z14 = (i2 & 8192) != 0 ? z57Var.f42944n : z5;
        boolean z15 = z10;
        String str11 = (i2 & 16384) != 0 ? z57Var.f42945o : str5;
        String str12 = (i2 & 32768) != 0 ? z57Var.f42946p : str6;
        boolean z16 = (i2 & 65536) != 0 ? z57Var.f42947q : z6;
        boolean z17 = (i2 & 131072) != 0 ? z57Var.f42948r : z7;
        boolean z18 = (i2 & 262144) != 0 ? z57Var.f42949s : z8;
        boolean z19 = (i2 & 524288) != 0 ? z57Var.f42950t : z9;
        z57Var.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        ch0Var2.getClass();
        list2.getClass();
        f57Var2.getClass();
        str10.getClass();
        list3.getClass();
        return new z57(z15, z11, str7, str8, str9, z12, ch0Var2, list2, f57Var2, i3, str10, list3, z13, z14, str11, str12, z16, z17, z18, z19);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12891b() {
        return (this.f42931a || this.f42932b || !this.f42947q) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z57)) {
            return false;
        }
        z57 z57Var = (z57) obj;
        return this.f42931a == z57Var.f42931a && this.f42932b == z57Var.f42932b && z14.m12812k(this.f42933c, z57Var.f42933c) && z14.m12812k(this.f42934d, z57Var.f42934d) && z14.m12812k(this.f42935e, z57Var.f42935e) && this.f42936f == z57Var.f42936f && z14.m12812k(this.f42937g, z57Var.f42937g) && z14.m12812k(this.f42938h, z57Var.f42938h) && this.f42939i == z57Var.f42939i && this.f42940j == z57Var.f42940j && z14.m12812k(this.f42941k, z57Var.f42941k) && z14.m12812k(this.f42942l, z57Var.f42942l) && this.f42943m == z57Var.f42943m && this.f42944n == z57Var.f42944n && z14.m12812k(this.f42945o, z57Var.f42945o) && z14.m12812k(this.f42946p, z57Var.f42946p) && this.f42947q == z57Var.f42947q && this.f42948r == z57Var.f42948r && this.f42949s == z57Var.f42949s && this.f42950t == z57Var.f42950t;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11682a(wv8.m11684c(tc5.m10160c(this.f42940j, (this.f42939i.hashCode() + wv8.m11682a((this.f42937g.hashCode() + wv8.m11683b(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11683b(Boolean.hashCode(this.f42931a) * 31, 31, this.f42932b), this.f42933c, 31), this.f42934d, 31), this.f42935e, 31), 31, this.f42936f)) * 31, 31, this.f42938h)) * 31, 31), this.f42941k, 31), 31, this.f42942l), 31, this.f42943m), 31, this.f42944n);
        String str = this.f42945o;
        int iHashCode = (iM11683b + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f42946p;
        return Boolean.hashCode(this.f42950t) + wv8.m11683b(wv8.m11683b(wv8.m11683b((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f42947q), 31, this.f42948r), 31, this.f42949s);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfileAppearanceUiState(loading=");
        sb.append(this.f42931a);
        sb.append(", saving=");
        sb.append(this.f42932b);
        sb.append(", laneId=");
        ml1.m7235w(sb, this.f42933c, ", displayedName=", this.f42934d, ", avatarUrl=");
        tc5.m10183z(sb, this.f42935e, ", isPremium=", this.f42936f, ", frame=");
        sb.append(this.f42937g);
        sb.append(", slots=");
        sb.append(this.f42938h);
        sb.append(", page=");
        sb.append(this.f42939i);
        sb.append(", pickerSlot=");
        sb.append(this.f42940j);
        sb.append(", query=");
        sb.append(this.f42941k);
        sb.append(", badges=");
        sb.append(this.f42942l);
        sb.append(", badgesLoading=");
        tc5.m10157B(sb, this.f42943m, ", hasMoreBadges=", this.f42944n, ", badgeError=");
        ml1.m7235w(sb, this.f42945o, ", error=", this.f42946p, ", dirty=");
        tc5.m10157B(sb, this.f42947q, ", saved=", this.f42948r, ", premiumRequired=");
        sb.append(this.f42949s);
        sb.append(", serverAvailable=");
        sb.append(this.f42950t);
        sb.append(")");
        return sb.toString();
    }

    public z57(boolean z, boolean z2, String str, String str2, String str3, boolean z3, ch0 ch0Var, List list, f57 f57Var, int i, String str4, List list2, boolean z4, boolean z5, String str5, String str6, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f42931a = z;
        this.f42932b = z2;
        this.f42933c = str;
        this.f42934d = str2;
        this.f42935e = str3;
        this.f42936f = z3;
        this.f42937g = ch0Var;
        this.f42938h = list;
        this.f42939i = f57Var;
        this.f42940j = i;
        this.f42941k = str4;
        this.f42942l = list2;
        this.f42943m = z4;
        this.f42944n = z5;
        this.f42945o = str5;
        this.f42946p = str6;
        this.f42947q = z6;
        this.f42948r = z7;
        this.f42949s = z8;
        this.f42950t = z9;
    }
}
