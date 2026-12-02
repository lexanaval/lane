package p000;

import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sd5 {

    /* JADX INFO: renamed from: a */
    public static pr3 f32144a;

    /* JADX INFO: renamed from: b */
    public static pr3 f32145b;

    /* JADX INFO: renamed from: c */
    public static pr3 f32146c;

    /* JADX INFO: renamed from: A */
    public static final String m9715A(t01 t01Var, long j) {
        if (j == 0) {
            return "";
        }
        w18 w18Var = t01Var.f33166i;
        if (w18Var == null) {
            fr2.m3619r("Unreacheable");
            return null;
        }
        if (w18Var.m11235b() < j) {
            byte[] bArrM6126O = ka5.m6126O(t01Var, (int) j);
            return lq4.m6949h(bArrM6126O, 0, bArrM6126O.length);
        }
        byte[] bArr = w18Var.f37964a;
        int i = w18Var.f37965b;
        String strM6949h = lq4.m6949h(bArr, i, Math.min(w18Var.f37966c, ((int) j) + i));
        t01Var.m9979p(j);
        return strM6949h;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m9716B(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: C */
    public static final int m9717C(CharSequence charSequence, int i) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    /* JADX INFO: renamed from: D */
    public static final int m9718D(CharSequence charSequence, int i) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    /* JADX INFO: renamed from: E */
    public static final String m9719E(zo0 zo0Var) {
        if (zo0Var instanceof vo0) {
            return ((vo0) zo0Var).f37342i == 429 ? jd4.m5641b(mc4.f21636cd, new Object[0]) : jd4.m5641b(mc4.f21777m2, new Object[0]);
        }
        return z14.m12812k(zo0Var, yo0.f42122i) ? jd4.m5641b(mc4.f21802nb, new Object[0]) : jd4.m5641b(mc4.f21761l2, new Object[0]);
    }

    /* JADX INFO: renamed from: F */
    public static final String m9720F(af8 af8Var) {
        af8Var.getClass();
        af8Var.mo286e(Long.MAX_VALUE);
        return m9715A(af8Var.mo285b(), af8Var.mo285b().f33168k);
    }

    /* JADX INFO: renamed from: G */
    public static final ae6 m9721G(k93 k93Var) {
        Object objM6051Q = k93Var.m6051Q();
        Object obj = ti1.f33974a;
        if (objM6051Q == obj) {
            objM6051Q = ni0.m7578z(k93Var);
            k93Var.m6083l0(objM6051Q);
        }
        zo1 zo1Var = (zo1) objM6051Q;
        ef5 ef5VarM4851u = i15.m4851u(k93Var.m6078j(qc4.f28609c), k93Var);
        boolean zM6070f = k93Var.m6070f(zo1Var);
        Object objM6051Q2 = k93Var.m6051Q();
        if (zM6070f || objM6051Q2 == obj) {
            objM6051Q2 = new ae6(zo1Var, new lx4(ef5VarM4851u, (byte) 14));
            k93Var.m6083l0(objM6051Q2);
        }
        return (ae6) objM6051Q2;
    }

    /* JADX INFO: renamed from: H */
    public static final ef5 m9722H(do7 do7Var, w73 w73Var, m83 m83Var, k93 k93Var) {
        w73Var.getClass();
        m83Var.getClass();
        ((go7) k93Var.m6078j(io7.f14949b)).getClass();
        fo7 fo7VarM4219a = go7.m4219a(k93Var);
        boolean zM6070f = k93Var.m6070f(do7Var) | k93Var.m6070f(fo7VarM4219a);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = i15.m4847q(zl5.m13016P(tn2.f34412i, new up7(m83Var, fo7VarM4219a, null, (byte) 0)));
            k93Var.m6083l0(objM6051Q);
        }
        return (ef5) objM6051Q;
    }

    /* JADX INFO: renamed from: I */
    public static final ef5 m9723I(do7 do7Var, Serializable serializable, w73 w73Var, m83 m83Var, k93 k93Var) {
        w73Var.getClass();
        m83Var.getClass();
        ((go7) k93Var.m6078j(io7.f14949b)).getClass();
        fo7 fo7VarM4219a = go7.m4219a(k93Var);
        boolean zM6070f = k93Var.m6070f(do7Var) | k93Var.m6070f(serializable) | k93Var.m6070f(fo7VarM4219a);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = i15.m4847q(zl5.m13016P(tn2.f34412i, new up7(m83Var, fo7VarM4219a, null, (byte) 1)));
            k93Var.m6083l0(objM6051Q);
        }
        return (ef5) objM6051Q;
    }

    /* JADX INFO: renamed from: J */
    public static final ef5 m9724J(do7 do7Var, Object obj, Object obj2, w73 w73Var, m83 m83Var, k93 k93Var) {
        obj.getClass();
        obj2.getClass();
        w73Var.getClass();
        m83Var.getClass();
        ((go7) k93Var.m6078j(io7.f14949b)).getClass();
        fo7 fo7VarM4219a = go7.m4219a(k93Var);
        boolean zM6070f = k93Var.m6070f(do7Var) | k93Var.m6070f(obj) | k93Var.m6070f(obj2) | k93Var.m6070f(fo7VarM4219a);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = i15.m4847q(zl5.m13016P(tn2.f34412i, new up7(m83Var, fo7VarM4219a, null, (byte) 2)));
            k93Var.m6083l0(objM6051Q);
        }
        return (ef5) objM6051Q;
    }

    /* JADX INFO: renamed from: K */
    public static final boolean m9725K(kh7 kh7Var, kh7 kh7Var2) {
        return kh7Var2 != null && kh7Var.f17906a == kh7Var2.f17906a && z14.m12812k(kh7Var.f17907b, kh7Var2.f17907b) && z14.m12812k(kh7Var.f17908c, kh7Var2.f17908c);
    }

    /* JADX INFO: renamed from: L */
    public static final void m9726L(us8 us8Var, int i, int i2) {
        us8Var.m10800g(qr4.m8900c(nv4.m7752k(i, 0, us8Var.f36091k.length()), nv4.m7752k(i2, 0, us8Var.f36091k.length())));
    }

    /* JADX INFO: renamed from: M */
    public static String m9727M(q2a q2aVar) {
        StringBuilder sb = new StringBuilder(q2aVar.mo8297f());
        for (int i = 0; i < q2aVar.mo8297f(); i++) {
            byte bMo8294a = q2aVar.mo8294a(i);
            if (bMo8294a == 34) {
                sb.append("\\\"");
            } else if (bMo8294a == 39) {
                sb.append("\\'");
            } else if (bMo8294a != 92) {
                switch (bMo8294a) {
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        sb.append("\\a");
                        break;
                    case pv6.BYTES_FIELD_NUMBER /* 8 */:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo8294a < 32 || bMo8294a > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo8294a >>> 6) & 3) + 48));
                            sb.append((char) (((bMo8294a >>> 3) & 7) + 48));
                            sb.append((char) ((bMo8294a & 7) + 48));
                        } else {
                            sb.append((char) bMo8294a);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static final void m9728a(boolean z, boolean z2, boolean z3, y73 y73Var, ob5 ob5Var, k93 k93Var, int i) {
        String strM2880a;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1237578338);
        int i2 = i | (k93Var2.m6072g(z) ? 4 : 2) | (k93Var2.m6072g(z2) ? 32 : 16) | (k93Var2.m6072g(z3) ? 256 : 128) | (k93Var2.m6074h(y73Var) ? 2048 : 1024);
        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            jg8 jg8VarM12565a = ya8.m12565a(jo7.m5801h(z ? 4287425406L : 4282927176L), null, null, k93Var2, 0, 14);
            jg8 jg8VarM8872a = AbstractC0622qr.m8872a(z ? 14.0f : 2.0f, null, null, k93Var, 0, 14);
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7962f(ob5Var, 1.0f), ot7.m8136b(24.0f)), tb1.f33636c, e65.f7205r);
            long j = bc1.f2451e;
            ob5 ob5VarM7529P = ni0.m7529P(qp4.m8832A(kg3.m6292o(ob5VarM11969p, 0.6f, bc1.m1005c(0.04f, j), ot7.m8136b(24.0f)), z, z2, new tr7(2), y73Var), 16.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7529P);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z4 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z4) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, if4Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            pw8.m8565b(ec4.m2880a((dl8) gk8.f11361M.getValue(), new Object[0], k93Var), null, j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(21), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            if (z3) {
                k93Var.m6065c0(836053301);
                strM2880a = ec4.m2880a((dl8) ok8.f25762V.getValue(), new Object[0], k93Var);
            } else {
                k93Var.m6065c0(836054959);
                strM2880a = ec4.m2880a((dl8) bk8.f2814E0.getValue(), new Object[0], k93Var);
            }
            k93Var.m6090p(false);
            pw8.m8565b(strM2880a, null, tb1.f33635b, qu4.m8959o(11), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(17), 0, false, 0, 0, null, null, k93Var, 24576, 48, 259946);
            k93Var2 = k93Var;
            lb5 lb5Var = lb5.f19503i;
            ov6.m8195w(k93Var2, true, lb5Var, 12.0f, k93Var2);
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7974r(lb5Var, 30.0f), 18.0f);
            long j2 = ((bc1) jg8VarM12565a.getValue()).f2457a;
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM11969p2 = C0863x8.m11969p(ob5VarM7964h, j2, mt7Var);
            boolean z5 = (i2 & 14) == 4;
            Object objM6051Q = k93Var2.m6051Q();
            if (z5 || objM6051Q == ti1.f33974a) {
                objM6051Q = new h20((byte) 27, z);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM11969p2, false, (y73) objM6051Q);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10108m, false);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM2744b);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
            qz0.m9034a(C0863x8.m11969p(ob8.m7970n(jo7.m5784G(lb5Var, ((gb2) jg8VarM8872a.getValue()).f10801i, 0.0f, 2), 14.0f), tb1.f33634a, mt7Var), k93Var2, 0);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new zl6(z, z2, z3, y73Var, ob5Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m9729b(final zy4 zy4Var, final y73 y73Var, final long j, final float f, final boolean z, final ob5 ob5Var, k93 k93Var, final int i) {
        int i2;
        k93 k93Var2;
        zy4 zy4Var2;
        Object obj = y73Var;
        k93 k93Var3 = k93Var;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        k93Var3.m6067d0(1381628736);
        if ((i & 6) == 0) {
            i2 = (k93Var3.m6066d(zy4Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var3.m6074h(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var3.m6068e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var3.m6064c(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var3.m6072g(z) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= k93Var3.m6070f(ob5Var) ? 131072 : 65536;
        }
        if (k93Var3.m6053T(i2 & 1, (i2 & 74899) != 74898)) {
            EnumC0218ft enumC0218ft = (EnumC0218ft) k93Var3.m6078j(qc4.f28609c);
            mt7 mt7VarM8137c = ot7.m8137c(42.0f, 42.0f, 12);
            boolean z2 = ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object objM6051Q = k93Var3.m6051Q();
            Object obj2 = ti1.f33974a;
            if (z2 || objM6051Q == obj2) {
                objM6051Q = zl5.m13004D(new pe8(j, 4539628425455652045L, 0.82f, 0.72f, f * 0.05f));
                k93Var3.m6083l0(objM6051Q);
            }
            Float fValueOf = Float.valueOf(0.0f);
            int i3 = i2;
            long j2 = bc1.f2451e;
            int i4 = i3;
            ob5 ob5VarM5470z = j15.m5470z(kg3.m6293p(k15.m5965v(e72.m2814h(qp4.m8847f(ob8.m7962f(ob5Var, 1.0f)), mt7VarM8137c), jo7.m5801h(4279308561L), (List) objM6051Q, null, 12), 1.0f, C0958zt.m13108E(new ox5[]{new ox5(fValueOf, new bc1(bc1.m1005c(0.08f, j2))), new ox5(Float.valueOf(0.25f), new bc1(bc1.m1005c(0.01f, j2))), new ox5(Float.valueOf(1.0f), new bc1(bc1.m1005c(0.0f, j2)))}, 0.0f, 14), mt7VarM8137c));
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l = k93Var3.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM5470z);
            ni1.f23866d.getClass();
            k93Var3.m6071f0();
            boolean z3 = k93Var3.f17469S;
            w73 w73Var = te4.f33812a0;
            if (z3) {
                k93Var3.m6080k(w73Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var3, s15VarM9036c);
            tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var3, qh1Var2, k93Var3);
            tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7532S = ni0.m7532S(ob8.m7962f(lb5Var, 1.0f), 50.0f, 22.0f, 50.0f, 8.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29645f, fv7.f10115t, k93Var3, 54);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM7532S);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(w73Var);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var3, cu7VarM628a);
            tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var3, qh1Var2, k93Var3);
            tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P2);
            k93Var3.m6065c0(-718251788);
            cq2 cq2Var = zy4.f44092s;
            cq2Var.getClass();
            int i5 = 0;
            C0002a1 c0002a1 = new C0002a1(cq2Var, (byte) 0);
            k93 k93Var4 = k93Var3;
            while (c0002a1.hasNext()) {
                zy4 zy4Var3 = (zy4) c0002a1.next();
                dl8 dl8Var = zy4Var3.f44093i;
                float f2 = zy4Var3.f44097m;
                float f3 = zy4Var3.f44096l;
                String strM2880a = ec4.m2880a(dl8Var, new Object[i5], k93Var4);
                boolean z4 = zy4Var3 == zy4Var;
                boolean zM6066d = k93Var4.m6066d(zy4Var3.ordinal());
                Object objM6051Q2 = k93Var4.m6051Q();
                if (zM6066d || objM6051Q2 == obj2) {
                    objM6051Q2 = new ee5();
                    k93Var4.m6083l0(objM6051Q2);
                }
                ee5 ee5Var = (ee5) objM6051Q2;
                C0002a1 c0002a2 = c0002a1;
                int i6 = i4;
                jg8 jg8VarM8873b = AbstractC0622qr.m8873b(z4 ? 1.0f : 0.0f, x11.m11780Q(qc4.m8695a(enumC0218ft, 300), 0, qc4.f28607a, 2), zy4Var3.name() + "_icon_selection", k93Var, 0, 20);
                k93 k93Var5 = k93Var;
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 48.0f);
                tr7 tr7Var = new tr7(4);
                boolean zM6066d2 = ((i6 & 112) == 32) | k93Var5.m6066d(zy4Var3.ordinal());
                Object objM6051Q3 = k93Var5.m6051Q();
                if (zM6066d2 || objM6051Q3 == obj2) {
                    zy4Var2 = zy4Var3;
                    objM6051Q3 = new nt3(obj, zy4Var2, (byte) 25);
                    k93Var5.m6083l0(objM6051Q3);
                } else {
                    zy4Var2 = zy4Var3;
                }
                ob5 ob5VarM4741B0 = hz0.m4741B0(ob5VarM7970n, z4, ee5Var, null, z, tr7Var, (w73) objM6051Q3);
                boolean zM6070f = k93Var5.m6070f(strM2880a);
                Object objM6051Q4 = k93Var5.m6051Q();
                if (zM6070f || objM6051Q4 == obj2) {
                    objM6051Q4 = new li4(strM2880a, (byte) 5);
                    k93Var5.m6083l0(objM6051Q4);
                }
                ob5 ob5VarM2744b = e38.m2744b(ob5VarM4741B0, false, (y73) objM6051Q4);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode3 = Long.hashCode(k93Var5.f17470T);
                n16 n16VarM6082l3 = k93Var5.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var5, ob5VarM2744b);
                ni1.f23866d.getClass();
                k93Var5.m6071f0();
                if (k93Var5.f17469S) {
                    k93Var5.m6080k(w73Var);
                } else {
                    k93Var5.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var5, s15VarM9036c2);
                tt4.m10372G(qh1Var3, k93Var5, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var5, qh1Var2, k93Var5);
                tt4.m10372G(qh1Var, k93Var5, ob5VarM11941P3);
                lx5 lx5VarM4698b = hr3.m4698b(zy4Var2.f44095k, k93Var5, 0);
                long j3 = bc1.f2455i;
                qh1 qh1Var5 = qh1Var;
                ob5 ob5VarM7971o = ob8.m7971o(lb5Var, f3, f2);
                boolean zM6070f2 = k93Var5.m6070f(jg8VarM8873b);
                Object objM6051Q5 = k93Var5.m6051Q();
                if (zM6070f2 || objM6051Q5 == obj2) {
                    objM6051Q5 = new ip0(jg8VarM8873b, (byte) 16);
                    k93Var5.m6083l0(objM6051Q5);
                }
                ob5 ob5VarM12788B = z14.m12788B(ob5VarM7971o, (y73) objM6051Q5);
                w73 w73Var2 = w73Var;
                qh1 qh1Var6 = qh1Var2;
                lq3.m6936b(lx5VarM4698b, null, ob5VarM12788B, j3, k93Var5, 3128, 0);
                lx5 lx5VarM4698b2 = hr3.m4698b(zy4Var2.f44094j, k93Var5, 0);
                ob5 ob5VarM7971o2 = ob8.m7971o(lb5Var, f3, f2);
                boolean zM6070f3 = k93Var5.m6070f(jg8VarM8873b);
                Object objM6051Q6 = k93Var5.m6051Q();
                if (zM6070f3 || objM6051Q6 == obj2) {
                    objM6051Q6 = new ip0(jg8VarM8873b, (byte) 17);
                    k93Var5.m6083l0(objM6051Q6);
                }
                lq3.m6936b(lx5VarM4698b2, null, z14.m12788B(ob5VarM7971o2, (y73) objM6051Q6), j3, k93Var5, 3128, 0);
                k93Var5.m6090p(true);
                obj = y73Var;
                qh1Var2 = qh1Var6;
                qh1Var = qh1Var5;
                w73Var = w73Var2;
                i4 = i6;
                c0002a1 = c0002a2;
                i5 = 0;
                k93Var4 = k93Var5;
            }
            boolean z5 = i5;
            k93Var4.m6090p(z5);
            k93Var4.m6090p(true);
            k93Var4.m6065c0(956353864);
            k93Var4.m6090p(z5);
            k93Var4.m6090p(true);
            k93Var2 = k93Var4;
        } else {
            k93Var3.m6056W();
            k93Var2 = k93Var3;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ny4
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    sd5.m9729b(zy4Var, y73Var, j, f, z, ob5Var, (k93) obj3, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0190  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:106:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:107:0x0208  */
    /* JADX WARN: Code duplicated, block: B:110:0x023c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0240  */
    /* JADX WARN: Code duplicated, block: B:114:0x0251  */
    /* JADX WARN: Code duplicated, block: B:115:0x0254  */
    /* JADX WARN: Code duplicated, block: B:122:0x0263  */
    /* JADX WARN: Code duplicated, block: B:124:0x027e  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:132:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:133:0x0300 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x0302  */
    /* JADX WARN: Code duplicated, block: B:135:0x0305  */
    /* JADX WARN: Code duplicated, block: B:137:0x0309  */
    /* JADX WARN: Code duplicated, block: B:140:0x0324  */
    /* JADX WARN: Code duplicated, block: B:144:0x0346  */
    /* JADX WARN: Code duplicated, block: B:145:0x034a  */
    /* JADX WARN: Code duplicated, block: B:148:0x0394  */
    /* JADX WARN: Code duplicated, block: B:160:0x044b  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x0104  */
    /* JADX WARN: Code duplicated, block: B:96:0x012d  */
    /* JADX WARN: Code duplicated, block: B:99:0x018c  */
    /* JADX INFO: renamed from: c */
    public static final void m9730c(final String str, final String str2, final ng0 ng0Var, final w73 w73Var, final w73 w73Var2, final long j, final w73 w73Var3, final boolean z, final boolean z2, final w73 w73Var4, k93 k93Var, final int i) {
        int i2;
        uv4 uv4Var;
        uv4 uv4Var2;
        float f;
        jg8 jg8VarM8873b;
        jg8 jg8VarM8873b2;
        ob5 ob5VarM8834C;
        boolean z3;
        dc4 dc4Var;
        Object objM6051Q;
        C0769up c0769up;
        k93 k93Var2;
        C0769up c0769up2;
        ob5 ob5Var;
        boolean z4;
        String str3;
        String strM2880a;
        boolean z5;
        boolean zM6070f;
        Object objM6051Q2;
        w73 w73Var5;
        ob5 ob5Var2;
        ob5 ob5VarM8834C2;
        uv4 uv4Var3;
        boolean z6;
        k93 k93Var3 = k93Var;
        k93Var3.m6067d0(-1577143424);
        if ((i & 6) == 0) {
            i2 = (k93Var3.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var3.m6070f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? k93Var3.m6070f(ng0Var) : k93Var3.m6074h(ng0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var3.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var3.m6074h(w73Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= k93Var3.m6068e(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var3.m6074h(w73Var3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= k93Var3.m6072g(z) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= k93Var3.m6072g(z2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= k93Var3.m6074h(w73Var4) ? 536870912 : 268435456;
        }
        if (k93Var3.m6053T(i2 & 1, (306783379 & i2) != 306783378)) {
            EnumC0218ft enumC0218ft = (EnumC0218ft) k93Var3.m6078j(qc4.f28609c);
            uv4 uv4Var4 = uv4.f36182i;
            if (z) {
                uv4Var2 = uv4.f36183j;
            } else {
                if (z2) {
                    uv4Var2 = uv4.f36184k;
                } else {
                    uv4Var = uv4Var4;
                }
                if (z2) {
                    f = 0.02f;
                } else {
                    f = 0.07f;
                }
                int iM8695a = qc4.m8695a(enumC0218ft, 400);
                ot1 ot1Var = cf2.f4164a;
                k99 k99VarM11780Q = x11.m11780Q(iM8695a, 0, ot1Var, 2);
                int i3 = i2;
                jg8VarM8873b = AbstractC0622qr.m8873b(f, k99VarM11780Q, "main-header-action-fill", k93Var3, 3072, 20);
                jg8VarM8873b2 = AbstractC0622qr.m8873b(z2 ? 0.1f : 0.02f, x11.m11780Q(qc4.m8695a(enumC0218ft, 400), 0, ot1Var, 2), "main-header-action-border", k93Var, 3072, 20);
                ob5VarM8834C = lb5.f19503i;
                ob5 ob5VarM7533T = ni0.m7533T(j15.m5440H(ob8.m7962f(ob5VarM8834C, 1.0f)), 24.0f, 18.0f, 24.0f, 0.0f, 8);
                cu7 cu7VarM628a = au7.m628a(r00.f29645f, fv7.f10115t, k93Var, 54);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7533T);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                z3 = k93Var.f17469S;
                dc4Var = te4.f33812a0;
                if (z3) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                qh1 qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
                qh1 qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
                Integer numValueOf = Integer.valueOf(iHashCode);
                qh1 qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var, numValueOf);
                tt4.m10369D(k93Var);
                qh1 qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
                ob5 ob5VarM7970n = ob8.m7970n(ob5VarM8834C, 46.0f);
                objM6051Q = k93Var.m6051Q();
                c0769up = ti1.f33974a;
                if (objM6051Q == c0769up) {
                    objM6051Q = new yx4((byte) 6);
                    k93Var.m6083l0(objM6051Q);
                }
                ob5 ob5VarM2744b = e38.m2744b(ob5VarM7970n, false, (y73) objM6051Q);
                if (w73Var != null) {
                    k93Var2 = k93Var;
                    c0769up2 = c0769up;
                    z4 = false;
                    ob5Var = ob5VarM8834C;
                    ob5VarM8834C = qp4.m8834C(ob5VarM8834C, 0.0f, false, jd4.m5641b(mc4.f21816o9, new Object[0]), new tr7(0), w73Var, 3);
                } else {
                    k93Var2 = k93Var;
                    c0769up2 = c0769up;
                    ob5Var = ob5VarM8834C;
                    z4 = false;
                }
                ob5 ob5VarMo6714D = ob5VarM2744b.mo6714D(ob5VarM8834C);
                mx0 mx0Var = fv7.f10109n;
                s15 s15VarM9036c = qz0.m9036c(mx0Var, z4);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarMo6714D);
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var2, 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0249: INVOKE (r5v22 'iHashCode2' int), (r14v2 'k93Var2' k93), (r21v1 ?? I:??[OBJECT, ARRAY]), (r14v2 'k93Var2' k93) STATIC call: ml1.t(int, k93, qh1, k93):void A[MD:(int, k93, qh1, k93):void (m)] (LINE:586) in method: sd5.c(java.lang.String, java.lang.String, ng0, w73, w73, long, w73, boolean, boolean, w73, k93, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r21v1 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 1156
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.sd5.m9730c(java.lang.String, java.lang.String, ng0, w73, w73, long, w73, boolean, boolean, w73, k93, int):void");
            }

            /* JADX WARN: Code duplicated, block: B:230:0x04e6  */
            /* JADX WARN: Code duplicated, block: B:235:0x04f7  */
            /* JADX INFO: renamed from: d */
            public static final void m9731d(final cz4 cz4Var, final zy4 zy4Var, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final y73 y73Var, final ob5 ob5Var, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final w73 w73Var5, final w73 w73Var6, final w73 w73Var7, final w73 w73Var8, final w73 w73Var9, final se7 se7Var, final gy5 gy5Var, final m83 m83Var, final bh1 bh1Var, final y73 y73Var2, final bh1 bh1Var2, k93 k93Var, final int i) {
                k93 k93Var2;
                boolean z6;
                Object objM7218f;
                boolean z7;
                k99 k99VarM11780Q;
                boolean z8;
                boolean z9;
                Object objM7218f2;
                char c;
                Object objM271b;
                boolean z10;
                Object objM7218f3;
                boolean z11;
                boolean z12;
                boolean z13;
                boolean z14;
                y73 y73VarMo1705e;
                zy4Var.getClass();
                y73Var.getClass();
                k93Var.m6067d0(-53646481);
                int i2 = i | ((i & 8) == 0 ? k93Var.m6070f(cz4Var) : k93Var.m6074h(cz4Var) ? 4 : 2) | (k93Var.m6066d(zy4Var.ordinal()) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128) | (k93Var.m6072g(z2) ? 2048 : 1024) | (k93Var.m6072g(z3) ? 16384 : 8192) | (k93Var.m6072g(z4) ? 131072 : 65536) | (k93Var.m6072g(z5) ? 1048576 : 524288) | (k93Var.m6074h(y73Var) ? 8388608 : 4194304) | (k93Var.m6070f(ob5Var) ? 67108864 : 33554432) | (k93Var.m6074h(w73Var) ? 536870912 : 268435456);
                int i3 = (k93Var.m6074h(w73Var2) ? 4 : 2) | (k93Var.m6074h(w73Var3) ? 32 : 16) | (k93Var.m6074h(w73Var4) ? 256 : 128) | (k93Var.m6074h(w73Var5) ? 2048 : 1024) | (k93Var.m6074h(w73Var6) ? 16384 : 8192) | (k93Var.m6074h(w73Var7) ? 131072 : 65536) | (k93Var.m6074h(w73Var8) ? 1048576 : 524288) | (k93Var.m6074h(w73Var9) ? 8388608 : 4194304) | (k93Var.m6070f(se7Var) ? 67108864 : 33554432) | (k93Var.m6070f(gy5Var) ? 536870912 : 268435456);
                int i4 = 3504 | (k93Var.m6074h(m83Var) ? 4 : 2);
                if (k93Var.m6053T(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 306783379) == 306783378 && (i4 & 1171) == 1170) ? false : true)) {
                    final EnumC0218ft enumC0218ft = (EnumC0218ft) k93Var.m6078j(qc4.f28609c);
                    Object objM6051Q = k93Var.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (objM6051Q == c0769up) {
                        objM6051Q = new hy5(0);
                        k93Var.m6083l0(objM6051Q);
                    }
                    final hy5 hy5Var = (hy5) objM6051Q;
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = new hy5(0);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    hy5 hy5Var2 = (hy5) objM6051Q2;
                    e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
                    final float fMo854b0 = e42Var.mo854b0(hy5Var.m4727h());
                    final float fMo854b1 = e42Var.mo854b0(hy5Var2.m4727h());
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (objM6051Q3 == c0769up) {
                        objM6051Q3 = new xv4();
                        k93Var.m6083l0(objM6051Q3);
                    }
                    final xv4 xv4Var = (xv4) objM6051Q3;
                    int i5 = i2 >> 12;
                    b89 b89VarM6453H = l14.m6453H(Boolean.valueOf(z3), "main-header-visibility", k93Var, (i5 & 14) | 48, 0);
                    iv0 iv0Var = b89VarM6453H.f2274a;
                    l99 l99Var = kg3.f17821B;
                    if (b89VarM6453H.m963h()) {
                        z6 = false;
                        objM7218f = ml1.m7218f(k93Var, 1666827533, false, iv0Var);
                    } else {
                        k93Var.m6065c0(1666573488);
                        boolean zM6070f = k93Var.m6070f(b89VarM6453H);
                        objM7218f = k93Var.m6051Q();
                        if (zM6070f || objM7218f == c0769up) {
                            nd8 nd8VarM4155c = gm7.m4155c();
                            y73 y73VarMo1705e2 = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
                            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
                            try {
                                Object objMo5295h1 = iv0Var.mo5295h1();
                                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e2);
                                k93Var.m6083l0(objMo5295h1);
                                objM7218f = objMo5295h1;
                            } catch (Throwable th) {
                                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e2);
                                throw th;
                            }
                        }
                        z6 = false;
                        k93Var.m6090p(false);
                    }
                    boolean zBooleanValue = ((Boolean) objM7218f).booleanValue();
                    k93Var.m6065c0(-254132899);
                    float f = zBooleanValue ? 1.0f : 0.0f;
                    k93Var.m6090p(z6);
                    Float fValueOf = Float.valueOf(f);
                    boolean zM6070f2 = k93Var.m6070f(b89VarM6453H);
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (zM6070f2 || objM6051Q4 == c0769up) {
                        objM6051Q4 = ae8.m271b(new d91(b89VarM6453H, (byte) 12));
                        k93Var.m6083l0(objM6051Q4);
                    }
                    boolean zBooleanValue2 = ((Boolean) ((jg8) objM6051Q4).getValue()).booleanValue();
                    k93Var.m6065c0(-254132899);
                    float f2 = zBooleanValue2 ? 1.0f : 0.0f;
                    k93Var.m6090p(false);
                    Float fValueOf2 = Float.valueOf(f2);
                    boolean zM6070f3 = k93Var.m6070f(b89VarM6453H);
                    Object objM6051Q5 = k93Var.m6051Q();
                    if (zM6070f3 || objM6051Q5 == c0769up) {
                        objM6051Q5 = ae8.m271b(new d91(b89VarM6453H, (byte) 13));
                        k93Var.m6083l0(objM6051Q5);
                    }
                    w79 w79Var = (w79) ((jg8) objM6051Q5).getValue();
                    w79Var.getClass();
                    k93Var.m6065c0(-33543368);
                    if (((Boolean) w79Var.mo6383d()).booleanValue()) {
                        z7 = false;
                        k99VarM11780Q = x11.m11780Q(qc4.m8695a(enumC0218ft, 300), 0, qc4.f28607a, 2);
                    } else {
                        z7 = false;
                        k99VarM11780Q = x11.m11780Q(qc4.m8695a(enumC0218ft, 200), 0, cf2.f4164a, 2);
                    }
                    k93Var.m6090p(z7);
                    final y79 y79VarM6468p = l14.m6468p(b89VarM6453H, fValueOf, fValueOf2, k99VarM11780Q, l99Var, k93Var, 196608);
                    boolean z15 = z3 || ((Boolean) iv0Var.mo5295h1()).booleanValue() || b89VarM6453H.m962g();
                    zy4 zy4Var2 = zy4.Home;
                    boolean z16 = zy4Var == zy4Var2 || zy4Var == zy4.Community;
                    final byte b = 0;
                    b89 b89VarM6453H2 = l14.m6453H(zy4Var, "main-header-backdrop", k93Var, ((i2 >> 3) & 14) | 48, 0);
                    iv0 iv0Var2 = b89VarM6453H2.f2274a;
                    n83 n83Var = new n83() { // from class: gy4
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj, Object obj2, Object obj3) {
                            k99 k99VarM11780Q2;
                            k99 k99VarM11780Q3;
                            byte b2 = b;
                            EnumC0218ft enumC0218ft2 = enumC0218ft;
                            w79 w79Var2 = (w79) obj;
                            k93 k93Var3 = (k93) obj2;
                            ((Integer) obj3).getClass();
                            switch (b2) {
                                case 0:
                                    w79Var2.getClass();
                                    k93Var3.m6065c0(1230041584);
                                    Object objMo6382b = w79Var2.mo6382b();
                                    zy4 zy4Var3 = zy4.Community;
                                    if (objMo6382b == zy4Var3 || w79Var2.mo6383d() == zy4Var3) {
                                        k99VarM11780Q2 = x11.m11780Q(qc4.m8695a(enumC0218ft2, 400), 0, cf2.f4164a, 2);
                                    } else {
                                        k99VarM11780Q2 = w79Var2.mo6383d() == zy4.Home ? x11.m11780Q(qc4.m8695a(enumC0218ft2, 300), 0, qc4.f28607a, 2) : x11.m11780Q(qc4.m8695a(enumC0218ft2, 200), 0, cf2.f4164a, 2);
                                    }
                                    k93Var3.m6090p(false);
                                    return k99VarM11780Q2;
                                default:
                                    w79Var2.getClass();
                                    k93Var3.m6065c0(-390241273);
                                    Object objMo6382b2 = w79Var2.mo6382b();
                                    zy4 zy4Var4 = zy4.Community;
                                    if (objMo6382b2 == zy4Var4 || w79Var2.mo6383d() == zy4Var4) {
                                        k99VarM11780Q3 = x11.m11780Q(qc4.m8695a(enumC0218ft2, 400), 0, cf2.f4164a, 2);
                                    } else {
                                        k99VarM11780Q3 = w79Var2.mo6383d() == zy4.Home ? x11.m11780Q(qc4.m8695a(enumC0218ft2, 300), 0, qc4.f28607a, 2) : x11.m11780Q(qc4.m8695a(enumC0218ft2, 200), 0, cf2.f4164a, 2);
                                    }
                                    k93Var3.m6090p(false);
                                    return k99VarM11780Q3;
                            }
                        }
                    };
                    if (b89VarM6453H2.m963h()) {
                        z8 = z15;
                        z16 = z16;
                        z9 = false;
                        objM7218f2 = ml1.m7218f(k93Var, 1666827533, false, iv0Var2);
                    } else {
                        k93Var.m6065c0(1666573488);
                        boolean zM6070f4 = k93Var.m6070f(b89VarM6453H2);
                        Object objM6051Q6 = k93Var.m6051Q();
                        if (zM6070f4 || objM6051Q6 == c0769up) {
                            nd8 nd8VarM4155c2 = gm7.m4155c();
                            if (nd8VarM4155c2 != null) {
                                boolean z17 = z15;
                                y73VarMo1705e = nd8VarM4155c2.mo1705e();
                                z14 = z17;
                            } else {
                                z14 = z15;
                                y73VarMo1705e = null;
                            }
                            nd8 nd8VarM4156d2 = gm7.m4156d(nd8VarM4155c2);
                            z8 = z14;
                            try {
                                objM6051Q6 = iv0Var2.mo5295h1();
                                gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e);
                                k93Var.m6083l0(objM6051Q6);
                            } catch (Throwable th2) {
                                gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e);
                                throw th2;
                            }
                        } else {
                            z8 = z15;
                        }
                        k93Var.m6090p(false);
                        objM7218f2 = objM6051Q6;
                        z9 = false;
                    }
                    zy4 zy4Var3 = (zy4) objM7218f2;
                    k93Var.m6065c0(-2144711625);
                    float f3 = zy4Var3 == zy4Var2 ? 1.0f : 0.0f;
                    k93Var.m6090p(z9);
                    Float fValueOf3 = Float.valueOf(f3);
                    boolean zM6070f5 = k93Var.m6070f(b89VarM6453H2);
                    Object objM6051Q7 = k93Var.m6051Q();
                    if (zM6070f5 || objM6051Q7 == c0769up) {
                        c = 14;
                        objM271b = ae8.m271b(new d91(b89VarM6453H2, (byte) 14));
                        k93Var.m6083l0(objM271b);
                    } else {
                        objM271b = objM6051Q7;
                        c = 14;
                    }
                    zy4 zy4Var4 = (zy4) ((jg8) objM271b).getValue();
                    k93Var.m6065c0(-2144711625);
                    float f4 = zy4Var4 == zy4Var2 ? 1.0f : 0.0f;
                    k93Var.m6090p(false);
                    Float fValueOf4 = Float.valueOf(f4);
                    boolean zM6070f6 = k93Var.m6070f(b89VarM6453H2);
                    Object objM6051Q8 = k93Var.m6051Q();
                    if (zM6070f6 || objM6051Q8 == c0769up) {
                        objM6051Q8 = ae8.m271b(new d91(b89VarM6453H2, (byte) 15));
                        k93Var.m6083l0(objM6051Q8);
                    }
                    final y79 y79VarM6468p2 = l14.m6468p(b89VarM6453H2, fValueOf3, fValueOf4, (ev2) n83Var.mo25g(((jg8) objM6051Q8).getValue(), k93Var, 0), l99Var, k93Var, 196608);
                    final byte b2 = 1;
                    n83 n83Var2 = new n83() { // from class: gy4
                        @Override // p000.n83
                        /* JADX INFO: renamed from: g */
                        public final Object mo25g(Object obj, Object obj2, Object obj3) {
                            k99 k99VarM11780Q2;
                            k99 k99VarM11780Q3;
                            byte b3 = b2;
                            EnumC0218ft enumC0218ft2 = enumC0218ft;
                            w79 w79Var2 = (w79) obj;
                            k93 k93Var3 = (k93) obj2;
                            ((Integer) obj3).getClass();
                            switch (b3) {
                                case 0:
                                    w79Var2.getClass();
                                    k93Var3.m6065c0(1230041584);
                                    Object objMo6382b = w79Var2.mo6382b();
                                    zy4 zy4Var5 = zy4.Community;
                                    if (objMo6382b == zy4Var5 || w79Var2.mo6383d() == zy4Var5) {
                                        k99VarM11780Q2 = x11.m11780Q(qc4.m8695a(enumC0218ft2, 400), 0, cf2.f4164a, 2);
                                    } else {
                                        k99VarM11780Q2 = w79Var2.mo6383d() == zy4.Home ? x11.m11780Q(qc4.m8695a(enumC0218ft2, 300), 0, qc4.f28607a, 2) : x11.m11780Q(qc4.m8695a(enumC0218ft2, 200), 0, cf2.f4164a, 2);
                                    }
                                    k93Var3.m6090p(false);
                                    return k99VarM11780Q2;
                                default:
                                    w79Var2.getClass();
                                    k93Var3.m6065c0(-390241273);
                                    Object objMo6382b2 = w79Var2.mo6382b();
                                    zy4 zy4Var6 = zy4.Community;
                                    if (objMo6382b2 == zy4Var6 || w79Var2.mo6383d() == zy4Var6) {
                                        k99VarM11780Q3 = x11.m11780Q(qc4.m8695a(enumC0218ft2, 400), 0, cf2.f4164a, 2);
                                    } else {
                                        k99VarM11780Q3 = w79Var2.mo6383d() == zy4.Home ? x11.m11780Q(qc4.m8695a(enumC0218ft2, 300), 0, qc4.f28607a, 2) : x11.m11780Q(qc4.m8695a(enumC0218ft2, 200), 0, cf2.f4164a, 2);
                                    }
                                    k93Var3.m6090p(false);
                                    return k99VarM11780Q3;
                            }
                        }
                    };
                    if (b89VarM6453H2.m963h()) {
                        z10 = false;
                        objM7218f3 = ml1.m7218f(k93Var, 1666827533, false, iv0Var2);
                    } else {
                        k93Var.m6065c0(1666573488);
                        boolean zM6070f7 = k93Var.m6070f(b89VarM6453H2);
                        objM7218f3 = k93Var.m6051Q();
                        if (zM6070f7 || objM7218f3 == c0769up) {
                            nd8 nd8VarM4155c3 = gm7.m4155c();
                            y73 y73VarMo1705e3 = nd8VarM4155c3 != null ? nd8VarM4155c3.mo1705e() : null;
                            nd8 nd8VarM4156d3 = gm7.m4156d(nd8VarM4155c3);
                            try {
                                Object objMo5295h2 = iv0Var2.mo5295h1();
                                gm7.m4158f(nd8VarM4155c3, nd8VarM4156d3, y73VarMo1705e3);
                                k93Var.m6083l0(objMo5295h2);
                                objM7218f3 = objMo5295h2;
                            } catch (Throwable th3) {
                                gm7.m4158f(nd8VarM4155c3, nd8VarM4156d3, y73VarMo1705e3);
                                throw th3;
                            }
                        }
                        z10 = false;
                        k93Var.m6090p(false);
                    }
                    zy4 zy4Var5 = (zy4) objM7218f3;
                    k93Var.m6065c0(54674126);
                    zy4 zy4Var6 = zy4.Community;
                    float f5 = zy4Var5 == zy4Var6 ? 1.0f : 0.0f;
                    k93Var.m6090p(z10);
                    Float fValueOf5 = Float.valueOf(f5);
                    boolean zM6070f8 = k93Var.m6070f(b89VarM6453H2);
                    Object objM6051Q9 = k93Var.m6051Q();
                    if (zM6070f8 || objM6051Q9 == c0769up) {
                        objM6051Q9 = ae8.m271b(new d91(b89VarM6453H2, (byte) 16));
                        k93Var.m6083l0(objM6051Q9);
                    }
                    zy4 zy4Var7 = (zy4) ((jg8) objM6051Q9).getValue();
                    k93Var.m6065c0(54674126);
                    float f6 = zy4Var7 == zy4Var6 ? 1.0f : 0.0f;
                    k93Var.m6090p(false);
                    Float fValueOf6 = Float.valueOf(f6);
                    boolean zM6070f9 = k93Var.m6070f(b89VarM6453H2);
                    Object objM6051Q10 = k93Var.m6051Q();
                    if (zM6070f9 || objM6051Q10 == c0769up) {
                        objM6051Q10 = ae8.m271b(new d91(b89VarM6453H2, (byte) 17));
                        k93Var.m6083l0(objM6051Q10);
                    }
                    final y79 y79VarM6468p3 = l14.m6468p(b89VarM6453H2, fValueOf5, fValueOf6, (ev2) n83Var2.mo25g(((jg8) objM6051Q10).getValue(), k93Var, 0), l99Var, k93Var, 196608);
                    if (z8) {
                        if (xv4Var.f40959a.containsKey(vv4.f37614i)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    } else {
                        z11 = false;
                    }
                    if (z8) {
                        if (xv4Var.f40959a.containsKey(vv4.f37615j)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    } else {
                        z12 = false;
                    }
                    final float f7 = fMo854b0 + 80.0f;
                    final float fMo859r0 = e42Var.mo859r0(24.0f);
                    final boolean z18 = z16 || zy4Var == zy4.Search || z11 || z12;
                    final boolean z19 = z8;
                    final bh1 bh1VarM2831y = e72.m2831y(1584099621, new m83() { // from class: my4
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ob5 ob5VarM2744b;
                            w73 w73Var10;
                            w73 w73Var11;
                            boolean z20;
                            boolean z21;
                            w73 w73Var12;
                            k93 k93Var3 = (k93) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (!k93Var3.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                                k93Var3.m6056W();
                            } else if (z19) {
                                k93Var3.m6065c0(-1188725527);
                                y79 y79Var = y79VarM6468p;
                                boolean zM6070f10 = k93Var3.m6070f(y79Var);
                                Object objM6051Q11 = k93Var3.m6051Q();
                                C0769up c0769up2 = ti1.f33974a;
                                if (zM6070f10 || objM6051Q11 == c0769up2) {
                                    objM6051Q11 = new pk4(y79Var, (byte) 2);
                                    k93Var3.m6083l0(objM6051Q11);
                                }
                                lb5 lb5Var = lb5.f19503i;
                                ob5 ob5VarM7533T = ni0.m7533T(z14.m12788B(lb5Var, (y73) objM6051Q11), 0.0f, 0.0f, 0.0f, 12.0f, 7);
                                Object objM6051Q12 = k93Var3.m6051Q();
                                if (objM6051Q12 == c0769up2) {
                                    objM6051Q12 = new qk4(hy5Var, (byte) 3);
                                    k93Var3.m6083l0(objM6051Q12);
                                }
                                ob5 ob5VarM2477S = ds7.m2477S(mr9.m7311u(ob5VarM7533T, (y73) objM6051Q12), "main_page_header");
                                boolean z22 = z3;
                                if (z22) {
                                    k93Var3.m6065c0(1901329229);
                                    k93Var3.m6090p(false);
                                    ob5VarM2744b = lb5Var;
                                } else {
                                    k93Var3.m6065c0(1901327882);
                                    Object objM6051Q13 = k93Var3.m6051Q();
                                    if (objM6051Q13 == c0769up2) {
                                        objM6051Q13 = new yx4((byte) 3);
                                        k93Var3.m6083l0(objM6051Q13);
                                    }
                                    ob5VarM2744b = e38.m2744b(lb5Var, false, (y73) objM6051Q13);
                                    k93Var3.m6090p(false);
                                }
                                ob5 ob5VarMo6714D = ob5VarM2477S.mo6714D(ob5VarM2744b);
                                boolean z23 = z18;
                                ob5 ob5VarMo6714D2 = ob5VarMo6714D.mo6714D(z23 ? cp4.m2017X(lb5Var, 1.0f) : lb5Var).mo6714D((z23 && z22) ? qp4.m8847f(lb5Var) : lb5Var);
                                xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
                                int iHashCode = Long.hashCode(k93Var3.f17470T);
                                n16 n16VarM6082l = k93Var3.m6082l();
                                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarMo6714D2);
                                ni1.f23866d.getClass();
                                k93Var3.m6071f0();
                                boolean z24 = k93Var3.f17469S;
                                dc4 dc4Var = te4.f33812a0;
                                if (z24) {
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
                                cz4 cz4Var2 = cz4Var;
                                w97 w97Var = cz4Var2.f5290a;
                                boolean z25 = w97Var instanceof s97;
                                s97 s97Var = z25 ? (s97) w97Var : null;
                                String str = s97Var != null ? s97Var.f31817a : null;
                                s97 s97Var2 = z25 ? (s97) w97Var : null;
                                String str2 = s97Var2 != null ? s97Var2.f31818b : null;
                                ng0 ng0Var = cz4Var2.f5294e;
                                if (z22) {
                                    w73Var10 = w73Var;
                                    w73Var11 = w73Var2;
                                } else {
                                    w73Var10 = null;
                                    w73Var11 = null;
                                }
                                long j = cz4Var2.f5293d;
                                w73 w73Var13 = z22 ? w73Var3 : null;
                                zy4 zy4Var8 = zy4.Menu;
                                zy4 zy4Var9 = zy4Var;
                                ob5 ob5VarM8834C = lb5Var;
                                sd5.m9730c(str, str2, ng0Var, w73Var10, w73Var11, j, w73Var13, zy4Var9 == zy4Var8, zy4Var9 == zy4.Community, z22 ? w73Var4 : null, k93Var3, ng0.f23771f << 6);
                                if (cz4Var2.f5291b) {
                                    k93Var3.m6065c0(-629545169);
                                    ob5 ob5VarM2814h = e72.m2814h(ni0.m7530Q(ob8.m7962f(ob5VarM8834C, 1.0f), 24.0f, 12.0f), ot7.m8136b(16.0f));
                                    long j2 = bc1.f2451e;
                                    ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.05f, j2), e65.f7205r);
                                    w73 w73Var14 = w73Var9;
                                    if (!z22 || w73Var14 == null) {
                                        w73Var12 = w73Var14;
                                    } else {
                                        ob5VarM8834C = qp4.m8834C(ob5VarM8834C, 0.0f, false, null, null, w73Var14, 15);
                                        w73Var12 = w73Var14;
                                    }
                                    ob5 ob5VarM7530Q = ni0.m7530Q(ob5VarM11969p.mo6714D(ob5VarM8834C), 14.0f, 12.0f);
                                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var3, 48);
                                    int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                                    n16 n16VarM6082l2 = k93Var3.m6082l();
                                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM7530Q);
                                    k93Var3.m6071f0();
                                    if (k93Var3.f17469S) {
                                        k93Var3.m6080k(dc4Var);
                                    } else {
                                        k93Var3.m6089o0();
                                    }
                                    tt4.m10372G(qh1Var, k93Var3, cu7VarM628a);
                                    tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
                                    ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
                                    tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
                                    pw8.m8565b(ec4.m2880a((dl8) gj8.f11234I0.getValue(), new Object[0], k93Var3), new if4(1.0f, true), bc1.m1005c(0.68f, j2), qu4.m8959o(12), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24960, 0, 261992);
                                    k93Var3 = k93Var3;
                                    if (w73Var12 != null) {
                                        k93Var3.m6065c0(410205010);
                                        pw8.m8565b(ec4.m2880a((dl8) tj8.f34152o0.getValue(), new Object[0], k93Var3), null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24960, 0, 261994);
                                        k93Var3 = k93Var3;
                                        z20 = false;
                                        k93Var3.m6090p(false);
                                    } else {
                                        z20 = false;
                                        k93Var3.m6065c0(410353965);
                                        k93Var3.m6090p(false);
                                    }
                                    z21 = true;
                                    k93Var3.m6090p(true);
                                    k93Var3.m6090p(z20);
                                } else {
                                    z20 = false;
                                    z21 = true;
                                    k93Var3.m6065c0(-628500562);
                                    k93Var3.m6090p(false);
                                }
                                k93Var3.m6090p(z21);
                                k93Var3.m6090p(z20);
                            } else {
                                k93Var3.m6065c0(-1186123139);
                                k93Var3.m6090p(false);
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var);
                    ob5 ob5VarM11969p = C0863x8.m11969p(ob5Var, jo7.m5801h(4279045389L), e65.f7205r);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    fb7 fb7VarMo1659a = yv4.f42430a.mo1659a(xv4Var);
                    final boolean z20 = z18;
                    final boolean z21 = z11;
                    final boolean z22 = z12;
                    yb4.m12572b(fb7VarMo1659a, e72.m2831y(-822668747, new m83() { // from class: ry4
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            k93 k93Var3 = (k93) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (k93Var3.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                                final xv4 xv4Var2 = xv4Var;
                                xv4 xv4Var3 = z21 ? xv4Var2 : null;
                                final float f8 = fMo854b0;
                                float f9 = 56.0f + f8;
                                y79 y79Var = y79VarM6468p2;
                                boolean zM6070f10 = k93Var3.m6070f(y79Var);
                                final y79 y79Var2 = y79VarM6468p;
                                boolean zM6070f11 = zM6070f10 | k93Var3.m6070f(y79Var2);
                                Object objM6051Q11 = k93Var3.m6051Q();
                                C0769up c0769up2 = ti1.f33974a;
                                if (zM6070f11 || objM6051Q11 == c0769up2) {
                                    objM6051Q11 = new nt3(y79Var, y79Var2, (byte) 26);
                                    k93Var3.m6083l0(objM6051Q11);
                                }
                                w73 w73Var10 = (w73) objM6051Q11;
                                ob5 ob5VarM9648C = lb5.f19503i;
                                if (z22) {
                                    k93Var3.m6065c0(-310673132);
                                    Object objM6051Q12 = k93Var3.m6051Q();
                                    if (objM6051Q12 == c0769up2) {
                                        objM6051Q12 = new py4(xv4Var2, (byte) 1);
                                        k93Var3.m6083l0(objM6051Q12);
                                    }
                                    w73 w73Var11 = (w73) objM6051Q12;
                                    boolean zM6070f12 = k93Var3.m6070f(y79Var2);
                                    final y79 y79Var3 = y79VarM6468p3;
                                    boolean zM6070f13 = zM6070f12 | k93Var3.m6070f(y79Var3);
                                    final float f10 = fMo859r0;
                                    boolean zM6064c = zM6070f13 | k93Var3.m6064c(f10);
                                    Object objM6051Q13 = k93Var3.m6051Q();
                                    if (zM6064c || objM6051Q13 == c0769up2) {
                                        objM6051Q13 = new w73() { // from class: ty4
                                            @Override // p000.w73
                                            /* JADX INFO: renamed from: b */
                                            public final Object mo240b() {
                                                return Float.valueOf(xv4Var2.m12325a(f10, vv4.f37615j) * ((Number) y79Var3.f41490r.getValue()).floatValue() * ((Number) y79Var2.f41490r.getValue()).floatValue());
                                            }
                                        };
                                        k93Var3.m6083l0(objM6051Q13);
                                    }
                                    w73 w73Var12 = (w73) objM6051Q13;
                                    long j = bc1.f2454h;
                                    gb2 gb2Var = new gb2(f8 - 16.0f);
                                    gb2 gb2Var2 = new gb2(0.0f);
                                    if (gb2Var.compareTo(gb2Var2) < 0) {
                                        gb2Var = gb2Var2;
                                    }
                                    float f11 = gb2Var.f10801i;
                                    float f12 = f7;
                                    ob5VarM9648C = s85.m9648C(ob5VarM9648C, w73Var11, w73Var12, f12, j, f11 / f12, null, j, 80);
                                    k93Var3.m6090p(false);
                                } else {
                                    k93Var3.m6065c0(-310653123);
                                    k93Var3.m6090p(false);
                                }
                                final zy4 zy4Var8 = zy4Var;
                                final boolean z23 = z;
                                final boolean z24 = z2;
                                final bh1 bh1Var3 = bh1Var;
                                final boolean z25 = z20;
                                final bh1 bh1Var4 = bh1VarM2831y;
                                final bh1 bh1Var5 = bh1Var2;
                                final float f13 = fMo854b1;
                                sd5.m9732e(xv4Var3, f9, w73Var10, ob5VarM9648C, e72.m2831y(-408904548, new n83() { // from class: uy4
                                    @Override // p000.n83
                                    /* JADX INFO: renamed from: g */
                                    public final Object mo25g(Object obj3, Object obj4, Object obj5) {
                                        tz0 tz0Var = (tz0) obj3;
                                        k93 k93Var4 = (k93) obj4;
                                        int iIntValue2 = ((Integer) obj5).intValue();
                                        tz0Var.getClass();
                                        if ((iIntValue2 & 6) == 0) {
                                            iIntValue2 |= k93Var4.m6070f(tz0Var) ? 4 : 2;
                                        }
                                        if (k93Var4.m6053T(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                            az4.m715a(zy4Var8, z23, z24, ob8.m7960d(lb5.f19503i, 1.0f), bh1Var3, k93Var4, 3072);
                                            if (z25) {
                                                k93Var4.m6065c0(-1147756090);
                                            } else {
                                                k93Var4.m6065c0(-2115234744);
                                                bh1Var4.mo5o(k93Var4, 6);
                                            }
                                            k93Var4.m6090p(false);
                                            bh1Var5.mo359p(tz0Var, new gb2(f8), new gb2(f13), k93Var4, Integer.valueOf(iIntValue2 & 14));
                                        } else {
                                            k93Var4.m6056W();
                                        }
                                        return dc9.f5870a;
                                    }
                                }, k93Var3), k93Var3, 24576);
                            } else {
                                k93Var3.m6056W();
                            }
                            return dc9.f5870a;
                        }
                    }, k93Var), k93Var, 56);
                    if (z20) {
                        k93Var.m6065c0(740951777);
                        bh1VarM2831y.mo5o(k93Var, 6);
                        z13 = false;
                    } else {
                        z13 = false;
                        k93Var.m6065c0(1494680141);
                    }
                    k93Var.m6090p(z13);
                    ua5 ua5Var = cz4Var.f5292c;
                    ob5 ob5VarM7962f = ob8.m7962f(uz0.f36301a.m10834b(lb5.f19503i, fv7.f10112q), 1.0f);
                    Object objM6051Q11 = k93Var.m6051Q();
                    if (objM6051Q11 == c0769up) {
                        objM6051Q11 = new mw4(y73Var2, hy5Var2, (byte) 6);
                        k93Var.m6083l0(objM6051Q11);
                    }
                    int i6 = i3 << 6;
                    m9739l(ua5Var, z4, z5, zy4Var, y73Var, w73Var5, w73Var6, w73Var7, w73Var8, se7Var, gy5Var, m83Var, mr9.m7311u(ob5VarM7962f, (y73) objM6051Q11), k93Var, (i5 & 1008) | ((i2 << 6) & 7168) | ((i2 >> 9) & 57344) | (458752 & i6) | (3670016 & i6) | (29360128 & i6) | (i6 & 234881024) | ((i3 << 3) & 1879048192), ((i3 >> 27) & 14) | ((i4 << 3) & 112));
                    k93Var2 = k93Var;
                    k93Var2.m6090p(true);
                } else {
                    k93Var2 = k93Var;
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: sy4
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i | 1);
                            sd5.m9731d(cz4Var, zy4Var, z, z2, z3, z4, z5, y73Var, ob5Var, w73Var, w73Var2, w73Var3, w73Var4, w73Var5, w73Var6, w73Var7, w73Var8, w73Var9, se7Var, gy5Var, m83Var, bh1Var, y73Var2, bh1Var2, (k93) obj, iM4828F);
                            return dc9.f5870a;
                        }
                    };
                }
            }

            /* JADX INFO: renamed from: e */
            public static final void m9732e(xv4 xv4Var, float f, w73 w73Var, ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
                bh1 bh1Var2;
                lb5 lb5Var;
                ob5 ob5Var2;
                lb5 lb5Var2;
                k93Var.m6067d0(-1799000485);
                int i2 = i | (k93Var.m6070f(xv4Var) ? 4 : 2) | (k93Var.m6064c(f) ? 32 : 16) | (k93Var.m6074h(w73Var) ? 256 : 128) | (k93Var.m6070f(ob5Var) ? 2048 : 1024);
                boolean z = false;
                if (k93Var.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
                    lb5 lb5Var3 = lb5.f19503i;
                    if (xv4Var != null) {
                        k93Var.m6065c0(-1421287221);
                        int i3 = i2 << 3;
                        int i4 = (i3 & 112) | 6 | (i3 & 896) | (i3 & 7168);
                        int i5 = (i4 & 112) ^ 48;
                        boolean z2 = (i5 > 32 && k93Var.m6070f(xv4Var)) || (i4 & 48) == 32;
                        Object objM6051Q = k93Var.m6051Q();
                        Object obj = ti1.f33974a;
                        if (z2 || objM6051Q == obj) {
                            objM6051Q = new oy4(xv4Var, (byte) 0);
                            k93Var.m6083l0(objM6051Q);
                        }
                        jg8 jg8VarM10874F = v15.m10874F((y73) objM6051Q, k93Var);
                        e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
                        WeakHashMap weakHashMap = nn9.f24117w;
                        float f2 = s05.m9513l(k93Var).f24123f.m5833e().f24593b;
                        float fMo859r0 = e42Var.mo859r0(f);
                        if (fMo859r0 < 1.0f) {
                            fMo859r0 = 1.0f;
                        }
                        float fM7751j = nv4.m7751j(f2 / fMo859r0, 0.0f, 0.85f);
                        boolean zM6064c = ((i5 > 32 && k93Var.m6070f(xv4Var)) || (i4 & 48) == 32) | ((((i4 & 896) ^ 384) > 256 && k93Var.m6064c(f)) || (i4 & 384) == 256) | k93Var.m6064c(fM7751j) | k93Var.m6070f(jg8VarM10874F) | ((((i4 & 7168) ^ 3072) > 2048 && k93Var.m6070f(w73Var)) || (i4 & 3072) == 2048);
                        Object objM6051Q2 = k93Var.m6051Q();
                        if (zM6064c || objM6051Q2 == obj) {
                            ob5 ob5VarM6765r = ld0.m6765r(lb5Var3, new we1(f, fM7751j, jg8VarM10874F, w73Var));
                            z = false;
                            py4 py4Var = new py4(xv4Var, (byte) 0);
                            qy4 qy4Var = new qy4(jg8VarM10874F, w73Var, (byte) 0);
                            long j = bc1.f2454h;
                            lb5Var2 = lb5Var3;
                            Object objM9648C = s85.m9648C(ob5VarM6765r, py4Var, qy4Var, f, j, fM7751j, null, j, 64);
                            k93Var.m6083l0(objM9648C);
                            objM6051Q2 = objM9648C;
                        } else {
                            lb5Var2 = lb5Var3;
                            z = false;
                        }
                        ob5Var2 = (ob5) objM6051Q2;
                        k93Var.m6090p(z);
                        lb5Var = lb5Var2;
                    } else {
                        k93Var.m6065c0(2032365059);
                        k93Var.m6090p(false);
                        lb5Var = lb5Var3;
                        ob5Var2 = lb5Var;
                    }
                    ob5 ob5VarMo6714D = ob8.m7960d(lb5Var, 1.0f).mo6714D(ob5Var2).mo6714D(ob5Var);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, z);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(te4.f33812a0);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    bh1Var2 = bh1Var;
                    bh1Var2.mo25g(uz0.f36301a, k93Var, 54);
                    k93Var.m6090p(true);
                } else {
                    bh1Var2 = bh1Var;
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new w42(xv4Var, f, w73Var, ob5Var, bh1Var2, i);
                }
            }

            /*  JADX ERROR: Type inference failed
                jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19011. Try increasing type updates limit count.
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
                */
            /* JADX INFO: renamed from: f */
            public static final void m9733f(p000.ua5 r47, long r48, float r50, p000.m83 r51, p000.w73 r52, p000.w73 r53, p000.w73 r54, p000.w73 r55, p000.w73 r56, p000.se7 r57, p000.m83 r58, p000.ob5 r59, p000.k93 r60, int r61, int r62) {
                /*
                    Method dump skipped, instruction units count: 1901
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.sd5.m9733f(ua5, long, float, m83, w73, w73, w73, w73, w73, se7, m83, ob5, k93, int, int):void");
            }

            /* JADX INFO: renamed from: g */
            public static final void m9734g(se7 se7Var, k93 k93Var, int i) {
                int i2;
                ef5 ef5VarM3832u;
                k93Var.m6067d0(-1459461092);
                if ((i & 6) == 0) {
                    i2 = ((i & 8) == 0 ? k93Var.m6070f(se7Var) : k93Var.m6074h(se7Var) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= k93Var.m6064c(0.0f) ? 32 : 16;
                }
                if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
                    if (se7Var == null) {
                        k93Var.m6065c0(-851347320);
                        k93Var.m6090p(false);
                        ef5VarM3832u = null;
                    } else {
                        k93Var.m6065c0(1912199833);
                        ef5VarM3832u = fy5.m3832u(se7Var, k93Var, i2 & 14);
                        k93Var.m6090p(false);
                    }
                    ob5 ob5VarM12789C = z14.m12789C(ob8.m7964h(ob8.m7962f(lb5.f19503i, 1.0f), 2.0f), 0.0f, 0.0f, 0.0f, 0.0f, null, 1048575);
                    boolean zM6070f = k93Var.m6070f(ef5VarM3832u) | ((i2 & 112) == 32);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new a53(ef5VarM3832u, (byte) 23);
                        k93Var.m6083l0(objM6051Q);
                    }
                    z14.m12803a(ob5VarM12789C, (y73) objM6051Q, k93Var, 6);
                } else {
                    k93Var.m6056W();
                }
                hj7 hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new nk2(se7Var, i, (byte) 4);
                }
            }

            /* JADX WARN: Code duplicated, block: B:41:0x006c  */
            /* JADX WARN: Code duplicated, block: B:43:0x0074  */
            /* JADX WARN: Code duplicated, block: B:44:0x0077  */
            /* JADX WARN: Code duplicated, block: B:48:0x007f  */
            /* JADX WARN: Code duplicated, block: B:50:0x0087  */
            /* JADX WARN: Code duplicated, block: B:51:0x008a  */
            /* JADX WARN: Code duplicated, block: B:53:0x008e  */
            /* JADX WARN: Code duplicated, block: B:56:0x0095  */
            /* JADX WARN: Code duplicated, block: B:58:0x009d  */
            /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
            /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
            /* JADX WARN: Code duplicated, block: B:67:0x00b9 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
            /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
            /* JADX WARN: Code duplicated, block: B:71:0x0129  */
            /* JADX WARN: Code duplicated, block: B:74:0x0132  */
            /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
            /* JADX INFO: renamed from: h */
            public static final void m9735h(final re9 re9Var, final boolean z, final boolean z2, boolean z3, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, k93 k93Var, final int i, final int i2) {
                int i3;
                boolean z4;
                final boolean z5;
                w73 w73Var4;
                int i4;
                boolean z6;
                hj7 hj7VarM6095u;
                boolean z7;
                int i5;
                int i6;
                int i7;
                k93Var.m6067d0(-62858315);
                if ((i & 6) == 0) {
                    i3 = ((i & 8) == 0 ? k93Var.m6070f(re9Var) : k93Var.m6074h(re9Var) ? 4 : 2) | i;
                } else {
                    i3 = i;
                }
                if ((i & 48) == 0) {
                    z4 = z;
                    i3 |= k93Var.m6072g(z4) ? 32 : 16;
                } else {
                    z4 = z;
                }
                if ((i & 384) == 0) {
                    i3 |= k93Var.m6072g(z2) ? 256 : 128;
                }
                int i8 = i2 & 8;
                if (i8 == 0) {
                    if ((i & 3072) == 0) {
                        z5 = z3;
                        i3 |= k93Var.m6072g(z5) ? 2048 : 1024;
                    }
                    if ((i & 24576) == 0) {
                        if (k93Var.m6074h(w73Var)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((196608 & i) == 0) {
                        w73Var4 = w73Var2;
                        if (k93Var.m6074h(w73Var4)) {
                            i6 = 131072;
                        } else {
                            i6 = 65536;
                        }
                        i3 |= i6;
                    } else {
                        w73Var4 = w73Var2;
                    }
                    if ((1572864 & i) == 0) {
                        if (k93Var.m6074h(w73Var3)) {
                            i5 = 1048576;
                        } else {
                            i5 = 524288;
                        }
                        i3 |= i5;
                    }
                    i4 = i3;
                    if ((599187 & i4) != 599186) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (k93Var.m6053T(i4 & 1, z6)) {
                        if (i8 != 0) {
                            z7 = false;
                        } else {
                            z7 = z5;
                        }
                        c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
                        bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
                        iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), jo7.m5801h(4279308561L), bc1.f2451e, bc1.m1005c(0.65f, bc1.f2448b), null, new ff6((byte) 7), null, e72.m2831y(-675725535, new e30(bz0VarM5341K, w73Var, w73Var4, z4, z7, z2, w73Var3, re9Var), k93Var), k93Var, ((i4 >> 12) & 14) | 905969664, 197040, 17528);
                        z5 = z7;
                    } else {
                        k93Var.m6056W();
                    }
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        hj7VarM6095u.f12920d = new m83() { // from class: yl6
                            @Override // p000.m83
                            /* JADX INFO: renamed from: o */
                            public final Object mo5o(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                sd5.m9735h(re9Var, z, z2, z5, w73Var, w73Var2, w73Var3, (k93) obj, i15.m4828F(i | 1), i2);
                                return dc9.f5870a;
                            }
                        };
                    }
                }
                i3 |= 3072;
                z5 = z3;
                if ((i & 24576) == 0) {
                    if (k93Var.m6074h(w73Var)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((196608 & i) == 0) {
                    w73Var4 = w73Var2;
                    if (k93Var.m6074h(w73Var4)) {
                        i6 = 131072;
                    } else {
                        i6 = 65536;
                    }
                    i3 |= i6;
                } else {
                    w73Var4 = w73Var2;
                }
                if ((1572864 & i) == 0) {
                    if (k93Var.m6074h(w73Var3)) {
                        i5 = 1048576;
                    } else {
                        i5 = 524288;
                    }
                    i3 |= i5;
                }
                i4 = i3;
                if ((599187 & i4) != 599186) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (k93Var.m6053T(i4 & 1, z6)) {
                    if (i8 != 0) {
                        z7 = false;
                    } else {
                        z7 = z5;
                    }
                    c98 c98VarM4224C2 = gp4.m4224C(null, k93Var, 6, 2);
                    bz0 bz0VarM5341K2 = iz1.m5341K(c98VarM4224C2, k93Var, 0);
                    iz1.m5362i(w73Var, c98VarM4224C2, bz0VarM5341K2, null, null, 0.0f, false, ot7.m8137c(32.0f, 32.0f, 12), jo7.m5801h(4279308561L), bc1.f2451e, bc1.m1005c(0.65f, bc1.f2448b), null, new ff6((byte) 7), null, e72.m2831y(-675725535, new e30(bz0VarM5341K2, w73Var, w73Var4, z4, z7, z2, w73Var3, re9Var), k93Var), k93Var, ((i4 >> 12) & 14) | 905969664, 197040, 17528);
                    z5 = z7;
                } else {
                    k93Var.m6056W();
                }
                hj7VarM6095u = k93Var.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: yl6
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            sd5.m9735h(re9Var, z, z2, z5, w73Var, w73Var2, w73Var3, (k93) obj, i15.m4828F(i | 1), i2);
                            return dc9.f5870a;
                        }
                    };
                }
            }

            /* JADX INFO: renamed from: i */
            public static final void m9736i(List list, ob5 ob5Var, k93 k93Var, int i) {
                byte b;
                lb5 lb5Var;
                k93 k93Var2 = k93Var;
                list.getClass();
                k93Var2.m6067d0(-1720145888);
                int i2 = i | (k93Var2.m6070f(list) ? 4 : 2);
                if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
                    List listM12033M0 = xb1.m12033M0(list, 3);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(-18.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5Var);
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
                    Iterator itM8190r = ov6.m8190r(k93Var2, ob5VarM11941P, fv7.f10073D, 1685309790, listM12033M0);
                    while (true) {
                        boolean zHasNext = itM8190r.hasNext();
                        lb5Var = lb5.f19503i;
                        if (!zHasNext) {
                            break;
                        } else {
                            tb1.m10133a((re9) itM8190r.next(), ni0.m7529P(kg3.m6292o(lb5Var, 2.0f, tb1.f33634a, ot7.f26218a), 2.0f), 54.0f, k93Var2, re9.f30381p | 384, 0);
                        }
                    }
                    k93Var2.m6090p(false);
                    if (list.size() > listM12033M0.size()) {
                        k93Var2.m6065c0(705190682);
                        pw8.m8565b(ov6.m8185m(list.size() - listM12033M0.size(), "+"), ni0.m7533T(lb5Var, 26.0f, 0.0f, 0.0f, 0.0f, 14), bc1.f2451e, qu4.m8959o(16), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 25008, 0, 261992);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(705348286);
                        k93Var2.m6090p(false);
                    }
                    b = 1;
                    k93Var2.m6090p(true);
                } else {
                    b = 1;
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new cl0(list, ob5Var, i, b);
                }
            }

            /* JADX INFO: renamed from: j */
            public static final void m9737j(re9 re9Var, fm6 fm6Var, y73 y73Var, w73 w73Var, k93 k93Var, int i) {
                int i2;
                boolean z;
                int i3;
                lb5 lb5Var;
                boolean z2;
                C0769up c0769up;
                String str;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(637529603);
                if ((i & 6) == 0) {
                    i2 = ((i & 8) == 0 ? k93Var2.m6070f(re9Var) : k93Var2.m6074h(re9Var) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= (i & 64) == 0 ? k93Var2.m6070f(fm6Var) : k93Var2.m6074h(fm6Var) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= k93Var2.m6074h(y73Var) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    i2 |= k93Var2.m6074h(w73Var) ? 2048 : 1024;
                }
                int i4 = i2;
                if (k93Var2.m6053T(i4 & 1, (i4 & 1171) != 1170)) {
                    String str2 = re9Var.f30389g;
                    String str3 = re9Var.f30383a;
                    jk4 jk4Var = fm6Var.f9602b;
                    boolean zM12812k = z14.m12812k(str2, jk4Var != null ? jk4Var.f16357g : null);
                    boolean zContains = fm6Var.f9607g.contains(str2);
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var2, 1.0f);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    boolean z3 = k93Var2.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z3) {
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
                    ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var2, 1.0f), 72.0f, 0.0f, 2);
                    lx0 lx0Var = fv7.f10115t;
                    C0853wz c0853wz = r00.f29640a;
                    cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var2, 48);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7966j);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    if4 if4Var = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    String strM5641b = jd4.m5641b(mc4.f21832p9, str3);
                    tr7 tr7Var = new tr7(0);
                    int i5 = i4 & 14;
                    boolean z4 = ((i4 & 896) == 256) | (i5 == 4 || ((i4 & 8) != 0 && k93Var2.m6074h(re9Var)));
                    Object objM6051Q = k93Var2.m6051Q();
                    C0769up c0769up2 = ti1.f33974a;
                    if (z4 || objM6051Q == c0769up2) {
                        objM6051Q = new s24(y73Var, re9Var, (byte) 3);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7531R = ni0.m7531R(qp4.m8834C(if4Var, 0.985f, false, strM5641b, tr7Var, (w73) objM6051Q, 2), 0.0f, 12.0f, 1);
                    cu7 cu7VarM628a2 = au7.m628a(c0853wz, lx0Var, k93Var2, 48);
                    int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l3 = k93Var2.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, cu7VarM628a2);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
                    int i6 = re9.f30381p | i5;
                    tb1.m10133a(re9Var, null, 0.0f, k93Var2, i6, 6);
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var2, 14.0f));
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    tb1.m10136d(re9Var, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), k93Var2, i6, 0);
                    k93Var2.m6090p(true);
                    if (zM12812k) {
                        k93Var2.m6065c0(1026498959);
                        String strM2880a = ec4.m2880a((dl8) kk8.f18146K.getValue(), new Object[0], k93Var2);
                        long j = bc1.f2451e;
                        q03 q03VarM1997D = cp4.m1997D(k93Var2);
                        long jM8959o = qu4.m8959o(12);
                        ob5 ob5VarM7533T = ni0.m7533T(lb5Var2, 8.0f, 0.0f, 0.0f, 0.0f, 14);
                        lb5Var = lb5Var2;
                        c0769up = c0769up2;
                        i3 = 12;
                        z2 = false;
                        z = true;
                        str = str2;
                        pw8.m8565b(strM2880a, ob5VarM7533T, j, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 25008, 0, 261992);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(false);
                    } else {
                        z = true;
                        i3 = 12;
                        lb5Var = lb5Var2;
                        z2 = false;
                        c0769up = c0769up2;
                        str = str2;
                        if (fm6Var.m3582b(str)) {
                            k93Var2.m6065c0(1026729971);
                            qp4.m8843b(w73Var, ob8.m7970n(lb5Var, 48.0f), !zContains, jd4.m5641b(mc4.f21774m, str3), null, e72.m2831y(-1027946737, new am6(zContains, re9Var, (byte) 1), k93Var2), k93Var2, ((i4 >> 9) & 14) | 196656, 16);
                            k93Var2.m6090p(false);
                        } else {
                            k93Var2.m6065c0(1027166265);
                            k93Var2.m6090p(false);
                        }
                    }
                    k93Var2.m6090p(z);
                    String str4 = (String) fm6Var.f9609i.get(str);
                    if (str4 == null) {
                        k93Var2.m6065c0(1374703142);
                        k93Var2.m6090p(z2);
                    } else {
                        k93Var2.m6065c0(1374703143);
                        long j2 = tb1.f33637d;
                        q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
                        long jM8959o2 = qu4.m8959o(i3);
                        long jM8959o3 = qu4.m8959o(18);
                        ob5 ob5VarM7533T2 = ni0.m7533T(lb5Var, 58.0f, 0.0f, 0.0f, 8.0f, 6);
                        Object objM6051Q2 = k93Var2.m6051Q();
                        if (objM6051Q2 == c0769up) {
                            objM6051Q2 = new lk6((byte) 9);
                            k93Var2.m6083l0(objM6051Q2);
                        }
                        pw8.m8565b(str4, e38.m2744b(ob5VarM7533T2, z2, (y73) objM6051Q2), j2, jM8959o2, null, null, q03VarM1997D2, 0L, null, null, jM8959o3, 0, false, 0, 0, null, null, k93Var, 24576, 48, 259944);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(z2);
                    }
                    k93Var2.m6090p(z);
                } else {
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0278hf((Object) re9Var, (Object) fm6Var, (Object) y73Var, w73Var, i, (byte) 15);
                }
            }

            /* JADX INFO: renamed from: k */
            public static final void m9738k(d16 d16Var, fm6 fm6Var, y73 y73Var, w73 w73Var, k93 k93Var, int i) {
                int i2;
                boolean z;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(587586781);
                if ((i & 6) == 0) {
                    i2 = ((i & 8) == 0 ? k93Var2.m6070f(d16Var) : k93Var2.m6074h(d16Var) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= (i & 64) == 0 ? k93Var2.m6070f(fm6Var) : k93Var2.m6074h(fm6Var) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= k93Var2.m6074h(y73Var) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    i2 |= k93Var2.m6074h(w73Var) ? 2048 : 1024;
                }
                int i3 = i2;
                if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
                    re9 re9Var = d16Var.f5359b;
                    String str = d16Var.f5358a;
                    boolean zContains = fm6Var.f9613m.contains(str);
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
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
                    tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                    tt4.m10369D(k93Var2);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                    ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 72.0f, 0.0f, 2);
                    lx0 lx0Var = fv7.f10115t;
                    C0853wz c0853wz = r00.f29640a;
                    cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var2, 48);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7966j);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    if4 if4Var = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    String strM5641b = jd4.m5641b(mc4.f21832p9, re9Var.f30383a);
                    tr7 tr7Var = new tr7(0);
                    boolean zM6074h = ((i3 & 896) == 256) | k93Var2.m6074h(re9Var);
                    Object objM6051Q = k93Var2.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (zM6074h || objM6051Q == c0769up) {
                        objM6051Q = new s24(y73Var, re9Var, (byte) 2);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7531R = ni0.m7531R(qp4.m8834C(if4Var, 0.985f, false, strM5641b, tr7Var, (w73) objM6051Q, 2), 0.0f, 12.0f, 1);
                    cu7 cu7VarM628a2 = au7.m628a(c0853wz, lx0Var, k93Var2, 48);
                    int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l3 = k93Var2.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var2, cu7VarM628a2);
                    tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
                    tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
                    byte b = re9.f30381p;
                    tb1.m10133a(re9Var, null, 0.0f, k93Var2, b, 6);
                    xo4.m12268c(k93Var2, ob8.m7974r(lb5Var, 14.0f));
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    tb1.m10136d(re9Var, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), k93Var2, b, 0);
                    k93Var2.m6090p(true);
                    pw8.m8565b(ec4.m2880a((dl8) kk8.f18160R.getValue(), new Object[0], k93Var2), null, tb1.f33635b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24576, 0, 261994);
                    k93Var2 = k93Var;
                    if (fm6Var.m3581a(str)) {
                        k93Var2.m6065c0(-1955969059);
                        z = false;
                        qp4.m8843b(w73Var, ob8.m7970n(lb5Var, 48.0f), !zContains, jd4.m5641b(mc4.f21390M6, re9Var.f30383a), null, e72.m2831y(-1596234520, new am6(zContains, re9Var, (byte) 0), k93Var2), k93Var2, ((i3 >> 9) & 14) | 196656, 16);
                        k93Var2.m6090p(false);
                    } else {
                        z = false;
                        k93Var2.m6065c0(-1955525077);
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(true);
                    String str2 = (String) fm6Var.f9615o.get(str);
                    if (str2 == null) {
                        k93Var2.m6065c0(-1701777568);
                        k93Var2.m6090p(z);
                    } else {
                        k93Var2.m6065c0(-1701777567);
                        long j = tb1.f33637d;
                        q03 q03VarM1997D = cp4.m1997D(k93Var2);
                        long jM8959o = qu4.m8959o(12);
                        long jM8959o2 = qu4.m8959o(18);
                        ob5 ob5VarM7533T = ni0.m7533T(lb5Var, 58.0f, 0.0f, 0.0f, 8.0f, 6);
                        Object objM6051Q2 = k93Var2.m6051Q();
                        if (objM6051Q2 == c0769up) {
                            objM6051Q2 = new lk6((byte) 8);
                            k93Var2.m6083l0(objM6051Q2);
                        }
                        pw8.m8565b(str2, e38.m2744b(ob5VarM7533T, z, (y73) objM6051Q2), j, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var, 24576, 48, 259944);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(z);
                    }
                    k93Var2.m6090p(true);
                } else {
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new C0278hf((Object) d16Var, (Object) fm6Var, (Object) y73Var, w73Var, i, (byte) 14);
                }
            }

            /* JADX INFO: renamed from: l */
            public static final void m9739l(final ua5 ua5Var, final boolean z, final boolean z2, final zy4 zy4Var, final y73 y73Var, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final se7 se7Var, final gy5 gy5Var, final m83 m83Var, final ob5 ob5Var, k93 k93Var, final int i, final int i2) {
                int i3;
                int i4;
                String str;
                boolean z3;
                Object objM7218f;
                boolean z4;
                k99 k99VarM11780Q;
                boolean z5;
                Object objM7218f2;
                boolean z6;
                k99 k99VarM11780Q2;
                boolean z7;
                ob5 ob5VarM2744b;
                w73 w73Var5;
                w73 w73Var6;
                w73 w73Var7;
                w73 w73Var8;
                ob5 ob5VarM8847f;
                boolean z8;
                k93 k93Var2 = k93Var;
                k93Var2.m6067d0(1234179642);
                if ((i & 6) == 0) {
                    i3 = ((i & 8) == 0 ? k93Var2.m6070f(ua5Var) : k93Var2.m6074h(ua5Var) ? 4 : 2) | i;
                } else {
                    i3 = i;
                }
                if ((i & 48) == 0) {
                    i3 |= k93Var2.m6072g(z) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i3 |= k93Var2.m6072g(z2) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    i3 |= k93Var2.m6066d(zy4Var.ordinal()) ? 2048 : 1024;
                }
                if ((i & 24576) == 0) {
                    i3 |= k93Var2.m6074h(y73Var) ? 16384 : 8192;
                }
                if ((i & 196608) == 0) {
                    i3 |= k93Var2.m6074h(w73Var) ? 131072 : 65536;
                }
                if ((i & 1572864) == 0) {
                    i3 |= k93Var2.m6074h(w73Var2) ? 1048576 : 524288;
                }
                if ((i & 12582912) == 0) {
                    i3 |= k93Var2.m6074h(w73Var3) ? 8388608 : 4194304;
                }
                if ((i & 100663296) == 0) {
                    i3 |= k93Var2.m6074h(w73Var4) ? 67108864 : 33554432;
                }
                if ((i & 805306368) == 0) {
                    i3 |= (i & 1073741824) == 0 ? k93Var2.m6070f(se7Var) : k93Var2.m6074h(se7Var) ? 536870912 : 268435456;
                }
                int i5 = i3;
                if ((i2 & 6) == 0) {
                    i4 = (k93Var2.m6070f(gy5Var) ? 4 : 2) | i2;
                } else {
                    i4 = i2;
                }
                if ((i2 & 48) == 0) {
                    i4 |= k93Var2.m6074h(m83Var) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i4 |= k93Var2.m6070f(ob5Var) ? 256 : 128;
                }
                if (k93Var2.m6053T(i5 & 1, ((i5 & 306783379) == 306783378 && (i4 & 147) == 146) ? false : true)) {
                    EnumC0218ft enumC0218ft = (EnumC0218ft) k93Var2.m6078j(qc4.f28609c);
                    if (ua5Var == null || (str = ua5Var.f35342c) == null || nl8.m7654p0(str)) {
                        str = null;
                    }
                    ef5 ef5VarM4851u = i15.m4851u(str, k93Var2);
                    Object objM6051Q = k93Var2.m6051Q();
                    C0769up c0769up = ti1.f33974a;
                    if (objM6051Q == c0769up) {
                        objM6051Q = new LinkedHashMap();
                        k93Var2.m6083l0(objM6051Q);
                    }
                    Map map = (Map) objM6051Q;
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (objM6051Q2 == c0769up) {
                        objM6051Q2 = i15.m4847q(null);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    ef5 ef5Var = (ef5) objM6051Q2;
                    boolean zM6070f = k93Var2.m6070f(str) | k93Var2.m6074h(map);
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q3 == c0769up) {
                        objM6051Q3 = new C0872xh(str, map, ef5Var, (nn1) null);
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    ni0.m7556k((m83) objM6051Q3, k93Var2, str);
                    bc1 bc1Var = (bc1) ef5Var.getValue();
                    int i6 = i4;
                    String str2 = str;
                    jg8 jg8VarM12565a = ya8.m12565a(bc1Var != null ? bc1Var.f2457a : jo7.m5801h(4286941573L), x11.m11780Q(qc4.m8695a(enumC0218ft, 900), 0, null, 6), "artwork_light_color", k93Var2, 384, 8);
                    jg8 jg8VarM8873b = AbstractC0622qr.m8873b((str2 == null || ((bc1) ef5Var.getValue()) == null) ? 0.0f : 1.0f, x11.m11780Q(qc4.m8695a(enumC0218ft, 700), 0, null, 6), "artwork_light_strength", k93Var, 3072, 20);
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (objM6051Q4 == c0769up) {
                        objM6051Q4 = i15.m4847q(null);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    ef5 ef5Var2 = (ef5) objM6051Q4;
                    boolean z9 = (i5 & 14) == 4 || ((i5 & 8) != 0 && k93Var.m6074h(ua5Var));
                    Object objM6051Q5 = k93Var.m6051Q();
                    if (z9 || objM6051Q5 == c0769up) {
                        objM6051Q5 = new C0905yd(ua5Var, ef5Var2, null, (byte) 22);
                        k93Var.m6083l0(objM6051Q5);
                    }
                    ni0.m7556k((m83) objM6051Q5, k93Var, ua5Var);
                    boolean z10 = z2 && ua5Var != null;
                    Object objM6051Q6 = k93Var.m6051Q();
                    if (objM6051Q6 == c0769up) {
                        objM6051Q6 = new jf5(Boolean.FALSE);
                        k93Var.m6083l0(objM6051Q6);
                    }
                    jf5 jf5Var = (jf5) objM6051Q6;
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    Boolean boolValueOf2 = Boolean.valueOf(ua5Var != null);
                    boolean zM6074h = k93Var.m6074h(jf5Var) | k93Var.m6072g(z10);
                    Object objM6051Q7 = k93Var.m6051Q();
                    if (zM6074h || objM6051Q7 == c0769up) {
                        objM6051Q7 = new o63(jf5Var, z10, null, (byte) 1);
                        k93Var.m6083l0(objM6051Q7);
                    }
                    ni0.m7558l(boolValueOf, boolValueOf2, (m83) objM6051Q7, k93Var);
                    b89 b89VarM6448C = l14.m6448C(jf5Var, "mini-player-visibility", k93Var, 48);
                    b89 b89VarM6453H = l14.m6453H(Boolean.valueOf(z), "bottom-navigation-visibility", k93Var, ((i5 >> 3) & 14) | 48, 0);
                    iv0 iv0Var = b89VarM6453H.f2274a;
                    l99 l99Var = kg3.f17821B;
                    boolean zM963h = b89VarM6448C.m963h();
                    iv0 iv0Var2 = b89VarM6448C.f2274a;
                    if (zM963h) {
                        z10 = z10;
                        z3 = false;
                        objM7218f = ml1.m7218f(k93Var, 1666827533, false, iv0Var2);
                    } else {
                        k93Var.m6065c0(1666573488);
                        boolean zM6070f2 = k93Var.m6070f(b89VarM6448C);
                        objM7218f = k93Var.m6051Q();
                        if (zM6070f2 || objM7218f == c0769up) {
                            nd8 nd8VarM4155c = gm7.m4155c();
                            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
                            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
                            try {
                                Object objMo5295h1 = iv0Var2.mo5295h1();
                                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                                k93Var.m6083l0(objMo5295h1);
                                objM7218f = objMo5295h1;
                            } catch (Throwable th) {
                                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                                throw th;
                            }
                        }
                        z3 = false;
                        k93Var.m6090p(false);
                    }
                    boolean zBooleanValue = ((Boolean) objM7218f).booleanValue();
                    k93Var.m6065c0(1487783524);
                    float f = zBooleanValue ? 1.0f : 0.0f;
                    k93Var.m6090p(z3);
                    Float fValueOf = Float.valueOf(f);
                    boolean zM6070f3 = k93Var.m6070f(b89VarM6448C);
                    Object objM6051Q8 = k93Var.m6051Q();
                    if (zM6070f3 || objM6051Q8 == c0769up) {
                        objM6051Q8 = ae8.m271b(new d91(b89VarM6448C, (byte) 18));
                        k93Var.m6083l0(objM6051Q8);
                    }
                    boolean zBooleanValue2 = ((Boolean) ((jg8) objM6051Q8).getValue()).booleanValue();
                    k93Var.m6065c0(1487783524);
                    float f2 = zBooleanValue2 ? 1.0f : 0.0f;
                    k93Var.m6090p(false);
                    Float fValueOf2 = Float.valueOf(f2);
                    boolean zM6070f4 = k93Var.m6070f(b89VarM6448C);
                    Object objM6051Q9 = k93Var.m6051Q();
                    if (zM6070f4 || objM6051Q9 == c0769up) {
                        objM6051Q9 = ae8.m271b(new d91(b89VarM6448C, (byte) 19));
                        k93Var.m6083l0(objM6051Q9);
                    }
                    w79 w79Var = (w79) ((jg8) objM6051Q9).getValue();
                    w79Var.getClass();
                    k93Var.m6065c0(-5640343);
                    if (((Boolean) w79Var.mo6383d()).booleanValue()) {
                        z4 = false;
                        k99VarM11780Q = x11.m11780Q(qc4.m8695a(enumC0218ft, 300), 0, qc4.f28607a, 2);
                    } else {
                        z4 = false;
                        k99VarM11780Q = x11.m11780Q(qc4.m8695a(enumC0218ft, 200), 0, qc4.f28608b, 2);
                    }
                    k99 k99Var = k99VarM11780Q;
                    k93Var.m6090p(z4);
                    boolean z11 = z10;
                    y79 y79VarM6468p = l14.m6468p(b89VarM6448C, fValueOf, fValueOf2, k99Var, l99Var, k93Var, 196608);
                    if (b89VarM6453H.m963h()) {
                        z5 = false;
                        objM7218f2 = ml1.m7218f(k93Var, 1666827533, false, iv0Var);
                    } else {
                        k93Var.m6065c0(1666573488);
                        boolean zM6070f5 = k93Var.m6070f(b89VarM6453H);
                        objM7218f2 = k93Var.m6051Q();
                        if (zM6070f5 || objM7218f2 == c0769up) {
                            nd8 nd8VarM4155c2 = gm7.m4155c();
                            y73 y73VarMo1705e2 = nd8VarM4155c2 != null ? nd8VarM4155c2.mo1705e() : null;
                            nd8 nd8VarM4156d2 = gm7.m4156d(nd8VarM4155c2);
                            try {
                                Object objMo5295h2 = iv0Var.mo5295h1();
                                gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e2);
                                k93Var.m6083l0(objMo5295h2);
                                objM7218f2 = objMo5295h2;
                            } catch (Throwable th2) {
                                gm7.m4158f(nd8VarM4155c2, nd8VarM4156d2, y73VarMo1705e2);
                                throw th2;
                            }
                        }
                        z5 = false;
                        k93Var.m6090p(false);
                    }
                    boolean zBooleanValue3 = ((Boolean) objM7218f2).booleanValue();
                    k93Var.m6065c0(1462144096);
                    float f3 = zBooleanValue3 ? 1.0f : 0.0f;
                    k93Var.m6090p(z5);
                    Float fValueOf3 = Float.valueOf(f3);
                    boolean zM6070f6 = k93Var.m6070f(b89VarM6453H);
                    Object objM6051Q10 = k93Var.m6051Q();
                    if (zM6070f6 || objM6051Q10 == c0769up) {
                        objM6051Q10 = ae8.m271b(new d91(b89VarM6453H, (byte) 20));
                        k93Var.m6083l0(objM6051Q10);
                    }
                    boolean zBooleanValue4 = ((Boolean) ((jg8) objM6051Q10).getValue()).booleanValue();
                    k93Var.m6065c0(1462144096);
                    float f4 = zBooleanValue4 ? 1.0f : 0.0f;
                    k93Var.m6090p(false);
                    Float fValueOf4 = Float.valueOf(f4);
                    boolean zM6070f7 = k93Var.m6070f(b89VarM6453H);
                    Object objM6051Q11 = k93Var.m6051Q();
                    if (zM6070f7 || objM6051Q11 == c0769up) {
                        objM6051Q11 = ae8.m271b(new d91(b89VarM6453H, (byte) 21));
                        k93Var.m6083l0(objM6051Q11);
                    }
                    w79 w79Var2 = (w79) ((jg8) objM6051Q11).getValue();
                    w79Var2.getClass();
                    k93Var.m6065c0(-31279771);
                    if (((Boolean) w79Var2.mo6383d()).booleanValue()) {
                        z6 = false;
                        k99VarM11780Q2 = x11.m11780Q(qc4.m8695a(enumC0218ft, 300), 0, qc4.f28607a, 2);
                    } else {
                        z6 = false;
                        k99VarM11780Q2 = x11.m11780Q(qc4.m8695a(enumC0218ft, 200), 0, qc4.f28608b, 2);
                    }
                    k93Var.m6090p(z6);
                    y79 y79VarM6468p2 = l14.m6468p(b89VarM6453H, fValueOf3, fValueOf4, k99VarM11780Q2, l99Var, k93Var, 196608);
                    boolean z12 = z11 || ((Boolean) iv0Var2.mo5295h1()).booleanValue() || b89VarM6448C.m962g();
                    boolean z13 = z || ((Boolean) iv0Var.mo5295h1()).booleanValue() || b89VarM6453H.m962g();
                    WeakHashMap weakHashMap = nn9.f24117w;
                    C0363jr c0363jr = s05.m9513l(k93Var).f24122e;
                    int i7 = c0363jr.m5833e().f24595d;
                    boolean zM6070f8 = k93Var.m6070f(y79VarM6468p) | k93Var.m6070f(y79VarM6468p2) | k93Var.m6066d(i7);
                    Object objM6051Q12 = k93Var.m6051Q();
                    if (zM6070f8 || objM6051Q12 == c0769up) {
                        objM6051Q12 = new wy4(y79VarM6468p, y79VarM6468p2, i7);
                        k93Var.m6083l0(objM6051Q12);
                    }
                    s15 s15Var = (s15) objM6051Q12;
                    int i8 = i6 >> 3;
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
                    tt4.m10372G(fv7.f10075F, k93Var, s15Var);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    ua5 ua5Var2 = ua5Var == null ? (ua5) ef5Var2.getValue() : ua5Var;
                    lb5 lb5Var = lb5.f19503i;
                    if (!z12 || ua5Var2 == null) {
                        k93Var2 = k93Var;
                        z7 = true;
                        k93Var2.m6065c0(-1693349295);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var.m6065c0(-1694747550);
                        long j = ((bc1) jg8VarM12565a.getValue()).f2457a;
                        float fFloatValue = ((Number) jg8VarM8873b.getValue()).floatValue();
                        boolean zM6070f9 = k93Var.m6070f(ef5VarM4851u) | k93Var.m6074h(map);
                        Object objM6051Q13 = k93Var.m6051Q();
                        if (zM6070f9 || objM6051Q13 == c0769up) {
                            objM6051Q13 = new zq4(ef5VarM4851u, map, ef5Var, (byte) 1);
                            k93Var.m6083l0(objM6051Q13);
                        }
                        m83 m83Var2 = (m83) objM6051Q13;
                        if (z11) {
                            w73Var5 = w73Var;
                            w73Var8 = w73Var4;
                            w73Var6 = w73Var2;
                            w73Var7 = w73Var3;
                        } else {
                            w73Var5 = null;
                            w73Var6 = null;
                            w73Var7 = null;
                            w73Var8 = null;
                        }
                        int i9 = i6 & 14;
                        w73 w73Var9 = w73Var5;
                        boolean zM6072g = k93Var.m6072g(z11) | (i9 == 4);
                        Object objM6051Q14 = k93Var.m6051Q();
                        if (zM6072g || objM6051Q14 == c0769up) {
                            objM6051Q14 = new aw0(z11, gy5Var, (byte) 4);
                            k93Var.m6083l0(objM6051Q14);
                        }
                        w73 w73Var10 = (w73) objM6051Q14;
                        ob5 ob5VarM11837F = C0860x5.m11837F(lb5Var, c76.f3815i);
                        if (z11) {
                            w73Var10 = w73Var10;
                            k93Var.m6065c0(-193178759);
                            k93Var.m6090p(false);
                            ob5VarM8847f = lb5Var;
                        } else {
                            k93Var.m6065c0(-193179734);
                            Object objM6051Q15 = k93Var.m6051Q();
                            if (objM6051Q15 == c0769up) {
                                objM6051Q15 = new yx4((byte) 4);
                                k93Var.m6083l0(objM6051Q15);
                            }
                            ob5VarM8847f = qp4.m8847f(e38.m2744b(lb5Var, false, (y73) objM6051Q15));
                            k93Var.m6090p(false);
                        }
                        ob5 ob5VarM7530Q = ni0.m7530Q(ob5VarM11837F.mo6714D(ob5VarM8847f), 24.0f, 20.0f);
                        boolean z14 = i9 == 4;
                        Object objM6051Q16 = k93Var.m6051Q();
                        if (z14 || objM6051Q16 == c0769up) {
                            z8 = true;
                            objM6051Q16 = new hs0(gy5Var, (byte) 1);
                            k93Var.m6083l0(objM6051Q16);
                        } else {
                            z8 = true;
                        }
                        ua5 ua5Var3 = ua5Var2;
                        z7 = z8;
                        m9733f(ua5Var3, j, fFloatValue, m83Var2, w73Var9, w73Var6, w73Var7, w73Var8, w73Var10, se7Var, m83Var, z14.m12788B(ob5VarM7530Q, (y73) objM6051Q16), k93Var, i5 & 1879048192, i8 & 14);
                        k93Var2 = k93Var;
                        k93Var2.m6090p(false);
                    }
                    if (z13) {
                        k93Var2.m6065c0(-1693206757);
                        long j2 = ((bc1) jg8VarM12565a.getValue()).f2457a;
                        float fFloatValue2 = ((Number) jg8VarM8873b.getValue()).floatValue();
                        ob5 ob5VarM11837F2 = C0860x5.m11837F(lb5Var, c76.f3816j);
                        if (z) {
                            k93Var2.m6065c0(-193156647);
                            k93Var2.m6090p(false);
                            ob5VarM2744b = lb5Var;
                        } else {
                            k93Var2.m6065c0(-193157994);
                            Object objM6051Q17 = k93Var2.m6051Q();
                            if (objM6051Q17 == c0769up) {
                                objM6051Q17 = new yx4((byte) 5);
                                k93Var2.m6083l0(objM6051Q17);
                            }
                            ob5VarM2744b = e38.m2744b(lb5Var, false, (y73) objM6051Q17);
                            k93Var2.m6090p(false);
                        }
                        m9729b(zy4Var, y73Var, j2, fFloatValue2, z, ob5VarM11837F2.mo6714D(ob5VarM2744b), k93Var2, ((i5 >> 9) & 126) | ((i5 << 9) & 57344));
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(-1692847343);
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(z7);
                } else {
                    k93Var2.m6056W();
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new m83() { // from class: hy4
                        @Override // p000.m83
                        /* JADX INFO: renamed from: o */
                        public final Object mo5o(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM4828F = i15.m4828F(i | 1);
                            int iM4828F2 = i15.m4828F(i2);
                            sd5.m9739l(ua5Var, z, z2, zy4Var, y73Var, w73Var, w73Var2, w73Var3, w73Var4, se7Var, gy5Var, m83Var, ob5Var, (k93) obj, iM4828F, iM4828F2);
                            return dc9.f5870a;
                        }
                    };
                }
            }

            /* JADX WARN: Code duplicated, block: B:182:0x0427  */
            /* JADX WARN: Code duplicated, block: B:185:0x042c  */
            /* JADX WARN: Code duplicated, block: B:217:0x0505  */
            /* JADX INFO: renamed from: m */
            public static final void m9740m(fm6 fm6Var, w73 w73Var, y73 y73Var, w73 w73Var2, y73 y73Var2, y73 y73Var3, y73 y73Var4, w73 w73Var3, ob5 ob5Var, k93 k93Var, int i) {
                int i2;
                final y73 y73Var5;
                final y73 y73Var6;
                ob5 ob5Var2;
                int i3;
                Object next;
                Object next2;
                int i4;
                nn1 nn1Var;
                int i5;
                d16 d16Var;
                final ef5 ef5Var;
                C0769up c0769up;
                Object uj2Var;
                int i6;
                lb5 lb5Var;
                C0769up c0769up2;
                byte b;
                int i7;
                int i8;
                boolean zM6070f;
                Object objM6051Q;
                fm6 fm6Var2 = fm6Var;
                final y73 y73Var7 = y73Var4;
                k93 k93Var2 = k93Var;
                boolean z = fm6Var2.f9605e;
                String str = fm6Var2.f9603c;
                Set set = fm6Var2.f9607g;
                String str2 = fm6Var2.f9601a;
                boolean z2 = fm6Var2.f9610j;
                w73Var.getClass();
                y73Var.getClass();
                w73Var2.getClass();
                y73Var2.getClass();
                y73Var3.getClass();
                y73Var7.getClass();
                w73Var3.getClass();
                k93Var2.m6067d0(1545031915);
                if ((i & 6) == 0) {
                    i2 = ((i & 8) == 0 ? k93Var2.m6070f(fm6Var2) : k93Var2.m6074h(fm6Var2) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= k93Var2.m6074h(w73Var) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= k93Var2.m6074h(y73Var) ? 256 : 128;
                }
                if ((i & 3072) == 0) {
                    i2 |= k93Var2.m6074h(w73Var2) ? 2048 : 1024;
                }
                if ((i & 24576) == 0) {
                    i2 |= k93Var2.m6074h(y73Var2) ? 16384 : 8192;
                }
                if ((i & 196608) == 0) {
                    i2 |= k93Var2.m6074h(y73Var3) ? 131072 : 65536;
                }
                if ((i & 1572864) == 0) {
                    i2 |= k93Var2.m6074h(y73Var7) ? 1048576 : 524288;
                }
                if ((i & 12582912) == 0) {
                    i2 |= k93Var2.m6074h(w73Var3) ? 8388608 : 4194304;
                }
                int i9 = i2 | 100663296;
                if (k93Var2.m6053T(i9 & 1, (i9 & 38347923) != 38347922)) {
                    Boolean boolM3583d = fm6Var2.m3583d();
                    boolean zM6070f2 = k93Var2.m6070f(str2);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    C0769up c0769up3 = ti1.f33974a;
                    if (zM6070f2 || objM6051Q2 == c0769up3) {
                        objM6051Q2 = i15.m4847q(null);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    final ef5 ef5Var2 = (ef5) objM6051Q2;
                    boolean zM6070f3 = k93Var2.m6070f(str2);
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (zM6070f3 || objM6051Q3 == c0769up3) {
                        objM6051Q3 = i15.m4847q(null);
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    ef5 ef5Var3 = (ef5) objM6051Q3;
                    Iterator it = fm6Var2.f9604d.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            i3 = i9;
                            next = null;
                            break;
                        }
                        next = it.next();
                        Iterator it2 = it;
                        i3 = i9;
                        if (z14.m12812k(((re9) next).f30389g, (String) ef5Var2.getValue())) {
                            break;
                        }
                        it = it2;
                        i9 = i3;
                    }
                    final re9 re9Var = (re9) next;
                    Iterator it3 = fm6Var2.f9612l.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it3.next();
                        Iterator it4 = it3;
                        if (z14.m12812k(((d16) next2).f5358a, (String) ef5Var3.getValue())) {
                            break;
                        } else {
                            it3 = it4;
                        }
                    }
                    d16 d16Var2 = (d16) next2;
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    int i10 = i3 & 14;
                    boolean zM6074h = (i10 == 4 || ((i3 & 8) != 0 && k93Var2.m6074h(fm6Var2))) | k93Var2.m6074h(re9Var) | k93Var2.m6070f(ef5Var2);
                    Object objM6051Q4 = k93Var2.m6051Q();
                    if (zM6074h || objM6051Q4 == c0769up3) {
                        i4 = i10;
                        nn1Var = null;
                        i5 = 4;
                        objM6051Q4 = new C0872xh(fm6Var2, re9Var, ef5Var2, null, (byte) 28);
                        k93Var2.m6083l0(objM6051Q4);
                    } else {
                        i4 = i10;
                        nn1Var = null;
                        i5 = 4;
                    }
                    byte b2 = re9.f30381p;
                    ni0.m7560m(boolValueOf, re9Var, str, (m83) objM6051Q4, k93Var2);
                    Boolean boolValueOf2 = Boolean.valueOf(z2);
                    boolean zM6074h2 = (i4 == i5 || ((i3 & 8) != 0 && k93Var2.m6074h(fm6Var2))) | k93Var2.m6074h(d16Var2) | k93Var2.m6070f(ef5Var3);
                    Object objM6051Q5 = k93Var2.m6051Q();
                    if (zM6074h2) {
                        d16Var = d16Var2;
                        ef5Var = ef5Var3;
                        c0769up = c0769up3;
                        C0872xh c0872xh = new C0872xh(fm6Var2, d16Var, ef5Var, nn1Var, (byte) 29);
                        k93Var2.m6083l0(c0872xh);
                        objM6051Q5 = c0872xh;
                    } else if (objM6051Q5 == c0769up3) {
                        c0769up3 = c0769up3;
                        d16Var = d16Var2;
                        ef5Var = ef5Var3;
                        c0769up = c0769up3;
                        C0872xh c0872xh2 = new C0872xh(fm6Var2, d16Var, ef5Var, nn1Var, (byte) 29);
                        k93Var2.m6083l0(c0872xh2);
                        objM6051Q5 = c0872xh2;
                    } else {
                        d16Var = d16Var2;
                        ef5Var = ef5Var3;
                        c0769up = c0769up3;
                    }
                    c16 c16Var = d16.Companion;
                    ni0.m7558l(boolValueOf2, d16Var, (m83) objM6051Q5, k93Var2);
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var2, 1.0f);
                    long j = tb1.f33634a;
                    nk3 nk3Var = e65.f7205r;
                    ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(j15.m5470z(j15.m5440H(C0863x8.m11969p(ob5VarM7960d, j, nk3Var))), 24.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 14.0f, 5);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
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
                    tb1.m10134b((i3 >> 3) & 14, w73Var, k93Var2);
                    if4 if4Var = new if4(1.0f, true);
                    iw5 iw5VarM7566p = ni0.m7566p(0.0f, 24.0f, 0.0f, 18.0f, 5);
                    int i11 = i3 & 896;
                    boolean zM6070f4 = (i4 == 4 || ((i3 & 8) != 0 && k93Var2.m6074h(fm6Var2))) | k93Var2.m6070f(boolM3583d) | ((57344 & i3) == 16384) | ((29360128 & i3) == 8388608) | (i11 == 256) | k93Var2.m6070f(ef5Var2) | k93Var2.m6070f(ef5Var);
                    Object objM6051Q6 = k93Var2.m6051Q();
                    if (zM6070f4 || objM6051Q6 == c0769up) {
                        y73Var5 = y73Var;
                        i6 = i11;
                        ef5 ef5Var4 = ef5Var;
                        uj2Var = new uj2(fm6Var2, boolM3583d, y73Var2, w73Var3, y73Var5, ef5Var2, ef5Var4);
                        ef5Var = ef5Var4;
                        k93Var2.m6083l0(uj2Var);
                    } else {
                        i6 = i11;
                        uj2Var = objM6051Q6;
                        y73Var5 = y73Var;
                    }
                    C0769up c0769up4 = c0769up;
                    final d16 d16Var3 = d16Var;
                    zl5.m13026e(if4Var, null, iw5VarM7566p, null, null, null, false, null, (y73) uj2Var, k93Var, 384, 506);
                    k93Var2 = k93Var;
                    if (fm6Var.m3584e()) {
                        k93Var2.m6065c0(-1770431537);
                        lb5Var = lb5Var2;
                        qp4.m8843b(w73Var2, C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 56.0f), ot7.m8136b(30.0f)), tb1.f33636c, nk3Var), !z && fm6Var.m3584e() && set.isEmpty(), jd4.m5641b(mc4.f21917v, new Object[0]), null, kf2.f17760l, k93Var2, ((i3 >> 9) & 14) | 196608, 16);
                        k93Var2 = k93Var2;
                        k93Var2.m6090p(false);
                    } else {
                        lb5Var = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x03c7: MOVE (r0v43 'lb5Var' lb5) = (r32v2 lb5) (LINE:968) in method: sd5.m(fm6, w73, y73, w73, y73, y73, y73, w73, ob5, k93, int):void, file: classes.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r32v2 lb5
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 1499
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.sd5.m9740m(fm6, w73, y73, w73, y73, y73, y73, w73, ob5, k93, int):void");
                    }

                    /* JADX INFO: renamed from: n */
                    public static final void m9741n(w73 w73Var, bh1 bh1Var, k93 k93Var, int i) {
                        int i2;
                        w73Var.getClass();
                        k93Var.m6067d0(-41520165);
                        if ((i & 6) == 0) {
                            i2 = (k93Var.m6074h(w73Var) ? 4 : 2) | i;
                        } else {
                            i2 = i;
                        }
                        if ((i & 48) == 0) {
                            i2 |= k93Var.m6074h(bh1Var) ? 32 : 16;
                        }
                        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
                            b04.m765c(w73Var, i15.m4850t(), e72.m2831y(-1704511950, new C0388kf(bh1Var, (byte) 5), k93Var), k93Var, (i2 & 14) | 384);
                        } else {
                            k93Var.m6056W();
                        }
                        hj7 hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new C0773ut(w73Var, bh1Var, i, (byte) 19);
                        }
                    }

                    /* JADX INFO: renamed from: o */
                    public static final r37 m9742o(String str) {
                        p37 p37Var = p37.f26756l;
                        if (nl8.m7654p0(str)) {
                            fr2.m3618q("Blank serial names are prohibited");
                            return null;
                        }
                        Object it = ((k71) s37.f31517a.values()).iterator();
                        while (((f05) it).hasNext()) {
                            a74 a74Var = (a74) ((d05) it).next();
                            if (str.equals(a74Var.mo24e().mo3220a())) {
                                StringBuilder sbM8188p = ov6.m8188p("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                                sbM8188p.append(fk7.m3566a(a74Var.getClass()).m8338d());
                                sbM8188p.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                                fr2.m3618q(ol8.m8084J(sbM8188p.toString()));
                                return null;
                            }
                        }
                        return new r37(str, p37Var);
                    }

                    /* JADX INFO: renamed from: p */
                    public static final void m9743p(final ob5 ob5Var, bh1 bh1Var, bh1 bh1Var2, bh1 bh1Var3, bh1 bh1Var4, int i, final long j, long j2, ac9 ac9Var, final bh1 bh1Var5, k93 k93Var, final int i2) {
                        final bh1 bh1Var6;
                        final bh1 bh1Var7;
                        final bh1 bh1Var8;
                        final bh1 bh1Var9;
                        final int i3;
                        final long j3;
                        final ac9 ac9Var2;
                        bh1 bh1Var10;
                        bh1 bh1Var11;
                        bh1 bh1Var12;
                        bh1 bh1Var13;
                        long j4;
                        int i4;
                        ac9 ac9Var3;
                        k93Var.m6067d0(-1211482744);
                        int i5 = i2 | 37973424;
                        if (k93Var.m6053T(i5 & 1, (306783379 & i5) != 306783378)) {
                            k93Var.m6058Y();
                            if ((i2 & 1) == 0 || k93Var.m6036B()) {
                                bh1 bh1Var14 = ni0.f23865z;
                                bh1 bh1Var15 = ni0.f23842A;
                                bh1 bh1Var16 = ni0.f23843B;
                                bh1 bh1Var17 = ni0.f23844C;
                                long jM8380a = pc1.m8380a(j, k93Var);
                                WeakHashMap weakHashMap = nn9.f24117w;
                                bh1Var10 = bh1Var14;
                                bh1Var11 = bh1Var15;
                                bh1Var12 = bh1Var16;
                                bh1Var13 = bh1Var17;
                                j4 = jM8380a;
                                i4 = 2;
                                ac9Var3 = new ac9(s05.m9513l(k93Var).f24124g, s05.m9513l(k93Var).f24119b);
                            } else {
                                k93Var.m6056W();
                                bh1Var10 = bh1Var;
                                bh1Var11 = bh1Var2;
                                bh1Var12 = bh1Var3;
                                bh1Var13 = bh1Var4;
                                i4 = i;
                                j4 = j2;
                                ac9Var3 = ac9Var;
                            }
                            k93Var.m6091q();
                            boolean zM6070f = k93Var.m6070f(ac9Var3);
                            Object objM6051Q = k93Var.m6051Q();
                            Object obj = ti1.f33974a;
                            if (zM6070f || objM6051Q == obj) {
                                objM6051Q = new mf5(ac9Var3);
                                k93Var.m6083l0(objM6051Q);
                            }
                            mf5 mf5Var = (mf5) objM6051Q;
                            boolean zM6070f2 = k93Var.m6070f(mf5Var) | k93Var.m6070f(ac9Var3);
                            Object objM6051Q2 = k93Var.m6051Q();
                            if (zM6070f2 || objM6051Q2 == obj) {
                                objM6051Q2 = new xw7(mf5Var, ac9Var3, (byte) 0);
                                k93Var.m6083l0(objM6051Q2);
                            }
                            to8.m10351a(yb4.m12596z(ob5Var, (y73) objM6051Q2), null, j, j4, 0.0f, 0.0f, null, e72.m2831y(848889571, new zl0(i4, bh1Var10, bh1Var5, bh1Var12, bh1Var13, mf5Var, bh1Var11), k93Var), k93Var, 12583296, 114);
                            i3 = i4;
                            bh1Var6 = bh1Var10;
                            bh1Var8 = bh1Var12;
                            bh1Var9 = bh1Var13;
                            bh1Var7 = bh1Var11;
                            j3 = j4;
                            ac9Var2 = ac9Var3;
                        } else {
                            k93Var.m6056W();
                            bh1Var6 = bh1Var;
                            bh1Var7 = bh1Var2;
                            bh1Var8 = bh1Var3;
                            bh1Var9 = bh1Var4;
                            i3 = i;
                            j3 = j2;
                            ac9Var2 = ac9Var;
                        }
                        hj7 hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83(bh1Var6, bh1Var7, bh1Var8, bh1Var9, i3, j, j3, ac9Var2, bh1Var5, i2) { // from class: zw7

                                /* JADX INFO: renamed from: j */
                                public final /* synthetic */ bh1 f44025j;

                                /* JADX INFO: renamed from: k */
                                public final /* synthetic */ bh1 f44026k;

                                /* JADX INFO: renamed from: l */
                                public final /* synthetic */ bh1 f44027l;

                                /* JADX INFO: renamed from: m */
                                public final /* synthetic */ bh1 f44028m;

                                /* JADX INFO: renamed from: n */
                                public final /* synthetic */ byte f44029n;

                                /* JADX INFO: renamed from: o */
                                public final /* synthetic */ long f44030o;

                                /* JADX INFO: renamed from: p */
                                public final /* synthetic */ long f44031p;

                                /* JADX INFO: renamed from: q */
                                public final /* synthetic */ ac9 f44032q;

                                /* JADX INFO: renamed from: r */
                                public final /* synthetic */ bh1 f44033r;

                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj2, Object obj3) {
                                    ((Integer) obj3).getClass();
                                    int iM4828F = i15.m4828F(806879239);
                                    sd5.m9743p(this.f44024i, this.f44025j, this.f44026k, this.f44027l, this.f44028m, this.f44029n, this.f44030o, this.f44031p, this.f44032q, this.f44033r, (k93) obj2, iM4828F);
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }

                    /* JADX INFO: renamed from: q */
                    public static final void m9744q(final int i, bh1 bh1Var, bh1 bh1Var2, bh1 bh1Var3, bh1 bh1Var4, final fm9 fm9Var, bh1 bh1Var5, k93 k93Var, int i2) {
                        k93Var.m6067d0(-280287501);
                        int i3 = i2 | (k93Var.m6066d(i) ? 4 : 2) | (k93Var.m6074h(bh1Var) ? 32 : 16) | (k93Var.m6074h(bh1Var2) ? 256 : 128) | (k93Var.m6074h(bh1Var3) ? 2048 : 1024) | (k93Var.m6074h(bh1Var4) ? 16384 : 8192) | (k93Var.m6070f(fm9Var) ? 131072 : 65536) | (k93Var.m6074h(bh1Var5) ? 1048576 : 524288);
                        if (k93Var.m6053T(i3 & 1, (599187 & i3) != 599186)) {
                            Object objM6051Q = k93Var.m6051Q();
                            Object obj = ti1.f33974a;
                            if (objM6051Q == obj) {
                                objM6051Q = new bx7();
                                k93Var.m6083l0(objM6051Q);
                            }
                            final bx7 bx7Var = (bx7) objM6051Q;
                            boolean z = (i3 & 112) == 32;
                            Object objM6051Q2 = k93Var.m6051Q();
                            if (z || objM6051Q2 == obj) {
                                objM6051Q2 = new bh1(605195056, true, new C0388kf(bh1Var, (byte) 6));
                                k93Var.m6083l0(objM6051Q2);
                            }
                            final m83 m83Var = (m83) objM6051Q2;
                            boolean z2 = (i3 & 7168) == 2048;
                            Object objM6051Q3 = k93Var.m6051Q();
                            if (z2 || objM6051Q3 == obj) {
                                objM6051Q3 = new bh1(418899191, true, new C0388kf(bh1Var3, (byte) 7));
                                k93Var.m6083l0(objM6051Q3);
                            }
                            final m83 m83Var2 = (m83) objM6051Q3;
                            boolean z3 = (57344 & i3) == 16384;
                            Object objM6051Q4 = k93Var.m6051Q();
                            if (z3 || objM6051Q4 == obj) {
                                objM6051Q4 = new bh1(338600263, true, new C0388kf(bh1Var4, (byte) 8));
                                k93Var.m6083l0(objM6051Q4);
                            }
                            final m83 m83Var3 = (m83) objM6051Q4;
                            boolean z4 = (i3 & 896) == 256;
                            Object objM6051Q5 = k93Var.m6051Q();
                            if (z4 || objM6051Q5 == obj) {
                                objM6051Q5 = new bh1(-1776388365, true, new iw3(bh1Var2, bx7Var, (byte) 24));
                                k93Var.m6083l0(objM6051Q5);
                            }
                            final m83 m83Var4 = (m83) objM6051Q5;
                            boolean z5 = (i3 & 3670016) == 1048576;
                            Object objM6051Q6 = k93Var.m6051Q();
                            if (z5 || objM6051Q6 == obj) {
                                objM6051Q6 = new bh1(-1731662488, true, new C0388kf(bh1Var5, (byte) 9));
                                k93Var.m6083l0(objM6051Q6);
                            }
                            final m83 m83Var5 = (m83) objM6051Q6;
                            boolean zM6070f = ((i3 & 458752) == 131072) | k93Var.m6070f(m83Var) | k93Var.m6070f(m83Var2) | k93Var.m6070f(m83Var3) | ((i3 & 14) == 4) | k93Var.m6070f(m83Var5) | k93Var.m6070f(m83Var4);
                            Object objM6051Q7 = k93Var.m6051Q();
                            if (zM6070f || objM6051Q7 == obj) {
                                Object obj2 = new m83() { // from class: ax7
                                    @Override // p000.m83
                                    /* JADX INFO: renamed from: o */
                                    public final Object mo5o(Object obj3, Object obj4) {
                                        int iMo849H0;
                                        int iMo849H1;
                                        xs2 xs2Var;
                                        boolean z6;
                                        final Integer numValueOf;
                                        int i4;
                                        int iIntValue;
                                        int iMo849H2;
                                        int iMo238c;
                                        final wm8 wm8Var = (wm8) obj3;
                                        nl1 nl1Var = (nl1) obj4;
                                        final int iM7603h = nl1.m7603h(nl1Var.f24018a);
                                        final int iM7602g = nl1.m7602g(nl1Var.f24018a);
                                        long jM7596a = nl1.m7596a(nl1Var.f24018a, 0, 0, 0, 0, 10);
                                        ce4 layoutDirection = wm8Var.getLayoutDirection();
                                        final fm9 fm9Var2 = fm9Var;
                                        int iMo239d = fm9Var2.mo239d(wm8Var, layoutDirection);
                                        int iMo237b = fm9Var2.mo237b(wm8Var, wm8Var.getLayoutDirection());
                                        int iMo238c2 = fm9Var2.mo238c(wm8Var);
                                        final l36 l36VarMo30s = ((o15) xb1.m12058i0(wm8Var.mo1150C(m83Var, cx7.f5249i))).mo30s(jM7596a);
                                        int i5 = (-iMo239d) - iMo237b;
                                        int i6 = -iMo238c2;
                                        final l36 l36VarMo30s2 = ((o15) xb1.m12058i0(wm8Var.mo1150C(m83Var2, cx7.f5251k))).mo30s(ol1.m8079i(i5, i6, jM7596a));
                                        final l36 l36VarMo30s3 = ((o15) xb1.m12058i0(wm8Var.mo1150C(m83Var3, cx7.f5252l))).mo30s(ol1.m8079i(i5, i6, jM7596a));
                                        int i7 = l36VarMo30s3.f19043i;
                                        byte b = i;
                                        if (i7 == 0 && l36VarMo30s3.f19044j == 0) {
                                            xs2Var = null;
                                            z6 = false;
                                        } else {
                                            int i8 = l36VarMo30s3.f19044j;
                                            ce4 ce4Var = ce4.f4130i;
                                            if (b == 0) {
                                                if (wm8Var.getLayoutDirection() == ce4Var) {
                                                    iMo849H0 = wm8Var.mo849H0(16.0f);
                                                    iMo849H1 = iMo849H0 + iMo239d;
                                                } else {
                                                    iMo849H1 = ((iM7603h - wm8Var.mo849H0(16.0f)) - i7) - iMo237b;
                                                }
                                            } else if (b != 2 && b != 3) {
                                                iMo849H1 = (((iM7603h - i7) + iMo239d) - iMo237b) / 2;
                                            } else if (wm8Var.getLayoutDirection() == ce4Var) {
                                                iMo849H1 = ((iM7603h - wm8Var.mo849H0(16.0f)) - i7) - iMo237b;
                                            } else {
                                                iMo849H0 = wm8Var.mo849H0(16.0f);
                                                iMo849H1 = iMo849H0 + iMo239d;
                                            }
                                            z6 = false;
                                            xs2Var = new xs2(iMo849H1, i8, (byte) 0);
                                        }
                                        final l36 l36VarMo30s4 = ((o15) xb1.m12058i0(wm8Var.mo1150C(m83Var5, cx7.f5253m))).mo30s(jM7596a);
                                        boolean z7 = (l36VarMo30s4.f19043i == 0 && l36VarMo30s4.f19044j == 0) ? true : z6;
                                        if (xs2Var != null) {
                                            int i9 = xs2Var.f40831k;
                                            if (z7 || b == 3) {
                                                iMo849H2 = wm8Var.mo849H0(16.0f) + i9;
                                                iMo238c = fm9Var2.mo238c(wm8Var);
                                            } else {
                                                iMo849H2 = l36VarMo30s4.f19044j + i9;
                                                iMo238c = wm8Var.mo849H0(16.0f);
                                            }
                                            numValueOf = Integer.valueOf(iMo238c + iMo849H2);
                                        } else {
                                            numValueOf = null;
                                        }
                                        int i10 = l36VarMo30s2.f19044j;
                                        if (i10 != 0) {
                                            if (numValueOf != null) {
                                                iIntValue = numValueOf.intValue();
                                            } else {
                                                Integer numValueOf2 = z7 ? null : Integer.valueOf(l36VarMo30s4.f19044j);
                                                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : fm9Var2.mo238c(wm8Var);
                                            }
                                            i4 = i10 + iIntValue;
                                        } else {
                                            i4 = 0;
                                        }
                                        vz3 vz3Var = new vz3(fm9Var2, wm8Var);
                                        final xs2 xs2Var2 = xs2Var;
                                        bx7Var.f3418a.setValue(new iw5(ni0.m7574v(vz3Var, wm8Var.getLayoutDirection()), (l36VarMo30s.f19043i == 0 && l36VarMo30s.f19044j == 0) ? vz3Var.m11163d() : wm8Var.mo854b0(l36VarMo30s.f19044j), ni0.m7573u(vz3Var, wm8Var.getLayoutDirection()), z7 ? vz3Var.mo1367a() : wm8Var.mo854b0(l36VarMo30s4.f19044j)));
                                        final l36 l36VarMo30s5 = ((o15) xb1.m12058i0(wm8Var.mo1150C(m83Var4, cx7.f5250j))).mo30s(jM7596a);
                                        final int i11 = i4;
                                        return wm8Var.mo7507T(iM7603h, iM7602g, xn2.f40641i, new y73() { // from class: yw7
                                            @Override // p000.y73
                                            /* JADX INFO: renamed from: c */
                                            public final Object mo37c(Object obj5) {
                                                k36 k36Var = (k36) obj5;
                                                k36Var.m6007f(l36VarMo30s5, 0, 0, 0.0f);
                                                k36Var.m6007f(l36VarMo30s, 0, 0, 0.0f);
                                                l36 l36Var = l36VarMo30s2;
                                                int i12 = iM7603h - l36Var.f19043i;
                                                wm8 wm8Var2 = wm8Var;
                                                ce4 layoutDirection2 = wm8Var2.getLayoutDirection();
                                                fm9 fm9Var3 = fm9Var2;
                                                int iMo239d2 = ((fm9Var3.mo239d(wm8Var2, layoutDirection2) + i12) - fm9Var3.mo237b(wm8Var2, wm8Var2.getLayoutDirection())) / 2;
                                                int i13 = iM7602g;
                                                k36Var.m6007f(l36Var, iMo239d2, i13 - i11, 0.0f);
                                                l36 l36Var2 = l36VarMo30s4;
                                                k36Var.m6007f(l36Var2, 0, i13 - l36Var2.f19044j, 0.0f);
                                                xs2 xs2Var3 = xs2Var2;
                                                if (xs2Var3 != null) {
                                                    int i14 = xs2Var3.f40830j;
                                                    Integer num = numValueOf;
                                                    num.getClass();
                                                    k36Var.m6007f(l36VarMo30s3, i14, i13 - num.intValue(), 0.0f);
                                                }
                                                return dc9.f5870a;
                                            }
                                        });
                                    }
                                };
                                k93Var.m6083l0(obj2);
                                objM6051Q7 = obj2;
                            }
                            zl5.m13029h(null, (m83) objM6051Q7, k93Var, 0, 1);
                        } else {
                            k93Var.m6056W();
                        }
                        hj7 hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new zl0(i, bh1Var, bh1Var2, bh1Var3, bh1Var4, fm9Var, bh1Var5, i2);
                        }
                    }

                    /* JADX INFO: renamed from: r */
                    public static final long m9745r(int i, int i2, int i3, long j) {
                        int i4;
                        int iM2614g = dx8.m2614g(j);
                        int iM2613f = dx8.m2613f(j);
                        if (iM2613f < i) {
                            return j;
                        }
                        if (iM2614g > i) {
                            if (iM2613f < i2) {
                                i += i3;
                                iM2614g = i;
                            }
                            return qr4.m8900c(iM2614g, i);
                        }
                        if (i2 <= iM2613f) {
                            i4 = i3 - (i2 - i);
                            if (iM2614g == iM2613f) {
                            }
                            i = iM2613f + i4;
                            return qr4.m8900c(iM2614g, i);
                        }
                        iM2614g += i4;
                        i = iM2613f + i4;
                        return qr4.m8900c(iM2614g, i);
                        if (iM2614g >= i2) {
                            i4 = i3 - (i2 - i);
                            iM2614g += i4;
                            i = iM2613f + i4;
                        } else if (i < iM2614g) {
                            iM2614g = i + i3;
                            i = (i3 - (i2 - i)) + iM2613f;
                        }
                        return qr4.m8900c(iM2614g, i);
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX INFO: renamed from: s */
                    public static final Object m9746s(iy7 iy7Var, float f, C0255gt c0255gt, kz1 kz1Var, ed8 ed8Var, pn1 pn1Var) {
                        jd8 jd8Var;
                        float f2;
                        zj7 zj7Var;
                        if (pn1Var instanceof jd8) {
                            jd8Var = (jd8) pn1Var;
                            int i = jd8Var.f16083p;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                jd8Var.f16083p = i - Integer.MIN_VALUE;
                            } else {
                                jd8Var = new jd8(pn1Var);
                            }
                        } else {
                            jd8Var = new jd8(pn1Var);
                        }
                        Object obj = jd8Var.f16082o;
                        int i2 = jd8Var.f16083p;
                        if (i2 == 0) {
                            yy4.m12769w(obj);
                            zj7 zj7Var2 = new zj7();
                            boolean z = ((Number) c0255gt.m4292a()).floatValue() == 0.0f;
                            kb3 kb3Var = new kb3(f, zj7Var2, iy7Var, ed8Var, (byte) 2);
                            jd8Var.f16080m = c0255gt;
                            jd8Var.f16081n = zj7Var2;
                            jd8Var.f16079l = f;
                            jd8Var.f16083p = 1;
                            Object objM2033p = cp4.m2033p(c0255gt, kz1Var, !z, kb3Var, jd8Var);
                            ap1 ap1Var = ap1.f1423i;
                            if (objM2033p == ap1Var) {
                                return ap1Var;
                            }
                            f2 = f;
                            zj7Var = zj7Var2;
                        } else {
                            if (i2 != 1) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            f2 = jd8Var.f16079l;
                            zj7Var = jd8Var.f16081n;
                            c0255gt = jd8Var.f16080m;
                            yy4.m12769w(obj);
                        }
                        return new C0070bt(new Float(f2 - zj7Var.f43474i), c0255gt);
                    }

                    /* JADX INFO: renamed from: t */
                    public static final void m9747t(C0144dt c0144dt, iy7 iy7Var, ed8 ed8Var, float f) {
                        float fMo4360a;
                        try {
                            fMo4360a = iy7Var.mo4360a(f);
                        } catch (CancellationException unused) {
                            c0144dt.m2508a();
                            fMo4360a = 0.0f;
                        }
                        ed8Var.mo37c(Float.valueOf(fMo4360a));
                        if (Math.abs(f - fMo4360a) > 0.5f) {
                            c0144dt.m2508a();
                        }
                    }

                    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
                    /* JADX INFO: renamed from: u */
                    public static final Object m9748u(iy7 iy7Var, float f, float f2, C0255gt c0255gt, InterfaceC0181et interfaceC0181et, y73 y73Var, pn1 pn1Var) {
                        kd8 kd8Var;
                        float fFloatValue;
                        C0255gt c0255gt2;
                        zj7 zj7Var;
                        float f3 = f;
                        if (pn1Var instanceof kd8) {
                            kd8Var = (kd8) pn1Var;
                            int i = kd8Var.f17691q;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                kd8Var.f17691q = i - Integer.MIN_VALUE;
                            } else {
                                kd8Var = new kd8(pn1Var);
                            }
                        } else {
                            kd8Var = new kd8(pn1Var);
                        }
                        kd8 kd8Var2 = kd8Var;
                        Object obj = kd8Var2.f17690p;
                        int i2 = kd8Var2.f17691q;
                        if (i2 == 0) {
                            yy4.m12769w(obj);
                            zj7 zj7Var2 = new zj7();
                            fFloatValue = ((Number) c0255gt.m4292a()).floatValue();
                            Float f4 = new Float(f3);
                            boolean z = ((Number) c0255gt.m4292a()).floatValue() == 0.0f;
                            kb3 kb3Var = new kb3(f2, zj7Var2, iy7Var, y73Var, (byte) 3);
                            kd8Var2.f17688n = c0255gt;
                            kd8Var2.f17689o = zj7Var2;
                            kd8Var2.f17686l = f3;
                            kd8Var2.f17687m = fFloatValue;
                            kd8Var2.f17691q = 1;
                            Object objM2034q = cp4.m2034q(c0255gt, f4, interfaceC0181et, !z, kb3Var, kd8Var2);
                            ap1 ap1Var = ap1.f1423i;
                            if (objM2034q == ap1Var) {
                                return ap1Var;
                            }
                            c0255gt2 = c0255gt;
                            zj7Var = zj7Var2;
                        } else {
                            if (i2 != 1) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            float f5 = kd8Var2.f17687m;
                            float f6 = kd8Var2.f17686l;
                            zj7Var = kd8Var2.f17689o;
                            c0255gt2 = kd8Var2.f17688n;
                            yy4.m12769w(obj);
                            fFloatValue = f5;
                            f3 = f6;
                        }
                        return new C0070bt(new Float(f3 - zj7Var.f43474i), C0860x5.m11863q(c0255gt2, 0.0f, m9753z(((Number) c0255gt2.m4292a()).floatValue(), fFloatValue), 29));
                    }

                    /* JADX INFO: renamed from: v */
                    public static final i48 m9749v(String str, yy4 yy4Var, g48[] g48VarArr, y73 y73Var) {
                        if (nl8.m7654p0(str)) {
                            fr2.m3618q("Blank serial names are prohibited");
                            return null;
                        }
                        if (yy4Var.equals(wl8.f38939d)) {
                            fr2.m3618q("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
                            return null;
                        }
                        q91 q91Var = new q91(str);
                        y73Var.mo37c(q91Var);
                        return new i48(str, yy4Var, q91Var.f28533c.size(), r00.m9104o0(g48VarArr), q91Var);
                    }

                    /* JADX INFO: renamed from: w */
                    public static i48 m9750w(String str, yy4 yy4Var, g48[] g48VarArr) {
                        if (nl8.m7654p0(str)) {
                            fr2.m3618q("Blank serial names are prohibited");
                            return null;
                        }
                        if (yy4Var.equals(wl8.f38939d)) {
                            fr2.m3618q("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
                            return null;
                        }
                        q91 q91Var = new q91(str);
                        return new i48(str, yy4Var, q91Var.f28533c.size(), r00.m9104o0(g48VarArr), q91Var);
                    }

                    /* JADX INFO: renamed from: x */
                    public static final long m9751x(ft6 ft6Var, boolean z) {
                        List list = ft6Var.f9983a;
                        int size = list.size();
                        long jM7695g = 0;
                        int i = 0;
                        for (int i2 = 0; i2 < size; i2++) {
                            nt6 nt6Var = (nt6) list.get(i2);
                            if (nt6Var.f24346d && nt6Var.f24350h) {
                                jM7695g = nq5.m7695g(jM7695g, z ? nt6Var.f24345c : nt6Var.f24349g);
                                i++;
                            }
                        }
                        if (i == 0) {
                            return 9205357640488583168L;
                        }
                        return nq5.m7690b(i, jM7695g);
                    }

                    /* JADX INFO: renamed from: y */
                    public static final float m9752y(ft6 ft6Var, boolean z) {
                        long jM9751x = m9751x(ft6Var, z);
                        float fM7692d = 0.0f;
                        if (nq5.m7691c(jM9751x, 9205357640488583168L)) {
                            return 0.0f;
                        }
                        List list = ft6Var.f9983a;
                        int size = list.size();
                        int i = 0;
                        for (int i2 = 0; i2 < size; i2++) {
                            nt6 nt6Var = (nt6) list.get(i2);
                            if (nt6Var.f24346d && nt6Var.f24350h) {
                                i++;
                                fM7692d = nq5.m7692d(nq5.m7694f(z ? nt6Var.f24345c : nt6Var.f24349g, jM9751x)) + fM7692d;
                            }
                        }
                        return fM7692d / i;
                    }

                    /* JADX INFO: renamed from: z */
                    public static final float m9753z(float f, float f2) {
                        if (f2 == 0.0f) {
                            return 0.0f;
                        }
                        return (f2 <= 0.0f ? f >= f2 : f <= f2) ? f : f2;
                    }
                }
