package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ol5 extends AbstractC0704sy {
    public static final nl5 Companion = new nl5();

    /* JADX INFO: renamed from: b */
    public final String f25838b;

    /* JADX INFO: renamed from: c */
    public final long f25839c;

    /* JADX INFO: renamed from: d */
    public final boolean f25840d;

    /* JADX INFO: renamed from: e */
    public final l10 f25841e;

    /* JADX INFO: renamed from: f */
    public final String f25842f;

    /* JADX INFO: renamed from: g */
    public final String f25843g;

    /* JADX INFO: renamed from: h */
    public final String f25844h;

    public /* synthetic */ ol5(int i, String str, long j, boolean z, l10 l10Var, String str2, String str3, String str4) {
        if (127 != (i & 127)) {
            s85.m9651F(i, 127, ml5.f22403a.mo24e());
            throw null;
        }
        this.f25838b = str;
        this.f25839c = j;
        this.f25840d = z;
        this.f25841e = l10Var;
        this.f25842f = str2;
        this.f25843g = str3;
        this.f25844h = str4;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: a */
    public final String mo4145a() {
        return this.f25838b;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: b */
    public final boolean mo4146b() {
        return this.f25840d;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: c */
    public final long mo4147c() {
        return this.f25839c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ol5)) {
            return false;
        }
        ol5 ol5Var = (ol5) obj;
        return z14.m12812k(this.f25838b, ol5Var.f25838b) && this.f25839c == ol5Var.f25839c && this.f25840d == ol5Var.f25840d && z14.m12812k(this.f25841e, ol5Var.f25841e) && z14.m12812k(this.f25842f, ol5Var.f25842f) && z14.m12812k(this.f25843g, ol5Var.f25843g) && z14.m12812k(this.f25844h, ol5Var.f25844h);
    }

    public final int hashCode() {
        return this.f25844h.hashCode() + wv8.m11684c(wv8.m11684c((this.f25841e.hashCode() + wv8.m11683b(tc5.m10161d(this.f25838b.hashCode() * 31, 31, this.f25839c), 31, this.f25840d)) * 31, this.f25842f, 31), this.f25843g, 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f25839c, "NewReleaseNotificationResponse(id=", this.f25838b, ", timestamp=");
        sbM10177t.append(", read=");
        sbM10177t.append(this.f25840d);
        sbM10177t.append(", artistInfo=");
        sbM10177t.append(this.f25841e);
        ml1.m7235w(sbM10177t, ", releaseName=", this.f25842f, ", releaseType=", this.f25843g);
        return tc5.m10173p(sbM10177t, ", releaseCoverUrl=", this.f25844h, ")");
    }
}
