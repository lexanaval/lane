package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ji9 extends lx5 {

    /* JADX INFO: renamed from: n */
    public final ky5 f16283n = i15.m4847q(new ib8(0));

    /* JADX INFO: renamed from: o */
    public final ky5 f16284o = i15.m4847q(Boolean.FALSE);

    /* JADX INFO: renamed from: p */
    public final di9 f16285p;

    /* JADX INFO: renamed from: q */
    public final ky5 f16286q;

    /* JADX INFO: renamed from: r */
    public float f16287r;

    /* JADX INFO: renamed from: s */
    public fc1 f16288s;

    public ji9(rd3 rd3Var) {
        di9 di9Var = new di9(rd3Var);
        di9Var.f6227f = new mw7(this, (byte) 22);
        this.f16285p = di9Var;
        this.f16286q = new ky5(dc9.f5870a, ko3.f18341A);
        this.f16287r = 1.0f;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: d */
    public final boolean mo710d(float f) {
        this.f16287r = f;
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: e */
    public final boolean mo711e(fc1 fc1Var) {
        this.f16288s = fc1Var;
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: i */
    public final long mo713i() {
        return ((ib8) this.f16283n.getValue()).f14199a;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: j */
    public final void mo714j(md2 md2Var) {
        fc1 fc1Var = this.f16288s;
        di9 di9Var = this.f16285p;
        if (fc1Var == null) {
            fc1Var = (fc1) di9Var.f6228g.getValue();
        }
        if (((Boolean) this.f16284o.getValue()).booleanValue() && md2Var.getLayoutDirection() == ce4.f4131j) {
            long jMo7154K0 = md2Var.mo7154K0();
            oa1 oa1VarMo194y0 = md2Var.mo194y0();
            long jM7889E = oa1VarMo194y0.m7889E();
            oa1VarMo194y0.m7923v().mo9341i();
            try {
                ((ct7) oa1VarMo194y0.f25076j).m2128u(jMo7154K0, -1.0f, 1.0f);
                di9Var.m2410e(md2Var, this.f16287r, fc1Var);
                ov6.m8194v(oa1VarMo194y0, jM7889E);
            } catch (Throwable th) {
                ov6.m8194v(oa1VarMo194y0, jM7889E);
                throw th;
            }
        } else {
            di9Var.m2410e(md2Var, this.f16287r, fc1Var);
        }
        this.f16286q.getValue();
    }
}
