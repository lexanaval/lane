package p000;

/* JADX INFO: renamed from: fp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0214fp {

    /* JADX INFO: renamed from: a */
    public final String f9737a;

    /* JADX INFO: renamed from: b */
    public final long f9738b;

    public C0214fp(long j, String str) {
        this.f9737a = str;
        this.f9738b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0214fp)) {
            return false;
        }
        C0214fp c0214fp = (C0214fp) obj;
        return z14.m12812k(this.f9737a, c0214fp.f9737a) && this.f9738b == c0214fp.f9738b;
    }

    public final int hashCode() {
        String str = this.f9737a;
        return Long.hashCode(this.f9738b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f9738b, "Request(owner=", this.f9737a, ", id=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
