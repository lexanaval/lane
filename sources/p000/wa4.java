package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class wa4 {
    public static final va4 Companion = new va4();

    /* JADX INFO: renamed from: k */
    public static final kf4[] f38436k;

    /* JADX INFO: renamed from: a */
    public final String f38437a;

    /* JADX INFO: renamed from: b */
    public final String f38438b;

    /* JADX INFO: renamed from: c */
    public final String f38439c;

    /* JADX INFO: renamed from: d */
    public final String f38440d;

    /* JADX INFO: renamed from: e */
    public final String f38441e;

    /* JADX INFO: renamed from: f */
    public final String f38442f;

    /* JADX INFO: renamed from: g */
    public final List f38443g;

    /* JADX INFO: renamed from: h */
    public final String f38444h;

    /* JADX INFO: renamed from: i */
    public final List f38445i;

    /* JADX INFO: renamed from: j */
    public final long f38446j;

    static {
        v44 v44Var = new v44((byte) 17);
        hj4 hj4Var = hj4.f12910j;
        f38436k = new kf4[]{null, null, null, null, null, null, o99.m7840K(hj4Var, v44Var), null, o99.m7840K(hj4Var, new v44((byte) 18)), null};
    }

    public /* synthetic */ wa4(int i, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, List list2, long j) {
        if ((i & 1) == 0) {
            this.f38437a = "";
        } else {
            this.f38437a = str;
        }
        if ((i & 2) == 0) {
            this.f38438b = "";
        } else {
            this.f38438b = str2;
        }
        if ((i & 4) == 0) {
            this.f38439c = "";
        } else {
            this.f38439c = str3;
        }
        if ((i & 8) == 0) {
            this.f38440d = "";
        } else {
            this.f38440d = str4;
        }
        if ((i & 16) == 0) {
            this.f38441e = "";
        } else {
            this.f38441e = str5;
        }
        if ((i & 32) == 0) {
            this.f38442f = "";
        } else {
            this.f38442f = str6;
        }
        if ((i & 64) == 0) {
            this.f38443g = wn2.f38991i;
        } else {
            this.f38443g = list;
        }
        if ((i & 128) == 0) {
            this.f38444h = "";
        } else {
            this.f38444h = str7;
        }
        if ((i & 256) == 0) {
            this.f38445i = null;
        } else {
            this.f38445i = list2;
        }
        if ((i & 512) == 0) {
            this.f38446j = 0L;
        } else {
            this.f38446j = j;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wa4)) {
            return false;
        }
        wa4 wa4Var = (wa4) obj;
        return z14.m12812k(this.f38437a, wa4Var.f38437a) && z14.m12812k(this.f38438b, wa4Var.f38438b) && z14.m12812k(this.f38439c, wa4Var.f38439c) && z14.m12812k(this.f38440d, wa4Var.f38440d) && z14.m12812k(this.f38441e, wa4Var.f38441e) && z14.m12812k(this.f38442f, wa4Var.f38442f) && z14.m12812k(this.f38443g, wa4Var.f38443g) && z14.m12812k(this.f38444h, wa4Var.f38444h) && z14.m12812k(this.f38445i, wa4Var.f38445i) && this.f38446j == wa4Var.f38446j;
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11682a(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f38437a.hashCode() * 31, this.f38438b, 31), this.f38439c, 31), this.f38440d, 31), this.f38441e, 31), this.f38442f, 31), 31, this.f38443g), this.f38444h, 31);
        List list = this.f38445i;
        return Long.hashCode(this.f38446j) + ((iM11684c + (list == null ? 0 : list.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("LaneAlbumItem(name=", this.f38437a, ", id=", this.f38438b, ", platform=");
        ml1.m7235w(sbM7228p, this.f38439c, ", type=", this.f38440d, ", coverUrl=");
        ml1.m7235w(sbM7228p, this.f38441e, ", year=", this.f38442f, ", artists=");
        sbM7228p.append(this.f38443g);
        sbM7228p.append(", artistsDisplayedName=");
        sbM7228p.append(this.f38444h);
        sbM7228p.append(", tracks=");
        sbM7228p.append(this.f38445i);
        sbM7228p.append(", lastUpdated=");
        sbM7228p.append(this.f38446j);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public wa4(int i, String str, String str2, String str3, String str4, String str5) {
        str = (i & 1) != 0 ? "" : str;
        str4 = (i & 16) != 0 ? "" : str4;
        str5 = (i & 128) != 0 ? "" : str5;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.f38437a = str;
        this.f38438b = str2;
        this.f38439c = str3;
        this.f38440d = "";
        this.f38441e = str4;
        this.f38442f = "";
        this.f38443g = wn2.f38991i;
        this.f38444h = str5;
        this.f38445i = null;
        this.f38446j = 0L;
    }
}
