package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gg8 implements o88 {

    /* JADX INFO: renamed from: i */
    public final short f11088i;

    /* JADX WARN: Type inference failed for: r0v0, types: [int, short] */
    public gg8(long j) {
        this.f11088i = (int) j;
        if (j >= 0) {
            return;
        }
        fr2.m3611j(ml1.m7222j(j, "stopTimeout(", " ms) cannot be negative"));
        throw null;
    }

    @Override // p000.o88
    /* JADX INFO: renamed from: a */
    public final ex2 mo2372a(dn8 dn8Var) {
        fg8 fg8Var = new fg8(this, null);
        int i = cy2.f5261a;
        return iz1.m5373w(new ux2(new d81(fg8Var, dn8Var, tn2.f34412i, -2, v01.f36342i), new C0650rh(2, null, (byte) 17), (byte) 0));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof gg8) && ((long) this.f11088i) == ((long) ((gg8) obj).f11088i);
    }

    public final int hashCode() {
        return (Long.hashCode(this.f11088i) * 31) - Integer.MIN_VALUE;
    }

    public final String toString() {
        bp4 bp4Var = new bp4(2);
        long j = this.f11088i;
        if (j > 0) {
            bp4Var.add("stopTimeout=" + j + "ms");
        }
        return tc5.m10172o(new StringBuilder("SharingStarted.WhileSubscribed("), xb1.m12066q0(zl5.m13034m(bp4Var), null, null, null, null, 63), ')');
    }
}
