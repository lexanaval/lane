package p000;

/* JADX INFO: renamed from: km */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0395km {

    /* JADX INFO: renamed from: a */
    public static final ru6 f18254a = new ru6(30, true, false);

    /* JADX INFO: renamed from: a */
    public static final void m6331a(final boolean z, final w73 w73Var, final ob5 ob5Var, final long j, jy7 jy7Var, ru6 ru6Var, final k78 k78Var, final long j2, final float f, final wy0 wy0Var, final bh1 bh1Var, k93 k93Var, final int i) {
        int i2;
        w73 w73Var2;
        jy7 jy7VarM6740H;
        final ru6 ru6Var2;
        int i3;
        ru6 ru6Var3;
        k93Var.m6067d0(1725609375);
        if ((i & 6) == 0) {
            i2 = i | (k93Var.m6072g(z) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            w73Var2 = w73Var;
            i2 |= k93Var.m6074h(w73Var2) ? 32 : 16;
        } else {
            w73Var2 = w73Var;
        }
        int i4 = i2 | 204800 | (k93Var.m6070f(k78Var) ? 1048576 : 524288);
        if (k93Var.m6053T(i4 & 1, (306783379 & i4) != 306783378)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                i3 = i4 & (-57345);
                jy7VarM6740H = ld0.m6740H(k93Var);
                ru6Var3 = f18254a;
            } else {
                k93Var.m6056W();
                i3 = i4 & (-57345);
                jy7VarM6740H = jy7Var;
                ru6Var3 = ru6Var;
            }
            k93Var.m6091q();
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = new jf5(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            jf5 jf5Var = (jf5) objM6051Q;
            jf5Var.m5687H1(Boolean.valueOf(z));
            if (((Boolean) jf5Var.f16159j.getValue()).booleanValue() || ((Boolean) jf5Var.f16160k.getValue()).booleanValue()) {
                k93Var.m6065c0(1165888662);
                Object objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == obj) {
                    objM6051Q2 = i15.m4847q(new j79(j79.f15875b));
                    k93Var.m6083l0(objM6051Q2);
                }
                ef5 ef5Var = (ef5) objM6051Q2;
                e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
                boolean zM6070f = k93Var.m6070f(e42Var);
                Object objM6051Q3 = k93Var.m6051Q();
                if (zM6070f || objM6051Q3 == obj) {
                    objM6051Q3 = new pe2(j, e42Var, new C0347jc(ef5Var, (byte) 3));
                    k93Var.m6083l0(objM6051Q3);
                }
                AbstractC0841wn.m11589a((pe2) objM6051Q3, w73Var2, ru6Var3, e72.m2831y(-917492520, new C0321im(ob5Var, jf5Var, ef5Var, jy7VarM6740H, k78Var, j2, f, wy0Var, bh1Var), k93Var), k93Var, (i3 & 112) | 3456, 0);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1167008227);
                k93Var.m6090p(false);
            }
            ru6Var2 = ru6Var3;
        } else {
            k93Var.m6056W();
            jy7VarM6740H = jy7Var;
            ru6Var2 = ru6Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            final jy7 jy7Var2 = jy7VarM6740H;
            hj7VarM6095u.f12920d = new m83() { // from class: jm
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    AbstractC0395km.m6331a(z, w73Var, ob5Var, j, jy7Var2, ru6Var2, k78Var, j2, f, wy0Var, bh1Var, (k93) obj2, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }
}
