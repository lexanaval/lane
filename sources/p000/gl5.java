package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class gl5 extends AbstractC0704sy {
    public static final fl5 Companion = new fl5();

    /* JADX INFO: renamed from: b */
    public final String f11448b;

    /* JADX INFO: renamed from: c */
    public final long f11449c;

    /* JADX INFO: renamed from: d */
    public final boolean f11450d;

    /* JADX INFO: renamed from: e */
    public final C0419l9 f11451e;

    public /* synthetic */ gl5(int i, String str, long j, boolean z, C0419l9 c0419l9) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, el5.f7944a.mo24e());
            throw null;
        }
        this.f11448b = str;
        this.f11449c = j;
        this.f11450d = z;
        this.f11451e = c0419l9;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: a */
    public final String mo4145a() {
        return this.f11448b;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: b */
    public final boolean mo4146b() {
        return this.f11450d;
    }

    @Override // p000.AbstractC0704sy
    /* JADX INFO: renamed from: c */
    public final long mo4147c() {
        return this.f11449c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gl5)) {
            return false;
        }
        gl5 gl5Var = (gl5) obj;
        return z14.m12812k(this.f11448b, gl5Var.f11448b) && this.f11449c == gl5Var.f11449c && this.f11450d == gl5Var.f11450d && z14.m12812k(this.f11451e, gl5Var.f11451e);
    }

    public final int hashCode() {
        return this.f11451e.hashCode() + wv8.m11683b(tc5.m10161d(this.f11448b.hashCode() * 31, 31, this.f11449c), 31, this.f11450d);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f11449c, "NewFollowerNotificationResponse(id=", this.f11448b, ", timestamp=");
        sbM10177t.append(", read=");
        sbM10177t.append(this.f11450d);
        sbM10177t.append(", actorInfo=");
        sbM10177t.append(this.f11451e);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
