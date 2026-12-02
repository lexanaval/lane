package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lq3 {

    /* JADX INFO: renamed from: a */
    public static final ob5 f20232a = ob8.m7970n(lb5.f19503i, b04.f1925w);

    /* JADX INFO: renamed from: a */
    public static final void m6935a(pr3 pr3Var, String str, ob5 ob5Var, long j, k93 k93Var, int i, int i2) {
        int i3;
        ob5 ob5Var2;
        long j2;
        k93Var.m6067d0(-126890956);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(pr3Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ((i2 & 8) == 0 && k93Var.m6068e(j)) ? 2048 : 1024;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            k93Var.m6058Y();
            if ((i & 1) == 0 || k93Var.m6036B()) {
                if (i4 != 0) {
                    ob5Var = lb5.f19503i;
                }
                if ((i2 & 8) != 0) {
                    j = ((bc1) k93Var.m6078j(xl1.f40532a)).f2457a;
                    i3 &= -7169;
                }
            } else {
                k93Var.m6056W();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            }
            ob5 ob5Var3 = ob5Var;
            long j3 = j;
            k93Var.m6091q();
            m6936b(xo4.m12262B(pr3Var, k93Var), str, ob5Var3, j3, k93Var, 8 | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
            j2 = j3;
            ob5Var2 = ob5Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
            j2 = j;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new kq3(pr3Var, str, ob5Var2, j2, i, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0141  */
    /* JADX INFO: renamed from: b */
    public static final void m6936b(lx5 lx5Var, String str, ob5 ob5Var, long j, k93 k93Var, int i, int i2) {
        int i3;
        long j2;
        long j3;
        ob5 ob5Var2;
        k93Var.m6067d0(-2142239481);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(lx5Var) : k93Var.m6074h(lx5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            j2 = j;
            i3 |= ((i2 & 8) == 0 && k93Var.m6068e(j2)) ? 2048 : 1024;
        } else {
            j2 = j;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                j2 = ((bc1) k93Var.m6078j(xl1.f40532a)).f2457a;
                i3 &= -7169;
            }
            long j4 = j2;
            k93Var.m6091q();
            boolean z = (((i3 & 7168) ^ 3072) > 2048 && k93Var.m6068e(j4)) || (i3 & 3072) == 2048;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z || objM6051Q == c0769up) {
                objM6051Q = ua9.m10669a(j4, bc1.f2455i) ? null : new yx0(j4, 5);
                k93Var.m6083l0(objM6051Q);
            }
            fc1 fc1Var = (fc1) objM6051Q;
            ob5 ob5Var3 = lb5.f19503i;
            if (str != null) {
                k93Var.m6065c0(-537002883);
                boolean z2 = (i3 & 112) == 32;
                Object objM6051Q2 = k93Var.m6051Q();
                if (z2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new C0712t5(str, (byte) 26);
                    k93Var.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM2744b = e38.m2744b(ob5Var3, false, (y73) objM6051Q2);
                k93Var.m6090p(false);
                ob5Var2 = ob5VarM2744b;
            } else {
                k93Var.m6065c0(-536844101);
                k93Var.m6090p(false);
                ob5Var2 = ob5Var3;
            }
            if (ib8.m4952a(lx5Var.mo713i(), 9205357640488583168L)) {
                ob5Var3 = f20232a;
            } else {
                long jMo713i = lx5Var.mo713i();
                if (Float.isInfinite(Float.intBitsToFloat((int) (jMo713i >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jMo713i & 4294967295L)))) {
                    ob5Var3 = f20232a;
                }
            }
            qz0.m9034a(dz0.m2647b0(ob5Var.mo6714D(ob5Var3), lx5Var, null, tm1.f34372b, 0.0f, fc1Var, 22).mo6714D(ob5Var2), k93Var, 0);
            j3 = j4;
        } else {
            k93Var.m6056W();
            j3 = j2;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new kq3(lx5Var, str, ob5Var, j3, i, i2, (byte) 1);
        }
    }
}
