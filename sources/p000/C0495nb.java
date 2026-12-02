package p000;

/* JADX INFO: renamed from: nb */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0495nb {

    /* JADX INFO: renamed from: a */
    public final za4 f23490a;

    /* JADX INFO: renamed from: b */
    public final long f23491b;

    public C0495nb(za4 za4Var, long j) {
        za4Var.getClass();
        this.f23490a = za4Var;
        this.f23491b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0495nb)) {
            return false;
        }
        C0495nb c0495nb = (C0495nb) obj;
        return z14.m12812k(this.f23490a, c0495nb.f23490a) && this.f23491b == c0495nb.f23491b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f23491b) + (this.f23490a.hashCode() * 31);
    }

    public final String toString() {
        return "CacheEntry(album=" + this.f23490a + ", fetchedAtSeconds=" + this.f23491b + ")";
    }
}
