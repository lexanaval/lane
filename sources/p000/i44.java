package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i44 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final i44 f13741a = new i44();

    /* JADX INFO: renamed from: b */
    public static final h44 f13742b = h44.f12144b;

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        C0863x8.m11965l(rz1Var);
        return new g44((List) new h00(f54.f8843a, (byte) 0).m12355j(rz1Var));
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        g44 g44Var = (g44) obj;
        g44Var.getClass();
        C0863x8.m11966m(eo2Var);
        f54 f54Var = f54.f8843a;
        g48 g48VarMo24e = f54Var.mo24e();
        g48VarMo24e.getClass();
        f00 f00Var = new f00(g48VarMo24e, (byte) 1);
        int size = g44Var.size();
        zi1 zi1VarMo148c = eo2Var.mo148c(f00Var);
        Iterator<b54> it = g44Var.iterator();
        for (int i = 0; i < size; i++) {
            zi1VarMo148c.mo161p(f00Var, i, f54Var, it.next());
        }
        zi1VarMo148c.mo146a(f00Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f13742b;
    }
}
