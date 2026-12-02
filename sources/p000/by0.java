package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class by0 extends nb5 implements ke4, f38 {

    /* JADX INFO: renamed from: w */
    public y73 f3426w;

    public by0(y73 y73Var) {
        this.f3426w = y73Var;
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: T0 */
    public final void mo519T0(o38 o38Var) {
        k78 k78Var;
        boolean z;
        im5 im5VarM11352O = C0823w5.m11352O(this, 2);
        if (im5VarM11352O.f14806V) {
            k78Var = im5VarM11352O.f14802R;
            z = im5VarM11352O.f14805U;
        } else {
            ar7 ar7Var = z14.f42697g;
            if (ar7Var == null) {
                z14.f42697g = new ar7();
            } else {
                ar7Var.m561a();
            }
            ar7 ar7Var2 = z14.f42697g;
            ar7Var2.getClass();
            ar7Var2.f1547B = im5VarM11352O.f14787C.f33821G;
            ar7Var2.f1570z = x11.m11778O(im5VarM11352O.f19045k);
            nd8 nd8VarM4155c = gm7.m4155c();
            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
            try {
                this.f3426w.mo37c(ar7Var2);
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                k78Var = ar7Var2.f1567w;
                z = ar7Var2.f1568x;
            } catch (Throwable th) {
                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                throw th;
            }
        }
        if (z) {
            m38.m7099q(o38Var, k78Var);
        }
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: c1 */
    public final boolean mo558c1() {
        return false;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        l36 l36VarMo30s = o15Var.mo30s(j);
        return u15Var.mo7507T(l36VarMo30s.f19043i, l36VarMo30s.f19044j, xn2.f40641i, new C0483n(l36VarMo30s, this, (byte) 14));
    }

    @Override // p000.f38
    /* JADX INFO: renamed from: l */
    public final boolean mo1370l() {
        return false;
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f3426w + ")";
    }
}
