package p000;

/* JADX INFO: renamed from: uw */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0776uw {

    /* JADX INFO: renamed from: a */
    public final String f36196a;

    /* JADX INFO: renamed from: b */
    public final String f36197b;

    /* JADX INFO: renamed from: c */
    public final int f36198c;

    public C0776uw(int i, String str, String str2) {
        this.f36196a = str;
        this.f36197b = str2;
        this.f36198c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0776uw)) {
            return false;
        }
        C0776uw c0776uw = (C0776uw) obj;
        return this.f36196a.equals(c0776uw.f36196a) && this.f36197b.equals(c0776uw.f36197b) && this.f36198c == c0776uw.f36198c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36198c) + wv8.m11684c(this.f36196a.hashCode() * 31, this.f36197b, 31);
    }

    public final String toString() {
        return tc5.m10171n(ml1.m7228p("Origin(protocol=", this.f36196a, ", host=", this.f36197b, ", port="), this.f36198c, ")");
    }
}
