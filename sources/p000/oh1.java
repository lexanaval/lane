package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oh1 implements q83 {
    @Override // p000.q83
    /* JADX INFO: renamed from: s */
    public final Object mo1172s(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable) {
        int i;
        fx6 fx6Var = (fx6) obj;
        ob5 ob5Var = (ob5) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        w73 w73Var = (w73) obj4;
        k93 k93Var = (k93) obj5;
        int iIntValue = ((Integer) serializable).intValue();
        fx6Var.getClass();
        ob5Var.getClass();
        w73Var.getClass();
        if ((iIntValue & 6) == 0) {
            i = ((iIntValue & 8) == 0 ? k93Var.m6070f(fx6Var) : k93Var.m6074h(fx6Var) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i |= k93Var.m6072g(zBooleanValue) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i & 1, (i & 9363) != 9362)) {
            int i2 = fx6.f10192e;
            bz4.m1388b(fx6Var, ob5Var, zBooleanValue, w73Var, k93Var, i & 8190);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
