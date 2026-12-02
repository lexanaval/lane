package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ai7 {
    public static final zh7 Companion = new zh7();

    /* JADX INFO: renamed from: g */
    public static final kf4[] f864g;

    /* JADX INFO: renamed from: a */
    public final boolean f865a;

    /* JADX INFO: renamed from: b */
    public final List f866b;

    /* JADX INFO: renamed from: c */
    public final List f867c;

    /* JADX INFO: renamed from: d */
    public final List f868d;

    /* JADX INFO: renamed from: e */
    public final xf7 f869e;

    /* JADX INFO: renamed from: f */
    public final long f870f;

    static {
        gf7 gf7Var = new gf7((byte) 12);
        hj4 hj4Var = hj4.f12910j;
        f864g = new kf4[]{null, o99.m7840K(hj4Var, gf7Var), o99.m7840K(hj4Var, new gf7((byte) 13)), o99.m7840K(hj4Var, new gf7((byte) 14)), o99.m7840K(hj4Var, new gf7((byte) 15)), null};
    }

    public /* synthetic */ ai7(int i, boolean z, List list, List list2, List list3, xf7 xf7Var, long j) {
        this.f865a = (i & 1) == 0 ? true : z;
        int i2 = i & 2;
        wn2 wn2Var = wn2.f38991i;
        if (i2 == 0) {
            this.f866b = wn2Var;
        } else {
            this.f866b = list;
        }
        if ((i & 4) == 0) {
            this.f867c = wn2Var;
        } else {
            this.f867c = list2;
        }
        if ((i & 8) == 0) {
            this.f868d = wn2Var;
        } else {
            this.f868d = list3;
        }
        if ((i & 16) == 0) {
            this.f869e = xf7.f40251k;
        } else {
            this.f869e = xf7Var;
        }
        if ((i & 32) == 0) {
            this.f870f = 0L;
        } else {
            this.f870f = j;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ai7)) {
            return false;
        }
        ai7 ai7Var = (ai7) obj;
        return this.f865a == ai7Var.f865a && z14.m12812k(this.f866b, ai7Var.f866b) && z14.m12812k(this.f867c, ai7Var.f867c) && z14.m12812k(this.f868d, ai7Var.f868d) && this.f869e == ai7Var.f869e && this.f870f == ai7Var.f870f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f870f) + ((this.f869e.hashCode() + wv8.m11682a(wv8.m11682a(wv8.m11682a(Boolean.hashCode(this.f865a) * 31, 31, this.f866b), 31, this.f867c), 31, this.f868d)) * 31);
    }

    public final String toString() {
        return "RecommendationSettings(useListeningHistory=" + this.f865a + ", ignoredPlaylistIds=" + this.f866b + ", preferredLanguages=" + this.f867c + ", preferredGenres=" + this.f868d + ", discoveryLevel=" + this.f869e + ", updatedAt=" + this.f870f + ")";
    }
}
