package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class wd1 extends AbstractC0704sy {
    public static final vd1 Companion = new vd1();

    /* JADX INFO: renamed from: b */
    public final String f38576b;

    /* JADX INFO: renamed from: c */
    public final long f38577c;

    /* JADX INFO: renamed from: d */
    public final boolean f38578d;

    /* JADX INFO: renamed from: e */
    public final C0419l9 f38579e;

    /* JADX INFO: renamed from: f */
    public final String f38580f;

    /* JADX INFO: renamed from: g */
    public final String f38581g;

    /* JADX INFO: renamed from: h */
    public final String f38582h;

    /* JADX INFO: renamed from: i */
    public final String f38583i;

    public /* synthetic */ wd1(int i, String str, long j, boolean z, C0419l9 c0419l9, String str2, String str3, String str4, String str5) {
        if (255 != (i & 255)) {
            s85.m9651F(i, 255, ud1.f35441a.mo24e());
            throw null;
        }
        this.f38576b = str;
        this.f38577c = j;
        this.f38578d = z;
        this.f38579e = c0419l9;
        this.f38580f = str2;
        this.f38581g = str3;
        this.f38582h = str4;
        this.f38583i = str5;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: a */
    public final String mo4145a() {
        return this.f38576b;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: b */
    public final boolean mo4146b() {
        return this.f38578d;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: c */
    public final long mo4147c() {
        return this.f38577c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wd1)) {
            return false;
        }
        wd1 wd1Var = (wd1) obj;
        return z14.m12812k(this.f38576b, wd1Var.f38576b) && this.f38577c == wd1Var.f38577c && this.f38578d == wd1Var.f38578d && z14.m12812k(this.f38579e, wd1Var.f38579e) && z14.m12812k(this.f38580f, wd1Var.f38580f) && z14.m12812k(this.f38581g, wd1Var.f38581g) && z14.m12812k(this.f38582h, wd1Var.f38582h) && z14.m12812k(this.f38583i, wd1Var.f38583i);
    }

    public final int hashCode() {
        return this.f38583i.hashCode() + wv8.m11684c(wv8.m11684c(wv8.m11684c((this.f38579e.hashCode() + wv8.m11683b(tc5.m10161d(this.f38576b.hashCode() * 31, 31, this.f38577c), 31, this.f38578d)) * 31, this.f38580f, 31), this.f38581g, 31), this.f38582h, 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f38577c, "CommentRepliedNotificationResponse(id=", this.f38576b, ", timestamp=");
        sbM10177t.append(", read=");
        sbM10177t.append(this.f38578d);
        sbM10177t.append(", actorInfo=");
        sbM10177t.append(this.f38579e);
        ml1.m7235w(sbM10177t, ", trackId=", this.f38580f, ", commentId=", this.f38581g);
        ml1.m7235w(sbM10177t, ", replyId=", this.f38582h, ", replyTextPreview=", this.f38583i);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
