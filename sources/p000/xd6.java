package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xd6 {

    /* JADX INFO: renamed from: a */
    public static final long f40152a = jo7.m5801h(4279308561L);

    /* JADX INFO: renamed from: b */
    public static final List f40153b = zl5.m13005E("60 Hz", "150 Hz", "400 Hz", "1 kHz", "2.4 kHz", "15 kHz");

    /* JADX INFO: renamed from: a */
    public static final void m12096a(s86 s86Var, m83 m83Var, k93 k93Var, int i) {
        s86 s86Var2 = s86Var;
        k93 k93Var2 = k93Var;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        lx0 lx0Var = fv7.f10114s;
        k93Var2.m6067d0(-358546837);
        int i2 = (i & 6) == 0 ? i | ((i & 8) == 0 ? k93Var2.m6070f(s86Var2) : k93Var2.m6074h(s86Var2) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(m83Var) ? 32 : 16;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            List list = s86.f31793b;
            int i3 = i2 & 14;
            ef5 ef5VarM4851u = i15.m4851u(s86Var2, k93Var2);
            ef5 ef5VarM4851u2 = i15.m4851u(m83Var, k93Var);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, lb5Var);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            int i4 = i2;
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P);
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 180.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7964h);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, s15VarM9036c);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P2);
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7960d(lb5Var, 1.0f), ot7.m8137c(0.0f, 0.0f, 3));
            boolean z2 = i3 == 4 || ((i4 & 8) != 0 && k93Var2.m6074h(s86Var2));
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (z2 || objM6051Q == c0769up) {
                objM6051Q = new oy4(s86Var2, (byte) 18);
                k93Var2.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5VarM2814h, (y73) objM6051Q, k93Var2, 0);
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, lx0Var, k93Var2, 0);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7960d);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var2, k93Var2);
            Iterator itM8190r = ov6.m8190r(k93Var2, ob5VarM11941P3, qh1Var, -1431489532, f40153b);
            int i5 = 0;
            while (itM8190r.hasNext()) {
                Object next = itM8190r.next();
                int i6 = i5 + 1;
                Iterator it = itM8190r;
                if (i5 < 0) {
                    zl5.m13018R();
                    throw null;
                }
                String str = (String) next;
                float fFloatValue = ((Number) s86Var2.f31794a.get(i5)).floatValue();
                ob5 ob5VarM7960d2 = ob8.m7960d(new if4(1.0f, true), 1.0f);
                boolean zM6070f = k93Var2.m6070f(str) | k93Var2.m6064c(fFloatValue) | k93Var2.m6070f(ef5VarM4851u2) | k93Var2.m6066d(i5);
                Object objM6051Q2 = k93Var2.m6051Q();
                if (zM6070f || objM6051Q2 == c0769up) {
                    objM6051Q2 = new sd6(str, fFloatValue, ef5VarM4851u2, i5);
                    k93Var2.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM6299v = kg3.m6299v(e38.m2744b(ob5VarM7960d2, false, (y73) objM6051Q2), true, null);
                Integer numValueOf = Integer.valueOf(i5);
                boolean zM6070f2 = k93Var2.m6070f(ef5VarM4851u) | k93Var2.m6066d(i5) | k93Var2.m6070f(ef5VarM4851u2);
                Object objM6051Q3 = k93Var2.m6051Q();
                if (zM6070f2 || objM6051Q3 == c0769up) {
                    objM6051Q3 = new wd6(i5, ef5VarM4851u, ef5VarM4851u2);
                    k93Var2.m6083l0(objM6051Q3);
                }
                qz0.m9034a(bp8.m1243a(ob5VarM6299v, numValueOf, (PointerInputEventHandler) objM6051Q3), k93Var2, 0);
                s86Var2 = s86Var;
                itM8190r = it;
                i5 = i6;
            }
            boolean z3 = false;
            ov6.m8196x(k93Var2, false, true, true);
            ob5 ob5VarM8180h = ov6.m8180h(lb5Var, 12.0f, k93Var2, lb5Var, 1.0f);
            cu7 cu7VarM628a2 = au7.m628a(r00.f29645f, lx0Var, k93Var2, 6);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM8180h);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a2);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var2, qh1Var2, k93Var2);
            for (Iterator itM8190r2 = ov6.m8190r(k93Var2, ob5VarM11941P4, qh1Var, 1247662552, r10); itM8190r2.hasNext(); itM8190r2 = itM8190r2) {
                pw8.m8565b((String) itM8190r2.next(), null, jo7.m5801h(4286940549L), qu4.m8959o(10), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                z3 = z3;
                k93Var2 = k93Var;
            }
            ov6.m8196x(k93Var2, z3, true, true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0773ut(s86Var, m83Var, i, (byte) 17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m12097b(yd6 yd6Var, y73 y73Var, m83 m83Var, ob5 ob5Var, r86 r86Var, w73 w73Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
        int i2;
        int i3;
        boolean z;
        lb5 lb5Var;
        boolean z2;
        C0769up c0769up;
        int i4;
        dl8 dl8Var;
        Object obj = y73Var;
        m83 m83Var2 = m83Var;
        k93 k93Var2 = k93Var;
        nk3 nk3Var = e65.f7205r;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        yd6Var.getClass();
        obj.getClass();
        m83Var2.getClass();
        k93Var2.m6067d0(-2120375463);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(yd6Var) : k93Var2.m6074h(yd6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i5 = i2;
        if ((i & 48) == 0) {
            i3 = i5 | (k93Var2.m6074h(obj) ? 32 : 16);
        } else {
            i3 = i5;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var2.m6074h(m83Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var2.m6070f(ob5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (32768 & i) == 0 ? k93Var2.m6070f(r86Var) : k93Var2.m6074h(r86Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= k93Var2.m6074h(w73Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= k93Var2.m6074h(w73Var2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= k93Var2.m6074h(w73Var3) ? 8388608 : 4194304;
        }
        int i6 = i3;
        if (k93Var2.m6053T(i6 & 1, (i6 & 4793491) != 4793490)) {
            ob5 ob5VarM7531R = ni0.m7531R(C0863x8.m11969p(ob5Var, f40152a, nk3Var), 16.0f, 0.0f, 2);
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z3 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z3) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var2, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var2, qh1Var2, k93Var2);
            tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P);
            nk3 nk3Var2 = nk3Var;
            qh1 qh1Var5 = qh1Var;
            boolean z4 = true;
            pw8.m8565b(ec4.m2880a((dl8) gj8.f11219B.getValue(), new Object[0], k93Var2), null, bc1.f2451e, qu4.m8959o(22), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            k93 k93Var3 = k93Var;
            lb5 lb5Var2 = lb5.f19503i;
            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var2, 28.0f));
            byte b = 3;
            xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(16.0f, true, new fr2(b)), kx0Var, k93Var3, 6);
            int iHashCode2 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l2 = k93Var3.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, lb5Var2);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(dc4Var);
            } else {
                k93Var3.m6089o0();
            }
            qh1 qh1Var6 = qh1Var4;
            tt4.m10372G(qh1Var6, k93Var3, xc1VarM11457a2);
            qh1 qh1Var7 = qh1Var3;
            tt4.m10372G(qh1Var7, k93Var3, n16VarM6082l2);
            qh1 qh1Var8 = qh1Var2;
            ml1.m7232t(iHashCode2, k93Var3, qh1Var8, k93Var3);
            tt4.m10372G(qh1Var5, k93Var3, ob5VarM11941P2);
            k93Var3.m6065c0(-1242518828);
            ArrayList arrayListM12049a0 = xb1.m12049a0(e19.f7040o, 2);
            int size = arrayListM12049a0.size();
            int i7 = 0;
            while (true) {
                C0769up c0769up2 = ti1.f33974a;
                if (i7 >= size) {
                    lb5 lb5Var3 = lb5Var2;
                    k93 k93Var4 = k93Var3;
                    k93Var4.m6090p(false);
                    k93Var4.m6090p(z4);
                    String str = yd6Var.f41713c;
                    if (str == null) {
                        k93Var4.m6065c0(575152376);
                        k93Var4.m6090p(false);
                        k93Var2 = k93Var4;
                        z = false;
                    } else {
                        k93Var4.m6065c0(575152377);
                        long jM5801h = jo7.m5801h(4294941852L);
                        q03 q03VarM1997D = cp4.m1997D(k93Var4);
                        long jM8959o = qu4.m8959o(13);
                        ob5 ob5VarM7533T = ni0.m7533T(lb5Var3, 0.0f, 12.0f, 0.0f, 0.0f, 13);
                        Object objM6051Q = k93Var4.m6051Q();
                        if (objM6051Q == c0769up2) {
                            objM6051Q = new ec6((byte) 9);
                            k93Var4.m6083l0(objM6051Q);
                        }
                        ob5 ob5VarM2744b = e38.m2744b(ob5VarM7533T, false, (y73) objM6051Q);
                        lb5Var3 = lb5Var3;
                        pw8.m8565b(str, ob5VarM2744b, jM5801h, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 24960, 0, 261992);
                        k93Var2 = k93Var4;
                        z = false;
                        k93Var2.m6090p(false);
                    }
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var3, 28.0f));
                    if (w73Var != null) {
                        k93Var2.m6065c0(575451279);
                        int i8 = i6 >> 12;
                        lq2.m6929a(r86Var, w73Var, w73Var2, w73Var3, k93Var2, r86.f30129c | (i8 & 14) | (i8 & 112) | (i8 & 896) | (i8 & 7168));
                        k93Var2.m6090p(z);
                    } else {
                        int i9 = z;
                        k93Var2.m6065c0(575570691);
                        k93 k93Var5 = k93Var2;
                        pw8.m8565b(ec4.m2880a((dl8) xj8.f40446Z.getValue(), new Object[i9], k93Var2), null, bc1.f2451e, qu4.m8959o(22), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var5, 24960, 0, 261994);
                        k93Var2 = k93Var5;
                        wv8.m11689h(lb5Var3, 28.0f, k93Var2, i9);
                    }
                    s86 s86Var = yd6Var.f41714d;
                    List list = s86.f31793b;
                    m83Var2 = m83Var;
                    m12096a(s86Var, m83Var2, k93Var2, 8 | ((i6 >> 3) & 112));
                    k93Var2.m6090p(true);
                    break;
                }
                int i10 = i7 + 1;
                List list2 = (List) arrayListM12049a0.get(i7);
                ArrayList arrayList = arrayListM12049a0;
                ob5 ob5VarM7962f = ob8.m7962f(lb5Var2, 1.0f);
                int i11 = size;
                cu7 cu7VarM628a = au7.m628a(new C0964zz(16.0f, z4, new fr2(b)), fv7.f10114s, k93Var3, 6);
                qh1 qh1Var9 = qh1Var5;
                int iHashCode3 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l3 = k93Var3.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM7962f);
                ni1.f23866d.getClass();
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(dc4Var);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var6, k93Var3, cu7VarM628a);
                tt4.m10372G(qh1Var7, k93Var3, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var3, qh1Var8, k93Var3);
                qh1Var5 = qh1Var9;
                Iterator itM8190r = ov6.m8190r(k93Var3, ob5VarM11941P3, qh1Var5, -873927602, list2);
                while (itM8190r.hasNext()) {
                    e19 e19Var = (e19) itM8190r.next();
                    boolean z5 = e19Var == yd6Var.f41711a;
                    ob5 ob5VarM7964h = ob8.m7964h(new if4(1.0f, true), 54.0f);
                    boolean zM6072g = k93Var3.m6072g(z5) | ((i6 & 14) == 4 || ((i6 & 8) != 0 && k93Var3.m6074h(yd6Var))) | k93Var3.m6066d(e19Var.ordinal());
                    Object objM6051Q2 = k93Var3.m6051Q();
                    if (zM6072g || objM6051Q2 == c0769up2) {
                        objM6051Q2 = new C0753u9(z5, (Object) yd6Var, (Object) e19Var, (byte) 8);
                        k93Var3.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM2744b2 = e38.m2744b(ob5VarM7964h, false, (y73) objM6051Q2);
                    tr7 tr7Var = new tr7(3);
                    boolean zM6066d = ((i6 & 112) == 32) | k93Var3.m6066d(e19Var.ordinal());
                    Object objM6051Q3 = k93Var3.m6051Q();
                    if (zM6066d || objM6051Q3 == c0769up2) {
                        objM6051Q3 = new qh5(obj, (Object) e19Var, (byte) 13);
                        k93Var3.m6083l0(objM6051Q3);
                    }
                    qh1 qh1Var10 = qh1Var6;
                    nk3Var2 = nk3Var2;
                    ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(qp4.m8834C(ob5VarM2744b2, 0.0f, false, null, tr7Var, (w73) objM6051Q3, 7), ot7.m8136b(21.0f)), z5 ? bc1.f2451e : jo7.m5801h(4280295456L), nk3Var2);
                    cu7 cu7VarM628a2 = au7.m628a(r00.f29643d, fv7.f10115t, k93Var3, 54);
                    int iHashCode4 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l4 = k93Var3.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, ob5VarM11969p);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    Iterator it = itM8190r;
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var10, k93Var3, cu7VarM628a2);
                    tt4.m10372G(qh1Var7, k93Var3, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var3, qh1Var8, k93Var3);
                    tt4.m10372G(qh1Var5, k93Var3, ob5VarM11941P4);
                    if (yd6Var.f41712b == e19Var) {
                        k93Var3.m6065c0(-1653362755);
                        lb5Var = lb5Var2;
                        z2 = z5;
                        c0769up = c0769up2;
                        i4 = 2;
                        la7.m6675a(ob8.m7970n(lb5Var2, 12.0f), z5 ? bc1.f2448b : bc1.f2451e, 1.5f, 0L, 0, 0.0f, k93Var, 390, 56);
                        k93Var3 = k93Var;
                        xo4.m12268c(k93Var3, ob8.m7974r(lb5Var, 6.0f));
                        k93Var3.m6090p(false);
                    } else {
                        lb5Var = lb5Var2;
                        z2 = z5;
                        c0769up = c0769up2;
                        i4 = 2;
                        k93Var3.m6065c0(-1653091753);
                        k93Var3.m6090p(false);
                    }
                    int iOrdinal = e19Var.ordinal();
                    if (iOrdinal == 0) {
                        dl8Var = (dl8) kk8.f18144J.getValue();
                    } else if (iOrdinal == 1) {
                        dl8Var = (dl8) xj8.f40495y.getValue();
                    } else if (iOrdinal == i4) {
                        dl8Var = (dl8) xj8.f40493x.getValue();
                    } else {
                        if (iOrdinal != 3) {
                            fr2.m3615n();
                            return;
                        }
                        dl8Var = (dl8) xj8.f40491w.getValue();
                    }
                    pw8.m8565b(ec4.m2880a(dl8Var, new Object[0], k93Var3), null, z2 ? bc1.f2448b : bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, 24576, 24576, 245610);
                    k93Var.m6090p(true);
                    obj = y73Var;
                    lb5Var2 = lb5Var;
                    i11 = i11;
                    k93Var3 = k93Var;
                    qh1Var6 = qh1Var10;
                    itM8190r = it;
                    qh1Var8 = qh1Var8;
                    qh1Var7 = qh1Var7;
                    arrayList = arrayList;
                    dc4Var = dc4Var;
                    c0769up2 = c0769up;
                }
                qh1 qh1Var11 = qh1Var6;
                k93 k93Var6 = k93Var3;
                k93Var6.m6090p(false);
                k93Var6.m6090p(true);
                obj = y73Var;
                size = i11;
                z4 = true;
                i7 = i10;
                qh1Var6 = qh1Var11;
                qh1Var7 = qh1Var7;
                arrayListM12049a0 = arrayList;
                dc4Var = dc4Var;
                b = 3;
            }
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new tr0(yd6Var, y73Var, m83Var2, ob5Var, r86Var, w73Var, w73Var2, w73Var3, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m12098c(final yd6 yd6Var, final y73 y73Var, final m83 m83Var, final w73 w73Var, final List list, final r86 r86Var, final y73 y73Var2, final w73 w73Var2, final n83 n83Var, final m83 m83Var2, k93 k93Var, final int i) {
        int i2;
        y73 y73Var3;
        w73 w73Var3;
        boolean z;
        boolean z2;
        yd6Var.getClass();
        y73Var.getClass();
        m83Var.getClass();
        w73Var.getClass();
        k93Var.m6067d0(1424766446);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var.m6070f(yd6Var) : k93Var.m6074h(yd6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6074h(y73Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(m83Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? k93Var.m6070f(list) : k93Var.m6074h(list) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? k93Var.m6070f(r86Var) : k93Var.m6074h(r86Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            y73Var3 = y73Var2;
            i2 |= k93Var.m6074h(y73Var3) ? 1048576 : 524288;
        } else {
            y73Var3 = y73Var2;
        }
        if ((12582912 & i) == 0) {
            w73Var3 = w73Var2;
            i2 |= k93Var.m6074h(w73Var3) ? 8388608 : 4194304;
        } else {
            w73Var3 = w73Var2;
        }
        if ((100663296 & i) == 0) {
            i2 |= (134217728 & i) == 0 ? k93Var.m6070f(n83Var) : k93Var.m6074h(n83Var) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= (1073741824 & i) == 0 ? k93Var.m6070f(m83Var2) : k93Var.m6074h(m83Var2) ? 536870912 : 268435456;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 306783379) != 306783378)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            }
            k93Var.m6091q();
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            final ef5 ef5Var = (ef5) objM6051Q;
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == obj) {
                objM6051Q2 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q2);
            }
            final ef5 ef5Var2 = (ef5) objM6051Q2;
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == obj) {
                objM6051Q3 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q3);
            }
            final ef5 ef5Var3 = (ef5) objM6051Q3;
            Object objM6051Q4 = k93Var.m6051Q();
            if (objM6051Q4 == obj) {
                objM6051Q4 = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q4);
            }
            final ef5 ef5Var4 = (ef5) objM6051Q4;
            Object objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == obj) {
                objM6051Q5 = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q5);
            }
            final zo1 zo1Var = (zo1) objM6051Q5;
            final EnumC0218ft enumC0218ft = (EnumC0218ft) k93Var.m6078j(qc4.f28609c);
            final jy7 jy7VarM6740H = ld0.m6740H(k93Var);
            final jy7 jy7VarM6740H2 = ld0.m6740H(k93Var);
            boolean z3 = ((s86) ef5Var2.getValue()) != null;
            ef5 ef5VarM4851u = i15.m4851u(Boolean.valueOf(z3), k93Var);
            boolean zM6070f = k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f || objM6051Q6 == obj) {
                objM6051Q6 = new v26(ef5VarM4851u, (byte) 4);
                k93Var.m6083l0(objM6051Q6);
            }
            c98 c98VarM4224C = gp4.m4224C((y73) objM6051Q6, k93Var, 6, 0);
            final bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            boolean z4 = !((Boolean) ef5Var.getValue()).booleanValue();
            if ((2 & 1) != 0) {
                z2 = true;
                z = true;
            } else {
                z = true;
                z2 = z4;
            }
            gb5 gb5Var = new gb5(z2, z);
            long j = bc1.f2451e;
            mt7 mt7VarM8137c = ot7.m8137c(32.0f, 32.0f, 12);
            boolean zM6070f2 = k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q7 == obj) {
                objM6051Q7 = new lx4(ef5VarM4851u, (byte) 10);
                k93Var.m6083l0(objM6051Q7);
            }
            final boolean z5 = z3;
            final w73 w73Var4 = w73Var3;
            final y73 y73Var4 = y73Var3;
            iz1.m5362i(w73Var, c98VarM4224C, bz0VarM5341K, null, (w73) objM6051Q7, 0.0f, false, mt7VarM8137c, f40152a, j, 0L, C0860x5.f39742h, null, gb5Var, e72.m2831y(294130434, new n83() { // from class: td6
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                    k93 k93Var2 = (k93) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((yc1) obj2).getClass();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        final ef5 ef5Var5 = ef5Var;
                        boolean zBooleanValue = ((Boolean) ef5Var5.getValue()).booleanValue();
                        final boolean z6 = z5;
                        final bz0 bz0Var = bz0VarM5341K;
                        C0769up c0769up = ti1.f33974a;
                        if (!zBooleanValue || z6 || bz0Var.m1382b()) {
                            k93Var2.m6065c0(706605408);
                            k93Var2.m6090p(false);
                        } else {
                            k93Var2.m6065c0(706542943);
                            Object objM6051Q8 = k93Var2.m6051Q();
                            if (objM6051Q8 == c0769up) {
                                objM6051Q8 = new lx4(ef5Var5, (byte) 11);
                                k93Var2.m6083l0(objM6051Q8);
                            }
                            du4.m2541a(6, (w73) objM6051Q8, k93Var2);
                            k93Var2.m6090p(false);
                        }
                        lb5 lb5Var = lb5.f19503i;
                        ob5 ob5VarM5463s = j15.m5463s(ob8.m7962f(lb5Var, 1.0f));
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM5463s);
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
                        Boolean bool = (Boolean) ef5Var5.getValue();
                        bool.getClass();
                        ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                        EnumC0218ft enumC0218ft2 = enumC0218ft;
                        boolean zM6066d = k93Var2.m6066d(enumC0218ft2.ordinal());
                        Object objM6051Q9 = k93Var2.m6051Q();
                        if (zM6066d || objM6051Q9 == c0769up) {
                            objM6051Q9 = new C0889xy(enumC0218ft2, (byte) 5);
                            k93Var2.m6083l0(objM6051Q9);
                        }
                        final jy7 jy7Var = jy7VarM6740H2;
                        final jy7 jy7Var2 = jy7VarM6740H;
                        final List list2 = list;
                        final r86 r86Var2 = r86Var;
                        final y73 y73Var5 = y73Var4;
                        final yd6 yd6Var2 = yd6Var;
                        final zo1 zo1Var2 = zo1Var;
                        final m83 m83Var3 = m83Var2;
                        final y73 y73Var6 = y73Var;
                        final m83 m83Var4 = m83Var;
                        final w73 w73Var5 = w73Var4;
                        final ef5 ef5Var6 = ef5Var2;
                        final ef5 ef5Var7 = ef5Var3;
                        final ef5 ef5Var8 = ef5Var4;
                        iz1.m5355b(bool, ob5VarM7962f, (y73) objM6051Q9, null, "equalizerPresetPage", null, e72.m2831y(410428619, new o83() { // from class: vd6
                            @Override // p000.o83
                            /* JADX INFO: renamed from: m */
                            public final Object mo272m(Object obj5, Object obj6, Object obj7, Object obj8) {
                                ef5 ef5Var9;
                                ef5 ef5Var10;
                                boolean zBooleanValue2 = ((Boolean) obj6).booleanValue();
                                k93 k93Var3 = (k93) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                ((C0143ds) obj5).getClass();
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= k93Var3.m6072g(zBooleanValue2) ? 32 : 16;
                                }
                                final byte b = 0;
                                final byte b2 = 1;
                                if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                    ef5 ef5Var11 = ef5Var5;
                                    boolean z7 = (zBooleanValue2 != ((Boolean) ef5Var11.getValue()).booleanValue() || z6 || bz0Var.m1382b()) ? false : true;
                                    ob5 ob5VarM7533T = ni0.m7533T(ld0.m6747Q(o99.m7848S(ob8.m7962f(lb5.f19503i, 1.0f), z7), zBooleanValue2 ? jy7Var : jy7Var2, z7, 12), 0.0f, 0.0f, 0.0f, 48.0f, 7);
                                    r86 r86Var3 = r86Var2;
                                    final yd6 yd6Var3 = yd6Var2;
                                    final ef5 ef5Var12 = ef5Var6;
                                    ef5 ef5Var13 = ef5Var8;
                                    C0769up c0769up2 = ti1.f33974a;
                                    if (zBooleanValue2) {
                                        k93Var3.m6065c0(-692441677);
                                        Object objM6051Q10 = k93Var3.m6051Q();
                                        if (objM6051Q10 == c0769up2) {
                                            objM6051Q10 = new lx4(ef5Var11, (byte) 13);
                                            k93Var3.m6083l0(objM6051Q10);
                                        }
                                        w73 w73Var6 = (w73) objM6051Q10;
                                        y73 y73Var7 = y73Var5;
                                        boolean zM6070f3 = k93Var3.m6070f(y73Var7);
                                        Object objM6051Q11 = k93Var3.m6051Q();
                                        if (zM6070f3 || objM6051Q11 == c0769up2) {
                                            objM6051Q11 = new C0275hc(y73Var7, ef5Var11, (byte) 3);
                                            k93Var3.m6083l0(objM6051Q11);
                                        }
                                        y73 y73Var8 = (y73) objM6051Q11;
                                        boolean zM6074h = k93Var3.m6074h(yd6Var3);
                                        Object objM6051Q12 = k93Var3.m6051Q();
                                        if (zM6074h || objM6051Q12 == c0769up2) {
                                            objM6051Q12 = new w73() { // from class: qd6
                                                @Override // p000.w73
                                                /* JADX INFO: renamed from: b */
                                                public final Object mo240b() {
                                                    byte b3 = b;
                                                    dc9 dc9Var = dc9.f5870a;
                                                    ef5 ef5Var14 = ef5Var12;
                                                    yd6 yd6Var4 = yd6Var3;
                                                    switch (b3) {
                                                        case 0:
                                                            ef5Var14.setValue(yd6Var4.f41714d);
                                                            break;
                                                        default:
                                                            ef5Var14.setValue(yd6Var4.f41714d);
                                                            break;
                                                    }
                                                    return dc9Var;
                                                }
                                            };
                                            k93Var3.m6083l0(objM6051Q12);
                                        }
                                        w73 w73Var7 = (w73) objM6051Q12;
                                        zo1 zo1Var3 = zo1Var2;
                                        boolean zM6074h2 = k93Var3.m6074h(zo1Var3);
                                        m83 m83Var5 = m83Var3;
                                        boolean zM6074h3 = zM6074h2 | k93Var3.m6074h(m83Var5);
                                        Object objM6051Q13 = k93Var3.m6051Q();
                                        ef5 ef5Var14 = ef5Var7;
                                        if (zM6074h3 || objM6051Q13 == c0769up2) {
                                            ef5Var9 = ef5Var14;
                                            C0437lr c0437lr = new C0437lr(zo1Var3, ef5Var9, ef5Var13, m83Var5, (byte) 24);
                                            ef5Var10 = ef5Var13;
                                            k93Var3.m6083l0(c0437lr);
                                            objM6051Q13 = c0437lr;
                                        } else {
                                            ef5Var10 = ef5Var13;
                                            ef5Var9 = ef5Var14;
                                        }
                                        r86 r86Var4 = (r86) ef5Var9.getValue();
                                        boolean zBooleanValue3 = ((Boolean) ef5Var10.getValue()).booleanValue();
                                        byte b3 = r86.f30129c;
                                        lq2.m6934f(list2, r86Var3, w73Var6, y73Var8, w73Var7, ob5VarM7533T, (y73) objM6051Q13, r86Var4, zBooleanValue3, k93Var3, (b3 << 3) | 384 | (b3 << 21));
                                        k93Var3.m6090p(false);
                                    } else {
                                        k93Var3.m6065c0(-691212248);
                                        Object objM6051Q14 = k93Var3.m6051Q();
                                        if (objM6051Q14 == c0769up2) {
                                            objM6051Q14 = new dw3(ef5Var13, ef5Var11, (byte) 11);
                                            k93Var3.m6083l0(objM6051Q14);
                                        }
                                        w73 w73Var8 = (w73) objM6051Q14;
                                        boolean zM6074h4 = k93Var3.m6074h(yd6Var3);
                                        Object objM6051Q15 = k93Var3.m6051Q();
                                        if (zM6074h4 || objM6051Q15 == c0769up2) {
                                            objM6051Q15 = new w73() { // from class: qd6
                                                @Override // p000.w73
                                                /* JADX INFO: renamed from: b */
                                                public final Object mo240b() {
                                                    byte b4 = b2;
                                                    dc9 dc9Var = dc9.f5870a;
                                                    ef5 ef5Var15 = ef5Var12;
                                                    yd6 yd6Var4 = yd6Var3;
                                                    switch (b4) {
                                                        case 0:
                                                            ef5Var15.setValue(yd6Var4.f41714d);
                                                            break;
                                                        default:
                                                            ef5Var15.setValue(yd6Var4.f41714d);
                                                            break;
                                                    }
                                                    return dc9Var;
                                                }
                                            };
                                            k93Var3.m6083l0(objM6051Q15);
                                        }
                                        xd6.m12097b(yd6Var3, y73Var6, m83Var4, ob5VarM7533T, r86Var3, w73Var8, (w73) objM6051Q15, w73Var5, k93Var3, yd6.f41710h | 196608 | (r86.f30129c << 12));
                                        k93Var3.m6090p(false);
                                    }
                                } else {
                                    k93Var3.m6056W();
                                }
                                return dc9.f5870a;
                            }
                        }, k93Var2), k93Var2, 1597488, 40);
                        s86 s86Var = (s86) ef5Var6.getValue();
                        if (s86Var == null) {
                            k93Var2.m6065c0(1871597172);
                            k93Var2.m6090p(false);
                        } else {
                            k93Var2.m6065c0(1871597173);
                            n83 n83Var2 = n83Var;
                            boolean zM6074h = k93Var2.m6074h(n83Var2) | k93Var2.m6074h(s86Var);
                            Object objM6051Q10 = k93Var2.m6051Q();
                            if (zM6074h || objM6051Q10 == c0769up) {
                                objM6051Q10 = new x42(n83Var2, s86Var, null, (byte) 27);
                                k93Var2.m6083l0(objM6051Q10);
                            }
                            m83 m83Var5 = (m83) objM6051Q10;
                            Object objM6051Q11 = k93Var2.m6051Q();
                            byte b = 12;
                            if (objM6051Q11 == c0769up) {
                                objM6051Q11 = new lx4(ef5Var6, b);
                                k93Var2.m6083l0(objM6051Q11);
                            }
                            w73 w73Var6 = (w73) objM6051Q11;
                            Object objM6051Q12 = k93Var2.m6051Q();
                            if (objM6051Q12 == c0769up) {
                                objM6051Q12 = new dw3(ef5Var6, ef5Var5, (byte) 12);
                                k93Var2.m6083l0(objM6051Q12);
                            }
                            lq2.m6930b(list2, m83Var5, w73Var6, (w73) objM6051Q12, uz0.f36301a.mo10593a(lb5Var), k93Var2, 3456);
                            k93Var2.m6090p(false);
                        }
                        k93Var2.m6090p(true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, ((i3 >> 9) & 14) | 905969664, 196992, 11368);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: ud6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    xd6.m12098c(yd6Var, y73Var, m83Var, w73Var, list, r86Var, y73Var2, w73Var2, n83Var, m83Var2, (k93) obj2, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final float m12099d(float f, float f2, float f3) {
        float f4;
        float f5;
        float f6 = f2 / 3.0f;
        if (f >= 0.0f) {
            if (f > 12.0f) {
                f = 12.0f;
            }
            f4 = f / 12.0f;
            f5 = f6 - f3;
        } else {
            if (f < -12.0f) {
                f = -12.0f;
            }
            f4 = f / 12.0f;
            f5 = (f2 - f3) - f6;
        }
        return f6 - (f5 * f4);
    }
}
