package p000;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class r34 extends b44 {

    /* JADX INFO: renamed from: l */
    public final boolean f29883l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r34(p34 p34Var) {
        super(true);
        boolean z = true;
        m885Z(p34Var);
        Unsafe unsafe = t00.f33165a;
        long j = b44.f2056i;
        h91 h91Var = (h91) unsafe.getObjectVolatile(this, j);
        i91 i91Var = h91Var instanceof i91 ? (i91) h91Var : null;
        if (i91Var == null) {
            z = false;
            break;
        }
        b44 b44VarM9571l = i91Var.m9571l();
        while (!b44VarM9571l.mo877R()) {
            h91 h91Var2 = (h91) t00.f33165a.getObjectVolatile(b44VarM9571l, j);
            i91 i91Var2 = h91Var2 instanceof i91 ? (i91) h91Var2 : null;
            if (i91Var2 == null) {
                z = false;
                break;
            }
            b44VarM9571l = i91Var2.m9571l();
        }
        this.f29883l = z;
    }

    @Override // p000.b44
    /* JADX INFO: renamed from: R */
    public final boolean mo877R() {
        return this.f29883l;
    }

    @Override // p000.b44
    /* JADX INFO: renamed from: U */
    public final boolean mo880U() {
        return true;
    }

    /* JADX INFO: renamed from: q0 */
    public final void m9145q0() {
        m889d0(dc9.f5870a);
    }
}
