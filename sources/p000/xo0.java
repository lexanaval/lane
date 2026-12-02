package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xo0 implements zo0 {

    /* JADX INFO: renamed from: i */
    public final uk5 f40682i;

    public xo0(uk5 uk5Var) {
        this.f40682i = uk5Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof xo0) && this.f40682i.equals(((xo0) obj).f40682i);
        }
        return true;
    }

    public final int hashCode() {
        return this.f40682i.hashCode();
    }

    public final String toString() {
        return "Network(error=" + this.f40682i + ")";
    }
}
