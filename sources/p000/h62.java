package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h62 {

    /* JADX INFO: renamed from: a */
    public final u62 f12235a;

    /* JADX INFO: renamed from: b */
    public final long f12236b;

    public /* synthetic */ h62(u62 u62Var, int i) {
        this((i & 1) != 0 ? null : u62Var, 0L);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m4387a() {
        return this.f12236b > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h62)) {
            return false;
        }
        h62 h62Var = (h62) obj;
        return z14.m12812k(this.f12235a, h62Var.f12235a) && this.f12236b == h62Var.f12236b;
    }

    public final int hashCode() {
        u62 u62Var = this.f12235a;
        return Long.hashCode(this.f12236b) + ((u62Var == null ? 0 : u62Var.hashCode()) * 31);
    }

    public final String toString() {
        return "DiagnosticCollectionPolicy(owner=" + this.f12235a + ", untilMs=" + this.f12236b + ")";
    }

    public h62(u62 u62Var, long j) {
        this.f12235a = u62Var;
        this.f12236b = j;
    }
}
