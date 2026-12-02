package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class df4 extends qe4 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ gf4 f6043b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ m83 f6044c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df4(gf4 gf4Var, m83 m83Var, String str) {
        super(str);
        this.f6043b = gf4Var;
        this.f6044c = m83Var;
    }

    @Override // p000.s15
    /* JADX INFO: renamed from: e */
    public final t15 mo590e(u15 u15Var, List list, long j) {
        gf4 gf4Var = this.f6043b;
        bf4 bf4Var = gf4Var.f11015p;
        bf4Var.f2581i = u15Var.getLayoutDirection();
        bf4Var.f2582j = u15Var.mo184b();
        bf4Var.f2583k = u15Var.mo188k0();
        boolean zMo1151o0 = u15Var.mo1151o0();
        m83 m83Var = this.f6044c;
        if (zMo1151o0 || gf4Var.f11008i.f33847p == null) {
            gf4Var.f11011l = 0;
            t15 t15Var = (t15) m83Var.mo5o(bf4Var, new nl1(j));
            return new cf4(t15Var, gf4Var, gf4Var.f11011l, t15Var, (byte) 1);
        }
        gf4Var.f11012m = 0;
        t15 t15Var2 = (t15) m83Var.mo5o(gf4Var.f11016q, new nl1(j));
        return new cf4(t15Var2, gf4Var, gf4Var.f11012m, t15Var2, (byte) 0);
    }
}
