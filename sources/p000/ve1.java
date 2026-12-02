package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ve1 {

    /* JADX INFO: renamed from: a */
    public static final List f36956a = zl5.m13005E(new pe8(jo7.m5801h(4286020213L), -4806241520414506353L, 0.92f, 0.36f, 0.12f), new pe8(jo7.m5801h(4287591213L), 4572774917157683200L, 0.94f, 0.34f, 0.16f));

    /* JADX INFO: renamed from: a */
    public static final void m11007a(final w73 w73Var, ob5 ob5Var, float f, k93 k93Var, final int i, final int i2) {
        int i3;
        final ob5 ob5Var2;
        final float f2;
        w73Var.getClass();
        k93Var.m6067d0(-1269479082);
        int i4 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i4 | 384;
        } else {
            i3 = i4 | (k93Var.m6064c(f) ? 256 : 128);
        }
        byte b = 0;
        if (k93Var.m6053T(i3 & 1, (i3 & 147) != 146)) {
            ob5 ob5Var3 = i5 != 0 ? lb5.f19503i : ob5Var;
            float f3 = i6 != 0 ? 24.0f : f;
            C0863x8.m11953b(cp4.m2017X(ob8.m7962f(ob5Var3, 1.0f), -1.0f), null, e72.m2831y(2131352492, new te1(f3, w73Var, b), k93Var), k93Var, 3072, 6);
            ob5Var2 = ob5Var3;
            f2 = f3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            f2 = f;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ue1
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ve1.m11007a(w73Var, ob5Var2, f2, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }
}
