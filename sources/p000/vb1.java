package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vb1 extends AbstractC0891y {

    /* JADX INFO: renamed from: a */
    public final a74 f36825a;

    public vb1(a74 a74Var) {
        this.f36825a = a74Var;
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public void mo23d(eo2 eo2Var, Object obj) {
        int iMo2985i = mo2985i(obj);
        g48 g48VarMo24e = mo24e();
        g48VarMo24e.getClass();
        zi1 zi1VarMo148c = eo2Var.mo148c(g48VarMo24e);
        Iterator itMo2984h = mo2984h(obj);
        for (int i = 0; i < iMo2985i; i++) {
            zi1VarMo148c.mo161p(mo24e(), i, this.f36825a, itMo2984h.next());
        }
        zi1VarMo148c.mo146a(g48VarMo24e);
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: k */
    public void mo3667k(yi1 yi1Var, int i, Object obj) {
        mo2988n(i, obj, yi1Var.mo2672r(mo24e(), i, this.f36825a, null));
    }

    /* JADX INFO: renamed from: n */
    public void mo2988n(int i, Object obj, Object obj2) {
        ((m37) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }
}
