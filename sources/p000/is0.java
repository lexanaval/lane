package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class is0 {

    /* JADX INFO: renamed from: a */
    public static final yx0 f15099a = new yx0(jo7.m5801h(4284835173L), 5);

    /* JADX INFO: renamed from: a */
    public static final void m5257a(lx5 lx5Var, ob5 ob5Var, boolean z, k93 k93Var, int i) {
        boolean z2;
        qn4 qn4VarMo1185g;
        boolean z3;
        k93Var.m6067d0(-77162209);
        int i2 = i | (k93Var.m6074h(lx5Var) ? 4 : 2) | (k93Var.m6070f(ob5Var) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            ce4 ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
            int i3 = i2 & 14;
            boolean zM6070f = (i3 == 4 || k93Var.m6070f(lx5Var)) | k93Var.m6070f(e42Var) | k93Var.m6066d(ce4Var.ordinal());
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                C0765ul c0765ulM13025d = zl5.m13025d(48, 48, 0, 28);
                a71 a71Var = new a71();
                C0725ti c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
                z61 z61Var = a71Var.f300i;
                e42 e42Var2 = z61Var.f42957a;
                ce4 ce4Var2 = z61Var.f42958b;
                x61 x61Var = z61Var.f42959c;
                long j = z61Var.f42960d;
                z61Var.f42957a = e42Var;
                z61Var.f42958b = ce4Var;
                z61Var.f42959c = c0725tiM10713a;
                z61Var.f42960d = 4773815606124216320L;
                c0725tiM10713a.mo9341i();
                lx5.m7000h(lx5Var, a71Var, a71Var.mo7155h(), null, 6);
                c0725tiM10713a.mo9349q();
                z61Var.f42957a = e42Var2;
                z61Var.f42958b = ce4Var2;
                z61Var.f42959c = x61Var;
                z61Var.f42960d = j;
                ob1 ob1VarM13019S = zl5.m13019S(c0765ulM13025d);
                int i4 = ob1VarM13019S.f25132c;
                int i5 = 0;
                loop0: while (true) {
                    if (i5 >= i4) {
                        z2 = false;
                        break;
                    }
                    int i6 = ob1VarM13019S.f25131b;
                    for (int i7 = 0; i7 < i6; i7++) {
                        if (bc1.m1006d(jo7.m5799f(((int[]) ob1VarM13019S.f25134e)[(ob1VarM13019S.f25133d * i5) + i7])) < 0.5f) {
                            z2 = true;
                            break loop0;
                        }
                    }
                    i5++;
                }
                objM6051Q = Boolean.valueOf(z2);
                k93Var.m6083l0(objM6051Q);
            }
            boolean zBooleanValue = ((Boolean) objM6051Q).booleanValue();
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = new gy5(0.0f);
                k93Var.m6083l0(objM6051Q2);
            }
            gy5 gy5Var = (gy5) objM6051Q2;
            if (zBooleanValue && z) {
                k93Var.m6065c0(-1138424184);
                qn4VarMo1185g = ((mn4) k93Var.m6078j(os4.f26174a)).mo1185g();
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-931396610);
                k93Var.m6090p(false);
                qn4VarMo1185g = null;
            }
            boolean zM6074h = k93Var.m6074h(qn4VarMo1185g);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6074h || objM6051Q3 == obj) {
                objM6051Q3 = new lq0(qn4VarMo1185g, gy5Var, null, (byte) 1);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7556k((m83) objM6051Q3, k93Var, qn4VarMo1185g);
            yx0 yx0Var = zBooleanValue ? f15099a : null;
            Object objM6051Q4 = k93Var.m6051Q();
            if (objM6051Q4 == obj) {
                objM6051Q4 = new op0((byte) 9);
                k93Var.m6083l0(objM6051Q4);
            }
            ob5 ob5VarM2743a = e38.m2743a(ob5Var, (y73) objM6051Q4);
            ob5 ob5VarM6765r = lb5.f19503i;
            if (zBooleanValue) {
                k93Var.m6065c0(-1138381430);
                Object objM6051Q5 = k93Var.m6051Q();
                if (objM6051Q5 == obj) {
                    objM6051Q5 = new op0((byte) 10);
                    k93Var.m6083l0(objM6051Q5);
                }
                ob5 ob5VarM12788B = z14.m12788B(ob5VarM6765r, (y73) objM6051Q5);
                Object objM6051Q6 = k93Var.m6051Q();
                if (objM6051Q6 == obj) {
                    z3 = false;
                    objM6051Q6 = new hs0(gy5Var, (byte) 0);
                    k93Var.m6083l0(objM6051Q6);
                } else {
                    z3 = false;
                }
                ob5VarM6765r = ld0.m6765r(ob5VarM12788B, (y73) objM6051Q6);
                k93Var.m6090p(z3);
            } else {
                k93Var.m6065c0(-1138356697);
                k93Var.m6090p(false);
            }
            vv6.m11118d(lx5Var, null, ob5VarM2743a.mo6714D(ob5VarM6765r), null, tm1.f34372b, 0.0f, yx0Var, k93Var, 24632 | i3, 40);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0827w9(lx5Var, ob5Var, z, i, (byte) 2);
        }
    }
}
