package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fd2 extends tc2 {

    /* JADX INFO: renamed from: R */
    public dc8 f9222R;

    /* JADX INFO: renamed from: S */
    public boolean f9223S;

    /* JADX INFO: renamed from: T */
    public n83 f9224T;

    /* JADX INFO: renamed from: U */
    public n83 f9225U;

    /* JADX INFO: renamed from: V */
    public boolean f9226V;

    @Override // p000.tc2
    /* JADX INFO: renamed from: F1 */
    public final boolean mo3407F1() {
        return this.f9223S;
    }

    @Override // p000.tc2
    /* JADX INFO: renamed from: r1 */
    public final Object mo3408r1(C0314ie c0314ie, zs0 zs0Var) {
        bv5 bv5Var = this.f33696y;
        dc9 dc9Var = dc9.f5870a;
        if (bv5Var != null) {
            dc8 dc8Var = this.f9222R;
            nn1 nn1Var = null;
            C0314ie c0314ie2 = new C0314ie((Object) c0314ie, (Object) this, (Object) bv5Var, nn1Var, (byte) 9);
            dc8Var.getClass();
            Object objM5370t = iz1.m5370t(new m98(dc8Var, c0314ie2, nn1Var, (byte) 1), zs0Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM5370t != ap1Var) {
                objM5370t = dc9Var;
            }
            if (objM5370t == ap1Var) {
                return objM5370t;
            }
        }
        return dc9Var;
    }

    @Override // p000.tc2
    /* JADX INFO: renamed from: w1 */
    public final void mo3409w1(long j) {
        if (!this.f23514v || z14.m12812k(this.f9224T, ed2.f7532a)) {
            return;
        }
        e65.m2776G(m7465b1(), null, cp1.f4897l, new C0082c5(this, j, null), 1);
    }

    @Override // p000.tc2
    /* JADX INFO: renamed from: x1 */
    public final void mo3410x1(bc2 bc2Var) {
        bv5 bv5Var;
        if (!this.f23514v || z14.m12812k(this.f9225U, ed2.f7533b) || (bv5Var = this.f33696y) == null) {
            return;
        }
        e65.m2776G(m7465b1(), null, cp1.f4897l, new C0314ie((Object) this, (Object) bc2Var, (Object) bv5Var, (nn1) null, (byte) 10), 1);
    }
}
