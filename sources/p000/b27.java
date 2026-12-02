package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b27 implements i27 {

    /* JADX INFO: renamed from: a */
    public final sa6 f1984a;

    static {
        int i = sa6.f32006v;
    }

    public b27(sa6 sa6Var) {
        sa6Var.getClass();
        this.f1984a = sa6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b27) && z14.m12812k(this.f1984a, ((b27) obj).f1984a);
    }

    public final int hashCode() {
        return this.f1984a.hashCode();
    }

    public final String toString() {
        return "Playback(value=" + this.f1984a + ")";
    }
}
