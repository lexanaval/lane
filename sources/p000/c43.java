package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class c43 {
    public static final b43 Companion = new b43();

    /* JADX INFO: renamed from: a */
    public final String f3686a;

    /* JADX INFO: renamed from: b */
    public final String f3687b;

    /* JADX INFO: renamed from: c */
    public final String f3688c;

    /* JADX INFO: renamed from: d */
    public final String f3689d;

    /* JADX INFO: renamed from: e */
    public final String f3690e;

    /* JADX INFO: renamed from: f */
    public final String f3691f;

    /* JADX INFO: renamed from: g */
    public final String f3692g;

    /* JADX INFO: renamed from: h */
    public final String f3693h;

    /* JADX INFO: renamed from: i */
    public final long f3694i;

    /* JADX INFO: renamed from: j */
    public final boolean f3695j;

    /* JADX INFO: renamed from: k */
    public final long f3696k;

    /* JADX INFO: renamed from: l */
    public final boolean f3697l;

    /* JADX INFO: renamed from: m */
    public final long f3698m;

    /* JADX INFO: renamed from: n */
    public final ue9 f3699n;

    public /* synthetic */ c43(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, boolean z, long j2, boolean z2, long j3, ue9 ue9Var) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, a43.f144a.mo24e());
            throw null;
        }
        this.f3686a = str;
        this.f3687b = str2;
        this.f3688c = str3;
        this.f3689d = str4;
        if ((i & 16) == 0) {
            this.f3690e = null;
        } else {
            this.f3690e = str5;
        }
        if ((i & 32) == 0) {
            this.f3691f = null;
        } else {
            this.f3691f = str6;
        }
        if ((i & 64) == 0) {
            this.f3692g = null;
        } else {
            this.f3692g = str7;
        }
        if ((i & 128) == 0) {
            this.f3693h = null;
        } else {
            this.f3693h = str8;
        }
        if ((i & 256) == 0) {
            this.f3694i = 0L;
        } else {
            this.f3694i = j;
        }
        if ((i & 512) == 0) {
            this.f3695j = true;
        } else {
            this.f3695j = z;
        }
        if ((i & 1024) == 0) {
            this.f3696k = 0L;
        } else {
            this.f3696k = j2;
        }
        this.f3697l = (i & 2048) == 0 ? false : z2;
        if ((i & 4096) == 0) {
            this.f3698m = 0L;
        } else {
            this.f3698m = j3;
        }
        if ((i & 8192) == 0) {
            this.f3699n = null;
        } else {
            this.f3699n = ue9Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c43)) {
            return false;
        }
        c43 c43Var = (c43) obj;
        return z14.m12812k(this.f3686a, c43Var.f3686a) && z14.m12812k(this.f3687b, c43Var.f3687b) && z14.m12812k(this.f3688c, c43Var.f3688c) && z14.m12812k(this.f3689d, c43Var.f3689d) && z14.m12812k(this.f3690e, c43Var.f3690e) && z14.m12812k(this.f3691f, c43Var.f3691f) && z14.m12812k(this.f3692g, c43Var.f3692g) && z14.m12812k(this.f3693h, c43Var.f3693h) && this.f3694i == c43Var.f3694i && this.f3695j == c43Var.f3695j && this.f3696k == c43Var.f3696k && this.f3697l == c43Var.f3697l && this.f3698m == c43Var.f3698m && z14.m12812k(this.f3699n, c43Var.f3699n);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f3686a.hashCode() * 31, this.f3687b, 31), this.f3688c, 31), this.f3689d, 31);
        String str = this.f3690e;
        int iHashCode = (iM11684c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f3691f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f3692g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f3693h;
        int iM10161d = tc5.m10161d(wv8.m11683b(tc5.m10161d(wv8.m11683b(tc5.m10161d((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f3694i), 31, this.f3695j), 31, this.f3696k), 31, this.f3697l), 31, this.f3698m);
        ue9 ue9Var = this.f3699n;
        return iM10161d + (ue9Var != null ? ue9Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("FriendPresenceDto(laneId=", this.f3686a, ", userName=", this.f3687b, ", displayedName=");
        ml1.m7235w(sbM7228p, this.f3688c, ", avatarUrl=", this.f3689d, ", trackId=");
        ml1.m7235w(sbM7228p, this.f3690e, ", trackTitle=", this.f3691f, ", trackArtist=");
        ml1.m7235w(sbM7228p, this.f3692g, ", coverUrl=", this.f3693h, ", positionMs=");
        sbM7228p.append(this.f3694i);
        sbM7228p.append(", isPaused=");
        sbM7228p.append(this.f3695j);
        tc5.m10182y(sbM7228p, ", lastEventAt=", this.f3696k, ", isOnline=");
        sbM7228p.append(this.f3697l);
        sbM7228p.append(", premiumExpiresIn=");
        sbM7228p.append(this.f3698m);
        sbM7228p.append(", presence=");
        sbM7228p.append(this.f3699n);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
