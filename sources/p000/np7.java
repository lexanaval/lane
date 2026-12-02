package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class np7 {

    /* JADX INFO: renamed from: a */
    public final String f24194a;

    /* JADX INFO: renamed from: b */
    public final String f24195b;

    /* JADX INFO: renamed from: c */
    public final long f24196c;

    /* JADX INFO: renamed from: d */
    public final String f24197d;

    /* JADX INFO: renamed from: e */
    public final String f24198e;

    public np7(long j, String str, String str2, String str3, String str4) {
        tc5.m10180w(str, str2, str3);
        this.f24194a = str;
        this.f24195b = str2;
        this.f24196c = j;
        this.f24197d = str3;
        this.f24198e = str4;
    }

    /* JADX INFO: renamed from: a */
    public final String m7679a() {
        return this.f24197d + "|theme=" + this.f24198e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof np7)) {
            return false;
        }
        np7 np7Var = (np7) obj;
        return z14.m12812k(this.f24194a, np7Var.f24194a) && z14.m12812k(this.f24195b, np7Var.f24195b) && this.f24196c == np7Var.f24196c && z14.m12812k(this.f24197d, np7Var.f24197d) && this.f24198e.equals(np7Var.f24198e);
    }

    public final int hashCode() {
        return this.f24198e.hashCode() + wv8.m11684c(tc5.m10161d(wv8.m11684c(this.f24194a.hashCode() * 31, this.f24195b, 31), 31, this.f24196c), this.f24197d, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("ResourcePreloadRunKey(ownerKey=", this.f24194a, ", sessionKey=", this.f24195b, ", sessionRevision=");
        tc5.m10181x(sbM7228p, this.f24196c, ", origin=", this.f24197d);
        return tc5.m10173p(sbM7228p, ", theme=", this.f24198e, ")");
    }
}
