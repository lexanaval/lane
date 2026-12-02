package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ue9 {
    public static final te9 Companion = new te9();

    /* JADX INFO: renamed from: a */
    public final String f35569a;

    /* JADX INFO: renamed from: b */
    public final boolean f35570b;

    /* JADX INFO: renamed from: c */
    public final boolean f35571c;

    /* JADX INFO: renamed from: d */
    public final boolean f35572d;

    /* JADX INFO: renamed from: e */
    public final Long f35573e;

    /* JADX INFO: renamed from: f */
    public final String f35574f;

    /* JADX INFO: renamed from: g */
    public final String f35575g;

    /* JADX INFO: renamed from: h */
    public final String f35576h;

    /* JADX INFO: renamed from: i */
    public final String f35577i;

    /* JADX INFO: renamed from: j */
    public final Long f35578j;

    /* JADX INFO: renamed from: k */
    public final long f35579k;

    /* JADX INFO: renamed from: l */
    public final boolean f35580l;

    /* JADX INFO: renamed from: m */
    public final long f35581m;

    /* JADX INFO: renamed from: n */
    public final long f35582n;

    /* JADX INFO: renamed from: o */
    public final String f35583o;

    /* JADX INFO: renamed from: p */
    public final long f35584p;

    public /* synthetic */ ue9(int i, String str, boolean z, boolean z2, boolean z3, Long l, String str2, String str3, String str4, String str5, Long l2, long j, boolean z4, long j2, long j3, String str6, long j4) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, se9.f32188a.mo24e());
            throw null;
        }
        this.f35569a = str;
        if ((i & 2) == 0) {
            this.f35570b = false;
        } else {
            this.f35570b = z;
        }
        if ((i & 4) == 0) {
            this.f35571c = true;
        } else {
            this.f35571c = z2;
        }
        if ((i & 8) == 0) {
            this.f35572d = true;
        } else {
            this.f35572d = z3;
        }
        if ((i & 16) == 0) {
            this.f35573e = null;
        } else {
            this.f35573e = l;
        }
        if ((i & 32) == 0) {
            this.f35574f = null;
        } else {
            this.f35574f = str2;
        }
        if ((i & 64) == 0) {
            this.f35575g = null;
        } else {
            this.f35575g = str3;
        }
        if ((i & 128) == 0) {
            this.f35576h = null;
        } else {
            this.f35576h = str4;
        }
        if ((i & 256) == 0) {
            this.f35577i = null;
        } else {
            this.f35577i = str5;
        }
        if ((i & 512) == 0) {
            this.f35578j = null;
        } else {
            this.f35578j = l2;
        }
        if ((i & 1024) == 0) {
            this.f35579k = 0L;
        } else {
            this.f35579k = j;
        }
        if ((i & 2048) == 0) {
            this.f35580l = true;
        } else {
            this.f35580l = z4;
        }
        if ((i & 4096) == 0) {
            this.f35581m = 0L;
        } else {
            this.f35581m = j2;
        }
        if ((i & 8192) == 0) {
            this.f35582n = 0L;
        } else {
            this.f35582n = j3;
        }
        this.f35583o = (i & 16384) == 0 ? "" : str6;
        if ((i & 32768) == 0) {
            this.f35584p = 0L;
        } else {
            this.f35584p = j4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ue9)) {
            return false;
        }
        ue9 ue9Var = (ue9) obj;
        return z14.m12812k(this.f35569a, ue9Var.f35569a) && this.f35570b == ue9Var.f35570b && this.f35571c == ue9Var.f35571c && this.f35572d == ue9Var.f35572d && z14.m12812k(this.f35573e, ue9Var.f35573e) && z14.m12812k(this.f35574f, ue9Var.f35574f) && z14.m12812k(this.f35575g, ue9Var.f35575g) && z14.m12812k(this.f35576h, ue9Var.f35576h) && z14.m12812k(this.f35577i, ue9Var.f35577i) && z14.m12812k(this.f35578j, ue9Var.f35578j) && this.f35579k == ue9Var.f35579k && this.f35580l == ue9Var.f35580l && this.f35581m == ue9Var.f35581m && this.f35582n == ue9Var.f35582n && z14.m12812k(this.f35583o, ue9Var.f35583o) && this.f35584p == ue9Var.f35584p;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11683b(wv8.m11683b(this.f35569a.hashCode() * 31, 31, this.f35570b), 31, this.f35571c), 31, this.f35572d);
        Long l = this.f35573e;
        int iHashCode = (iM11683b + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.f35574f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f35575g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f35576h;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f35577i;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l2 = this.f35578j;
        return Long.hashCode(this.f35584p) + wv8.m11684c(tc5.m10161d(tc5.m10161d(wv8.m11683b(tc5.m10161d((iHashCode5 + (l2 != null ? l2.hashCode() : 0)) * 31, 31, this.f35579k), 31, this.f35580l), 31, this.f35581m), 31, this.f35582n), this.f35583o, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserPresenceDto(laneId=");
        sb.append(this.f35569a);
        sb.append(", isOnline=");
        sb.append(this.f35570b);
        sb.append(", onlineVisible=");
        tc5.m10157B(sb, this.f35571c, ", activityVisible=", this.f35572d, ", lastSeen=");
        sb.append(this.f35573e);
        sb.append(", trackId=");
        sb.append(this.f35574f);
        sb.append(", trackTitle=");
        ml1.m7235w(sb, this.f35575g, ", trackArtist=", this.f35576h, ", coverUrl=");
        sb.append(this.f35577i);
        sb.append(", durationMs=");
        sb.append(this.f35578j);
        sb.append(", positionMs=");
        sb.append(this.f35579k);
        sb.append(", isPaused=");
        sb.append(this.f35580l);
        tc5.m10182y(sb, ", positionUpdatedAt=", this.f35581m, ", serverTime=");
        tc5.m10181x(sb, this.f35582n, ", epoch=", this.f35583o);
        sb.append(", revision=");
        sb.append(this.f35584p);
        sb.append(")");
        return sb.toString();
    }

    public ue9(String str, boolean z, boolean z2, boolean z3, Long l, String str2, String str3, String str4, String str5, Long l2, long j, boolean z4, long j2, long j3, String str6, long j4) {
        str.getClass();
        str6.getClass();
        this.f35569a = str;
        this.f35570b = z;
        this.f35571c = z2;
        this.f35572d = z3;
        this.f35573e = l;
        this.f35574f = str2;
        this.f35575g = str3;
        this.f35576h = str4;
        this.f35577i = str5;
        this.f35578j = l2;
        this.f35579k = j;
        this.f35580l = z4;
        this.f35581m = j2;
        this.f35582n = j3;
        this.f35583o = str6;
        this.f35584p = j4;
    }
}
