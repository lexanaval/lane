package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mf7 implements qb8 {

    /* JADX INFO: renamed from: i */
    public final hb8 f22167i;

    public mf7(hb8 hb8Var) {
        this.f22167i = hb8Var;
    }

    @Override // p000.qb8
    /* JADX INFO: renamed from: a */
    public final Object mo7170a(nn1 nn1Var) {
        return this.f22167i;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof mf7) && this.f22167i.equals(((mf7) obj).f22167i);
        }
        return true;
    }

    public final int hashCode() {
        return this.f22167i.hashCode();
    }

    public final String toString() {
        return "RealSizeResolver(size=" + this.f22167i + ")";
    }
}
