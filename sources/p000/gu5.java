package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gu5 extends su5 {

    /* JADX INFO: renamed from: c */
    public static final gu5 f11820c = new gu5(0, 1, 1);

    @Override // p000.su5
    /* JADX INFO: renamed from: a */
    public final void mo626a(ob1 ob1Var, InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        hj7 hj7Var = (hj7) ob1Var.m7934d(0);
        Set set = xl7Var.f40557a;
        if (set == null) {
            return;
        }
        f06 f06Var = new f06(set);
        xe5 xe5Var = xl7Var.f40565i;
        if (xe5Var == null) {
            long[] jArr = gx7.f11914a;
            xe5Var = new xe5();
            xl7Var.f40565i = xe5Var;
        }
        xe5Var.m12122m(hj7Var, f06Var);
        xl7Var.f40561e.m6248b(new o93(f06Var, -1));
    }
}
