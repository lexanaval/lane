package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class sd1 extends AbstractC0704sy {
    public static final rd1 Companion = new rd1();

    /* JADX INFO: renamed from: b */
    public final String f32129b;

    /* JADX INFO: renamed from: c */
    public final long f32130c;

    /* JADX INFO: renamed from: d */
    public final boolean f32131d;

    /* JADX INFO: renamed from: e */
    public final C0419l9 f32132e;

    /* JADX INFO: renamed from: f */
    public final String f32133f;

    /* JADX INFO: renamed from: g */
    public final String f32134g;

    /* JADX INFO: renamed from: h */
    public final String f32135h;

    public /* synthetic */ sd1(int i, String str, long j, boolean z, C0419l9 c0419l9, String str2, String str3, String str4) {
        if (127 != (i & 127)) {
            s85.m9651F(i, 127, qd1.f28643a.mo24e());
            throw null;
        }
        this.f32129b = str;
        this.f32130c = j;
        this.f32131d = z;
        this.f32132e = c0419l9;
        this.f32133f = str2;
        this.f32134g = str3;
        this.f32135h = str4;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: a */
    public final String mo4145a() {
        return this.f32129b;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: b */
    public final boolean mo4146b() {
        return this.f32131d;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: c */
    public final long mo4147c() {
        return this.f32130c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd1)) {
            return false;
        }
        sd1 sd1Var = (sd1) obj;
        return z14.m12812k(this.f32129b, sd1Var.f32129b) && this.f32130c == sd1Var.f32130c && this.f32131d == sd1Var.f32131d && z14.m12812k(this.f32132e, sd1Var.f32132e) && z14.m12812k(this.f32133f, sd1Var.f32133f) && z14.m12812k(this.f32134g, sd1Var.f32134g) && z14.m12812k(this.f32135h, sd1Var.f32135h);
    }

    public final int hashCode() {
        return this.f32135h.hashCode() + wv8.m11684c(wv8.m11684c((this.f32132e.hashCode() + wv8.m11683b(tc5.m10161d(this.f32129b.hashCode() * 31, 31, this.f32130c), 31, this.f32131d)) * 31, this.f32133f, 31), this.f32134g, 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f32130c, "CommentLikedNotificationResponse(id=", this.f32129b, ", timestamp=");
        sbM10177t.append(", read=");
        sbM10177t.append(this.f32131d);
        sbM10177t.append(", actorInfo=");
        sbM10177t.append(this.f32132e);
        ml1.m7235w(sbM10177t, ", trackId=", this.f32133f, ", commentId=", this.f32134g);
        return tc5.m10173p(sbM10177t, ", commentTextPreview=", this.f32135h, ")");
    }
}
