package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class af9 {
    public static final ze9 Companion = new ze9();

    /* JADX INFO: renamed from: m */
    public static final kf4[] f709m;

    /* JADX INFO: renamed from: a */
    public final boolean f710a;

    /* JADX INFO: renamed from: b */
    public final boolean f711b;

    /* JADX INFO: renamed from: c */
    public final boolean f712c;

    /* JADX INFO: renamed from: d */
    public final boolean f713d;

    /* JADX INFO: renamed from: e */
    public final boolean f714e;

    /* JADX INFO: renamed from: f */
    public final boolean f715f;

    /* JADX INFO: renamed from: g */
    public final boolean f716g;

    /* JADX INFO: renamed from: h */
    public final z37 f717h;

    /* JADX INFO: renamed from: i */
    public final z37 f718i;

    /* JADX INFO: renamed from: j */
    public final z37 f719j;

    /* JADX INFO: renamed from: k */
    public final z37 f720k;

    /* JADX INFO: renamed from: l */
    public final z37 f721l;

    static {
        w39 w39Var = new w39((byte) 23);
        hj4 hj4Var = hj4.f12910j;
        f709m = new kf4[]{null, null, null, null, null, null, null, o99.m7840K(hj4Var, w39Var), o99.m7840K(hj4Var, new w39((byte) 24)), o99.m7840K(hj4Var, new w39((byte) 25)), o99.m7840K(hj4Var, new w39((byte) 26)), o99.m7840K(hj4Var, new w39((byte) 27))};
    }

    public /* synthetic */ af9(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, z37 z37Var, z37 z37Var2, z37 z37Var3, z37 z37Var4, z37 z37Var5) {
        if ((i & 1) == 0) {
            this.f710a = true;
        } else {
            this.f710a = z;
        }
        if ((i & 2) == 0) {
            this.f711b = true;
        } else {
            this.f711b = z2;
        }
        if ((i & 4) == 0) {
            this.f712c = true;
        } else {
            this.f712c = z3;
        }
        if ((i & 8) == 0) {
            this.f713d = true;
        } else {
            this.f713d = z4;
        }
        if ((i & 16) == 0) {
            this.f714e = true;
        } else {
            this.f714e = z5;
        }
        if ((i & 32) == 0) {
            this.f715f = true;
        } else {
            this.f715f = z6;
        }
        if ((i & 64) == 0) {
            this.f716g = false;
        } else {
            this.f716g = z7;
        }
        if ((i & 128) == 0) {
            this.f717h = null;
        } else {
            this.f717h = z37Var;
        }
        if ((i & 256) == 0) {
            this.f718i = null;
        } else {
            this.f718i = z37Var2;
        }
        if ((i & 512) == 0) {
            this.f719j = null;
        } else {
            this.f719j = z37Var3;
        }
        if ((i & 1024) == 0) {
            this.f720k = null;
        } else {
            this.f720k = z37Var4;
        }
        if ((i & 2048) == 0) {
            this.f721l = null;
        } else {
            this.f721l = z37Var5;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m288a() {
        return (this.f717h == null || this.f718i == null || this.f719j == null || this.f720k == null || this.f721l == null) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final af9 m289b(kd9 kd9Var) {
        kd9Var.getClass();
        Boolean bool = kd9Var.f17693a;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : this.f710a;
        Boolean bool2 = kd9Var.f17694b;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : this.f711b;
        Boolean bool3 = kd9Var.f17695c;
        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : this.f712c;
        Boolean bool4 = kd9Var.f17696d;
        boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : this.f713d;
        Boolean bool5 = kd9Var.f17697e;
        boolean zBooleanValue5 = bool5 != null ? bool5.booleanValue() : this.f714e;
        Boolean bool6 = kd9Var.f17698f;
        boolean zBooleanValue6 = bool6 != null ? bool6.booleanValue() : this.f715f;
        Boolean bool7 = kd9Var.f17699g;
        boolean zBooleanValue7 = bool7 != null ? bool7.booleanValue() : this.f716g;
        z37 z37Var = kd9Var.f17700h;
        if (z37Var == null) {
            z37Var = this.f717h;
        }
        z37 z37Var2 = z37Var;
        z37 z37Var3 = kd9Var.f17701i;
        if (z37Var3 == null) {
            z37Var3 = this.f718i;
        }
        z37 z37Var4 = z37Var3;
        z37 z37Var5 = kd9Var.f17702j;
        if (z37Var5 == null) {
            z37Var5 = this.f719j;
        }
        z37 z37Var6 = z37Var5;
        z37 z37Var7 = kd9Var.f17703k;
        if (z37Var7 == null) {
            z37Var7 = this.f720k;
        }
        z37 z37Var8 = z37Var7;
        z37 z37Var9 = kd9Var.f17704l;
        if (z37Var9 == null) {
            z37Var9 = this.f721l;
        }
        return new af9(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, zBooleanValue6, zBooleanValue7, z37Var2, z37Var4, z37Var6, z37Var8, z37Var9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof af9)) {
            return false;
        }
        af9 af9Var = (af9) obj;
        return this.f710a == af9Var.f710a && this.f711b == af9Var.f711b && this.f712c == af9Var.f712c && this.f713d == af9Var.f713d && this.f714e == af9Var.f714e && this.f715f == af9Var.f715f && this.f716g == af9Var.f716g && this.f717h == af9Var.f717h && this.f718i == af9Var.f718i && this.f719j == af9Var.f719j && this.f720k == af9Var.f720k && this.f721l == af9Var.f721l;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(Boolean.hashCode(this.f710a) * 31, 31, this.f711b), 31, this.f712c), 31, this.f713d), 31, this.f714e), 31, this.f715f), 31, this.f716g);
        z37 z37Var = this.f717h;
        int iHashCode = (iM11683b + (z37Var == null ? 0 : z37Var.hashCode())) * 31;
        z37 z37Var2 = this.f718i;
        int iHashCode2 = (iHashCode + (z37Var2 == null ? 0 : z37Var2.hashCode())) * 31;
        z37 z37Var3 = this.f719j;
        int iHashCode3 = (iHashCode2 + (z37Var3 == null ? 0 : z37Var3.hashCode())) * 31;
        z37 z37Var4 = this.f720k;
        int iHashCode4 = (iHashCode3 + (z37Var4 == null ? 0 : z37Var4.hashCode())) * 31;
        z37 z37Var5 = this.f721l;
        return iHashCode4 + (z37Var5 != null ? z37Var5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserPrivacySettings(showPlaylists=");
        sb.append(this.f710a);
        sb.append(", showFollowers=");
        sb.append(this.f711b);
        sb.append(", showFollowing=");
        tc5.m10157B(sb, this.f712c, ", showOnlineStatus=", this.f713d, ", showListeningActivity=");
        tc5.m10157B(sb, this.f714e, ", showLastSeen=", this.f715f, ", presenceFriendsOnly=");
        sb.append(this.f716g);
        sb.append(", onlineStatusAudience=");
        sb.append(this.f717h);
        sb.append(", listeningActivityAudience=");
        sb.append(this.f718i);
        sb.append(", publicPlaylistsAudience=");
        sb.append(this.f719j);
        sb.append(", followingAudience=");
        sb.append(this.f720k);
        sb.append(", followersAudience=");
        sb.append(this.f721l);
        sb.append(")");
        return sb.toString();
    }

    public af9(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, z37 z37Var, z37 z37Var2, z37 z37Var3, z37 z37Var4, z37 z37Var5) {
        this.f710a = z;
        this.f711b = z2;
        this.f712c = z3;
        this.f713d = z4;
        this.f714e = z5;
        this.f715f = z6;
        this.f716g = z7;
        this.f717h = z37Var;
        this.f718i = z37Var2;
        this.f719j = z37Var3;
        this.f720k = z37Var4;
        this.f721l = z37Var5;
    }

    public /* synthetic */ af9() {
        this(true, true, true, true, true, true, false, null, null, null, null, null);
    }
}
