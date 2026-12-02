package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ut7 extends hz0 {

    /* JADX INFO: renamed from: F */
    public final a74 f36120F;

    /* JADX INFO: renamed from: G */
    public final LinkedHashMap f36121G;

    /* JADX INFO: renamed from: H */
    public final de7 f36122H = l14.f18903A;

    /* JADX INFO: renamed from: I */
    public final LinkedHashMap f36123I = new LinkedHashMap();

    /* JADX INFO: renamed from: J */
    public int f36124J = -1;

    public ut7(a74 a74Var, LinkedHashMap linkedHashMap) {
        this.f36120F = a74Var;
        this.f36121G = linkedHashMap;
    }

    /* JADX INFO: renamed from: K0 */
    public final void m10804K0(Object obj) {
        String strMo3928g = this.f36120F.mo24e().mo3928g(this.f36124J);
        jj5 jj5Var = (jj5) this.f36121G.get(strMo3928g);
        if (jj5Var != null) {
            this.f36123I.put(strMo3928g, jj5Var instanceof wb1 ? ((wb1) jj5Var).mo5897h(obj) : zl5.m13004D(jj5Var.mo5720f(obj)));
        } else {
            b85.m935d(ml1.m7224l("Cannot find NavType for argument ", strMo3928g, ". Please provide NavType through typeMap."));
        }
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: b */
    public final de7 mo147b() {
        return this.f36122H;
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: e */
    public final void mo150e() {
        m10804K0(null);
    }

    @Override // p000.eo2
    /* JADX INFO: renamed from: g */
    public final void mo152g(a74 a74Var, Object obj) {
        a74Var.getClass();
        m10804K0(obj);
    }

    @Override // p000.hz0
    /* JADX INFO: renamed from: l0 */
    public final void mo4793l0(g48 g48Var, int i) {
        g48Var.getClass();
        this.f36124J = i;
    }

    @Override // p000.hz0, p000.eo2
    /* JADX INFO: renamed from: m */
    public final eo2 mo158m(g48 g48Var) {
        g48Var.getClass();
        if (ka5.m6150x(g48Var)) {
            this.f36124J = 0;
        }
        return this;
    }

    @Override // p000.hz0
    /* JADX INFO: renamed from: m0 */
    public final void mo4794m0(Object obj) {
        m10804K0(obj);
    }
}
