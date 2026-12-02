package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lg3 {

    /* JADX INFO: renamed from: a */
    public final String f19714a;

    /* JADX INFO: renamed from: b */
    public final long f19715b;

    /* JADX INFO: renamed from: c */
    public final String f19716c;

    /* JADX INFO: renamed from: d */
    public final String f19717d;

    public lg3(long j, String str, String str2, String str3) {
        str3.getClass();
        this.f19714a = str;
        this.f19715b = j;
        this.f19716c = str2;
        this.f19717d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lg3)) {
            return false;
        }
        lg3 lg3Var = (lg3) obj;
        return this.f19714a.equals(lg3Var.f19714a) && this.f19715b == lg3Var.f19715b && this.f19716c.equals(lg3Var.f19716c) && z14.m12812k(this.f19717d, lg3Var.f19717d);
    }

    public final int hashCode() {
        return this.f19717d.hashCode() + wv8.m11684c(tc5.m10161d(this.f19714a.hashCode() * 31, 31, this.f19715b), this.f19716c, 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f19715b, "HomeFeedCacheKey(sessionKey=", this.f19714a, ", sessionRevision=");
        ml1.m7235w(sbM10177t, ", language=", this.f19716c, ", country=", this.f19717d);
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
