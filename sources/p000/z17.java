package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z17 implements i27 {

    /* JADX INFO: renamed from: a */
    public final h17 f42717a;

    public z17(h17 h17Var) {
        this.f42717a = h17Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof z17) && this.f42717a.equals(((z17) obj).f42717a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f42717a.hashCode();
    }

    public final String toString() {
        return "Interests(value=" + this.f42717a + ")";
    }
}
