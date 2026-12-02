package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nf4 implements xg4 {

    /* JADX INFO: renamed from: a */
    public final mg4 f23752a;

    public nf4(mg4 mg4Var) {
        this.f23752a = mg4Var;
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: a */
    public final int mo5707a() {
        return this.f23752a.m7175g().f4250q;
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: b */
    public final int mo5708b() {
        return ((dg4) xb1.m12067r0(this.f23752a.m7175g().f4247n)).f6107a;
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: c */
    public final int mo5709c() {
        int i;
        mg4 mg4Var = this.f23752a;
        int i2 = 0;
        if (mg4Var.m7175g().f4247n.isEmpty()) {
            return 0;
        }
        cg4 cg4VarM7175g = mg4Var.m7175g();
        bv5 bv5Var = cg4VarM7175g.f4251r;
        bv5 bv5Var2 = bv5.f3294i;
        int iM1726i = (int) (bv5Var == bv5Var2 ? cg4VarM7175g.m1726i() & 4294967295L : cg4VarM7175g.m1726i() >> 32);
        cg4 cg4VarM7175g2 = mg4Var.m7175g();
        bv5 bv5Var3 = cg4VarM7175g2.f4251r;
        List list = cg4VarM7175g2.f4247n;
        boolean z = bv5Var3 == bv5Var2;
        if (!list.isEmpty()) {
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i3 < list.size()) {
                dg4 dg4Var = (dg4) list.get(i3);
                int i6 = z ? dg4Var.f6130x : dg4Var.f6131y;
                if (i6 == -1) {
                    i3++;
                } else {
                    int iMax = 0;
                    while (i3 < list.size()) {
                        dg4 dg4Var2 = (dg4) list.get(i3);
                        if ((z ? dg4Var2.f6130x : dg4Var2.f6131y) != i6) {
                            break;
                        }
                        iMax = Math.max(iMax, (int) (z ? ((dg4) list.get(i3)).f6128v & 4294967295L : ((dg4) list.get(i3)).f6128v >> 32));
                        i3++;
                    }
                    i4 += iMax;
                    i5++;
                }
            }
            i2 = (i4 / i5) + cg4VarM7175g2.f4253t;
        }
        if (i2 == 0 || (i = iM1726i / i2) < 1) {
            return 1;
        }
        return i;
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: d */
    public final boolean mo5710d() {
        return !this.f23752a.m7175g().f4247n.isEmpty();
    }

    @Override // p000.xg4
    /* JADX INFO: renamed from: e */
    public final int mo5711e() {
        return this.f23752a.f22182d.f9354b.m4727h();
    }
}
