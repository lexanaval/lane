package p000;

/* JADX INFO: renamed from: w4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0822w4 {

    /* JADX INFO: renamed from: a */
    public final C0785v4 f38093a;

    /* JADX INFO: renamed from: b */
    public final String f38094b;

    public C0822w4(C0785v4 c0785v4, String str) {
        c0785v4.getClass();
        str.getClass();
        this.f38093a = c0785v4;
        this.f38094b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0822w4)) {
            return false;
        }
        C0822w4 c0822w4 = (C0822w4) obj;
        return z14.m12812k(this.f38093a, c0822w4.f38093a) && z14.m12812k(this.f38094b, c0822w4.f38094b);
    }

    public final int hashCode() {
        return this.f38094b.hashCode() + (this.f38093a.hashCode() * 31);
    }

    public final String toString() {
        return "Key(identity=" + this.f38093a + ", eventId=" + this.f38094b + ")";
    }
}
