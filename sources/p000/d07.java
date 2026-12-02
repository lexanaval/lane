package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d07 {

    /* JADX INFO: renamed from: a */
    public static final long f5327a = jo7.m5801h(4294045867L);

    /* JADX INFO: renamed from: b */
    public static final List f5328b = zl5.m13004D(new pe8(jo7.m5801h(4290296951L), 4539628425449612247L, 0.46f, 0.31f, 0.1f));

    /* JADX INFO: renamed from: c */
    public static final List f5329c = zl5.m13004D(new pe8(jo7.m5801h(4290428027L), 4539628425439042601L, 0.7f, 0.9f, 0.05f));

    /* JADX INFO: renamed from: a */
    public static final void m2189a(int i, k93 k93Var, ob5 ob5Var, boolean z) {
        k93 k93Var2;
        k93Var.m6067d0(-1197514591);
        int i2 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i | (k93Var.m6072g(z) ? 32 : 16) | 384;
        byte b = 1;
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            k93Var.m6065c0(239719012);
            C0255gt c0255gtM2006M = cp4.m2006M((i2 >> 3) & 14, k93Var, z);
            k93Var.m6090p(false);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yy6((byte) 8);
                k93Var.m6083l0(objM6051Q);
            }
            k93Var2 = k93Var;
            C0863x8.m11953b(e38.m2743a(ob5Var, (y73) objM6051Q), null, e72.m2831y(1340721675, new mz6(c0255gtM2006M, b), k93Var), k93Var2, 3072, 6);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0504nk(ob5Var, z, i, (byte) 7);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m2190b(final float f, k93 k93Var, final int i) {
        k93Var.m6067d0(-726492455);
        byte b = 4;
        int i2 = (k93Var.m6064c(f) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, 10.0f * f);
            boolean z = (i2 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                objM6051Q = new s50(f, b);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5VarM7970n, (y73) objM6051Q, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(i, f) { // from class: c07

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ float f3516i;

                {
                    this.f3516i = f;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    d07.m2190b(this.f3516i, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final float m2191c(int i, float f) {
        float f2 = (i * 0.18f) + 0.08f;
        return (1.0f - cp4.m2005L(f, 0.12f + f2, f2 + 0.2f)) * cp4.m2005L(f, f2, 0.08f + f2);
    }
}
