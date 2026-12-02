package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vy0 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final float f37806i;

    /* JADX INFO: renamed from: j */
    public final o01 f37807j;

    /* JADX INFO: renamed from: k */
    public final k78 f37808k;

    public vy0(float f, o01 o01Var, k78 k78Var) {
        this.f37806i = f;
        this.f37807j = o01Var;
        this.f37808k = k78Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new uy0(this.f37806i, this.f37807j, this.f37808k);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        uy0 uy0Var = (uy0) nb5Var;
        float f = uy0Var.f36273z;
        t41 t41Var = uy0Var.f36271C;
        float f2 = this.f37806i;
        if (!gb2.m3991c(f, f2)) {
            uy0Var.f36273z = f2;
            t41Var.m10067n1();
        }
        o01 o01Var = uy0Var.f36269A;
        o01 o01Var2 = this.f37807j;
        if (!z14.m12812k(o01Var, o01Var2)) {
            uy0Var.f36269A = o01Var2;
            t41Var.m10067n1();
        }
        k78 k78Var = uy0Var.f36270B;
        k78 k78Var2 = this.f37808k;
        if (z14.m12812k(k78Var, k78Var2)) {
            return;
        }
        uy0Var.f36270B = k78Var2;
        t41Var.m10067n1();
        tt4.m10367B(uy0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy0)) {
            return false;
        }
        vy0 vy0Var = (vy0) obj;
        return gb2.m3991c(this.f37806i, vy0Var.f37806i) && z14.m12812k(this.f37807j, vy0Var.f37807j) && z14.m12812k(this.f37808k, vy0Var.f37808k);
    }

    public final int hashCode() {
        return this.f37808k.hashCode() + ((this.f37807j.hashCode() + (Float.hashCode(this.f37806i) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + gb2.m3992d(this.f37806i) + ", brush=" + this.f37807j + ", shape=" + this.f37808k + ")";
    }
}
