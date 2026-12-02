package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class kd9 {
    public static final jd9 Companion = new jd9();

    /* JADX INFO: renamed from: m */
    public static final kf4[] f17692m;

    /* JADX INFO: renamed from: a */
    public final Boolean f17693a;

    /* JADX INFO: renamed from: b */
    public final Boolean f17694b;

    /* JADX INFO: renamed from: c */
    public final Boolean f17695c;

    /* JADX INFO: renamed from: d */
    public final Boolean f17696d;

    /* JADX INFO: renamed from: e */
    public final Boolean f17697e;

    /* JADX INFO: renamed from: f */
    public final Boolean f17698f;

    /* JADX INFO: renamed from: g */
    public final Boolean f17699g;

    /* JADX INFO: renamed from: h */
    public final z37 f17700h;

    /* JADX INFO: renamed from: i */
    public final z37 f17701i;

    /* JADX INFO: renamed from: j */
    public final z37 f17702j;

    /* JADX INFO: renamed from: k */
    public final z37 f17703k;

    /* JADX INFO: renamed from: l */
    public final z37 f17704l;

    static {
        w39 w39Var = new w39((byte) 8);
        hj4 hj4Var = hj4.f12910j;
        f17692m = new kf4[]{null, null, null, null, null, null, null, o99.m7840K(hj4Var, w39Var), o99.m7840K(hj4Var, new w39((byte) 9)), o99.m7840K(hj4Var, new w39((byte) 10)), o99.m7840K(hj4Var, new w39((byte) 11)), o99.m7840K(hj4Var, new w39((byte) 12))};
    }

    public /* synthetic */ kd9(int i, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, z37 z37Var, z37 z37Var2, z37 z37Var3, z37 z37Var4, z37 z37Var5) {
        if ((i & 1) == 0) {
            this.f17693a = null;
        } else {
            this.f17693a = bool;
        }
        if ((i & 2) == 0) {
            this.f17694b = null;
        } else {
            this.f17694b = bool2;
        }
        if ((i & 4) == 0) {
            this.f17695c = null;
        } else {
            this.f17695c = bool3;
        }
        if ((i & 8) == 0) {
            this.f17696d = null;
        } else {
            this.f17696d = bool4;
        }
        if ((i & 16) == 0) {
            this.f17697e = null;
        } else {
            this.f17697e = bool5;
        }
        if ((i & 32) == 0) {
            this.f17698f = null;
        } else {
            this.f17698f = bool6;
        }
        if ((i & 64) == 0) {
            this.f17699g = null;
        } else {
            this.f17699g = bool7;
        }
        if ((i & 128) == 0) {
            this.f17700h = null;
        } else {
            this.f17700h = z37Var;
        }
        if ((i & 256) == 0) {
            this.f17701i = null;
        } else {
            this.f17701i = z37Var2;
        }
        if ((i & 512) == 0) {
            this.f17702j = null;
        } else {
            this.f17702j = z37Var3;
        }
        if ((i & 1024) == 0) {
            this.f17703k = null;
        } else {
            this.f17703k = z37Var4;
        }
        if ((i & 2048) == 0) {
            this.f17704l = null;
        } else {
            this.f17704l = z37Var5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd9)) {
            return false;
        }
        kd9 kd9Var = (kd9) obj;
        return z14.m12812k(this.f17693a, kd9Var.f17693a) && z14.m12812k(this.f17694b, kd9Var.f17694b) && z14.m12812k(this.f17695c, kd9Var.f17695c) && z14.m12812k(this.f17696d, kd9Var.f17696d) && z14.m12812k(this.f17697e, kd9Var.f17697e) && z14.m12812k(this.f17698f, kd9Var.f17698f) && z14.m12812k(this.f17699g, kd9Var.f17699g) && this.f17700h == kd9Var.f17700h && this.f17701i == kd9Var.f17701i && this.f17702j == kd9Var.f17702j && this.f17703k == kd9Var.f17703k && this.f17704l == kd9Var.f17704l;
    }

    public final int hashCode() {
        Boolean bool = this.f17693a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f17694b;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f17695c;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.f17696d;
        int iHashCode4 = (iHashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.f17697e;
        int iHashCode5 = (iHashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.f17698f;
        int iHashCode6 = (iHashCode5 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.f17699g;
        int iHashCode7 = (iHashCode6 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        z37 z37Var = this.f17700h;
        int iHashCode8 = (iHashCode7 + (z37Var == null ? 0 : z37Var.hashCode())) * 31;
        z37 z37Var2 = this.f17701i;
        int iHashCode9 = (iHashCode8 + (z37Var2 == null ? 0 : z37Var2.hashCode())) * 31;
        z37 z37Var3 = this.f17702j;
        int iHashCode10 = (iHashCode9 + (z37Var3 == null ? 0 : z37Var3.hashCode())) * 31;
        z37 z37Var4 = this.f17703k;
        int iHashCode11 = (iHashCode10 + (z37Var4 == null ? 0 : z37Var4.hashCode())) * 31;
        z37 z37Var5 = this.f17704l;
        return iHashCode11 + (z37Var5 != null ? z37Var5.hashCode() : 0);
    }

    public final String toString() {
        return "UpdatePrivacyRequest(showPlaylists=" + this.f17693a + ", showFollowers=" + this.f17694b + ", showFollowing=" + this.f17695c + ", showOnlineStatus=" + this.f17696d + ", showListeningActivity=" + this.f17697e + ", showLastSeen=" + this.f17698f + ", presenceFriendsOnly=" + this.f17699g + ", onlineStatusAudience=" + this.f17700h + ", listeningActivityAudience=" + this.f17701i + ", publicPlaylistsAudience=" + this.f17702j + ", followingAudience=" + this.f17703k + ", followersAudience=" + this.f17704l + ")";
    }

    public kd9(Boolean bool, Boolean bool2, Boolean bool3, z37 z37Var, z37 z37Var2, z37 z37Var3, z37 z37Var4, z37 z37Var5, int i) {
        bool = (i & 1) != 0 ? null : bool;
        bool2 = (i & 2) != 0 ? null : bool2;
        bool3 = (i & 4) != 0 ? null : bool3;
        z37Var = (i & 128) != 0 ? null : z37Var;
        z37Var2 = (i & 256) != 0 ? null : z37Var2;
        z37Var3 = (i & 512) != 0 ? null : z37Var3;
        z37Var4 = (i & 1024) != 0 ? null : z37Var4;
        z37Var5 = (i & 2048) != 0 ? null : z37Var5;
        this.f17693a = bool;
        this.f17694b = bool2;
        this.f17695c = bool3;
        this.f17696d = null;
        this.f17697e = null;
        this.f17698f = null;
        this.f17699g = null;
        this.f17700h = z37Var;
        this.f17701i = z37Var2;
        this.f17702j = z37Var3;
        this.f17703k = z37Var4;
        this.f17704l = z37Var5;
    }
}
