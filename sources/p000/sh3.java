package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sh3 {

    /* JADX INFO: renamed from: a */
    public static final long f32289a = jo7.m5801h(4279834905L);

    /* JADX INFO: renamed from: b */
    public static final y80 f32290b;

    /* JADX INFO: renamed from: c */
    public static final y80 f32291c;

    static {
        y80 y80VarM12502a = y80.m12502a(y80.f41497i, 127);
        f32290b = y80VarM12502a;
        f32291c = y80.m12502a(y80VarM12502a, 253);
    }

    /* JADX INFO: renamed from: a */
    public static final void m9788a(final tj3 tj3Var, final boolean z, final boolean z2, final ob5 ob5Var, final boolean z3, final String str, k93 k93Var, final int i) {
        int i2;
        tj3Var.getClass();
        k93Var.m6067d0(-224192480);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(tj3Var) : k93Var.m6074h(tj3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6072g(z3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6070f(str) ? 131072 : 65536;
        }
        if (k93Var.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            List list = tj3Var.f34046a;
            oa1 oa1Var = tj3Var.f34048c;
            qr4.m8899b(list, f32289a, ob5Var, z ? f32290b : f32291c, z3, z2, oa1Var, str, k93Var, ((i2 >> 3) & 896) | 48 | (57344 & i2) | ((i2 << 9) & 458752) | 2097152 | ((i2 << 6) & 29360128));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: rh3
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    sh3.m9788a(tj3Var, z, z2, ob5Var, z3, str, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }
}
