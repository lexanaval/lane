package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l39 {

    /* JADX INFO: renamed from: a */
    public final long f19097a;

    /* JADX INFO: renamed from: b */
    public final boolean f19098b;

    /* JADX INFO: renamed from: c */
    public final xf8 f19099c;

    public l39(long j, boolean z, xf8 xf8Var) {
        this.f19097a = j;
        this.f19098b = z;
        this.f19099c = xf8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l39)) {
            return false;
        }
        l39 l39Var = (l39) obj;
        return this.f19097a == l39Var.f19097a && this.f19098b == l39Var.f19098b && this.f19099c.equals(l39Var.f19099c);
    }

    public final int hashCode() {
        return this.f19099c.hashCode() + wv8.m11683b(Long.hashCode(this.f19097a) * 31, 31, this.f19098b);
    }

    public final String toString() {
        return "Work(id=" + this.f19097a + ", mutation=" + this.f19098b + ", job=" + this.f19099c + ")";
    }
}
