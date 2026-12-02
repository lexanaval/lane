package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o20 {

    /* JADX INFO: renamed from: q */
    public static final byte f24706q = w00.f37885e;

    /* JADX INFO: renamed from: a */
    public final String f24707a;

    /* JADX INFO: renamed from: b */
    public final boolean f24708b;

    /* JADX INFO: renamed from: c */
    public final boolean f24709c;

    /* JADX INFO: renamed from: d */
    public final Long f24710d;

    /* JADX INFO: renamed from: e */
    public final w00 f24711e;

    /* JADX INFO: renamed from: f */
    public final List f24712f;

    /* JADX INFO: renamed from: g */
    public final boolean f24713g;

    /* JADX INFO: renamed from: h */
    public final boolean f24714h;

    /* JADX INFO: renamed from: i */
    public final Integer f24715i;

    /* JADX INFO: renamed from: j */
    public final boolean f24716j;

    /* JADX INFO: renamed from: k */
    public final String f24717k;

    /* JADX INFO: renamed from: l */
    public final boolean f24718l;

    /* JADX INFO: renamed from: m */
    public final boolean f24719m;

    /* JADX INFO: renamed from: n */
    public final String f24720n;

    /* JADX INFO: renamed from: o */
    public final String f24721o;

    /* JADX INFO: renamed from: p */
    public final String f24722p;

    public o20(String str, boolean z, boolean z2, Long l, w00 w00Var, List list, boolean z3, boolean z4, Integer num, boolean z5, String str2, boolean z6, boolean z7, String str3, String str4, String str5) {
        this.f24707a = str;
        this.f24708b = z;
        this.f24709c = z2;
        this.f24710d = l;
        this.f24711e = w00Var;
        this.f24712f = list;
        this.f24713g = z3;
        this.f24714h = z4;
        this.f24715i = num;
        this.f24716j = z5;
        this.f24717k = str2;
        this.f24718l = z6;
        this.f24719m = z7;
        this.f24720n = str3;
        this.f24721o = str4;
        this.f24722p = str5;
    }

    /* JADX INFO: renamed from: a */
    public static o20 m7795a(o20 o20Var, boolean z, Long l, w00 w00Var, ArrayList arrayList, boolean z2, boolean z3, Integer num, boolean z4, String str, boolean z5, boolean z6, String str2, String str3, String str4, int i) {
        String str5 = o20Var.f24707a;
        boolean z7 = (i & 2) != 0 ? o20Var.f24708b : z;
        boolean z8 = (i & 4) != 0 ? o20Var.f24709c : true;
        Long l2 = (i & 8) != 0 ? o20Var.f24710d : l;
        w00 w00Var2 = (i & 16) != 0 ? o20Var.f24711e : w00Var;
        List list = (i & 32) != 0 ? o20Var.f24712f : arrayList;
        boolean z9 = (i & 64) != 0 ? o20Var.f24713g : z2;
        boolean z10 = (i & 128) != 0 ? o20Var.f24714h : z3;
        Integer num2 = (i & 256) != 0 ? o20Var.f24715i : num;
        boolean z11 = (i & 512) != 0 ? o20Var.f24716j : z4;
        String str6 = (i & 1024) != 0 ? o20Var.f24717k : str;
        boolean z12 = (i & 2048) != 0 ? o20Var.f24718l : z5;
        boolean z13 = (i & 4096) != 0 ? o20Var.f24719m : z6;
        String str7 = (i & 8192) != 0 ? o20Var.f24720n : str2;
        String str8 = (i & 16384) != 0 ? o20Var.f24721o : str3;
        String str9 = (i & 32768) != 0 ? o20Var.f24722p : str4;
        o20Var.getClass();
        list.getClass();
        str6.getClass();
        return new o20(str5, z7, z8, l2, w00Var2, list, z9, z10, num2, z11, str6, z12, z13, str7, str8, str9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o20)) {
            return false;
        }
        o20 o20Var = (o20) obj;
        return z14.m12812k(this.f24707a, o20Var.f24707a) && this.f24708b == o20Var.f24708b && this.f24709c == o20Var.f24709c && z14.m12812k(this.f24710d, o20Var.f24710d) && z14.m12812k(this.f24711e, o20Var.f24711e) && z14.m12812k(this.f24712f, o20Var.f24712f) && this.f24713g == o20Var.f24713g && this.f24714h == o20Var.f24714h && z14.m12812k(this.f24715i, o20Var.f24715i) && this.f24716j == o20Var.f24716j && z14.m12812k(this.f24717k, o20Var.f24717k) && this.f24718l == o20Var.f24718l && this.f24719m == o20Var.f24719m && z14.m12812k(this.f24720n, o20Var.f24720n) && z14.m12812k(this.f24721o, o20Var.f24721o) && z14.m12812k(this.f24722p, o20Var.f24722p);
    }

    public final int hashCode() {
        String str = this.f24707a;
        int iM11683b = wv8.m11683b(wv8.m11683b((str == null ? 0 : str.hashCode()) * 31, 31, this.f24708b), 31, this.f24709c);
        Long l = this.f24710d;
        int iHashCode = (iM11683b + (l == null ? 0 : l.hashCode())) * 31;
        w00 w00Var = this.f24711e;
        int iM11683b2 = wv8.m11683b(wv8.m11683b(wv8.m11682a((iHashCode + (w00Var == null ? 0 : w00Var.hashCode())) * 31, 31, this.f24712f), 31, this.f24713g), 31, this.f24714h);
        Integer num = this.f24715i;
        int iM11683b3 = wv8.m11683b(wv8.m11683b(wv8.m11684c(wv8.m11683b((iM11683b2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.f24716j), this.f24717k, 31), 31, this.f24718l), 31, this.f24719m);
        String str2 = this.f24720n;
        int iHashCode2 = (iM11683b3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f24721o;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f24722p;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ArtistMemorialUiState(artistId=");
        sb.append(this.f24707a);
        sb.append(", summaryLoading=");
        sb.append(this.f24708b);
        sb.append(", summaryLoaded=");
        sb.append(this.f24709c);
        sb.append(", totalCandles=");
        sb.append(this.f24710d);
        sb.append(", ownCandle=");
        sb.append(this.f24711e);
        sb.append(", candles=");
        sb.append(this.f24712f);
        sb.append(", listLoading=");
        tc5.m10157B(sb, this.f24713g, ", listLoaded=", this.f24714h, ", nextPage=");
        sb.append(this.f24715i);
        sb.append(", editorOpen=");
        sb.append(this.f24716j);
        sb.append(", draftText=");
        tc5.m10183z(sb, this.f24717k, ", saving=", this.f24718l, ", deleting=");
        tc5.m10156A(sb, this.f24719m, ", summaryError=", this.f24720n, ", listError=");
        return ml1.m7225m(sb, this.f24721o, ", actionError=", this.f24722p, ")");
    }

    public /* synthetic */ o20(int i, String str) {
        this((i & 1) != 0 ? null : str, false, false, null, null, wn2.f38991i, false, false, null, false, "", false, false, null, null, null);
    }
}
