package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ot5 extends su5 {

    /* JADX INFO: renamed from: c */
    public static final ot5 f26214c = new ot5(0, 2, 1);

    @Override // p000.su5
    /* JADX INFO: renamed from: a */
    public final void mo626a(ob1 ob1Var, InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        u04 u04Var = (u04) ob1Var.m7934d(1);
        int i = u04Var != null ? u04Var.f34938a : 0;
        q71 q71Var = (q71) ob1Var.m7934d(0);
        if (i > 0) {
            op3 op3Var = new op3();
            op3Var.f26041k = interfaceC0445lz;
            op3Var.f26039i = i;
            interfaceC0445lz = op3Var;
        }
        q71Var.m8665r0(interfaceC0445lz, jc8Var, xl7Var, tu5Var != null ? new dz3((Object) tu5Var, (Object) jc8Var, (byte) 20) : null);
    }
}
