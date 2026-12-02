package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ni6 {

    /* JADX INFO: renamed from: a */
    public final t07 f23882a;

    /* JADX INFO: renamed from: b */
    public final long f23883b;

    public ni6(long j, t07 t07Var) {
        this.f23882a = t07Var;
        this.f23883b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ni6)) {
            return false;
        }
        ni6 ni6Var = (ni6) obj;
        return z14.m12812k(this.f23882a, ni6Var.f23882a) && this.f23883b == ni6Var.f23883b;
    }

    public final int hashCode() {
        t07 t07Var = this.f23882a;
        return Long.hashCode(this.f23883b) + ((t07Var == null ? 0 : t07Var.hashCode()) * 31);
    }

    public final String toString() {
        return "Session(identity=" + this.f23882a + ", revision=" + this.f23883b + ")";
    }
}
