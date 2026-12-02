package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ax6 {

    /* JADX INFO: renamed from: a */
    public static final List f1813a;

    static {
        int i = bc1.f2456j;
        long j = bc1.f2451e;
        f1813a = zl5.m13005E(new pe8(j, 4516569995867670446L, 0.33f, 0.42f, 0.18f), new pe8(j, 4549716487581445652L, 0.34f, 0.44f, 0.2f), new pe8(j, 4529540363315094487L, 0.42f, 0.3f, 0.15f), new pe8(j, 4542510730745741312L, 0.42f, 0.24f, 0.12f));
    }

    /* JADX INFO: renamed from: a */
    public static final void m698a(ob5 ob5Var, k93 k93Var, int i) {
        ob5 ob5Var2;
        k93Var.m6067d0(1942317186);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ob5Var2 = ob5Var;
            qz0.m9034a(k15.m5965v(ob5Var2, bc1.f2454h, f1813a, null, 12), k93Var, 0);
        } else {
            ob5Var2 = ob5Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0129dd(ob5Var2, i, (byte) 8);
        }
    }
}
