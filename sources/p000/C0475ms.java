package p000;

import android.os.Build;

/* JADX INFO: renamed from: ms */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0475ms implements qz1 {

    /* JADX INFO: renamed from: a */
    public final boolean f22691a;

    public C0475ms() {
        this.f22691a = Build.VERSION.SDK_INT < 34;
    }

    @Override // p000.qz1
    /* JADX INFO: renamed from: a */
    public final sz1 mo7319a(cf8 cf8Var, yu5 yu5Var) {
        j11 j11VarMo2382T = cf8Var.f4206a.mo2382T();
        if (!j11VarMo2382T.mo5431k(0L, oz1.f26502b) && !j11VarMo2382T.mo5431k(0L, oz1.f26501a) && (!j11VarMo2382T.mo5431k(0L, oz1.f26503c) || !j11VarMo2382T.mo5431k(8L, oz1.f26504d) || !j11VarMo2382T.mo5431k(12L, oz1.f26505e) || !j11VarMo2382T.mo5430e(21L) || ((byte) (j11VarMo2382T.mo5429b().m9475i(20L) & 2)) <= 0)) {
            if (Build.VERSION.SDK_INT < 30 || !j11VarMo2382T.mo5431k(4L, oz1.f26506f)) {
                return null;
            }
            if (!j11VarMo2382T.mo5431k(8L, oz1.f26507g) && !j11VarMo2382T.mo5431k(8L, oz1.f26508h) && !j11VarMo2382T.mo5431k(8L, oz1.f26509i)) {
                return null;
            }
        }
        return new C0623qs(cf8Var.f4206a, yu5Var, this.f22691a);
    }
}
