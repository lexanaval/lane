package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oo3 {

    /* JADX INFO: renamed from: a */
    public final n99 f25991a;

    /* JADX INFO: renamed from: b */
    public final Object f25992b;

    public oo3(n99 n99Var, Object obj) {
        n99Var.getClass();
        obj.getClass();
        this.f25991a = n99Var;
        this.f25992b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oo3)) {
            return false;
        }
        oo3 oo3Var = (oo3) obj;
        return z14.m12812k(this.f25991a, oo3Var.f25991a) && z14.m12812k(this.f25992b, oo3Var.f25992b);
    }

    public final int hashCode() {
        return this.f25992b.hashCode() + (this.f25991a.hashCode() * 31);
    }

    public final String toString() {
        return "HttpResponseContainer(expectedType=" + this.f25991a + ", response=" + this.f25992b + ')';
    }
}
