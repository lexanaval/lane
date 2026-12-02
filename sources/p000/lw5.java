package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lw5 implements k01 {

    /* JADX INFO: renamed from: b */
    public final l12 f20486b;

    /* JADX INFO: renamed from: c */
    public final k01 f20487c;

    /* JADX INFO: renamed from: d */
    public final ce4 f20488d;

    public lw5(l12 l12Var, k01 k01Var, ce4 ce4Var) {
        this.f20486b = l12Var;
        this.f20487c = k01Var;
        this.f20488d = ce4Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    @Override // p000.k01
    /* JADX INFO: renamed from: a */
    public final float mo3525a(float f, float f2, float f3) {
        int iM2604p;
        int iM2604p2;
        int iM2604p3;
        float fMo3525a = this.f20487c.mo3525a(f, f2, f3);
        boolean z = false;
        float f4 = f + f2;
        if (f <= 0.0f) {
            Map map = uk9.f35825a;
            if (f4 <= 1.0f) {
                z = true;
            }
        } else if (f4 > f3) {
            z = true;
        }
        float fAbs = Math.abs(fMo3525a);
        ce4 ce4Var = ce4.f4131j;
        bv5 bv5Var = bv5.f3295j;
        ce4 ce4Var2 = this.f20488d;
        l12 l12Var = this.f20486b;
        if (fAbs != 0.0f && z) {
            if (ce4Var2 == ce4Var && l12Var.m2601m().f34777e == bv5Var) {
                iM2604p3 = l12Var.m2604p() + (-l12Var.f6842f);
            } else {
                iM2604p3 = l12Var.f6842f;
            }
            float fM2604p = iM2604p3 * (-1.0f);
            while (fMo3525a > 0.0f && fM2604p < fMo3525a) {
                fM2604p += l12Var.m2604p();
            }
            while (fMo3525a < 0.0f && fM2604p > fMo3525a) {
                fM2604p -= l12Var.m2604p();
            }
            return fM2604p;
        }
        int i = l12Var.f6842f;
        ky5 ky5Var = l12Var.f6835E;
        if (Math.abs(i) < 1.0E-6d) {
            return 0.0f;
        }
        if (ce4Var2 == ce4Var && l12Var.m2601m().f34777e == bv5Var) {
            iM2604p = l12Var.m2604p() + (-l12Var.f6842f);
        } else {
            iM2604p = l12Var.f6842f;
        }
        float f5 = iM2604p * (-1.0f);
        if (ce4Var2 == ce4Var && l12Var.m2601m().f34777e == bv5Var) {
            if (!((Boolean) ky5Var.getValue()).booleanValue()) {
                iM2604p2 = l12Var.m2604p();
                f5 += iM2604p2;
            }
        } else if (((Boolean) ky5Var.getValue()).booleanValue()) {
            iM2604p2 = l12Var.m2604p();
            f5 += iM2604p2;
        }
        return nv4.m7751j(f5, -f3, f3);
    }
}
