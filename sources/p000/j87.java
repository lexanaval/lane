package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j87 {

    /* JADX INFO: renamed from: a */
    public static final Set f15904a = r00.m9108q0(new String[]{"image/jpeg", "image/png", "image/gif", "image/webp", "image/avif", "image/heic", "image/heif"});

    /* JADX INFO: renamed from: a */
    public static final w73 m5533a(gs1 gs1Var, cs1 cs1Var, y73 y73Var, w73 w73Var, Long l, k93 k93Var, int i) {
        gs1Var.getClass();
        y73Var.getClass();
        w73Var.getClass();
        k93Var.m6061a0(-1805563822, k93Var.m6042H(k93Var.m6042H(gs1Var, cs1Var), l));
        ef5 ef5VarM4851u = i15.m4851u(y73Var, k93Var);
        ef5 ef5VarM4851u2 = i15.m4851u(w73Var, k93Var);
        Object objM6051Q = k93Var.m6051Q();
        C0769up c0769up = ti1.f33974a;
        if (objM6051Q == c0769up) {
            objM6051Q = new k87();
            k93Var.m6083l0(objM6051Q);
        }
        k87 k87Var = (k87) objM6051Q;
        int i2 = (i & 14) ^ 6;
        boolean z = true;
        boolean zM6074h = k93Var.m6074h(k87Var) | ((i2 > 4 && k93Var.m6074h(gs1Var)) || (i & 6) == 4);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6074h || objM6051Q2 == c0769up) {
            objM6051Q2 = new eg6((Object) k87Var, (Object) gs1Var, (byte) 21);
            k93Var.m6083l0(objM6051Q2);
        }
        ni0.m7542b(k87Var, (y73) objM6051Q2, k93Var);
        boolean zM6074h2 = k93Var.m6074h(k87Var) | k93Var.m6070f(ef5VarM4851u2) | ((i2 > 4 && k93Var.m6074h(gs1Var)) || (i & 6) == 4);
        if ((((i & 112) ^ 48) <= 32 || !k93Var.m6066d(cs1Var.ordinal())) && (i & 48) != 32) {
            z = false;
        }
        boolean zM6070f = zM6074h2 | z | k93Var.m6070f(ef5VarM4851u);
        Object objM6051Q3 = k93Var.m6051Q();
        if (zM6070f || objM6051Q3 == c0769up) {
            ek2 ek2Var = new ek2((Object) k87Var, (Object) gs1Var, (Object) cs1Var, (Object) ef5VarM4851u2, (Object) ef5VarM4851u, (byte) 11);
            k93Var.m6083l0(ek2Var);
            objM6051Q3 = ek2Var;
        }
        w73 w73VarM2476R = ds7.m2476R((m83) objM6051Q3, k93Var);
        k93Var.m6090p(false);
        return w73VarM2476R;
    }
}
