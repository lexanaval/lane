package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v17 implements i27 {

    /* JADX INFO: renamed from: a */
    public final t07 f36407a;

    public v17(t07 t07Var) {
        this.f36407a = t07Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v17) && z14.m12812k(this.f36407a, ((v17) obj).f36407a);
    }

    public final int hashCode() {
        t07 t07Var = this.f36407a;
        if (t07Var == null) {
            return 0;
        }
        return t07Var.hashCode();
    }

    public final String toString() {
        return "Auth(value=" + this.f36407a + ")";
    }
}
