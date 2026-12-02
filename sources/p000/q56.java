package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class q56 {
    public static final p56 Companion = new p56();

    /* JADX INFO: renamed from: m */
    public static final kf4[] f28381m;

    /* JADX INFO: renamed from: a */
    public final String f28382a;

    /* JADX INFO: renamed from: b */
    public final String f28383b;

    /* JADX INFO: renamed from: c */
    public final String f28384c;

    /* JADX INFO: renamed from: d */
    public final String f28385d;

    /* JADX INFO: renamed from: e */
    public final String f28386e;

    /* JADX INFO: renamed from: f */
    public final long f28387f;

    /* JADX INFO: renamed from: g */
    public final long f28388g;

    /* JADX INFO: renamed from: h */
    public final long f28389h;

    /* JADX INFO: renamed from: i */
    public final ra6 f28390i;

    /* JADX INFO: renamed from: j */
    public final String f28391j;

    /* JADX INFO: renamed from: k */
    public final C0563p5 f28392k;

    /* JADX INFO: renamed from: l */
    public final String f28393l;

    static {
        C0526o5 c0526o5 = C0563p5.Companion;
        f28381m = new kf4[]{null, null, null, null, null, null, null, null, o99.m7840K(hj4.f12910j, new ci5((byte) 19)), null, null, null};
    }

    public /* synthetic */ q56(int i, String str, String str2, String str3, String str4, String str5, long j, long j2, long j3, ra6 ra6Var, String str6, C0563p5 c0563p5, String str7) {
        if (1023 != (i & 1023)) {
            s85.m9651F(i, 1023, o56.f24855a.mo24e());
            throw null;
        }
        this.f28382a = str;
        this.f28383b = str2;
        this.f28384c = str3;
        this.f28385d = str4;
        this.f28386e = str5;
        this.f28387f = j;
        this.f28388g = j2;
        this.f28389h = j3;
        this.f28390i = ra6Var;
        this.f28391j = str6;
        if ((i & 1024) == 0) {
            this.f28392k = null;
        } else {
            this.f28392k = c0563p5;
        }
        if ((i & 2048) == 0) {
            this.f28393l = null;
        } else {
            this.f28393l = str7;
        }
    }

    /* JADX INFO: renamed from: a */
    public static q56 m8659a(q56 q56Var, long j, long j2, String str, int i) {
        String str2 = q56Var.f28382a;
        String str3 = q56Var.f28383b;
        String str4 = q56Var.f28384c;
        String str5 = q56Var.f28385d;
        String str6 = q56Var.f28386e;
        long j3 = q56Var.f28387f;
        long j4 = (i & 64) != 0 ? q56Var.f28388g : j;
        long j5 = (i & 128) != 0 ? q56Var.f28389h : j2;
        ra6 ra6Var = q56Var.f28390i;
        String str7 = (i & 512) != 0 ? q56Var.f28391j : str;
        C0563p5 c0563p5 = q56Var.f28392k;
        String str8 = q56Var.f28393l;
        q56Var.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        ra6Var.getClass();
        str7.getClass();
        return new q56(str2, str3, str4, str5, str6, j3, j4, j5, ra6Var, str7, c0563p5, str8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q56)) {
            return false;
        }
        q56 q56Var = (q56) obj;
        return z14.m12812k(this.f28382a, q56Var.f28382a) && z14.m12812k(this.f28383b, q56Var.f28383b) && z14.m12812k(this.f28384c, q56Var.f28384c) && z14.m12812k(this.f28385d, q56Var.f28385d) && z14.m12812k(this.f28386e, q56Var.f28386e) && this.f28387f == q56Var.f28387f && this.f28388g == q56Var.f28388g && this.f28389h == q56Var.f28389h && this.f28390i == q56Var.f28390i && z14.m12812k(this.f28391j, q56Var.f28391j) && z14.m12812k(this.f28392k, q56Var.f28392k) && z14.m12812k(this.f28393l, q56Var.f28393l);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c((this.f28390i.hashCode() + tc5.m10161d(tc5.m10161d(tc5.m10161d(wv8.m11684c(wv8.m11684c(wv8.m11684c(wv8.m11684c(this.f28382a.hashCode() * 31, this.f28383b, 31), this.f28384c, 31), this.f28385d, 31), this.f28386e, 31), 31, this.f28387f), 31, this.f28388g), 31, this.f28389h)) * 31, this.f28391j, 31);
        C0563p5 c0563p5 = this.f28392k;
        int iHashCode = (iM11684c + (c0563p5 == null ? 0 : c0563p5.hashCode())) * 31;
        String str = this.f28393l;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("PlaybackActivityCheckpoint(ownerKey=", this.f28382a, ", eventId=", this.f28383b, ", playbackId=");
        ml1.m7235w(sbM7228p, this.f28384c, ", sessionId=", this.f28385d, ", trackId=");
        sbM7228p.append(this.f28386e);
        sbM7228p.append(", startedAt=");
        sbM7228p.append(this.f28387f);
        tc5.m10182y(sbM7228p, ", playedMs=", this.f28388g, ", updatedAt=");
        sbM7228p.append(this.f28389h);
        sbM7228p.append(", startedBy=");
        sbM7228p.append(this.f28390i);
        sbM7228p.append(", playbackToken=");
        sbM7228p.append(this.f28391j);
        sbM7228p.append(", context=");
        sbM7228p.append(this.f28392k);
        return tc5.m10173p(sbM7228p, ", trackingToken=", this.f28393l, ")");
    }

    public q56(String str, String str2, String str3, String str4, String str5, long j, long j2, long j3, ra6 ra6Var, String str6, C0563p5 c0563p5, String str7) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        ra6Var.getClass();
        str6.getClass();
        this.f28382a = str;
        this.f28383b = str2;
        this.f28384c = str3;
        this.f28385d = str4;
        this.f28386e = str5;
        this.f28387f = j;
        this.f28388g = j2;
        this.f28389h = j3;
        this.f28390i = ra6Var;
        this.f28391j = str6;
        this.f28392k = c0563p5;
        this.f28393l = str7;
    }
}
