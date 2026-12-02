package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class wc4 {
    public static final vc4 Companion = new vc4();

    /* JADX INFO: renamed from: n */
    public static final byte f38511n = re9.f30381p;

    /* JADX INFO: renamed from: o */
    public static final kf4[] f38512o;

    /* JADX INFO: renamed from: a */
    public final String f38513a;

    /* JADX INFO: renamed from: b */
    public final String f38514b;

    /* JADX INFO: renamed from: c */
    public final String f38515c;

    /* JADX INFO: renamed from: d */
    public final String f38516d;

    /* JADX INFO: renamed from: e */
    public final List f38517e;

    /* JADX INFO: renamed from: f */
    public final List f38518f;

    /* JADX INFO: renamed from: g */
    public final String f38519g;

    /* JADX INFO: renamed from: h */
    public final String f38520h;

    /* JADX INFO: renamed from: i */
    public final int f38521i;

    /* JADX INFO: renamed from: j */
    public final String f38522j;

    /* JADX INFO: renamed from: k */
    public final long f38523k;

    /* JADX INFO: renamed from: l */
    public final re9 f38524l;

    /* JADX INFO: renamed from: m */
    public final List f38525m;

    static {
        dc4 dc4Var = new dc4((byte) 3);
        hj4 hj4Var = hj4.f12910j;
        f38512o = new kf4[]{null, null, null, null, o99.m7840K(hj4Var, dc4Var), o99.m7840K(hj4Var, new dc4((byte) 4)), null, null, null, null, null, null, o99.m7840K(hj4Var, new dc4((byte) 5))};
    }

    public /* synthetic */ wc4(int i, String str, String str2, String str3, String str4, List list, List list2, String str5, String str6, int i2, String str7, long j, re9 re9Var, List list3) {
        if ((i & 1) == 0) {
            this.f38513a = "";
        } else {
            this.f38513a = str;
        }
        if ((i & 2) == 0) {
            this.f38514b = "";
        } else {
            this.f38514b = str2;
        }
        if ((i & 4) == 0) {
            this.f38515c = "";
        } else {
            this.f38515c = str3;
        }
        if ((i & 8) == 0) {
            this.f38516d = "";
        } else {
            this.f38516d = str4;
        }
        int i3 = i & 16;
        wn2 wn2Var = wn2.f38991i;
        if (i3 == 0) {
            this.f38517e = wn2Var;
        } else {
            this.f38517e = list;
        }
        if ((i & 32) == 0) {
            this.f38518f = wn2Var;
        } else {
            this.f38518f = list2;
        }
        if ((i & 64) == 0) {
            this.f38519g = "";
        } else {
            this.f38519g = str5;
        }
        if ((i & 128) == 0) {
            this.f38520h = "";
        } else {
            this.f38520h = str6;
        }
        if ((i & 256) == 0) {
            this.f38521i = 0;
        } else {
            this.f38521i = i2;
        }
        if ((i & 512) == 0) {
            this.f38522j = "public";
        } else {
            this.f38522j = str7;
        }
        if ((i & 1024) == 0) {
            this.f38523k = 0L;
        } else {
            this.f38523k = j;
        }
        this.f38524l = (i & 2048) == 0 ? null : re9Var;
        if ((i & 4096) == 0) {
            this.f38525m = wn2Var;
        } else {
            this.f38525m = list3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wc4)) {
            return false;
        }
        wc4 wc4Var = (wc4) obj;
        return z14.m12812k(this.f38513a, wc4Var.f38513a) && z14.m12812k(this.f38514b, wc4Var.f38514b) && z14.m12812k(this.f38515c, wc4Var.f38515c) && z14.m12812k(this.f38516d, wc4Var.f38516d) && z14.m12812k(this.f38517e, wc4Var.f38517e) && z14.m12812k(this.f38518f, wc4Var.f38518f) && z14.m12812k(this.f38519g, wc4Var.f38519g) && z14.m12812k(this.f38520h, wc4Var.f38520h) && this.f38521i == wc4Var.f38521i && z14.m12812k(this.f38522j, wc4Var.f38522j) && this.f38523k == wc4Var.f38523k && z14.m12812k(this.f38524l, wc4Var.f38524l) && z14.m12812k(this.f38525m, wc4Var.f38525m);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(wv8.m11684c(tc5.m10160c(this.f38521i, wv8.m11684c(wv8.m11684c(wv8.m11682a(wv8.m11682a(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f38513a.hashCode() * 31, this.f38514b, 31), this.f38515c, 31), this.f38516d, 31), 31, this.f38517e), 31, this.f38518f), this.f38519g, 31), this.f38520h, 31), 31), this.f38522j, 31), 31, this.f38523k);
        re9 re9Var = this.f38524l;
        return this.f38525m.hashCode() + ((iM10161d + (re9Var == null ? 0 : re9Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("LanePlaylistItem(playlistId=", this.f38513a, ", playlistImageUrl=", this.f38514b, ", playlistName=");
        ml1.m7235w(sbM7228p, this.f38515c, ", playlistDescription=", this.f38516d, ", playlistTracksIds=");
        sbM7228p.append(this.f38517e);
        sbM7228p.append(", playlistTracks=");
        sbM7228p.append(this.f38518f);
        sbM7228p.append(", creatorLid=");
        ml1.m7235w(sbM7228p, this.f38519g, ", platform=", this.f38520h, ", tracksCount=");
        sbM7228p.append(this.f38521i);
        sbM7228p.append(", visibility=");
        sbM7228p.append(this.f38522j);
        sbM7228p.append(", lastPrefetchTime=");
        sbM7228p.append(this.f38523k);
        sbM7228p.append(", userInfo=");
        sbM7228p.append(this.f38524l);
        sbM7228p.append(", collaboratorIds=");
        sbM7228p.append(this.f38525m);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
