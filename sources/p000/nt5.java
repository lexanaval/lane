package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nt5 extends su5 {

    /* JADX INFO: renamed from: c */
    public static final nt5 f24342c = new nt5(0, 2, 1);

    @Override // p000.su5
    /* JADX INFO: renamed from: a */
    public final void mo626a(ob1 ob1Var, InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        e93 e93Var = (e93) ob1Var.m7934d(0);
        Object objM7934d = ob1Var.m7934d(1);
        if (objM7934d instanceof o93) {
            o93 o93Var = (o93) objM7934d;
            xl7Var.f40561e.m6248b(o93Var);
            xl7Var.f40560d.m12610a(o93Var);
        }
        if (jc8Var.f16043n != 0) {
            xi1.m12177a("Can only append a slot if not current inserting");
        }
        int i = jc8Var.f16038i;
        int i2 = jc8Var.f16039j;
        int iM5585c = jc8Var.m5585c(e93Var);
        int iM5588f = jc8Var.m5588f(jc8Var.f16031b, jc8Var.m5598q(iM5585c + 1));
        jc8Var.f16038i = iM5588f;
        jc8Var.f16039j = iM5588f;
        jc8Var.m5604w(1, iM5585c);
        if (i >= iM5588f) {
            i++;
            i2++;
        }
        jc8Var.f16032c[iM5588f] = objM7934d;
        jc8Var.f16038i = i;
        jc8Var.f16039j = i2;
    }
}
