package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class fb4 {
    public static final eb4 Companion = new eb4();

    /* JADX INFO: renamed from: q */
    public static final int f9148q;

    /* JADX INFO: renamed from: r */
    public static final kf4[] f9149r;

    /* JADX INFO: renamed from: a */
    public final String f9150a;

    /* JADX INFO: renamed from: b */
    public final String f9151b;

    /* JADX INFO: renamed from: c */
    public final String f9152c;

    /* JADX INFO: renamed from: d */
    public final String f9153d;

    /* JADX INFO: renamed from: e */
    public final boolean f9154e;

    /* JADX INFO: renamed from: f */
    public final String f9155f;

    /* JADX INFO: renamed from: g */
    public final String f9156g;

    /* JADX INFO: renamed from: h */
    public final String f9157h;

    /* JADX INFO: renamed from: i */
    public final long f9158i;

    /* JADX INFO: renamed from: j */
    public final List f9159j;

    /* JADX INFO: renamed from: k */
    public final kx5 f9160k;

    /* JADX INFO: renamed from: l */
    public final List f9161l;

    /* JADX INFO: renamed from: m */
    public final List f9162m;

    /* JADX INFO: renamed from: n */
    public final long f9163n;

    /* JADX INFO: renamed from: o */
    public final cb4 f9164o;

    /* JADX INFO: renamed from: p */
    public final List f9165p;

    static {
        i39 i39Var = j39.Companion;
        jx5 jx5Var = kx5.Companion;
        f9148q = 8;
        v44 v44Var = new v44((byte) 24);
        hj4 hj4Var = hj4.f12910j;
        f9149r = new kf4[]{null, null, null, null, null, null, null, null, null, o99.m7840K(hj4Var, v44Var), null, o99.m7840K(hj4Var, new v44((byte) 25)), o99.m7840K(hj4Var, new v44((byte) 26)), null, null, o99.m7840K(hj4Var, new v44((byte) 27))};
    }

    public /* synthetic */ fb4(int i, String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7, long j, List list, kx5 kx5Var, List list2, List list3, long j2, cb4 cb4Var, List list4) {
        wn2 wn2Var;
        kx5 kx5Var2;
        if ((i & 1) == 0) {
            this.f9150a = "";
        } else {
            this.f9150a = str;
        }
        if ((i & 2) == 0) {
            this.f9151b = "";
        } else {
            this.f9151b = str2;
        }
        if ((i & 4) == 0) {
            this.f9152c = "";
        } else {
            this.f9152c = str3;
        }
        if ((i & 8) == 0) {
            this.f9153d = "";
        } else {
            this.f9153d = str4;
        }
        if ((i & 16) == 0) {
            this.f9154e = false;
        } else {
            this.f9154e = z;
        }
        if ((i & 32) == 0) {
            this.f9155f = "";
        } else {
            this.f9155f = str5;
        }
        if ((i & 64) == 0) {
            this.f9156g = "";
        } else {
            this.f9156g = str6;
        }
        if ((i & 128) == 0) {
            this.f9157h = "";
        } else {
            this.f9157h = str7;
        }
        if ((i & 256) == 0) {
            this.f9158i = 0L;
        } else {
            this.f9158i = j;
        }
        int i2 = i & 512;
        wn2 wn2Var2 = wn2.f38991i;
        if (i2 == 0) {
            this.f9159j = wn2Var2;
        } else {
            this.f9159j = list;
        }
        if ((i & 1024) == 0) {
            kx5Var2 = new kx5(wn2Var2, 0L, 1, 50, 0);
            wn2Var = wn2Var2;
        } else {
            wn2Var = wn2Var2;
            kx5Var2 = kx5Var;
        }
        this.f9160k = kx5Var2;
        if ((i & 2048) == 0) {
            this.f9161l = wn2Var;
        } else {
            this.f9161l = list2;
        }
        if ((i & 4096) == 0) {
            this.f9162m = wn2Var;
        } else {
            this.f9162m = list3;
        }
        this.f9163n = (i & 8192) != 0 ? j2 : 0L;
        this.f9164o = (i & 16384) == 0 ? null : cb4Var;
        if ((i & 32768) == 0) {
            this.f9165p = wn2Var;
        } else {
            this.f9165p = list4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fb4)) {
            return false;
        }
        fb4 fb4Var = (fb4) obj;
        return z14.m12812k(this.f9150a, fb4Var.f9150a) && z14.m12812k(this.f9151b, fb4Var.f9151b) && z14.m12812k(this.f9152c, fb4Var.f9152c) && z14.m12812k(this.f9153d, fb4Var.f9153d) && this.f9154e == fb4Var.f9154e && z14.m12812k(this.f9155f, fb4Var.f9155f) && z14.m12812k(this.f9156g, fb4Var.f9156g) && z14.m12812k(this.f9157h, fb4Var.f9157h) && this.f9158i == fb4Var.f9158i && z14.m12812k(this.f9159j, fb4Var.f9159j) && z14.m12812k(this.f9160k, fb4Var.f9160k) && z14.m12812k(this.f9161l, fb4Var.f9161l) && z14.m12812k(this.f9162m, fb4Var.f9162m) && this.f9163n == fb4Var.f9163n && z14.m12812k(this.f9164o, fb4Var.f9164o) && z14.m12812k(this.f9165p, fb4Var.f9165p);
    }

    public final int hashCode() {
        int iM10161d = tc5.m10161d(wv8.m11682a(wv8.m11682a((this.f9160k.hashCode() + wv8.m11682a(tc5.m10161d(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11683b(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f9150a.hashCode() * 31, this.f9151b, 31), this.f9152c, 31), this.f9153d, 31), 31, this.f9154e), this.f9155f, 31), this.f9156g, 31), this.f9157h, 31), 31, this.f9158i), 31, this.f9159j)) * 31, 31, this.f9161l), 31, this.f9162m), 31, this.f9163n);
        cb4 cb4Var = this.f9164o;
        return this.f9165p.hashCode() + ((iM10161d + (cb4Var == null ? 0 : cb4Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("LaneArtistItem(name=", this.f9150a, ", id=", this.f9151b, ", platform=");
        ml1.m7235w(sbM7228p, this.f9152c, ", description=", this.f9153d, ", verified=");
        tc5.m10156A(sbM7228p, this.f9154e, ", avatarUrl=", this.f9155f, ", headerUrl=");
        ml1.m7235w(sbM7228p, this.f9156g, ", biography=", this.f9157h, ", monthlyListeners=");
        sbM7228p.append(this.f9158i);
        sbM7228p.append(", topTracks=");
        sbM7228p.append(this.f9159j);
        sbM7228p.append(", recentTracks=");
        sbM7228p.append(this.f9160k);
        sbM7228p.append(", albums=");
        sbM7228p.append(this.f9161l);
        sbM7228p.append(", relatedArtists=");
        sbM7228p.append(this.f9162m);
        sbM7228p.append(", lastUpdated=");
        sbM7228p.append(this.f9163n);
        sbM7228p.append(", custom=");
        sbM7228p.append(this.f9164o);
        sbM7228p.append(", playlists=");
        sbM7228p.append(this.f9165p);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public fb4(String str, String str2, String str3, String str4) {
        wn2 wn2Var = wn2.f38991i;
        kx5 kx5Var = new kx5(wn2Var, 0L, 1, 50, 0);
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f9150a = str;
        this.f9151b = str2;
        this.f9152c = str3;
        this.f9153d = "";
        this.f9154e = false;
        this.f9155f = str4;
        this.f9156g = "";
        this.f9157h = "";
        this.f9158i = 0L;
        this.f9159j = wn2Var;
        this.f9160k = kx5Var;
        this.f9161l = wn2Var;
        this.f9162m = wn2Var;
        this.f9163n = 0L;
        this.f9164o = null;
        this.f9165p = wn2Var;
    }
}
