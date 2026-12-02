package p000;

import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class j39 {
    public static final i39 Companion = new i39();

    /* JADX INFO: renamed from: n */
    public static final byte f15649n;

    /* JADX INFO: renamed from: o */
    public static final kf4[] f15650o;

    /* JADX INFO: renamed from: a */
    public final String f15651a;

    /* JADX INFO: renamed from: b */
    public final String f15652b;

    /* JADX INFO: renamed from: c */
    public final String f15653c;

    /* JADX INFO: renamed from: d */
    public final String f15654d;

    /* JADX INFO: renamed from: e */
    public final String f15655e;

    /* JADX INFO: renamed from: f */
    public final String f15656f;

    /* JADX INFO: renamed from: g */
    public final String f15657g;

    /* JADX INFO: renamed from: h */
    public final qf8 f15658h;

    /* JADX INFO: renamed from: i */
    public final xe8 f15659i;

    /* JADX INFO: renamed from: j */
    public final xz1 f15660j;

    /* JADX INFO: renamed from: k */
    public final dr8 f15661k;

    /* JADX INFO: renamed from: l */
    public final List f15662l;

    /* JADX INFO: renamed from: m */
    public final String f15663m;

    static {
        pf8 pf8Var = qf8.Companion;
        f15649n = (byte) 8;
        f15650o = new kf4[]{null, null, null, null, null, null, null, null, null, null, null, o99.m7840K(hj4.f12910j, new sk8((byte) 29)), null};
    }

    public /* synthetic */ j39(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, qf8 qf8Var, xe8 xe8Var, xz1 xz1Var, dr8 dr8Var, List list, String str8) {
        if ((i & 1) == 0) {
            this.f15651a = "";
        } else {
            this.f15651a = str;
        }
        if ((i & 2) == 0) {
            this.f15652b = "";
        } else {
            this.f15652b = str2;
        }
        if ((i & 4) == 0) {
            this.f15653c = "";
        } else {
            this.f15653c = str3;
        }
        if ((i & 8) == 0) {
            this.f15654d = "";
        } else {
            this.f15654d = str4;
        }
        if ((i & 16) == 0) {
            this.f15655e = "";
        } else {
            this.f15655e = str5;
        }
        if ((i & 32) == 0) {
            this.f15656f = "";
        } else {
            this.f15656f = str6;
        }
        if ((i & 64) == 0) {
            this.f15657g = "";
        } else {
            this.f15657g = str7;
        }
        if ((i & 128) == 0) {
            this.f15658h = new qf8(3, null);
        } else {
            this.f15658h = qf8Var;
        }
        if ((i & 256) == 0) {
            this.f15659i = new xe8();
        } else {
            this.f15659i = xe8Var;
        }
        if ((i & 512) == 0) {
            this.f15660j = new xz1();
        } else {
            this.f15660j = xz1Var;
        }
        if ((i & 1024) == 0) {
            this.f15661k = new dr8();
        } else {
            this.f15661k = dr8Var;
        }
        if ((i & 2048) == 0) {
            this.f15662l = wn2.f38991i;
        } else {
            this.f15662l = list;
        }
        if ((i & 4096) == 0) {
            this.f15663m = null;
        } else {
            this.f15663m = str8;
        }
    }

    /* JADX INFO: renamed from: a */
    public static j39 m5501a(j39 j39Var, String str, String str2, int i) {
        String str3 = j39Var.f15651a;
        String str4 = j39Var.f15652b;
        String str5 = j39Var.f15653c;
        String str6 = j39Var.f15654d;
        String str7 = j39Var.f15656f;
        String str8 = j39Var.f15657g;
        qf8 qf8Var = j39Var.f15658h;
        xe8 xe8Var = j39Var.f15659i;
        xz1 xz1Var = j39Var.f15660j;
        dr8 dr8Var = j39Var.f15661k;
        List list = j39Var.f15662l;
        String str9 = (i & 4096) != 0 ? j39Var.f15663m : str2;
        j39Var.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str.getClass();
        str7.getClass();
        str8.getClass();
        qf8Var.getClass();
        xe8Var.getClass();
        xz1Var.getClass();
        dr8Var.getClass();
        list.getClass();
        return new j39(str3, str4, str5, str6, str, str7, str8, qf8Var, xe8Var, xz1Var, dr8Var, list, str9);
    }

    /* JADX INFO: renamed from: b */
    public final List m5502b() {
        String lowerCase = this.f15652b.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (lowerCase.equals("spotify")) {
            return this.f15658h.f28716a;
        }
        return lowerCase.equals("soundcloud") ? zl5.m13004D(this.f15659i.f40213a) : wn2.f38991i;
    }

    /* JADX INFO: renamed from: c */
    public final String m5503c() {
        String str = this.f15655e;
        if (!nl8.m7654p0(str)) {
            return str;
        }
        String str2 = this.f15663m;
        return str2 == null ? "" : str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j39)) {
            return false;
        }
        j39 j39Var = (j39) obj;
        return z14.m12812k(this.f15651a, j39Var.f15651a) && z14.m12812k(this.f15652b, j39Var.f15652b) && z14.m12812k(this.f15653c, j39Var.f15653c) && z14.m12812k(this.f15654d, j39Var.f15654d) && z14.m12812k(this.f15655e, j39Var.f15655e) && z14.m12812k(this.f15656f, j39Var.f15656f) && z14.m12812k(this.f15657g, j39Var.f15657g) && z14.m12812k(this.f15658h, j39Var.f15658h) && z14.m12812k(this.f15659i, j39Var.f15659i) && z14.m12812k(this.f15660j, j39Var.f15660j) && z14.m12812k(this.f15661k, j39Var.f15661k) && z14.m12812k(this.f15662l, j39Var.f15662l) && z14.m12812k(this.f15663m, j39Var.f15663m);
    }

    public final int hashCode() {
        int iM11682a = wv8.m11682a(wv8.m11684c((this.f15660j.hashCode() + ((this.f15659i.hashCode() + ((this.f15658h.hashCode() + wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f15651a.hashCode() * 31, this.f15652b, 31), this.f15653c, 31), this.f15654d, 31), this.f15655e, 31), this.f15656f, 31), this.f15657g, 31)) * 31)) * 31)) * 31, this.f15661k.f6602a, 31), 31, this.f15662l);
        String str = this.f15663m;
        return iM11682a + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("TrackData(songId=", this.f15651a, ", platform=", this.f15652b, ", title=");
        ml1.m7235w(sbM7228p, this.f15653c, ", artistsDisplayedName=", this.f15654d, ", coverUrl=");
        ml1.m7235w(sbM7228p, this.f15655e, ", duration=", this.f15656f, ", genre=");
        sbM7228p.append(this.f15657g);
        sbM7228p.append(", spData=");
        sbM7228p.append(this.f15658h);
        sbM7228p.append(", scData=");
        sbM7228p.append(this.f15659i);
        sbM7228p.append(", dzData=");
        sbM7228p.append(this.f15660j);
        sbM7228p.append(", tgData=");
        sbM7228p.append(this.f15661k);
        sbM7228p.append(", artistAvatars=");
        sbM7228p.append(this.f15662l);
        sbM7228p.append(", coverUrlHighQuality=");
        return ov6.m8187o(sbM7228p, this.f15663m, ")");
    }

    public j39(String str, String str2, String str3, String str4, String str5, String str6, String str7, qf8 qf8Var, xe8 xe8Var, xz1 xz1Var, dr8 dr8Var, List list, String str8) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        qf8Var.getClass();
        this.f15651a = str;
        this.f15652b = str2;
        this.f15653c = str3;
        this.f15654d = str4;
        this.f15655e = str5;
        this.f15656f = str6;
        this.f15657g = str7;
        this.f15658h = qf8Var;
        this.f15659i = xe8Var;
        this.f15660j = xz1Var;
        this.f15661k = dr8Var;
        this.f15662l = list;
        this.f15663m = str8;
    }

    public /* synthetic */ j39(String str, String str2, String str3, String str4, String str5, qf8 qf8Var, String str6, int i) {
        this(str, str2, str3, str4, str5, "", "", (i & 128) != 0 ? new qf8(3, null) : qf8Var, new xe8(), new xz1(), new dr8(), wn2.f38991i, (i & 4096) != 0 ? null : str6);
    }
}
