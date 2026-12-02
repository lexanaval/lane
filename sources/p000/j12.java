package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j12 implements yj5 {

    /* JADX INFO: renamed from: i */
    public final l12 f15490i;

    /* JADX INFO: renamed from: j */
    public final ce4 f15491j;

    public j12(l12 l12Var, ce4 ce4Var) {
        this.f15490i = l12Var;
        this.f15491j = ce4Var;
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: I */
    public final long mo589I(long j, int i, long j2) {
        if (i != 2 || Float.intBitsToFloat((int) (j2 >> 32)) == 0.0f) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: J */
    public final Object mo4127J(long j, long j2, nn1 nn1Var) {
        return new wi9(wi9.m11534a(j2, 0.0f, 0.0f, 1));
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: W */
    public final long mo4004W(int i, long j) {
        if (i != 1) {
            return 0L;
        }
        l12 l12Var = this.f15490i;
        if (Math.abs(l12Var.m2600l()) <= 1.0E-6d) {
            return 0L;
        }
        int i2 = (int) (j >> 32);
        if (Math.abs(Float.intBitsToFloat(i2)) <= 0.0f) {
            return 0L;
        }
        tw5 tw5VarM2601m = l12Var.m2601m();
        float fM2600l = l12Var.m2600l() * l12Var.m2603o();
        float f = ((tw5VarM2601m.f34774b + tw5VarM2601m.f34775c) * (-Math.signum(l12Var.m2600l()))) + fM2600l;
        if (l12Var.m2600l() > 0.0f) {
            fM2600l = f;
            f = fM2600l;
        }
        float fM7751j = nv4.m7751j(Float.intBitsToFloat(i2), fM2600l, f);
        boolean z = this.f15491j == ce4.f4131j;
        i22 i22Var = l12Var.f6847k;
        return (((long) Float.floatToRawIntBits(z ? i22Var.mo2594e(fM7751j) : -i22Var.mo2594e(-fM7751j))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L);
    }
}
