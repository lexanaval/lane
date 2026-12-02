package p000;

/* JADX INFO: renamed from: nu */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0514nu {

    /* JADX INFO: renamed from: a */
    public final t07 f24369a;

    /* JADX INFO: renamed from: b */
    public final yy8 f24370b;

    public C0514nu(t07 t07Var, yy8 yy8Var) {
        t07Var.getClass();
        this.f24369a = t07Var;
        this.f24370b = yy8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0514nu)) {
            return false;
        }
        C0514nu c0514nu = (C0514nu) obj;
        return z14.m12812k(this.f24369a, c0514nu.f24369a) && this.f24370b.equals(c0514nu.f24370b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f24370b.f42536i) + (this.f24369a.hashCode() * 31);
    }

    public final String toString() {
        return "Cooldown(owner=" + this.f24369a + ", until=" + this.f24370b + ")";
    }
}
