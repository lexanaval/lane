package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mu5 extends su5 {

    /* JADX INFO: renamed from: c */
    public static final mu5 f22793c = new mu5(0, 1, 1);

    @Override // p000.su5
    /* JADX INFO: renamed from: a */
    public final void mo626a(ob1 ob1Var, InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        hj7 hj7Var = (hj7) ob1Var.m7934d(0);
        xe5 xe5Var = xl7Var.f40565i;
        f06 f06Var = xe5Var != null ? (f06) xe5Var.m12116g(hj7Var) : null;
        if (f06Var != null) {
            ArrayList arrayList = xl7Var.f40566j;
            if (arrayList == null) {
                arrayList = new ArrayList();
                xl7Var.f40566j = arrayList;
            }
            arrayList.add(xl7Var.f40561e);
            xl7Var.f40561e = f06Var.f8668j;
        }
    }
}
