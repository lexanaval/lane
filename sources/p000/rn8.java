package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rn8 {

    /* JADX INFO: renamed from: a */
    public static final long f30836a = jo7.m5801h(4279374354L);

    /* JADX INFO: renamed from: b */
    public static final long f30837b = jo7.m5801h(4279900698L);

    /* JADX INFO: renamed from: c */
    public static final long f30838c;

    /* JADX INFO: renamed from: d */
    public static final mt7 f30839d;

    /* JADX INFO: renamed from: e */
    public static final List f30840e;

    /* JADX INFO: renamed from: f */
    public static final List f30841f;

    static {
        long jM5801h = jo7.m5801h(4294958679L);
        f30838c = jM5801h;
        f30839d = ot7.m8136b(26.0f);
        f30840e = zl5.m13005E(qz6.f29609l, qz6.f29608k, qz6.f29607j);
        f30841f = zl5.m13004D(new pe8(jM5801h, 4532422666451995853L, 1.08f, 0.42f, 0.13f));
    }

    /* JADX INFO: renamed from: a */
    public static final void m9360a(sn8 sn8Var, w73 w73Var, w73 w73Var2, k93 k93Var, int i) {
        int i2;
        w73Var.getClass();
        k93Var.m6067d0(-1960340202);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(sn8Var) : k93Var.m6074h(sn8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            m9364e(ec4.m2880a((dl8) gj8.f11256c.getValue(), new Object[0], k93Var), w73Var, sn8Var.f32619n, ec4.m2880a((dl8) gj8.f11258d.getValue(), new Object[0], k93Var), ec4.m2880a((dl8) gj8.f11262f.getValue(), new Object[0], k93Var), true, w73Var2, e72.m2831y(-1616013948, new on8(sn8Var, (byte) 1), k93Var), k93Var, (i2 & 112) | 12779520 | ((i2 << 12) & 3670016));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new k19(sn8Var, w73Var, w73Var2, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9361b(sn8 sn8Var, w73 w73Var, w73 w73Var2, y73 y73Var, k93 k93Var, int i) {
        Object obj;
        w73Var.getClass();
        w73Var2.getClass();
        y73Var.getClass();
        k93Var.m6067d0(1886788077);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? k93Var.m6070f(sn8Var) : k93Var.m6074h(sn8Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            obj = w73Var2;
            i2 |= k93Var.m6074h(obj) ? 256 : 128;
        } else {
            obj = w73Var2;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 2048 : 1024;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : f30840e) {
                qz6 qz6Var = (qz6) obj2;
                if (sn8Var.f32617l.contains(qz6Var) && qz6Var != sn8Var.f32608c && qz6Var.m9040a(sn8Var.f32609d)) {
                    arrayList.add(obj2);
                }
            }
            Object[] objArr = new Object[0];
            Object objM6051Q = k93Var.m6051Q();
            Object obj3 = ti1.f33974a;
            if (objM6051Q == obj3) {
                objM6051Q = new sk8((byte) 11);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q, k93Var, 48);
            boolean zM6074h = k93Var.m6074h(arrayList) | k93Var.m6070f(ef5Var);
            Object objM6051Q2 = k93Var.m6051Q();
            qz6 qz6Var2 = null;
            if (zM6074h || objM6051Q2 == obj3) {
                objM6051Q2 = new yk6(arrayList, ef5Var, null, (byte) 11);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, arrayList);
            qz6 qz6Var3 = (qz6) ef5Var.getValue();
            if (qz6Var3 != null && arrayList.contains(qz6Var3)) {
                qz6Var2 = qz6Var3;
            }
            String strM2880a = ec4.m2880a((dl8) oj8.f25597B.getValue(), new Object[0], k93Var);
            boolean z = sn8Var.f32612g;
            String strM2880a2 = ec4.m2880a((dl8) oj8.f25687x0.getValue(), new Object[0], k93Var);
            boolean z2 = (qz6Var2 == null || sn8Var.f32610e) ? false : true;
            String strM2880a3 = ec4.m2880a((dl8) kk8.f18136F.getValue(), new Object[0], k93Var);
            boolean zM6066d = k93Var.m6066d(qz6Var2 == null ? -1 : qz6Var2.ordinal()) | ((i3 & 7168) == 2048);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6066d || objM6051Q3 == obj3) {
                objM6051Q3 = new xy6(qz6Var2, y73Var);
                k93Var.m6083l0(objM6051Q3);
            }
            m9364e(strM2880a, w73Var, z, strM2880a2, strM2880a3, z2, (w73) objM6051Q3, e72.m2831y(264300763, new C0747u3(sn8Var, obj, arrayList, qz6Var2, ef5Var, (byte) 11), k93Var), k93Var, (i3 & 112) | 12582912);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf((Object) sn8Var, w73Var, w73Var2, (i83) y73Var, i, (byte) 19);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9362c(int i, int i2, k93 k93Var, ob5 ob5Var) {
        int i3;
        k93Var.m6067d0(848654429);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(ob5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                ob5Var = lb5.f19503i;
            }
            qz0.m9034a(C0863x8.m11969p(ob8.m7964h(ob8.m7962f(ob5Var, 1.0f), 0.5f), bc1.m1005c(0.08f, bc1.f2451e), e65.f7205r), k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new xs3(i, i2, ob5Var);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m9363d(int i, int i2, w73 w73Var, k93 k93Var, String str) {
        w73 w73Var2;
        int i3;
        w73 w73Var3;
        k93 k93Var2 = k93Var;
        str.getClass();
        k93Var2.m6067d0(565571201);
        int i4 = i | (k93Var.m6070f(str) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            w73Var2 = w73Var;
        } else {
            w73Var2 = w73Var;
            i3 = i4 | (k93Var2.m6074h(w73Var2) ? 32 : 16);
        }
        int i6 = i3;
        if (k93Var2.m6053T(i6 & 1, (i6 & 19) != 18)) {
            w73 w73Var4 = i5 != 0 ? null : w73Var2;
            ob5 ob5VarM7962f = ob8.m7962f(lb5.f19503i, 1.0f);
            Object objM6051Q = k93Var2.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new a78((byte) 10);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7962f, false, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            pw8.m8565b(str, null, kn8.f18324a, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(19), 0, false, 0, 0, null, null, k93Var, (i6 & 14) | 24576, 48, 259946);
            k93Var2 = k93Var;
            if (w73Var4 != null) {
                k93Var2.m6065c0(-480613245);
                w73Var3 = w73Var4;
                o99.m7873s(w73Var3, null, false, null, null, null, l14.f18922r, k93Var2, ((i6 >> 3) & 14) | 805306368, 510);
                k93Var2.m6090p(false);
            } else {
                w73Var3 = w73Var4;
                k93Var2.m6065c0(-2013943413);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            w73Var2 = w73Var3;
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new g30(str, w73Var2, i, i2, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m9364e(String str, w73 w73Var, boolean z, String str2, String str3, boolean z2, w73 w73Var2, bh1 bh1Var, k93 k93Var, int i) {
        int i2;
        String str4;
        String str5;
        w73 w73Var3;
        bh1 bh1Var2;
        k93Var.m6067d0(1711110195);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            str4 = str2;
            i2 |= k93Var.m6070f(str4) ? 2048 : 1024;
        } else {
            str4 = str2;
        }
        if ((i & 24576) == 0) {
            str5 = str3;
            i2 |= k93Var.m6070f(str5) ? 16384 : 8192;
        } else {
            str5 = str3;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var.m6072g(z2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            w73Var3 = w73Var2;
            i2 |= k93Var.m6074h(w73Var3) ? 1048576 : 524288;
        } else {
            w73Var3 = w73Var2;
        }
        if ((12582912 & i) == 0) {
            bh1Var2 = bh1Var;
            i2 |= k93Var.m6074h(bh1Var2) ? 8388608 : 4194304;
        } else {
            bh1Var2 = bh1Var;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (4793491 & i3) != 4793490)) {
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            boolean z3 = (i3 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z3 || objM6051Q == c0769up) {
                objM6051Q = new s87(str, (byte) 9);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(lb5.f19503i, false, (y73) objM6051Q);
            mt7 mt7VarM8137c = ot7.m8137c(34.0f, 34.0f, 12);
            long j = bc1.f2451e;
            long jM1005c = bc1.m1005c(0.5f, bc1.f2448b);
            boolean z4 = (i3 & 896) == 256;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z4 || objM6051Q2 == c0769up) {
                objM6051Q2 = new yp1((byte) 3, z);
                k93Var.m6083l0(objM6051Q2);
            }
            long j2 = f30836a;
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, ob5VarM2744b, (w73) objM6051Q2, 0.0f, false, mt7VarM8137c, j2, j, jM1005c, l14.f18920p, new me8((byte) 2), null, e72.m2831y(328704327, new k20(z, str5, str4, w73Var3, z2, str, bh1Var2), k93Var), k93Var, ((i3 >> 3) & 14) | 905969664, 197040, 17504);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new jx6(str, w73Var, z, str2, str3, z2, w73Var2, bh1Var, i);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m9365f(qz6 qz6Var, final rz6 rz6Var, final boolean z, final boolean z2, final boolean z3, final w73 w73Var, k93 k93Var, final int i) {
        long jM5801h;
        String strM2880a;
        boolean z4;
        final qz6 qz6Var2 = qz6Var;
        final rz6 rz6Var2 = rz6Var;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-2122785742);
        int i2 = i | (k93Var2.m6066d(qz6Var2.ordinal()) ? 4 : 2) | (k93Var2.m6070f(rz6Var2) ? 32 : 16) | (k93Var2.m6072g(z) ? 256 : 128) | (k93Var2.m6072g(z2) ? 2048 : 1024) | (k93Var2.m6072g(z3) ? 16384 : 8192) | (k93Var2.m6074h(w73Var) ? 131072 : 65536);
        if (k93Var2.m6053T(i2 & 1, (74899 & i2) != 74898)) {
            boolean z5 = qz6Var2 == qz6.f29609l;
            if (z) {
                jM5801h = jo7.m5801h(4285098345L);
            } else {
                jM5801h = z5 ? f30838c : bc1.f2451e;
            }
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM8834C = qp4.m8834C(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 88.0f, 0.0f, 2), 0.985f, z3, null, new tr7(3), w73Var, 4);
            boolean z6 = (i2 & 7168) == 2048;
            Object objM6051Q = k93Var2.m6051Q();
            if (z6 || objM6051Q == ti1.f33974a) {
                objM6051Q = new uz6((byte) 6, z2);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7530Q = ni0.m7530Q(e38.m2744b(ob5VarM8834C, true, (y73) objM6051Q), 14.0f, 16.0f);
            final long j = jM5801h;
            lx0 lx0Var = fv7.f10115t;
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z7 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z7) {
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
            if (1.1f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            if4 if4Var = new if4(1.1f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.1f, true);
            C0890xz c0890xz = r00.f29642c;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, fv7.f10117v, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, if4Var);
            k93Var2.m6071f0();
            final boolean z8 = z5;
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
            qz6Var2 = qz6Var;
            rz6Var2 = rz6Var;
            hz0.m4759Q(null, new C0964zz(5.0f, true, new fr2((byte) 3)), null, lx0Var, 0, 0, e72.m2831y(-1943662829, new n83() { // from class: pn8
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj, Object obj2, Object obj3) {
                    String strM2880a2;
                    q03 q03VarM1997D;
                    k93 k93Var3 = (k93) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((wy2) obj).getClass();
                    if (k93Var3.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        int iOrdinal = qz6Var2.ordinal();
                        if (iOrdinal == 0) {
                            k93Var3.m6065c0(450802303);
                            strM2880a2 = ec4.m2880a((dl8) bk8.f2880o0.getValue(), new Object[0], k93Var3);
                            k93Var3.m6090p(false);
                        } else if (iOrdinal == 1) {
                            k93Var3.m6065c0(450799425);
                            strM2880a2 = ec4.m2880a((dl8) bk8.f2878n0.getValue(), new Object[0], k93Var3);
                            k93Var3.m6090p(false);
                        } else {
                            if (iOrdinal != 2) {
                                throw tc5.m10163f(450796090, k93Var3, false);
                            }
                            k93Var3.m6065c0(2115041036);
                            k93Var3.m6090p(false);
                            strM2880a2 = "Lifetime";
                        }
                        if (z8) {
                            k93Var3.m6065c0(450805831);
                            q03VarM1997D = cp4.m1996C(k93Var3);
                        } else {
                            k93Var3.m6065c0(450806658);
                            q03VarM1997D = cp4.m1997D(k93Var3);
                        }
                        k93Var3.m6090p(false);
                        pw8.m8565b(strM2880a2, null, j, qu4.m8959o(14), null, null, q03VarM1997D, 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var3, 24576, 48, 259946);
                        k93 k93Var4 = k93Var3;
                        if (z) {
                            k93Var4.m6065c0(1090569295);
                            k93Var4.m6090p(false);
                        } else {
                            k93Var4.m6065c0(450811390);
                            rz6 rz6Var3 = rz6Var;
                            Integer num = rz6Var3 != null ? rz6Var3.f31357f : null;
                            if (num == null) {
                                k93Var4.m6065c0(1090251203);
                                k93Var4.m6090p(false);
                            } else {
                                k93Var4.m6065c0(1090251204);
                                pw8.m8565b(tc5.m10168k(num.intValue(), "-", "%"), ni0.m7530Q(C0863x8.m11969p(lb5.f19503i, jo7.m5801h(4280953386L), ot7.f26218a), 6.0f, 3.0f), kn8.f18324a, qu4.m8959o(10), null, null, cp4.m1997D(k93Var4), 0L, null, null, qu4.m8959o(14), 0, false, 0, 0, null, null, k93Var4, 24576, 48, 259944);
                                k93Var4 = k93Var4;
                                k93Var4.m6090p(false);
                            }
                            k93Var4.m6090p(false);
                        }
                    } else {
                        k93Var3.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var2), k93Var2, 1575984, 53);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 6.0f));
            if (z) {
                k93Var2.m6065c0(-1647460994);
                strM2880a = ec4.m2880a((dl8) tj8.f34093J.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else if (z8) {
                k93Var2.m6065c0(-1647458837);
                strM2880a = ec4.m2880a((dl8) bk8.f2898x0.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else if (qz6Var2 == qz6.f29608k) {
                k93Var2.m6065c0(-1647455708);
                strM2880a = ec4.m2880a((dl8) oj8.f25654h.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-1647453493);
                strM2880a = ec4.m2880a((dl8) gk8.f11375T.getValue(), new Object[0], k93Var2);
                k93Var2.m6090p(false);
            }
            pw8.m8565b(strM2880a, null, z ? j : kn8.f18324a, qu4.m8958n(10.5d), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(15), 0, false, 0, 0, null, null, k93Var, 24576, 48, 259946);
            ov6.m8195w(k93Var, true, lb5Var, 8.0f, k93Var);
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            if4 if4Var2 = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            kx0 kx0Var = fv7.f10119x;
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var, 48);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, if4Var2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            if (rz6Var2 == null) {
                k93Var.m6065c0(54448931);
                pw8.m8565b(ec4.m2880a((dl8) gj8.f11266h.getValue(), new Object[0], k93Var), null, kn8.f18324a, qu4.m8959o(11), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(6), qu4.m8959o(16), 0, false, 0, 0, null, null, k93Var, 24576, 48, 258922);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                k93Var.m6065c0(54698884);
                C0624qt c0624qt = new C0624qt();
                String str = rz6Var2.f31353b;
                if (str == null) {
                    str = rz6Var2.f31352a;
                }
                c0624qt.m8930b(str);
                if (!z8) {
                    int iM8932d = c0624qt.m8932d(new ff8(z ? j : kn8.f18324a, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                    try {
                        c0624qt.m8930b(" " + rz6Var2.f31354c);
                        c0624qt.m8931c(iM8932d);
                    } catch (Throwable th) {
                        c0624qt.m8931c(iM8932d);
                        throw th;
                    }
                }
                pw8.m8566c(c0624qt.m8933e(), null, z ? j : bc1.f2451e, qu4.m8959o(14), null, cp4.m1997D(k93Var), 0L, new ir8(6), qu4.m8959o(20), 0, false, 0, 0, null, null, null, k93Var, 24576, 48, 521066);
                k93Var2 = k93Var;
                if (z8) {
                    tc5.m10179v(k93Var2, 55194450, lb5Var, 5.0f, k93Var2);
                    pw8.m8565b(rz6Var2.f31354c, null, kn8.f18324a, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(17), 0, false, 0, 0, null, null, k93Var, 24576, 48, 259946);
                    k93Var2 = k93Var;
                    z4 = false;
                    k93Var2.m6090p(false);
                } else {
                    z4 = false;
                    k93Var2.m6065c0(55477821);
                    String str2 = rz6Var2.f31355d;
                    if (str2 == null) {
                        k93Var2.m6065c0(55477820);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(55477821);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 5.0f));
                        hz0.m4759Q(null, new C0964zz(5.0f, true, new C0161e9(kx0Var, (byte) 2)), null, null, 0, 0, e72.m2831y(-949283940, new wy6(str2, rz6Var2, (byte) 2), k93Var2), k93Var2, 1572912, 61);
                        z4 = false;
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(z4);
                }
                k93Var2.m6090p(z4);
            }
            k93Var2.m6090p(true);
            if (z) {
                k93Var2.m6065c0(215017844);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(214763179);
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 12.0f));
                lq3.m6935a(z2 ? ni0.m7518E() : qu4.m8957m(), null, ob8.m7970n(lb5Var, 20.0f), z2 ? bc1.f2451e : jo7.m5801h(4284900966L), k93Var, 432, 0);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(rz6Var2, z, z2, z3, w73Var, i) { // from class: qn8

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ rz6 f29095j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f29096k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ boolean f29097l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ boolean f29098m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ w73 f29099n;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(1);
                    rn8.m9365f(this.f29094i, this.f29095j, this.f29096k, this.f29097l, this.f29098m, this.f29099n, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:40:0x011c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0120  */
    /* JADX WARN: Code duplicated, block: B:44:0x017a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0189  */
    /* JADX WARN: Code duplicated, block: B:48:0x019a  */
    /* JADX WARN: Code duplicated, block: B:50:0x019d  */
    /* JADX WARN: Code duplicated, block: B:52:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:60:0x0225  */
    /* JADX WARN: Code duplicated, block: B:62:0x0280  */
    /* JADX WARN: Code duplicated, block: B:64:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [k93] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v8, types: [k93] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, k93] */
    /* JADX WARN: Type inference failed for: r12v2, types: [n83] */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2, types: [n83] */
    /* JADX INFO: renamed from: g */
    public static final void m9366g(qz6 qz6Var, boolean z, n83 n83Var, k93 k93Var, int i, int i2) {
        Object obj;
        boolean z2;
        ?? r3;
        ?? r0;
        hj7 hj7VarM6095u;
        Object obj2;
        lb5 lb5Var;
        boolean z3;
        dc4 dc4Var;
        k93 k93Var2;
        int iOrdinal;
        String strM2880a;
        lb5 lb5Var2;
        int i3;
        ?? r1;
        ?? r2;
        k93 k93Var3 = k93Var;
        k93Var3.m6067d0(-849604092);
        int i4 = (k93Var3.m6066d(qz6Var == null ? -1 : qz6Var.ordinal()) ? 4 : 2) | i;
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                obj = n83Var;
                i4 |= k93Var3.m6074h(obj) ? 256 : 128;
            }
            if ((i4 & 147) != 146) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (k93Var3.m6053T(i4 & 1, z2)) {
                if (i5 != 0) {
                    obj2 = l14.f18921q;
                } else {
                    obj2 = obj;
                }
                mt7 mt7VarM8136b = ot7.m8136b(34.0f);
                lb5Var = lb5.f19503i;
                ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7962f(lb5Var, 1.0f), f30837b, mt7VarM8136b);
                int i6 = i4;
                long j = bc1.f2451e;
                ob5 ob5VarM7530Q = ni0.m7530Q(kg3.m6292o(ob5VarM11969p, 0.5f, bc1.m1005c(0.03f, j), mt7VarM8136b), 19.0f, 24.0f);
                C0890xz c0890xz = r00.f29642c;
                kx0 kx0Var = fv7.f10117v;
                xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var3, 0);
                int iHashCode = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l = k93Var3.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM7530Q);
                ni1.f23866d.getClass();
                k93Var3.m6071f0();
                z3 = k93Var3.f17469S;
                dc4Var = te4.f33812a0;
                if (z3) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                qh1 qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a);
                qh1 qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l);
                Integer numValueOf = Integer.valueOf(iHashCode);
                qh1 qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var3, numValueOf);
                tt4.m10369D(k93Var3);
                qh1 qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P);
                ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var3, 48);
                int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l2 = k93Var3.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM7962f);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var3, cu7VarM628a);
                tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
                if4 if4VarM10164g = tc5.m10164g(k93Var3, ob5VarM11941P2, qh1Var4, 1.0f, true);
                xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var3, 0);
                int iHashCode3 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l3 = k93Var3.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, if4VarM10164g);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a2);
                tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var3, qh1Var3, k93Var3);
                tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P3);
                ?? r12 = obj2;
                pw8.m8565b("Lane Premium", null, j, qu4.m8959o(15), null, p13.f26602n, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 1597830, 48, 259882);
                k93Var2 = k93Var;
                if (qz6Var == null) {
                    k93Var2.m6065c0(2110573210);
                    i3 = 0;
                    k93Var2.m6090p(false);
                    lb5Var2 = lb5Var;
                    r1 = k93Var2;
                } else {
                    tc5.m10179v(k93Var2, 2110573211, lb5Var, 8.0f, k93Var2);
                    iOrdinal = qz6Var.ordinal();
                    if (iOrdinal != 0) {
                        k93Var2.m6065c0(913122116);
                        strM2880a = ec4.m2880a((dl8) gk8.f11373S.getValue(), new Object[0], k93Var2);
                        k93Var2.m6090p(false);
                    } else if (iOrdinal != 1) {
                        k93Var2.m6065c0(913124995);
                        strM2880a = ec4.m2880a((dl8) cj8.f4435M.getValue(), new Object[0], k93Var2);
                        k93Var2.m6090p(false);
                    } else {
                        if (iOrdinal == 2) {
                            throw tc5.m10163f(913120457, k93Var2, false);
                        }
                        k93Var2.m6065c0(-732592506);
                        k93Var2.m6090p(false);
                        strM2880a = "Lifetime";
                    }
                    lb5Var2 = lb5Var;
                    pw8.m8565b(strM2880a, null, kn8.f18324a, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24576, 48, 259946);
                    k93 k93Var4 = k93Var;
                    i3 = 0;
                    k93Var4.m6090p(false);
                    r1 = k93Var4;
                }
                r1.m6090p(true);
                if (z) {
                    r1.m6065c0(-532410839);
                    pw8.m8565b(ec4.m2880a((dl8) cj8.f4478k.getValue(), new Object[i3], r1), ni0.m7533T(lb5Var2, 10.0f, 0.0f, 0.0f, 0.0f, 14), kn8.f18326c, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, 24624, 48, 259944);
                    k93 k93Var5 = k93Var;
                    k93Var5.m6090p(false);
                    r2 = k93Var5;
                } else {
                    r1.m6065c0(-532211912);
                    r1.m6090p(i3);
                    r2 = r1;
                }
                r2.m6090p(true);
                r12.mo25g(yc1.f41668a, r2, Integer.valueOf(6 | ((i6 >> 3) & 112)));
                r2.m6090p(true);
                r3 = r12;
                r0 = r2;
            } else {
                k93Var3.m6056W();
                r3 = obj;
                r0 = k93Var3;
            }
            hj7VarM6095u = r0.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new h47(qz6Var, z, r3, i, i2, (byte) 1);
            }
        }
        i4 |= 384;
        obj = n83Var;
        if ((i4 & 147) != 146) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (k93Var3.m6053T(i4 & 1, z2)) {
            if (i5 != 0) {
                obj2 = l14.f18921q;
            } else {
                obj2 = obj;
            }
            mt7 mt7VarM8136b2 = ot7.m8136b(34.0f);
            lb5Var = lb5.f19503i;
            ob5 ob5VarM11969p2 = C0863x8.m11969p(ob8.m7962f(lb5Var, 1.0f), f30837b, mt7VarM8136b2);
            int i7 = i4;
            long j2 = bc1.f2451e;
            ob5 ob5VarM7530Q2 = ni0.m7530Q(kg3.m6292o(ob5VarM11969p2, 0.5f, bc1.m1005c(0.03f, j2), mt7VarM8136b2), 19.0f, 24.0f);
            C0890xz c0890xz2 = r00.f29642c;
            kx0 kx0Var2 = fv7.f10117v;
            xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz2, kx0Var2, k93Var3, 0);
            int iHashCode4 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l4 = k93Var3.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, ob5VarM7530Q2);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            z3 = k93Var3.f17469S;
            dc4Var = te4.f33812a0;
            if (z3) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            qh1 qh1Var5 = fv7.f10075F;
            tt4.m10372G(qh1Var5, k93Var3, xc1VarM11457a3);
            qh1 qh1Var6 = fv7.f10074E;
            tt4.m10372G(qh1Var6, k93Var3, n16VarM6082l4);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            qh1 qh1Var7 = fv7.f10076G;
            tt4.m10372G(qh1Var7, k93Var3, numValueOf2);
            tt4.m10369D(k93Var3);
            qh1 qh1Var8 = fv7.f10073D;
            tt4.m10372G(qh1Var8, k93Var3, ob5VarM11941P4);
            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var3, 48);
            int iHashCode5 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l5 = k93Var3.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var3, ob5VarM7962f2);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var3, cu7VarM628a2);
            tt4.m10372G(qh1Var6, k93Var3, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var3, qh1Var7, k93Var3);
            if4 if4VarM10164g2 = tc5.m10164g(k93Var3, ob5VarM11941P5, qh1Var8, 1.0f, true);
            xc1 xc1VarM11457a4 = wc1.m11457a(c0890xz2, kx0Var2, k93Var3, 0);
            int iHashCode6 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l6 = k93Var3.m6082l();
            ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var3, if4VarM10164g2);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var3, xc1VarM11457a4);
            tt4.m10372G(qh1Var6, k93Var3, n16VarM6082l6);
            ml1.m7232t(iHashCode6, k93Var3, qh1Var7, k93Var3);
            tt4.m10372G(qh1Var8, k93Var3, ob5VarM11941P6);
            ?? r13 = obj2;
            pw8.m8565b("Lane Premium", null, j2, qu4.m8959o(15), null, p13.f26602n, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 1597830, 48, 259882);
            k93Var2 = k93Var;
            if (qz6Var == null) {
                k93Var2.m6065c0(2110573210);
                i3 = 0;
                k93Var2.m6090p(false);
                lb5Var2 = lb5Var;
                r1 = k93Var2;
            } else {
                tc5.m10179v(k93Var2, 2110573211, lb5Var, 8.0f, k93Var2);
                iOrdinal = qz6Var.ordinal();
                if (iOrdinal != 0) {
                    k93Var2.m6065c0(913122116);
                    strM2880a = ec4.m2880a((dl8) gk8.f11373S.getValue(), new Object[0], k93Var2);
                    k93Var2.m6090p(false);
                } else if (iOrdinal != 1) {
                    k93Var2.m6065c0(913124995);
                    strM2880a = ec4.m2880a((dl8) cj8.f4435M.getValue(), new Object[0], k93Var2);
                    k93Var2.m6090p(false);
                } else {
                    if (iOrdinal == 2) {
                        throw tc5.m10163f(913120457, k93Var2, false);
                    }
                    k93Var2.m6065c0(-732592506);
                    k93Var2.m6090p(false);
                    strM2880a = "Lifetime";
                }
                lb5Var2 = lb5Var;
                pw8.m8565b(strM2880a, null, kn8.f18324a, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24576, 48, 259946);
                k93 k93Var6 = k93Var;
                i3 = 0;
                k93Var6.m6090p(false);
                r1 = k93Var6;
            }
            r1.m6090p(true);
            if (z) {
                r1.m6065c0(-532410839);
                pw8.m8565b(ec4.m2880a((dl8) cj8.f4478k.getValue(), new Object[i3], r1), ni0.m7533T(lb5Var2, 10.0f, 0.0f, 0.0f, 0.0f, 14), kn8.f18326c, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, 24624, 48, 259944);
                k93 k93Var7 = k93Var;
                k93Var7.m6090p(false);
                r2 = k93Var7;
            } else {
                r1.m6065c0(-532211912);
                r1.m6090p(i3);
                r2 = r1;
            }
            r2.m6090p(true);
            r13.mo25g(yc1.f41668a, r2, Integer.valueOf(6 | ((i7 >> 3) & 112)));
            r2.m6090p(true);
            r3 = r13;
            r0 = r2;
        } else {
            k93Var3.m6056W();
            r3 = obj;
            r0 = k93Var3;
        }
        hj7VarM6095u = r0.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new h47(qz6Var, z, r3, i, i2, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m9367h(sn8 sn8Var, w73 w73Var, boolean z, k93 k93Var, int i) {
        k93Var.m6067d0(-1431872180);
        int i2 = (k93Var.m6070f(sn8Var) ? 4 : 2) | i | (k93Var.m6074h(w73Var) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128);
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            String str = sn8Var.f32613h;
            String str2 = sn8Var.f32611f;
            if (str == null) {
                str = str2;
            }
            lb5 lb5Var = lb5.f19503i;
            if (str != null) {
                tc5.m10179v(k93Var, 711270281, lb5Var, 12.0f, k93Var);
                m9363d(0, 0, str2 != null ? w73Var : null, k93Var, str);
                k93Var.m6090p(false);
            } else if (sn8Var.f32610e) {
                tc5.m10179v(k93Var, 711443788, lb5Var, 18.0f, k93Var);
                m15.m7051l(ec4.m2880a((dl8) gk8.f11390d.getValue(), new Object[0], k93Var), ob8.m7962f(lb5Var, 1.0f), k93Var, 48);
                k93Var.m6090p(false);
            } else if (z) {
                tc5.m10179v(k93Var, 711634562, lb5Var, 12.0f, k93Var);
                m9363d(i2 & 112, 0, w73Var, k93Var, ec4.m2880a((dl8) gk8.f11360L0.getValue(), new Object[0], k93Var));
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(711782742);
                k93Var.m6090p(false);
            }
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0827w9(sn8Var, w73Var, z, i, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x0124  */
    /* JADX WARN: Code duplicated, block: B:74:0x012a  */
    /* JADX WARN: Code duplicated, block: B:77:0x014a  */
    /* JADX WARN: Code duplicated, block: B:78:0x017b  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public static final void m9368i(final String str, final w73 w73Var, boolean z, boolean z2, long j, float f, k93 k93Var, final int i, final int i2) {
        boolean z3;
        int i3;
        boolean z4;
        int i4;
        long j2;
        int i5;
        float f2;
        int i6;
        int i7;
        boolean z5;
        final boolean z6;
        final boolean z7;
        final long j3;
        final float f3;
        hj7 hj7VarM6095u;
        boolean z8;
        boolean z9;
        long j4;
        float f4;
        lb5 lb5Var;
        float f5;
        float f6;
        long j5;
        k93 k93Var2 = k93Var;
        str.getClass();
        w73Var.getClass();
        k93Var2.m6067d0(53675001);
        int i8 = (k93Var2.m6070f(str) ? 4 : 2) | i | (k93Var2.m6074h(w73Var) ? 32 : 16);
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 = i8 | 384;
            z3 = z;
        } else {
            z3 = z;
            i3 = i8 | (k93Var2.m6072g(z3) ? 256 : 128);
        }
        int i10 = i2 & 8;
        if (i10 != 0) {
            i4 = i3 | 3072;
            z4 = z2;
        } else {
            z4 = z2;
            i4 = i3 | (k93Var2.m6072g(z4) ? 2048 : 1024);
        }
        int i11 = i2 & 16;
        if (i11 == 0) {
            if ((i & 24576) == 0) {
                j2 = j;
                i4 |= k93Var2.m6068e(j2) ? 16384 : 8192;
            }
            i5 = i2 & 32;
            if (i5 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    if (k93Var2.m6064c(f2)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i4 |= i6;
                }
                i7 = i4;
                if ((i7 & 74899) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (k93Var2.m6053T(i7 & 1, z5)) {
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i10 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i11 != 0) {
                        j4 = bc1.f2451e;
                    } else {
                        j4 = j2;
                    }
                    if (i5 != 0) {
                        f4 = 56.0f;
                    } else {
                        f4 = f2;
                    }
                    lb5Var = lb5.f19503i;
                    f5 = 1.0f;
                    ob5 ob5VarM2814h = e72.m2814h(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), f4, 0.0f, 2), ot7.f26218a);
                    if (!z8 && !z9) {
                        f5 = 0.37f;
                    }
                    boolean z10 = z8;
                    ob5 ob5VarM7530Q = ni0.m7530Q(qp4.m8834C(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(f5, j4), e65.f7205r), 0.0f, z8, null, new tr7(0), w73Var, 5), 14.0f, 11.0f);
                    cu7 cu7VarM628a = au7.m628a(r00.f29643d, fv7.f10115t, k93Var2, 54);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    if (z9) {
                        k93Var2.m6065c0(1022431617);
                        f6 = f4;
                        j5 = j4;
                        la7.m6675a(ob8.m7970n(lb5Var, 17.0f), bc1.f2448b, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                        xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 8.0f));
                        k93Var2.m6090p(false);
                    } else {
                        f6 = f4;
                        j5 = j4;
                        k93Var2.m6065c0(1022589221);
                        k93Var2.m6090p(false);
                    }
                    pw8.m8565b(str, null, bc1.f2448b, qu4.m8959o(13), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, new ir8(3), qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i7 & 14) | 1597824, 48, 258858);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(true);
                    z7 = z9;
                    z6 = z10;
                    j3 = j5;
                    f3 = f6;
                } else {
                    k93Var2.m6056W();
                    z6 = z3;
                    z7 = z4;
                    j3 = j2;
                    f3 = f2;
                }
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: nn8
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            rn8.m9368i(str, w73Var, z6, z7, j3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }
            i4 |= 196608;
            f2 = f;
            i7 = i4;
            if ((i7 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (k93Var2.m6053T(i7 & 1, z5)) {
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if (i10 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i11 != 0) {
                    j4 = bc1.f2451e;
                } else {
                    j4 = j2;
                }
                if (i5 != 0) {
                    f4 = 56.0f;
                } else {
                    f4 = f2;
                }
                lb5Var = lb5.f19503i;
                f5 = 1.0f;
                ob5 ob5VarM2814h2 = e72.m2814h(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), f4, 0.0f, 2), ot7.f26218a);
                if (!z8) {
                    f5 = 0.37f;
                }
                boolean z11 = z8;
                ob5 ob5VarM7530Q2 = ni0.m7530Q(qp4.m8834C(C0863x8.m11969p(ob5VarM2814h2, bc1.m1005c(f5, j4), e65.f7205r), 0.0f, z8, null, new tr7(0), w73Var, 5), 14.0f, 11.0f);
                cu7 cu7VarM628a2 = au7.m628a(r00.f29643d, fv7.f10115t, k93Var2, 54);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7530Q2);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a2);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l2);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode2));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P2);
                if (z9) {
                    k93Var2.m6065c0(1022431617);
                    f6 = f4;
                    j5 = j4;
                    la7.m6675a(ob8.m7970n(lb5Var, 17.0f), bc1.f2448b, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 8.0f));
                    k93Var2.m6090p(false);
                } else {
                    f6 = f4;
                    j5 = j4;
                    k93Var2.m6065c0(1022589221);
                    k93Var2.m6090p(false);
                }
                pw8.m8565b(str, null, bc1.f2448b, qu4.m8959o(13), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, new ir8(3), qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i7 & 14) | 1597824, 48, 258858);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                z7 = z9;
                z6 = z11;
                j3 = j5;
                f3 = f6;
            } else {
                k93Var2.m6056W();
                z6 = z3;
                z7 = z4;
                j3 = j2;
                f3 = f2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: nn8
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rn8.m9368i(str, w73Var, z6, z7, j3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i4 |= 24576;
        j2 = j;
        i5 = i2 & 32;
        if (i5 != 0) {
            if ((196608 & i) == 0) {
                f2 = f;
                if (k93Var2.m6064c(f2)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i4 |= i6;
            }
            i7 = i4;
            if ((i7 & 74899) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (k93Var2.m6053T(i7 & 1, z5)) {
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if (i10 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i11 != 0) {
                    j4 = bc1.f2451e;
                } else {
                    j4 = j2;
                }
                if (i5 != 0) {
                    f4 = 56.0f;
                } else {
                    f4 = f2;
                }
                lb5Var = lb5.f19503i;
                f5 = 1.0f;
                ob5 ob5VarM2814h3 = e72.m2814h(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), f4, 0.0f, 2), ot7.f26218a);
                if (!z8) {
                    f5 = 0.37f;
                }
                boolean z12 = z8;
                ob5 ob5VarM7530Q3 = ni0.m7530Q(qp4.m8834C(C0863x8.m11969p(ob5VarM2814h3, bc1.m1005c(f5, j4), e65.f7205r), 0.0f, z8, null, new tr7(0), w73Var, 5), 14.0f, 11.0f);
                cu7 cu7VarM628a3 = au7.m628a(r00.f29643d, fv7.f10115t, k93Var2, 54);
                int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l3 = k93Var2.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7530Q3);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(te4.f33812a0);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a3);
                tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l3);
                tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode3));
                tt4.m10369D(k93Var2);
                tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P3);
                if (z9) {
                    k93Var2.m6065c0(1022431617);
                    f6 = f4;
                    j5 = j4;
                    la7.m6675a(ob8.m7970n(lb5Var, 17.0f), bc1.f2448b, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 8.0f));
                    k93Var2.m6090p(false);
                } else {
                    f6 = f4;
                    j5 = j4;
                    k93Var2.m6065c0(1022589221);
                    k93Var2.m6090p(false);
                }
                pw8.m8565b(str, null, bc1.f2448b, qu4.m8959o(13), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, new ir8(3), qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i7 & 14) | 1597824, 48, 258858);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                z7 = z9;
                z6 = z12;
                j3 = j5;
                f3 = f6;
            } else {
                k93Var2.m6056W();
                z6 = z3;
                z7 = z4;
                j3 = j2;
                f3 = f2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: nn8
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        rn8.m9368i(str, w73Var, z6, z7, j3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i4 |= 196608;
        f2 = f;
        i7 = i4;
        if ((i7 & 74899) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (k93Var2.m6053T(i7 & 1, z5)) {
            if (i9 != 0) {
                z8 = true;
            } else {
                z8 = z3;
            }
            if (i10 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            if (i11 != 0) {
                j4 = bc1.f2451e;
            } else {
                j4 = j2;
            }
            if (i5 != 0) {
                f4 = 56.0f;
            } else {
                f4 = f2;
            }
            lb5Var = lb5.f19503i;
            f5 = 1.0f;
            ob5 ob5VarM2814h4 = e72.m2814h(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), f4, 0.0f, 2), ot7.f26218a);
            if (!z8) {
                f5 = 0.37f;
            }
            boolean z13 = z8;
            ob5 ob5VarM7530Q4 = ni0.m7530Q(qp4.m8834C(C0863x8.m11969p(ob5VarM2814h4, bc1.m1005c(f5, j4), e65.f7205r), 0.0f, z8, null, new tr7(0), w73Var, 5), 14.0f, 11.0f);
            cu7 cu7VarM628a4 = au7.m628a(r00.f29643d, fv7.f10115t, k93Var2, 54);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7530Q4);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a4);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l4);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode4));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P4);
            if (z9) {
                k93Var2.m6065c0(1022431617);
                f6 = f4;
                j5 = j4;
                la7.m6675a(ob8.m7970n(lb5Var, 17.0f), bc1.f2448b, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 8.0f));
                k93Var2.m6090p(false);
            } else {
                f6 = f4;
                j5 = j4;
                k93Var2.m6065c0(1022589221);
                k93Var2.m6090p(false);
            }
            pw8.m8565b(str, null, bc1.f2448b, qu4.m8959o(13), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, new ir8(3), qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, (i7 & 14) | 1597824, 48, 258858);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            z7 = z9;
            z6 = z13;
            j3 = j5;
            f3 = f6;
        } else {
            k93Var2.m6056W();
            z6 = z3;
            z7 = z4;
            j3 = j2;
            f3 = f2;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: nn8
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rn8.m9368i(str, w73Var, z6, z7, j3, f3, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m9369j(sn8 sn8Var, qz6 qz6Var, w73 w73Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
        int i2;
        qz6Var.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(1939295417);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(sn8Var) : k93Var.m6074h(sn8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6066d(qz6Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6074h(w73Var3) ? 16384 : 8192;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            rz6 rz6VarM6124M = ka5.m6124M(qz6Var, sn8Var.f32609d);
            String strM2880a = null;
            String str = rz6VarM6124M != null ? rz6VarM6124M.f31352a : null;
            String strM2880a2 = ec4.m2880a((dl8) ok8.f25811w.getValue(), new Object[0], k93Var);
            boolean z = sn8Var.f32612g;
            if (str == null) {
                k93Var.m6065c0(1945097524);
            } else {
                k93Var.m6065c0(1945097525);
                strM2880a = ec4.m2880a((dl8) ok8.f25809v.getValue(), new Object[]{str}, k93Var);
            }
            k93Var.m6090p(false);
            if (strM2880a == null) {
                k93Var.m6065c0(-352895139);
                strM2880a = ec4.m2880a((dl8) ok8.f25807u.getValue(), new Object[0], k93Var);
            } else {
                k93Var.m6065c0(-352897092);
            }
            k93Var.m6090p(false);
            m9364e(strM2880a2, w73Var, z, strM2880a, ec4.m2880a((dl8) kk8.f18136F.getValue(), new Object[0], k93Var), (str == null || sn8Var.f32610e) ? false : true, w73Var3, e72.m2831y(1548188939, new kh4(qz6Var, sn8Var, w73Var2, str, (byte) 17), k93Var), k93Var, ((i3 << 6) & 3670016) | ((i3 >> 3) & 112) | 12582912);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0830wc(sn8Var, qz6Var, w73Var, w73Var2, w73Var3, i, (byte) 11);
        }
    }
}
