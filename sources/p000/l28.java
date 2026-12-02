package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class l28 {

    /* JADX INFO: renamed from: a */
    public final co7 f19023a;

    /* JADX INFO: renamed from: b */
    public final int f19024b;

    public l28(int i, co7 co7Var) {
        this.f19023a = co7Var;
        this.f19024b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l28)) {
            return false;
        }
        l28 l28Var = (l28) obj;
        return this.f19023a == l28Var.f19023a && this.f19024b == l28Var.f19024b;
    }

    public final int hashCode() {
        return ((Integer.hashCode(this.f19024b) + (this.f19023a.hashCode() * 31)) * 31) + 1;
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.f19023a + ", offset=" + this.f19024b + ", selectableId=1)";
    }
}
