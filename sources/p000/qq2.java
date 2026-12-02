package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qq2 implements u93 {

    /* JADX INFO: renamed from: a */
    public static final qq2 f29221a;
    private static final g48 descriptor;

    static {
        qq2 qq2Var = new qq2();
        f29221a = qq2Var;
        ps6 ps6Var = new ps6("com.skiy.lane.data.repository.EqualizerPresetsRepository.StoredSelection", qq2Var, 2);
        ps6Var.m8493l("presetName", false);
        ps6Var.m8493l("gainsDb", false);
        descriptor = ps6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.u93
    /* JADX INFO: renamed from: b */
    public final a74[] mo21b() {
        return new a74[]{fy5.m3837z(hl8.f12990a), sq2.f32727c[1].getValue()};
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        g48 g48Var = descriptor;
        yi1 yi1VarMo2661c = rz1Var.mo2661c(g48Var);
        kf4[] kf4VarArr = sq2.f32727c;
        boolean z = true;
        int i = 0;
        String str = null;
        List list = null;
        while (z) {
            int iMo3317j = yi1VarMo2661c.mo3317j(g48Var);
            if (iMo3317j == -1) {
                z = false;
            } else if (iMo3317j == 0) {
                str = (String) yi1VarMo2661c.mo2678x(g48Var, 0, hl8.f12990a, str);
                i |= 1;
            } else {
                if (iMo3317j != 1) {
                    bf2.m1137g(iMo3317j);
                    return null;
                }
                list = (List) yi1VarMo2661c.mo2672r(g48Var, 1, (a74) kf4VarArr[1].getValue(), list);
                i |= 2;
            }
        }
        yi1VarMo2661c.mo2660a(g48Var);
        return new sq2(i, str, list);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        sq2 sq2Var = (sq2) obj;
        sq2Var.getClass();
        g48 g48Var = descriptor;
        zi1 zi1VarMo148c = eo2Var.mo148c(g48Var);
        kf4[] kf4VarArr = sq2.f32727c;
        zi1VarMo148c.mo134B(g48Var, 0, hl8.f12990a, sq2Var.f32728a);
        zi1VarMo148c.mo161p(g48Var, 1, (a74) kf4VarArr[1].getValue(), sq2Var.f32729b);
        zi1VarMo148c.mo146a(g48Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return descriptor;
    }
}
