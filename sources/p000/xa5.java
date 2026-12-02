package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xa5 extends xc9 {

    /* JADX INFO: renamed from: e */
    public final dw5 f40015e;

    public xa5(dw5 dw5Var) {
        super(xy8.f41069b, dw5Var == dw5.f6782i ? 2 : 1, dw5Var == dw5.f6783j ? 2 : null);
        this.f40015e = dw5Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xa5) {
            return this.f40015e == ((xa5) obj).f40015e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f40015e.hashCode();
    }
}
