package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i73 {

    /* JADX INFO: renamed from: r */
    public static final int f13936r;

    /* JADX INFO: renamed from: a */
    public final j39 f13937a;

    /* JADX INFO: renamed from: b */
    public final l69 f13938b;

    /* JADX INFO: renamed from: c */
    public final boolean f13939c;

    /* JADX INFO: renamed from: d */
    public final String f13940d;

    /* JADX INFO: renamed from: e */
    public final boolean f13941e;

    /* JADX INFO: renamed from: f */
    public final boolean f13942f;

    /* JADX INFO: renamed from: g */
    public final Boolean f13943g;

    /* JADX INFO: renamed from: h */
    public final boolean f13944h;

    /* JADX INFO: renamed from: i */
    public final boolean f13945i;

    /* JADX INFO: renamed from: j */
    public final boolean f13946j;

    /* JADX INFO: renamed from: k */
    public final String f13947k;

    /* JADX INFO: renamed from: l */
    public final Integer f13948l;

    /* JADX INFO: renamed from: m */
    public final long f13949m;

    /* JADX INFO: renamed from: n */
    public final boolean f13950n;

    /* JADX INFO: renamed from: o */
    public final boolean f13951o;

    /* JADX INFO: renamed from: p */
    public final boolean f13952p;

    /* JADX INFO: renamed from: q */
    public final Long f13953q;

    static {
        k69 k69Var = l69.Companion;
        i39 i39Var = j39.Companion;
        f13936r = 8;
    }

    public /* synthetic */ i73(j39 j39Var, boolean z, boolean z2, boolean z3, Integer num, int i) {
        this(j39Var, null, false, null, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2, null, z3, false, false, null, (i & 2048) != 0 ? null : num, 0L, false, false, true, null);
    }

    /* JADX INFO: renamed from: a */
    public static i73 m4897a(i73 i73Var, j39 j39Var, l69 l69Var, boolean z, String str, boolean z2, boolean z3, Boolean bool, boolean z4, boolean z5, boolean z6, String str2, Integer num, long j, boolean z7, boolean z8, boolean z9, Long l, int i) {
        j39 j39Var2 = (i & 1) != 0 ? i73Var.f13937a : j39Var;
        l69 l69Var2 = (i & 2) != 0 ? i73Var.f13938b : l69Var;
        boolean z10 = (i & 4) != 0 ? i73Var.f13939c : z;
        String str3 = (i & 8) != 0 ? i73Var.f13940d : str;
        boolean z11 = (i & 16) != 0 ? i73Var.f13941e : z2;
        boolean z12 = (i & 32) != 0 ? i73Var.f13942f : z3;
        Boolean bool2 = (i & 64) != 0 ? i73Var.f13943g : bool;
        boolean z13 = (i & 128) != 0 ? i73Var.f13944h : z4;
        boolean z14 = (i & 256) != 0 ? i73Var.f13945i : z5;
        boolean z15 = (i & 512) != 0 ? i73Var.f13946j : z6;
        String str4 = (i & 1024) != 0 ? i73Var.f13947k : str2;
        Integer num2 = (i & 2048) != 0 ? i73Var.f13948l : num;
        long j2 = (i & 4096) != 0 ? i73Var.f13949m : j;
        j39 j39Var3 = j39Var2;
        boolean z16 = (i & 8192) != 0 ? i73Var.f13950n : z7;
        boolean z17 = (i & 16384) != 0 ? i73Var.f13951o : z8;
        boolean z18 = (i & 32768) != 0 ? i73Var.f13952p : z9;
        Long l2 = (i & 65536) != 0 ? i73Var.f13953q : l;
        i73Var.getClass();
        return new i73(j39Var3, l69Var2, z10, str3, z11, z12, bool2, z13, z14, z15, str4, num2, j2, z16, z17, z18, l2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i73)) {
            return false;
        }
        i73 i73Var = (i73) obj;
        return z14.m12812k(this.f13937a, i73Var.f13937a) && z14.m12812k(this.f13938b, i73Var.f13938b) && this.f13939c == i73Var.f13939c && z14.m12812k(this.f13940d, i73Var.f13940d) && this.f13941e == i73Var.f13941e && this.f13942f == i73Var.f13942f && z14.m12812k(this.f13943g, i73Var.f13943g) && this.f13944h == i73Var.f13944h && this.f13945i == i73Var.f13945i && this.f13946j == i73Var.f13946j && z14.m12812k(this.f13947k, i73Var.f13947k) && z14.m12812k(this.f13948l, i73Var.f13948l) && this.f13949m == i73Var.f13949m && this.f13950n == i73Var.f13950n && this.f13951o == i73Var.f13951o && this.f13952p == i73Var.f13952p && z14.m12812k(this.f13953q, i73Var.f13953q);
    }

    public final int hashCode() {
        j39 j39Var = this.f13937a;
        int iHashCode = (j39Var == null ? 0 : j39Var.hashCode()) * 31;
        l69 l69Var = this.f13938b;
        int iM11683b = wv8.m11683b((iHashCode + (l69Var == null ? 0 : l69Var.hashCode())) * 31, 31, this.f13939c);
        String str = this.f13940d;
        int iM11683b2 = wv8.m11683b(wv8.m11683b((iM11683b + (str == null ? 0 : str.hashCode())) * 31, 31, this.f13941e), 31, this.f13942f);
        Boolean bool = this.f13943g;
        int iM11683b3 = wv8.m11683b(wv8.m11683b(wv8.m11683b((iM11683b2 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.f13944h), 31, this.f13945i), 31, this.f13946j);
        String str2 = this.f13947k;
        int iHashCode2 = (iM11683b3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f13948l;
        int iM11683b4 = wv8.m11683b(wv8.m11683b(wv8.m11683b(tc5.m10161d((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31, this.f13949m), 31, this.f13950n), 31, this.f13951o), 31, this.f13952p);
        Long l = this.f13953q;
        return iM11683b4 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FullPlayerUiState(currentTrack=");
        sb.append(this.f13937a);
        sb.append(", stats=");
        sb.append(this.f13938b);
        sb.append(", statsLoading=");
        tc5.m10156A(sb, this.f13939c, ", statsError=", this.f13940d, ", isLiked=");
        tc5.m10157B(sb, this.f13941e, ", likeUpdating=", this.f13942f, ", isExcluded=");
        sb.append(this.f13943g);
        sb.append(", canExclude=");
        sb.append(this.f13944h);
        sb.append(", exclusionUpdating=");
        tc5.m10157B(sb, this.f13945i, ", membershipLoading=", this.f13946j, ", membershipError=");
        sb.append(this.f13947k);
        sb.append(", sleepTimerMinutes=");
        sb.append(this.f13948l);
        sb.append(", likeChangeRevision=");
        sb.append(this.f13949m);
        sb.append(", isDownloaded=");
        sb.append(this.f13950n);
        sb.append(", downloadInProgress=");
        sb.append(this.f13951o);
        sb.append(", downloadAvailable=");
        sb.append(this.f13952p);
        sb.append(", pendingLikesCount=");
        sb.append(this.f13953q);
        sb.append(")");
        return sb.toString();
    }

    public i73(j39 j39Var, l69 l69Var, boolean z, String str, boolean z2, boolean z3, Boolean bool, boolean z4, boolean z5, boolean z6, String str2, Integer num, long j, boolean z7, boolean z8, boolean z9, Long l) {
        this.f13937a = j39Var;
        this.f13938b = l69Var;
        this.f13939c = z;
        this.f13940d = str;
        this.f13941e = z2;
        this.f13942f = z3;
        this.f13943g = bool;
        this.f13944h = z4;
        this.f13945i = z5;
        this.f13946j = z6;
        this.f13947k = str2;
        this.f13948l = num;
        this.f13949m = j;
        this.f13950n = z7;
        this.f13951o = z8;
        this.f13952p = z9;
        this.f13953q = l;
    }
}
