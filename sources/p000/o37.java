package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o37 extends vb1 {

    /* JADX INFO: renamed from: b */
    public final n37 f24796b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o37(a74 a74Var) {
        super(a74Var);
        a74Var.getClass();
        this.f24796b = new n37(a74Var.mo24e());
    }

    @Override // p000.AbstractC0891y, p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        return m12355j(rz1Var);
    }

    @Override // p000.vb1, p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        int iMo2985i = mo2985i(obj);
        n37 n37Var = this.f24796b;
        zi1 zi1VarMo148c = eo2Var.mo148c(n37Var);
        mo3669p(zi1VarMo148c, obj, iMo2985i);
        zi1VarMo148c.mo146a(n37Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return this.f24796b;
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: f */
    public final Object mo4341f() {
        return (m37) mo2986l(mo3668o());
    }

    @Override // p000.AbstractC0891y
    /* JADX INFO: renamed from: h */
    public final Iterator mo2984h(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    /* JADX INFO: renamed from: o */
    public Object mo3668o() {
        return new boolean[0];
    }

    /* JADX INFO: renamed from: p */
    public void mo3669p(zi1 zi1Var, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        zi1Var.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            zi1Var.mo159n(this.f24796b, i2, zArr[i2]);
        }
    }
}
