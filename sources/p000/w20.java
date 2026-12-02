package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w20 {

    /* JADX INFO: renamed from: a */
    public static final long f37981a = jo7.m5801h(4279374354L);

    /* JADX INFO: renamed from: b */
    public static final long f37982b = bc1.m1005c(0.1f, bc1.f2451e);

    /* JADX INFO: renamed from: c */
    public static final long f37983c = jo7.m5801h(4287203721L);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f37984d = 0;

    /* JADX INFO: renamed from: a */
    public static final void m11255a(String str, y73 y73Var, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        str.getClass();
        y73Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-1220558440);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6070f(ob5Var) ? 2048 : 1024);
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            kz2 kz2Var = (kz2) k93Var.m6078j(oj1.f25526i);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5Var);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            boolean zM6074h = k93Var.m6074h(kz2Var) | ((i2 & 896) == 256);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0164ec(kz2Var, w73Var, (byte) 1);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7970n = ob8.m7970n(lb5.f19503i, 54.0f);
            mt7 mt7Var = ot7.f26218a;
            z14.m12806d((w73) objM6051Q, kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM7970n, mt7Var), f37981a, e65.f7205r), 0.5f, f37982b, mt7Var), false, null, null, e72.f7248a, k93Var, 1572864, 60);
            m11256b(str, y73Var, new if4(1.0f, true), k93Var, i2 & 126);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0348jd(str, y73Var, w73Var, ob5Var, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11256b(String str, y73 y73Var, if4 if4Var, k93 k93Var, int i) {
        int i2;
        k93Var.m6067d0(-1210234832);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(if4Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            kz2 kz2Var = (kz2) k93Var.m6078j(oj1.f25526i);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            boolean z = !((Boolean) ef5Var.getValue()).booleanValue() && str.length() == 0;
            ob5 ob5VarM7964h = ob8.m7964h(if4Var, 54.0f);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob5VarM7964h, mt7Var), f37981a, e65.f7205r), 0.5f, f37982b, mt7Var);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = new C0864x9(ef5Var, (byte) 5);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM2827u = e72.m2827u(ob5VarM6292o, (y73) objM6051Q2);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = new C0099cm((byte) 19);
                k93Var.m6083l0(objM6051Q3);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM2827u, false, (y73) objM6051Q3);
            long j = bc1.f2451e;
            lx8 lx8Var = new lx8(j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0, 0, 0L, null, 16777180);
            te8 te8Var = new te8(j);
            u74 u74Var = new u74(0, 0, 3, 119);
            boolean zM6074h = k93Var.m6074h(kz2Var);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == obj) {
                objM6051Q4 = new u20(kz2Var, (byte) 1);
                k93Var.m6083l0(objM6051Q4);
            }
            y73 y73Var2 = (y73) objM6051Q4;
            boolean zM6074h2 = k93Var.m6074h(kz2Var);
            Object objM6051Q5 = k93Var.m6051Q();
            if (zM6074h2 || objM6051Q5 == obj) {
                objM6051Q5 = new u20(kz2Var, (byte) 0);
                k93Var.m6083l0(objM6051Q5);
            }
            gw0.m4313b(str, y73Var, ob5VarM2744b, false, lx8Var, u74Var, new s74(y73Var2, null, (y73) objM6051Q5, 46), true, 0, 0, null, null, null, te8Var, e72.m2831y(1516742381, new v20(z, str, y73Var, ef5Var), k93Var), k93Var, (i2 & 14) | 102236160 | (i2 & 112), 221184, 15896);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk((byte) 2, i, (Object) str, (Object) y73Var, (Object) if4Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m11257c(int i, k93 k93Var) {
        k93Var.m6067d0(-2049139923);
        if (k93Var.m6053T(i & 1, i != 0)) {
            pw8.m8565b(jd4.m5641b(mc4.f21499Ta, new Object[0]), null, f37983c, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0938z9(i, (byte) 16);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m11258d(r30 r30Var, y73 y73Var, w73 w73Var, k93 k93Var, int i) {
        r30Var.getClass();
        y73Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(1729449017);
        byte b = 4;
        int i2 = i | (k93Var.m6066d(r30Var.ordinal()) ? 4 : 2) | (k93Var.m6074h(y73Var) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(34.0f, 34.0f, 12), f37981a, 0L, bc1.m1005c(0.72f, bc1.f2448b), null, new C0938z9((byte) 17), null, e72.m2831y(-2062200243, new C0645rc(r30Var, bz0VarM5341K, y73Var, b), k93Var), k93Var, ((i2 >> 6) & 14) | 100663296, 197046, 17016);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0618qn((byte) 3, i, r30Var, y73Var, w73Var);
        }
    }
}
