package p000;

import java.util.Collection;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e64 implements a74 {

    /* JADX INFO: renamed from: a */
    public final a74 f7195a;

    public e64(a74 a74Var) {
        a74Var.getClass();
        this.f7195a = a74Var;
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        s44 s44VarM11965l = C0863x8.m11965l(rz1Var);
        return s44VarM11965l.mo9581d().m2761a(this.f7195a, mo2769f(s44VarM11965l.mo9582l()));
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        h54 h54VarM11966m = C0863x8.m11966m(eo2Var);
        h54VarM11966m.mo136D(i15.m4830H(h54VarM11966m.mo149d(), obj, this.f7195a));
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return this.f7195a.mo24e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public b54 mo2769f(b54 b54Var) {
        b54Var.getClass();
        if (!(b54Var instanceof g44)) {
            return b54Var;
        }
        Iterable<b54> iterable = (Iterable) b54Var;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            for (b54 b54Var2 : iterable) {
                if (!(b54Var2 instanceof y54) || !((y54) b54Var2).mo7800c()) {
                    return b54Var;
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new u54(linkedHashMap);
    }
}
