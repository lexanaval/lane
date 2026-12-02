package p000;

import java.io.Serializable;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ho0 {

    /* JADX INFO: renamed from: a */
    public static final long f13102a = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: a */
    public static final void m4628a(int i, w73 w73Var, k93 k93Var, ob5 ob5Var, boolean z) {
        int i2;
        k93 k93Var2 = k93Var;
        w73Var.getClass();
        k93Var2.m6067d0(1701875791);
        if ((i & 6) == 0) {
            i2 = (k93Var2.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 256 : 128;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7964h(ob5Var, 54.0f), ot7.m8136b(22.0f));
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new x50((byte) 26);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM8834C = qp4.m8834C(ld0.m6764q(ob5VarM2814h, (y73) objM6051Q), 0.0f, z, null, new tr7(0), w73Var, 5);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM8834C);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            pw8.m8565b(ec4.m2880a((dl8) oj8.f25645c0.getValue(), new Object[0], k93Var2), null, bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new eo0(w73Var, z, ob5Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [boolean, int] */
    /* JADX INFO: renamed from: b */
    public static final void m4629b(w73 w73Var, w73 w73Var2, w73 w73Var3, boolean z, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        qh1 qh1Var;
        qh1 qh1Var2;
        nk3 nk3Var;
        boolean z2;
        ?? r4;
        lb5 lb5Var;
        mx0 mx0Var;
        nk3 nk3Var2 = e65.f7205r;
        mx0 mx0Var2 = fv7.f10109n;
        k93Var.m6067d0(-1699492164);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6072g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 16384 : 8192;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            ob5 ob5VarM7962f = ob8.m7962f(ob5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(16.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z3 = k93Var.f17469S;
            int i3 = i2;
            dc4 dc4Var = te4.f33812a0;
            if (z3) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var3 = fv7.f10075F;
            tt4.m10372G(qh1Var3, k93Var, cu7VarM628a);
            qh1 qh1Var4 = fv7.f10074E;
            tt4.m10372G(qh1Var4, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var5 = fv7.f10076G;
            tt4.m10372G(qh1Var5, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var6 = fv7.f10073D;
            tt4.m10372G(qh1Var6, k93Var, ob5VarM11941P);
            dc4 dc4Var2 = dc4Var;
            m4628a((i3 & 14) | ((i3 >> 6) & 112), w73Var, k93Var, new if4(1.0f, true), z);
            lb5 lb5Var2 = lb5.f19503i;
            if (w73Var2 == null) {
                k93Var.m6065c0(1228670858);
                k93Var.m6090p(false);
                r4 = 0;
                qh1Var2 = qh1Var4;
                qh1Var = qh1Var6;
                nk3Var = nk3Var2;
                mx0Var = mx0Var2;
                lb5Var = lb5Var2;
                z2 = true;
            } else {
                k93Var.m6065c0(1228670859);
                qh1Var = qh1Var6;
                qh1Var2 = qh1Var4;
                ob5 ob5VarM8834C = qp4.m8834C(C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var2, 54.0f), ot7.f26218a), jo7.m5801h(4279308561L), nk3Var2), 0.0f, z, null, new tr7(0), w73Var2, 5);
                s15 s15VarM9036c = qz0.m9036c(mx0Var2, false);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM8834C);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var2);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var3, k93Var, s15VarM9036c);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var5, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P2);
                dc4Var2 = dc4Var2;
                nk3Var = nk3Var2;
                z2 = true;
                r4 = 0;
                lb5Var = lb5Var2;
                mx0Var = mx0Var2;
                lq3.m6935a(cp4.m1999F(), ec4.m2880a((dl8) ok8.f25733G0.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var2, 23.0f), f13102a, k93Var, 3456, 0);
                k93Var.m6090p(true);
                k93Var.m6090p(false);
            }
            if (w73Var3 == null) {
                k93Var.m6065c0(1229181645);
                k93Var.m6090p(r4);
            } else {
                k93Var.m6065c0(1229181646);
                boolean z4 = z2;
                lb5 lb5Var3 = lb5Var;
                int i4 = r4;
                dc4 dc4Var3 = dc4Var2;
                ob5 ob5VarM8834C2 = qp4.m8834C(C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, 54.0f), ot7.f26218a), jo7.m5801h(4279308561L), nk3Var), 0.0f, z, null, new tr7(r4), w73Var3, 5);
                s15 s15VarM9036c2 = qz0.m9036c(mx0Var, i4);
                int iHashCode3 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l3 = k93Var.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM8834C2);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var3);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var3, k93Var, s15VarM9036c2);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var, qh1Var5, k93Var);
                tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
                z2 = z4;
                lq3.m6935a(kf2.m6237q(), ec4.m2880a((dl8) kk8.f18219w0.getValue(), new Object[i4], k93Var), ob8.m7970n(lb5Var3, 23.0f), bc1.f2451e, k93Var, 3456, 0);
                k93Var.m6090p(z2);
                k93Var.m6090p(i4);
            }
            k93Var.m6090p(z2);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new co0(w73Var, w73Var2, w73Var3, z, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m4630c(yp0 yp0Var, String str, w73 w73Var, w73 w73Var2, boolean z, String str2, w73 w73Var3, n83 n83Var, boolean z2, ob5 ob5Var, boolean z3, y73 y73Var, boolean z4, jg8 jg8Var, String str3, w73 w73Var4, k93 k93Var, int i, int i2) {
        int i3;
        y73 y73Var2;
        boolean z5;
        str.getClass();
        w73Var.getClass();
        k93Var.m6067d0(1711703284);
        int i4 = i | (k93Var.m6070f(yp0Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6074h(w73Var2) ? 16384 : 8192) | (k93Var.m6072g(z) ? 131072 : 65536) | (k93Var.m6070f(str2) ? 1048576 : 524288) | (k93Var.m6074h(w73Var3) ? 8388608 : 4194304) | (k93Var.m6074h(n83Var) ? 67108864 : 33554432) | (k93Var.m6072g(z2) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            i3 = i2 | (k93Var.m6070f(ob5Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= k93Var.m6072g(z3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            y73Var2 = y73Var;
            i3 |= k93Var.m6074h(y73Var2) ? 256 : 128;
        } else {
            y73Var2 = y73Var;
        }
        int i5 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            i5 |= k93Var.m6070f(jg8Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= k93Var.m6070f(str3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= k93Var.m6074h(w73Var4) ? 1048576 : 524288;
        }
        int i6 = i5;
        if (k93Var.m6053T(i4 & 1, ((i4 & 306783251) == 306783250 && (i6 & 599187) == 599186) ? false : true)) {
            int i7 = (i4 >> 9) & 8064;
            int i8 = i4 >> 12;
            int i9 = i6 << 18;
            zu0.m13141b(yp0Var.f42175a.f37393a, yp0Var.f42176b.f25983k.f4382e, z, str2, n83Var, z2, ob5Var, z3, y73Var2, true, jg8Var, false, 0.0f, str3, e72.m2831y(236500878, new go0(yp0Var, str, str2, w73Var3, (byte) 0), k93Var), e72.m2831y(-1296420908, new fo0(w73Var, w73Var2, w73Var4, (byte) 0), k93Var), k93Var, i7 | (i8 & 57344) | (i8 & 458752) | (3670016 & i9) | (29360128 & i9) | (234881024 & i9) | (i9 & 1879048192), ((i6 >> 12) & 14) | 221184 | ((i6 >> 6) & 7168), 6144);
            z5 = true;
        } else {
            k93Var.m6056W();
            z5 = z4;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new tj0(yp0Var, str, w73Var, w73Var2, z, str2, w73Var3, n83Var, z2, ob5Var, z3, y73Var, z5, jg8Var, str3, w73Var4, i, i2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m4631d(final yp0 yp0Var, final String str, final long j, final String str2, final w73 w73Var, final ob5 ob5Var, k93 k93Var, final int i) {
        int i2;
        vp0 vp0Var;
        String strConcat;
        String str3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1471966245);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(yp0Var) : k93Var2.m6074h(yp0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6070f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6068e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6070f(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(w73Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 131072 : 65536;
        }
        if (k93Var2.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5Var);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            int i3 = i2;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(18.0f, true, new fr2((byte) 3)), fv7.f10116u, k93Var2, 54);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            if4 if4VarM10164g = tc5.m10164g(k93Var2, ob5VarM11941P2, qh1Var4, 1.0f, true);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, if4VarM10164g);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
            dl8 dl8Var = (dl8) xj8.f40489v.getValue();
            vp0 vp0Var2 = yp0Var.f42175a;
            oo0 oo0Var = yp0Var.f42176b;
            String strM2880a = ec4.m2880a(dl8Var, new Object[]{nl8.m7659u0(4, String.valueOf(vp0Var2.f37395c)), Integer.valueOf(vp0Var2.f37396d)}, k93Var2);
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            long jM8959o = qu4.m8959o(13);
            long jM8959o2 = qu4.m8959o(20);
            long j2 = f13102a;
            pw8.m8565b(strM2880a, null, j2, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 8.0f));
            String strM4634g = m4634g(oo0Var.f25974b);
            q03 q03VarM1996C = cp4.m1996C(k93Var);
            long jM8959o3 = qu4.m8959o(20);
            long jM8959o4 = qu4.m8959o(28);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new x50((byte) 25);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM4634g, e38.m2744b(lb5Var, false, (y73) objM6051Q), j, jM8959o3, null, null, q03VarM1996C, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var, (i3 & 896) | 24576, 48, 259944);
            xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 8.0f));
            C0624qt c0624qt = new C0624qt();
            int iM8932d = c0624qt.m8932d(new ff8(j2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
            try {
                c0624qt.m8930b(jd4.m5641b(mc4.f21791n0, new Object[0]));
                c0624qt.m8931c(iM8932d);
                String str4 = !nl8.m7654p0(str) ? str : null;
                if (str4 != null) {
                    strConcat = "@".concat(nl8.m7661w0(str4, "@"));
                    vp0Var = vp0Var2;
                } else {
                    vp0Var = vp0Var2;
                    strConcat = vp0Var.f37399g;
                }
                c0624qt.m8930b(strConcat);
                vp0 vp0Var3 = vp0Var;
                C0699st c0699stM8933e = c0624qt.m8933e();
                long j3 = bc1.f2451e;
                pw8.m8566c(c0699stM8933e, null, j3, qu4.m8959o(10), null, cp4.m1997D(k93Var), 0L, null, qu4.m8959o(16), 0, false, 0, 0, null, null, null, k93Var, 24960, 48, 522090);
                k93Var.m6090p(true);
                xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz, fv7.f10119x, k93Var, 48);
                int iHashCode4 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l4 = k93Var.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, lb5Var);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, xc1VarM11457a3);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P4);
                jo7.m5797d(oo0Var.f25984l, null, false, k93Var, 0);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 12.0f));
                pw8.m8565b(ec4.m2880a((dl8) tj8.f34099M.getValue(), new Object[0], k93Var), null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 6.0f));
                long j4 = vp0Var3.f37400h;
                a04 a04Var = a04.f11k;
                List listM7664z0 = nl8.m7664z0(nl8.m7634G0(C0958zt.m13112r(j4).toString(), 'T'), new char[]{'-'});
                if (listM7664z0.size() == 3) {
                    str3 = listM7664z0.get(2) + "." + listM7664z0.get(1) + "." + nl8.m7638K0((String) listM7664z0.get(0));
                } else {
                    str3 = "—";
                }
                pw8.m8565b(str3, null, j3, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                k93Var2.m6090p(true);
                if (str2 == null) {
                    k93Var2.m6065c0(505489073);
                    k93Var2.m6090p(false);
                } else {
                    tc5.m10179v(k93Var2, 505489074, lb5Var, 12.0f, k93Var2);
                    pw8.m8565b(str2, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, new ir8(3), qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, 24960, 48, 258922);
                    k93Var2 = k93Var;
                    o99.m7873s(w73Var, null, false, null, null, null, a25.f65a, k93Var2, ((i3 >> 12) & 14) | 805306368, 510);
                    k93Var2.m6090p(false);
                }
                k93Var2.m6090p(true);
            } catch (Throwable th) {
                c0624qt.m8931c(iM8932d);
                throw th;
            }
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: bo0
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ho0.m4631d(yp0Var, str, j, str2, w73Var, ob5Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m4632e(final yp0 yp0Var, final String str, w73 w73Var, final w73 w73Var2, final boolean z, final String str2, final w73 w73Var3, final n83 n83Var, final boolean z2, final String str3, final w73 w73Var4, k93 k93Var, int i) {
        vp0 vp0Var = yp0Var.f42175a;
        str.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-2000925979);
        int i2 = i | (k93Var.m6070f(yp0Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6070f(null) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6074h(w73Var2) ? 16384 : 8192) | (k93Var.m6072g(z) ? 131072 : 65536) | (k93Var.m6070f(str2) ? 1048576 : 524288) | (k93Var.m6074h(w73Var3) ? 8388608 : 4194304) | (k93Var.m6074h(n83Var) ? 67108864 : 33554432) | (k93Var.m6072g(z2) ? 536870912 : 268435456);
        if (k93Var.m6053T(i2 & 1, ((306783379 & i2) == 306783378 && (((k93Var.m6070f(str3) ? (char) 4 : (char) 2) | (k93Var.m6074h(w73Var4) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            boolean zM6070f = k93Var.m6070f(vp0Var.f37393a);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            boolean zM6070f2 = k93Var.m6070f(vp0Var.f37393a);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj) {
                objM6051Q2 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q2);
            }
            ef5 ef5Var2 = (ef5) objM6051Q2;
            ef5 ef5VarM4851u = i15.m4851u(w73Var, k93Var);
            ef5 ef5VarM4851u2 = i15.m4851u(w73Var4, k93Var);
            boolean zM6070f3 = k93Var.m6070f(ef5Var2) | k93Var.m6070f(ef5VarM4851u2) | k93Var.m6070f(ef5Var) | k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q3 == obj) {
                objM6051Q3 = new kk0(ef5Var2, ef5VarM4851u2, ef5Var, ef5VarM4851u, (byte) 1);
                k93Var.m6083l0(objM6051Q3);
            }
            w73 w73Var5 = (w73) objM6051Q3;
            boolean zM6070f4 = k93Var.m6070f(ef5Var2) | k93Var.m6070f(ef5Var);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q4 == obj) {
                objM6051Q4 = new p50(ef5Var2, ef5Var, (byte) 3);
                k93Var.m6083l0(objM6051Q4);
            }
            final y73 y73Var = (y73) objM6051Q4;
            zu0.m13142c(vp0Var.f37393a, w73Var5, ((io0) ef5Var.getValue()) != null, null, e72.m2831y(-2024529933, new q83() { // from class: do0
                @Override // p000.q83
                /* JADX INFO: renamed from: s */
                public final Object mo1172s(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Serializable serializable) {
                    int i3;
                    w73 w73Var6;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    y73 y73Var2 = (y73) obj3;
                    jg8 jg8Var = (jg8) obj4;
                    ob5 ob5Var = (ob5) obj5;
                    k93 k93Var2 = (k93) obj6;
                    int iIntValue = ((Integer) serializable).intValue();
                    y73Var2.getClass();
                    jg8Var.getClass();
                    ob5Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        i3 = (k93Var2.m6072g(zBooleanValue) ? 4 : 2) | iIntValue;
                    } else {
                        i3 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i3 |= k93Var2.m6074h(y73Var2) ? 32 : 16;
                    }
                    if ((iIntValue & 384) == 0) {
                        i3 |= k93Var2.m6070f(jg8Var) ? 256 : 128;
                    }
                    if ((iIntValue & 3072) == 0) {
                        i3 |= k93Var2.m6070f(ob5Var) ? 2048 : 1024;
                    }
                    if (k93Var2.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
                        w73 w73Var7 = w73Var4;
                        y73 y73Var3 = y73Var;
                        C0769up c0769up = ti1.f33974a;
                        if (w73Var7 == null) {
                            k93Var2.m6065c0(1455017365);
                            k93Var2.m6090p(false);
                            w73Var6 = null;
                        } else {
                            k93Var2.m6065c0(1455017366);
                            boolean zM6070f5 = k93Var2.m6070f(y73Var3);
                            Object objM6051Q5 = k93Var2.m6051Q();
                            if (zM6070f5 || objM6051Q5 == c0769up) {
                                objM6051Q5 = new C0313id(y73Var3, (byte) 9);
                                k93Var2.m6083l0(objM6051Q5);
                            }
                            w73Var6 = (w73) objM6051Q5;
                            k93Var2.m6090p(false);
                        }
                        w73 w73Var8 = w73Var6;
                        boolean zM6070f6 = k93Var2.m6070f(y73Var3);
                        Object objM6051Q6 = k93Var2.m6051Q();
                        if (zM6070f6 || objM6051Q6 == c0769up) {
                            objM6051Q6 = new C0313id(y73Var3, (byte) 10);
                            k93Var2.m6083l0(objM6051Q6);
                        }
                        w73 w73Var9 = (w73) objM6051Q6;
                        int i4 = i3 << 3;
                        ho0.m4630c(yp0Var, str, w73Var9, w73Var2, z, str2, w73Var3, n83Var, z2, ob5Var, zBooleanValue, y73Var2, false, jg8Var, str3, w73Var8, k93Var2, 0, ((i3 >> 9) & 14) | (i4 & 112) | (i4 & 896) | ((i3 << 6) & 57344));
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 24576, 8);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new mk0(yp0Var, str, w73Var, w73Var2, z, str2, w73Var3, n83Var, z2, str3, w73Var4, i);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final String m4633f(mu0 mu0Var, String str) {
        String str2;
        mu0Var.getClass();
        String str3 = mu0Var.f22773a;
        String str4 = mu0Var.f22775c;
        String str5 = mu0Var.f22774b;
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strM7634G0 = nl8.m7634G0(lowerCase, '-');
        if (strM7634G0.equals("uk")) {
            str2 = str5;
        } else {
            str2 = strM7634G0.equals("en") ? str4 : str3;
        }
        if (!nl8.m7654p0(str2)) {
            return str2;
        }
        if (nl8.m7654p0(str3)) {
            return nl8.m7654p0(str5) ? str4 : str5;
        }
        return str3;
    }

    /* JADX INFO: renamed from: g */
    public static String m4634g(mu0 mu0Var) {
        return m4633f(mu0Var, i46.f13744a.m7926y().m1318a().f1636a.getLanguage());
    }
}
