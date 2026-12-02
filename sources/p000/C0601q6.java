package p000;

/* JADX INFO: renamed from: q6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0601q6 {

    /* JADX INFO: renamed from: a */
    public final String f28417a;

    /* JADX INFO: renamed from: b */
    public final long f28418b;

    public C0601q6(long j, String str) {
        str.getClass();
        this.f28417a = str;
        this.f28418b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0601q6)) {
            return false;
        }
        C0601q6 c0601q6 = (C0601q6) obj;
        return z14.m12812k(this.f28417a, c0601q6.f28417a) && this.f28418b == c0601q6.f28418b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28418b) + (this.f28417a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f28418b, "ActivityEventIdentity(eventId=", this.f28417a, ", sequence=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
