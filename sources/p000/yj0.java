package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yj0 {

    /* JADX INFO: renamed from: a */
    public static final long f41957a = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: a */
    public static final void m12654a(w73 w73Var, w73 w73Var2, boolean z, ob5 ob5Var, k93 k93Var, int i) {
        w73 w73Var3;
        int i2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1477528365);
        if ((i & 6) == 0) {
            w73Var3 = w73Var;
            i2 = (k93Var2.m6074h(w73Var3) ? 4 : 2) | i;
        } else {
            w73Var3 = w73Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 2048 : 1024;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            ob5 ob5VarM7962f = ob8.m7962f(ob5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(16.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z2 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7964h(new if4(1.0f, true), 54.0f), ot7.m8136b(22.0f));
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new x50((byte) 12);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM8834C = qp4.m8834C(ld0.m6764q(ob5VarM2814h, (y73) objM6051Q), 0.0f, z, null, new tr7(0), w73Var3, 5);
            mx0 mx0Var = fv7.f10109n;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM8834C);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            String strM2880a = ec4.m2880a((dl8) oj8.f25645c0.getValue(), new Object[0], k93Var2);
            long j = bc1.f2451e;
            pw8.m8565b(strM2880a, null, j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            k93Var.m6090p(true);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM8834C2 = qp4.m8834C(C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 54.0f), ot7.f26218a), j, e65.f7205r), 0.0f, z, null, new tr7(0), w73Var2, 5);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM8834C2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            k93Var2 = k93Var;
            lq3.m6935a(kf2.m6237q(), ec4.m2880a((dl8) kk8.f18132D.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 26.0f), bc1.f2448b, k93Var2, 3456, 0);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0608qd(w73Var, w73Var2, z, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12655b(yp0 yp0Var, String str, String str2, w73 w73Var, w73 w73Var2, boolean z, String str3, w73 w73Var3, n83 n83Var, boolean z2, ob5 ob5Var, boolean z3, y73 y73Var, boolean z4, jg8 jg8Var, String str4, k93 k93Var, int i, int i2) {
        int i3;
        boolean z5;
        w73Var.getClass();
        w73Var2.getClass();
        k93Var.m6067d0(1470523549);
        int i4 = i | (k93Var.m6070f(yp0Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6070f(str2) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6074h(w73Var2) ? 16384 : 8192) | (k93Var.m6072g(z) ? 131072 : 65536) | (k93Var.m6070f(str3) ? 1048576 : 524288) | (k93Var.m6074h(w73Var3) ? 8388608 : 4194304) | (k93Var.m6074h(n83Var) ? 67108864 : 33554432) | (k93Var.m6072g(z2) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            i3 = i2 | (k93Var.m6070f(ob5Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= k93Var.m6072g(z3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= k93Var.m6074h(y73Var) ? 256 : 128;
        }
        int i5 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            i5 |= k93Var.m6070f(jg8Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= k93Var.m6070f(str4) ? 131072 : 65536;
        }
        byte b = 0;
        if (k93Var.m6053T(i4 & 1, ((i4 & 306783379) == 306783378 && (74899 & i5) == 74898) ? false : true)) {
            int i6 = (i4 >> 9) & 8064;
            int i7 = i4 >> 12;
            int i8 = i5 << 18;
            zu0.m13141b(yp0Var.f42175a.f37393a, yp0Var.f42176b.f25983k.f4382e, z, str3, n83Var, z2, ob5Var, z3, y73Var, true, jg8Var, false, 0.0f, str4, e72.m2831y(999364279, new xj0(yp0Var, str, str2, str3, w73Var3, (byte) 0), k93Var), e72.m2831y(1940634493, new sj0(w73Var, w73Var2, b), k93Var), k93Var, i6 | (i7 & 57344) | (i7 & 458752) | (3670016 & i8) | (29360128 & i8) | (234881024 & i8) | (i8 & 1879048192), ((i5 >> 12) & 14) | 221184 | ((i5 >> 6) & 7168), 6144);
            z5 = true;
        } else {
            k93Var.m6056W();
            z5 = z4;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new tj0(yp0Var, str, str2, w73Var, w73Var2, z, str3, w73Var3, n83Var, z2, ob5Var, z3, y73Var, z5, jg8Var, str4, i, i2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m12656c(int i, k93 k93Var) {
        k93Var.m6067d0(-2139922197);
        if (k93Var.m6053T(i & 1, i != 0)) {
            String strM2880a = ec4.m2880a((dl8) gj8.f11299x0.getValue(), new Object[0], k93Var);
            long j = bc1.f2451e;
            q03 q03VarM1996C = cp4.m1996C(k93Var);
            long jM8959o = qu4.m8959o(18);
            long jM8959o2 = qu4.m8959o(26);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new x50((byte) 13);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM2880a, e38.m2744b(lb5.f19503i, false, (y73) objM6051Q), j, jM8959o, null, null, q03VarM1996C, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0938z9(i, (byte) 29);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m12657d(final yp0 yp0Var, final String str, final String str2, final long j, final String str3, final w73 w73Var, final ob5 ob5Var, k93 k93Var, final int i) {
        int i2;
        long j2;
        String str4;
        w73 w73Var2;
        ob5 ob5Var2;
        k93Var.m6067d0(-705306551);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(yp0Var) : k93Var.m6074h(yp0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            j2 = j;
            i2 |= k93Var.m6068e(j2) ? 2048 : 1024;
        } else {
            j2 = j;
        }
        if ((i & 24576) == 0) {
            str4 = str3;
            i2 |= k93Var.m6070f(str4) ? 16384 : 8192;
        } else {
            str4 = str3;
        }
        if ((196608 & i) == 0) {
            w73Var2 = w73Var;
            i2 |= k93Var.m6074h(w73Var2) ? 131072 : 65536;
        } else {
            w73Var2 = w73Var;
        }
        if ((1572864 & i) == 0) {
            ob5Var2 = ob5Var;
            i2 |= k93Var.m6070f(ob5Var2) ? 1048576 : 524288;
        } else {
            ob5Var2 = ob5Var;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (599187 & i3) != 599186)) {
            C0863x8.m11953b(ob5Var2, null, e72.m2831y(646171679, new uj0(str4, yp0Var, j2, str, str2, w73Var2), k93Var), k93Var, ((i3 >> 18) & 14) | 3072, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: vj0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    yj0.m12657d(yp0Var, str, str2, j, str3, w73Var, ob5Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }
}
