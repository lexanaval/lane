package p000;

/* JADX INFO: renamed from: fg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0205fg {

    /* JADX INFO: renamed from: a */
    public static final k99 f9336a = x11.m11780Q(0, 0, null, 7);

    /* JADX INFO: renamed from: b */
    public static final C0856x1 f9337b = new C0856x1((byte) 19);

    /* JADX INFO: renamed from: c */
    public static final byte f9338c = 8;

    /* JADX INFO: renamed from: a */
    public static id8 m3500a(C0723tg c0723tg, y73 y73Var, InterfaceC0181et interfaceC0181et, k93 k93Var, int i) {
        e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
        boolean zM6070f = k93Var.m6070f(e42Var) | ((((i & 14) ^ 6) > 4 && k93Var.m6070f(c0723tg)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && k93Var.m6070f(y73Var)) || (i & 48) == 32) | k93Var.m6070f(interfaceC0181et);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            id8 id8Var = new id8(new oa1(c0723tg, y73Var, new C0083c6(e42Var, (byte) 2), (byte) 3), hz0.f13517j, interfaceC0181et);
            k93Var.m6083l0(id8Var);
            objM6051Q = id8Var;
        }
        return (id8) objM6051Q;
    }
}
