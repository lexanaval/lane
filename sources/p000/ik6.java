package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ik6 extends AbstractC0704sy {
    public static final hk6 Companion = new hk6();

    /* JADX INFO: renamed from: b */
    public final String f14703b;

    /* JADX INFO: renamed from: c */
    public final long f14704c;

    /* JADX INFO: renamed from: d */
    public final boolean f14705d;

    /* JADX INFO: renamed from: e */
    public final C0419l9 f14706e;

    /* JADX INFO: renamed from: f */
    public final String f14707f;

    /* JADX INFO: renamed from: g */
    public final String f14708g;

    /* JADX INFO: renamed from: h */
    public final String f14709h;

    /* JADX INFO: renamed from: i */
    public final String f14710i;

    public /* synthetic */ ik6(int i, String str, long j, boolean z, C0419l9 c0419l9, String str2, String str3, String str4, String str5) {
        if (255 != (i & 255)) {
            s85.m9651F(i, 255, gk6.f11336a.mo24e());
            throw null;
        }
        this.f14703b = str;
        this.f14704c = j;
        this.f14705d = z;
        this.f14706e = c0419l9;
        this.f14707f = str2;
        this.f14708g = str3;
        this.f14709h = str4;
        this.f14710i = str5;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: a */
    public final String mo4145a() {
        return this.f14703b;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: b */
    public final boolean mo4146b() {
        return this.f14705d;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: c */
    public final long mo4147c() {
        return this.f14704c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ik6)) {
            return false;
        }
        ik6 ik6Var = (ik6) obj;
        return z14.m12812k(this.f14703b, ik6Var.f14703b) && this.f14704c == ik6Var.f14704c && this.f14705d == ik6Var.f14705d && z14.m12812k(this.f14706e, ik6Var.f14706e) && z14.m12812k(this.f14707f, ik6Var.f14707f) && z14.m12812k(this.f14708g, ik6Var.f14708g) && z14.m12812k(this.f14709h, ik6Var.f14709h) && z14.m12812k(this.f14710i, ik6Var.f14710i);
    }

    public final int hashCode() {
        return this.f14710i.hashCode() + wv8.m11684c(wv8.m11684c(wv8.m11684c((this.f14706e.hashCode() + wv8.m11683b(tc5.m10161d(this.f14703b.hashCode() * 31, 31, this.f14704c), 31, this.f14705d)) * 31, this.f14707f, 31), this.f14708g, 31), this.f14709h, 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f14704c, "PlaylistInvitationNotification(id=", this.f14703b, ", timestamp=");
        sbM10177t.append(", read=");
        sbM10177t.append(this.f14705d);
        sbM10177t.append(", actorInfo=");
        sbM10177t.append(this.f14706e);
        ml1.m7235w(sbM10177t, ", playlistId=", this.f14707f, ", playlistName=", this.f14708g);
        ml1.m7235w(sbM10177t, ", playlistCoverUrl=", this.f14709h, ", invitationId=", this.f14710i);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
