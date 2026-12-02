package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u08 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ e18 f34947i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f34948j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ m83 f34949k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ wb4 f34950l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ m83 f34951m;

    public u08(e18 e18Var, int i, m83 m83Var, wb4 wb4Var, m83 m83Var2) {
        this.f34947i = e18Var;
        this.f34948j = i;
        this.f34949k = m83Var;
        this.f34950l = wb4Var;
        this.f34951m = m83Var2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        j39 j39Var;
        List list = this.f34947i.f7032i;
        int i = this.f34948j;
        Object objM12061l0 = xb1.m12061l0(i, list);
        b08 b08Var = null;
        vb4 vb4Var = objM12061l0 instanceof vb4 ? (vb4) objM12061l0 : null;
        if (vb4Var != null && !nl8.m7654p0(vb4Var.f36830b.f15651a)) {
            bp4 bp4VarM13037p = zl5.m13037p();
            int iMo526a = -1;
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    zl5.m13018R();
                    throw null;
                }
                wb4 wb4Var = (wb4) obj;
                vb4 vb4Var2 = wb4Var instanceof vb4 ? (vb4) wb4Var : null;
                if (vb4Var2 != null && (j39Var = vb4Var2.f36830b) != null && !nl8.m7654p0(j39Var.f15651a)) {
                    if (i2 == i) {
                        iMo526a = bp4VarM13037p.mo526a();
                    }
                    bp4VarM13037p.add(j39Var);
                }
                i2 = i3;
            }
            b08Var = new b08(zl5.m13034m(bp4VarM13037p), iMo526a);
        }
        m83 m83Var = this.f34951m;
        wb4 wb4Var2 = this.f34950l;
        this.f34949k.mo5o(wb4Var2, new C0754ua(m83Var, wb4Var2, b08Var, (byte) 10));
        return dc9.f5870a;
    }
}
