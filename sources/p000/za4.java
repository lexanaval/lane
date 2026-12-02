package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class za4 {
    public static final ya4 Companion = new ya4();

    /* JADX INFO: renamed from: o */
    public static final kf4[] f43071o;

    /* JADX INFO: renamed from: a */
    public final String f43072a;

    /* JADX INFO: renamed from: b */
    public final String f43073b;

    /* JADX INFO: renamed from: c */
    public final String f43074c;

    /* JADX INFO: renamed from: d */
    public final String f43075d;

    /* JADX INFO: renamed from: e */
    public final String f43076e;

    /* JADX INFO: renamed from: f */
    public final String f43077f;

    /* JADX INFO: renamed from: g */
    public final List f43078g;

    /* JADX INFO: renamed from: h */
    public final String f43079h;

    /* JADX INFO: renamed from: i */
    public final long f43080i;

    /* JADX INFO: renamed from: j */
    public final long f43081j;

    /* JADX INFO: renamed from: k */
    public final long f43082k;

    /* JADX INFO: renamed from: l */
    public final C0906ye f43083l;

    /* JADX INFO: renamed from: m */
    public final List f43084m;

    /* JADX INFO: renamed from: n */
    public final List f43085n;

    static {
        v44 v44Var = new v44((byte) 19);
        hj4 hj4Var = hj4.f12910j;
        f43071o = new kf4[]{null, null, null, null, null, null, o99.m7840K(hj4Var, v44Var), null, null, null, null, null, o99.m7840K(hj4Var, new v44((byte) 20)), o99.m7840K(hj4Var, new v44((byte) 21))};
    }

    public /* synthetic */ za4(int i, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, long j, long j2, long j3, C0906ye c0906ye, List list2, List list3) {
        if (8191 != (i & 8191)) {
            s85.m9651F(i, 8191, xa4.f40014a.mo24e());
            throw null;
        }
        this.f43072a = str;
        this.f43073b = str2;
        this.f43074c = str3;
        this.f43075d = str4;
        this.f43076e = str5;
        this.f43077f = str6;
        this.f43078g = list;
        this.f43079h = str7;
        this.f43080i = j;
        this.f43081j = j2;
        this.f43082k = j3;
        this.f43083l = c0906ye;
        this.f43084m = list2;
        this.f43085n = (i & 8192) == 0 ? wn2.f38991i : list3;
    }

    /* JADX INFO: renamed from: a */
    public static za4 m12906a(za4 za4Var, long j, long j2, C0906ye c0906ye, int i) {
        String str = za4Var.f43072a;
        String str2 = za4Var.f43073b;
        String str3 = za4Var.f43074c;
        String str4 = za4Var.f43075d;
        String str5 = za4Var.f43076e;
        String str6 = za4Var.f43077f;
        List list = za4Var.f43078g;
        String str7 = za4Var.f43079h;
        long j3 = (i & 256) != 0 ? za4Var.f43080i : j;
        long j4 = (i & 512) != 0 ? za4Var.f43081j : j2;
        long j5 = za4Var.f43082k;
        List list2 = (i & 4096) != 0 ? za4Var.f43084m : wn2.f38991i;
        List list3 = za4Var.f43085n;
        za4Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        list.getClass();
        str7.getClass();
        list2.getClass();
        list3.getClass();
        return new za4(str, str2, str3, str4, str5, str6, list, str7, j3, j4, j5, c0906ye, list2, list3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za4)) {
            return false;
        }
        za4 za4Var = (za4) obj;
        return z14.m12812k(this.f43072a, za4Var.f43072a) && z14.m12812k(this.f43073b, za4Var.f43073b) && z14.m12812k(this.f43074c, za4Var.f43074c) && z14.m12812k(this.f43075d, za4Var.f43075d) && z14.m12812k(this.f43076e, za4Var.f43076e) && z14.m12812k(this.f43077f, za4Var.f43077f) && z14.m12812k(this.f43078g, za4Var.f43078g) && z14.m12812k(this.f43079h, za4Var.f43079h) && this.f43080i == za4Var.f43080i && this.f43081j == za4Var.f43081j && this.f43082k == za4Var.f43082k && z14.m12812k(this.f43083l, za4Var.f43083l) && z14.m12812k(this.f43084m, za4Var.f43084m) && z14.m12812k(this.f43085n, za4Var.f43085n);
    }

    public final int hashCode() {
        return this.f43085n.hashCode() + wv8.m11682a((this.f43083l.hashCode() + tc5.m10161d(tc5.m10161d(tc5.m10161d(wv8.m11684c(wv8.m11682a(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f43072a.hashCode() * 31, this.f43073b, 31), this.f43074c, 31), this.f43075d, 31), this.f43076e, 31), this.f43077f, 31), 31, this.f43078g), this.f43079h, 31), 31, this.f43080i), 31, this.f43081j), 31, this.f43082k)) * 31, 31, this.f43084m);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("LaneAlbumResponse(name=", this.f43072a, ", id=", this.f43073b, ", platform=");
        ml1.m7235w(sbM7228p, this.f43074c, ", type=", this.f43075d, ", coverUrl=");
        ml1.m7235w(sbM7228p, this.f43076e, ", year=", this.f43077f, ", artists=");
        sbM7228p.append(this.f43078g);
        sbM7228p.append(", artistsDisplayedName=");
        sbM7228p.append(this.f43079h);
        sbM7228p.append(", totalDurationSeconds=");
        sbM7228p.append(this.f43080i);
        tc5.m10182y(sbM7228p, ", totalDurationMinutes=", this.f43081j, ", lastUpdated=");
        sbM7228p.append(this.f43082k);
        sbM7228p.append(", tracks=");
        sbM7228p.append(this.f43083l);
        sbM7228p.append(", relatedAlbums=");
        sbM7228p.append(this.f43084m);
        sbM7228p.append(", artistDetails=");
        sbM7228p.append(this.f43085n);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public za4(String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, long j, long j2, long j3, C0906ye c0906ye, List list2, List list3) {
        this.f43072a = str;
        this.f43073b = str2;
        this.f43074c = str3;
        this.f43075d = str4;
        this.f43076e = str5;
        this.f43077f = str6;
        this.f43078g = list;
        this.f43079h = str7;
        this.f43080i = j;
        this.f43081j = j2;
        this.f43082k = j3;
        this.f43083l = c0906ye;
        this.f43084m = list2;
        this.f43085n = list3;
    }
}
