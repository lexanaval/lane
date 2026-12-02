package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cu1 {

    /* JADX INFO: renamed from: a */
    public final String f5099a;

    /* JADX INFO: renamed from: b */
    public final long f5100b;

    /* JADX INFO: renamed from: c */
    public final C0561p3 f5101c;

    static {
        C0524o3 c0524o3 = C0561p3.Companion;
    }

    public cu1(String str, long j, C0561p3 c0561p3) {
        str.getClass();
        c0561p3.getClass();
        this.f5099a = str;
        this.f5100b = j;
        this.f5101c = c0561p3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu1)) {
            return false;
        }
        cu1 cu1Var = (cu1) obj;
        return z14.m12812k(this.f5099a, cu1Var.f5099a) && this.f5100b == cu1Var.f5100b && z14.m12812k(this.f5101c, cu1Var.f5101c);
    }

    public final int hashCode() {
        return this.f5101c.hashCode() + tc5.m10161d(this.f5099a.hashCode() * 31, 31, this.f5100b);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f5100b, "CurrentUserSnapshot(sessionKey=", this.f5099a, ", sessionRevision=");
        sbM10177t.append(", account=");
        sbM10177t.append(this.f5101c);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
