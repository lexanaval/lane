package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class hi8 {
    public static final gi8 Companion = new gi8();

    /* JADX INFO: renamed from: i */
    public static final kf4[] f12856i = {null, null, null, null, null, null, o99.m7840K(hj4.f12910j, new ls7((byte) 25)), null};

    /* JADX INFO: renamed from: a */
    public final String f12857a;

    /* JADX INFO: renamed from: b */
    public final String f12858b;

    /* JADX INFO: renamed from: c */
    public final String f12859c;

    /* JADX INFO: renamed from: d */
    public final String f12860d;

    /* JADX INFO: renamed from: e */
    public final x36 f12861e;

    /* JADX INFO: renamed from: f */
    public final boolean f12862f;

    /* JADX INFO: renamed from: g */
    public final List f12863g;

    /* JADX INFO: renamed from: h */
    public final C0556oz f12864h;

    public /* synthetic */ hi8(int i, String str, String str2, String str3, String str4, x36 x36Var, boolean z, List list, C0556oz c0556oz) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, fi8.f9486a.mo24e());
            throw null;
        }
        this.f12857a = str;
        this.f12858b = str2;
        this.f12859c = str3;
        if ((i & 8) == 0) {
            this.f12860d = null;
        } else {
            this.f12860d = str4;
        }
        if ((i & 16) == 0) {
            this.f12861e = null;
        } else {
            this.f12861e = x36Var;
        }
        if ((i & 32) == 0) {
            this.f12862f = false;
        } else {
            this.f12862f = z;
        }
        if ((i & 64) == 0) {
            this.f12863g = wn2.f38991i;
        } else {
            this.f12863g = list;
        }
        if ((i & 128) == 0) {
            this.f12864h = null;
        } else {
            this.f12864h = c0556oz;
        }
    }

    /* JADX INFO: renamed from: a */
    public static hi8 m4539a(hi8 hi8Var, x36 x36Var, boolean z, List list, C0556oz c0556oz, int i) {
        String str = hi8Var.f12857a;
        String str2 = hi8Var.f12858b;
        String str3 = hi8Var.f12859c;
        String str4 = hi8Var.f12860d;
        if ((i & 16) != 0) {
            x36Var = hi8Var.f12861e;
        }
        x36 x36Var2 = x36Var;
        if ((i & 32) != 0) {
            z = hi8Var.f12862f;
        }
        boolean z2 = z;
        if ((i & 64) != 0) {
            list = hi8Var.f12863g;
        }
        List list2 = list;
        if ((i & 128) != 0) {
            c0556oz = hi8Var.f12864h;
        }
        hi8Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        list2.getClass();
        return new hi8(str, str2, str3, str4, x36Var2, z2, list2, c0556oz);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hi8)) {
            return false;
        }
        hi8 hi8Var = (hi8) obj;
        return z14.m12812k(this.f12857a, hi8Var.f12857a) && z14.m12812k(this.f12858b, hi8Var.f12858b) && z14.m12812k(this.f12859c, hi8Var.f12859c) && z14.m12812k(this.f12860d, hi8Var.f12860d) && z14.m12812k(this.f12861e, hi8Var.f12861e) && this.f12862f == hi8Var.f12862f && z14.m12812k(this.f12863g, hi8Var.f12863g) && z14.m12812k(this.f12864h, hi8Var.f12864h);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(this.f12857a.hashCode() * 31, this.f12858b, 31), this.f12859c, 31);
        String str = this.f12860d;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        x36 x36Var = this.f12861e;
        int iM11682a = wv8.m11682a(wv8.m11683b((iHashCode + (x36Var == null ? 0 : x36Var.hashCode())) * 31, 31, this.f12862f), 31, this.f12863g);
        C0556oz c0556oz = this.f12864h;
        return iM11682a + (c0556oz != null ? c0556oz.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("StoredImportSession(importId=", this.f12857a, ", platform=", this.f12858b, ", sourceType=");
        ml1.m7235w(sbM7228p, this.f12859c, ", sourceReference=", this.f12860d, ", progress=");
        sbM7228p.append(this.f12861e);
        sbM7228p.append(", reverse=");
        sbM7228p.append(this.f12862f);
        sbM7228p.append(", applyOptions=");
        sbM7228p.append(this.f12863g);
        sbM7228p.append(", pendingApply=");
        sbM7228p.append(this.f12864h);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public hi8(String str, String str2, String str3, String str4, x36 x36Var, boolean z, List list, C0556oz c0556oz) {
        str.getClass();
        this.f12857a = str;
        this.f12858b = str2;
        this.f12859c = str3;
        this.f12860d = str4;
        this.f12861e = x36Var;
        this.f12862f = z;
        this.f12863g = list;
        this.f12864h = c0556oz;
    }
}
