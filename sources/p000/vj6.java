package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vj6 implements xj6 {

    /* JADX INFO: renamed from: a */
    public final nr6 f37180a;

    public vj6(nr6 nr6Var) {
        this.f37180a = nr6Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vj6) && this.f37180a.equals(((vj6) obj).f37180a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f37180a.hashCode();
    }

    public final String toString() {
        return "Blocked(error=" + this.f37180a + ")";
    }
}
