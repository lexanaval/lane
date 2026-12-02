package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pn1 extends ev0 {

    /* JADX INFO: renamed from: j */
    public final qo1 f27540j;

    /* JADX INFO: renamed from: k */
    public transient nn1 f27541k;

    public pn1(nn1 nn1Var) {
        this(nn1Var, nn1Var != null ? nn1Var.mo914q() : null);
    }

    @Override // p000.nn1
    /* JADX INFO: renamed from: q */
    public qo1 mo914q() {
        qo1 qo1Var = this.f27540j;
        qo1Var.getClass();
        return qo1Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: x */
    public final void mo3172x() {
        Unsafe unsafe;
        long j;
        nn1 nn1Var = this.f27541k;
        if (nn1Var != null && nn1Var != this) {
            oo1 oo1VarMo89O = mo914q().mo89O(fv7.f10078I);
            oo1VarMo89O.getClass();
            j92 j92Var = (j92) nn1Var;
            do {
                unsafe = t00.f33165a;
                j = j92.f15913p;
            } while (unsafe.getObjectVolatile(j92Var, j) == jo7.f16537k);
            Object objectVolatile = unsafe.getObjectVolatile(j92Var, j);
            t61 t61Var = objectVolatile instanceof t61 ? (t61) objectVolatile : null;
            if (t61Var != null) {
                t61Var.m10084o();
            }
        }
        this.f27541k = nf1.f23742j;
    }

    public pn1(nn1 nn1Var, qo1 qo1Var) {
        super(nn1Var);
        this.f27540j = qo1Var;
    }
}
