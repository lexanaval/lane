package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xt5 extends su5 {

    /* JADX INFO: renamed from: c */
    public static final xt5 f40876c = new xt5(0, 1, 1);

    @Override // p000.su5
    /* JADX INFO: renamed from: a */
    public final void mo626a(ob1 ob1Var, InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        kf5 kf5Var;
        hj7 hj7Var = (hj7) ob1Var.m7934d(0);
        xe5 xe5Var = xl7Var.f40565i;
        if (xe5Var == null || ((f06) xe5Var.m12116g(hj7Var)) == null) {
            return;
        }
        ArrayList arrayList = xl7Var.f40566j;
        if (arrayList != null && (kf5Var = (kf5) arrayList.remove(arrayList.size() - 1)) != null) {
            xl7Var.f40561e = kf5Var;
        }
        xe5Var.m12120k(hj7Var);
    }
}
