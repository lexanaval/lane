package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sx7 implements ad3 {

    /* JADX INFO: renamed from: a */
    public pe5 f33066a;

    /* JADX INFO: renamed from: b */
    public ad3 f33067b;

    @Override // p000.ad3
    /* JADX INFO: renamed from: a */
    public final void mo242a(dd3 dd3Var) {
        ad3 ad3Var = this.f33067b;
        if (ad3Var != null) {
            ad3Var.mo242a(dd3Var);
        }
    }

    @Override // p000.ad3
    /* JADX INFO: renamed from: b */
    public final oa1 mo243b() {
        ad3 ad3Var = this.f33067b;
        if (!(ad3Var != null)) {
            sy3.m9965b("GraphicsContext not provided");
        }
        return ad3Var.mo243b();
    }

    @Override // p000.ad3
    /* JADX INFO: renamed from: c */
    public final dd3 mo244c() {
        ad3 ad3Var = this.f33067b;
        if (ad3Var == null) {
            sy3.m9965b("GraphicsContext not provided");
        }
        dd3 dd3VarMo244c = ad3Var.mo244c();
        pe5 pe5Var = this.f33066a;
        if (pe5Var != null) {
            pe5Var.m8393a(dd3VarMo244c);
            return dd3VarMo244c;
        }
        Object[] objArr = bp5.f3094a;
        pe5 pe5Var2 = new pe5(1);
        pe5Var2.m8393a(dd3VarMo244c);
        this.f33066a = pe5Var2;
        return dd3VarMo244c;
    }

    /* JADX INFO: renamed from: d */
    public final void m9961d() {
        pe5 pe5Var = this.f33066a;
        if (pe5Var != null) {
            Object[] objArr = pe5Var.f27193a;
            int i = pe5Var.f27194b;
            for (int i2 = 0; i2 < i; i2++) {
                mo242a((dd3) objArr[i2]);
            }
            pe5Var.m8396d();
        }
    }
}
