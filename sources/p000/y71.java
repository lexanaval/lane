package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y71 extends w71 {

    /* JADX INFO: renamed from: l */
    public final ex2 f41444l;

    public y71(ex2 ex2Var, qo1 qo1Var, int i, v01 v01Var) {
        super(qo1Var, i, v01Var);
        this.f41444l = ex2Var;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074 A[RETURN] */
    @Override // p000.w71, p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) throws Throwable {
        Object objMo418a;
        int i = this.f38321j;
        ap1 ap1Var = ap1.f1423i;
        if (i == -3) {
            qo1 qo1VarMo914q = nn1Var.mo914q();
            Boolean bool = Boolean.FALSE;
            qh1 qh1Var = new qh1((byte) 11);
            qo1 qo1Var = this.f38320i;
            qo1 qo1VarMo88J = !((Boolean) qo1Var.mo90y(qh1Var, bool)).booleanValue() ? qo1VarMo914q.mo88J(qo1Var) : C0860x5.m11866t(qo1VarMo914q, qo1Var, false);
            if (z14.m12812k(qo1VarMo88J, qo1VarMo914q)) {
                Object objMo2274j = mo2274j(fx2Var, nn1Var);
                if (objMo2274j == ap1Var) {
                    return objMo2274j;
                }
            } else {
                fv7 fv7Var = fv7.f10078I;
                if (z14.m12812k(qo1VarMo88J.mo89O(fv7Var), qo1VarMo914q.mo89O(fv7Var))) {
                    qo1 qo1VarMo914q2 = nn1Var.mo914q();
                    if (!(fx2Var instanceof z38) && !(fx2Var instanceof wm5)) {
                        fx2Var = new C0166ee(fx2Var, qo1VarMo914q2);
                    }
                    Object objM13020T = zl5.m13020T(qo1VarMo88J, fx2Var, x11.m11776M(qo1VarMo88J), new C0520o(this, null, (byte) 24), nn1Var);
                    if (objM13020T == ap1Var) {
                        return objM13020T;
                    }
                } else {
                    objMo418a = super.mo418a(fx2Var, nn1Var);
                    if (objMo418a == ap1Var) {
                        return objMo418a;
                    }
                }
            }
        } else {
            objMo418a = super.mo418a(fx2Var, nn1Var);
            if (objMo418a == ap1Var) {
                return objMo418a;
            }
        }
        return dc9.f5870a;
    }

    @Override // p000.w71
    /* JADX INFO: renamed from: d */
    public final Object mo921d(y47 y47Var, nn1 nn1Var) {
        Object objMo2274j = mo2274j(new z38(y47Var), nn1Var);
        return objMo2274j == ap1.f1423i ? objMo2274j : dc9.f5870a;
    }

    /* JADX INFO: renamed from: j */
    public Object mo2274j(fx2 fx2Var, nn1 nn1Var) {
        Object objMo418a = this.f41444l.mo418a(fx2Var, nn1Var);
        return objMo418a == ap1.f1423i ? objMo418a : dc9.f5870a;
    }

    @Override // p000.w71
    public final String toString() {
        return this.f41444l + " -> " + super.toString();
    }
}
