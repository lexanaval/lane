package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jx0 implements InterfaceC0648rf {

    /* JADX INFO: renamed from: a */
    public final float f16877a;

    public jx0(float f) {
        this.f16877a = f;
    }

    @Override // p000.InterfaceC0648rf
    /* JADX INFO: renamed from: a */
    public final long mo5889a(long j, long j2, ce4 ce4Var) {
        long j3 = (((long) (((int) (j2 >> 32)) - ((int) (j >> 32)))) << 32) | (((long) (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L)))) & 4294967295L);
        return (((long) Math.round((1.0f + this.f16877a) * (((int) (j3 >> 32)) / 2.0f))) << 32) | (((long) Math.round(0.0f * (((int) (j3 & 4294967295L)) / 2.0f))) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jx0) && Float.compare(this.f16877a, ((jx0) obj).f16877a) == 0;
    }

    public final int hashCode() {
        return (Float.hashCode(this.f16877a) * 31) - 1082130432;
    }

    public final String toString() {
        return ov6.m8184l(this.f16877a, "BiasAbsoluteAlignment(horizontalBias=", ", verticalBias=-1.0)");
    }
}
