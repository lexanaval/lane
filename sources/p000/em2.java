package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class em2 {

    /* JADX INFO: renamed from: a */
    public static final long f7974a = jo7.m5801h(4279374354L);

    /* JADX INFO: renamed from: b */
    public static final long f7975b = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: c */
    public static final List f7976c = zl5.m13004D(new pe8(jo7.m5801h(4280756007L), 4539628425446424576L, 0.85f, 1.2f, 0.4f));

    /* JADX WARN: Code duplicated, block: B:52:0x0175  */
    /* JADX WARN: Code duplicated, block: B:53:0x0177  */
    /* JADX INFO: renamed from: a */
    public static final void m3014a(String str, byte[] bArr, boolean z, boolean z2, w73 w73Var, k93 k93Var, int i) {
        boolean z3;
        lb5 lb5Var;
        boolean z4;
        qh1 qh1Var;
        dc4 dc4Var;
        nk3 nk3Var;
        mx0 mx0Var;
        Object obj;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1689930296);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6074h(bArr) ? 32 : 16) | (k93Var2.m6072g(z) ? 256 : 128) | (k93Var2.m6072g(z2) ? 2048 : 1024) | (k93Var2.m6074h(w73Var) ? 16384 : 8192);
        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM2498q = ds7.m2498q(ob8.m7970n(lb5Var2, 72.0f), z2, null, new tr7(0), w73Var, 10);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new yf2((byte) 23);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM2498q, false, (y73) objM6051Q);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z5 = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z5) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var2 = fv7.f10075F;
            tt4.m10372G(qh1Var2, k93Var2, s15VarM9036c);
            qh1 qh1Var3 = fv7.f10074E;
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var4 = fv7.f10076G;
            tt4.m10372G(qh1Var4, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var5 = fv7.f10073D;
            tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P);
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7970n(lb5Var2, 64.0f), ot7.m8136b(18.0f));
            long jM5801h = jo7.m5801h(4280558628L);
            nk3 nk3Var2 = e65.f7205r;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h, jM5801h, nk3Var2);
            mx0 mx0Var2 = fv7.f10109n;
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var2, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM11969p);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var2);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var2, s15VarM9036c2);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var4, k93Var2);
            tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P2);
            if (bArr == null) {
                z3 = false;
                if (nl8.m7654p0(str)) {
                    lb5Var = lb5Var2;
                    z4 = false;
                    qh1Var = qh1Var3;
                    dc4Var = dc4Var2;
                    nk3Var = nk3Var2;
                    mx0Var = mx0Var2;
                    k93Var2.m6065c0(-116881838);
                    lq3.m6935a(yy4.m12763q(), null, ob8.m7970n(lb5Var, 24.0f), f7975b, k93Var2, 3504, 0);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(-117150143);
                    if (bArr != null) {
                        obj = bArr;
                    } else {
                        obj = str;
                    }
                    mx0Var = mx0Var2;
                    lb5Var = lb5Var2;
                    z4 = z3;
                    dc4Var = dc4Var2;
                    nk3Var = nk3Var2;
                    qh1Var = qh1Var3;
                    l14.m6457d(obj, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(z4);
                }
            } else if (z) {
                k93Var2.m6065c0(-117345226);
                ob5 ob5VarM7960d = ob8.m7960d(lb5Var2, 1.0f);
                Object objM6051Q2 = k93Var2.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = new yf2((byte) 24);
                    k93Var2.m6083l0(objM6051Q2);
                }
                l14.m6455b(bArr, e38.m2743a(ob5VarM7960d, (y73) objM6051Q2), k93Var2, (i2 >> 3) & 14);
                k93Var2.m6090p(false);
                lb5Var = lb5Var2;
                z4 = false;
                qh1Var = qh1Var3;
                dc4Var = dc4Var2;
                nk3Var = nk3Var2;
                mx0Var = mx0Var2;
            } else {
                z3 = false;
                k93Var2.m6065c0(-117150143);
                if (bArr != null) {
                    obj = bArr;
                } else {
                    obj = str;
                }
                mx0Var = mx0Var2;
                lb5Var = lb5Var2;
                z4 = z3;
                dc4Var = dc4Var2;
                nk3Var = nk3Var2;
                qh1Var = qh1Var3;
                l14.m6457d(obj, null, ob8.m7960d(lb5Var2, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8056);
                k93Var2 = k93Var;
                k93Var2.m6090p(z4);
            }
            k93Var2.m6090p(true);
            ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(uz0.f36301a.m10834b(lb5Var, fv7.f10113r), 28.0f), ot7.f26218a), jo7.m5801h(4280953386L), nk3Var);
            s15 s15VarM9036c3 = qz0.m9036c(mx0Var, z4);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM11969p2);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var2, s15VarM9036c3);
            tt4.m10372G(qh1Var, k93Var2, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var2, qh1Var4, k93Var2);
            tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P3);
            lq3.m6935a(a25.m58l(), null, ob8.m7970n(lb5Var, 16.0f), bc1.f2451e, k93Var2, 3504, 0);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new os1(str, bArr, z, z2, w73Var, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m3015b(String str, bh1 bh1Var, k93 k93Var, int i) {
        k93Var.m6067d0(522084101);
        int i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7960d(lb5.f19503i, 1.0f), 22.0f, 0.0f, 2);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10108m, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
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
            m3017d(str, k93Var, i2 & 14);
            ml1.m7230r(6, bh1Var, k93Var, true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new qa0(str, bh1Var, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m3016c(String str, k93 k93Var, int i) {
        k93Var.m6067d0(183758152);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2);
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            pw8.m8565b(str, null, bc1.f2451e, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, (i2 & 14) | 24960, 48, 259946);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0239gd(str, i, (byte) 7);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m3017d(String str, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1111499079);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2);
        if (!k93Var2.m6053T(i2 & 1, (i2 & 3) != 2)) {
            k93Var2.m6056W();
        } else if (str.length() == 0) {
            k93Var2.m6065c0(-1528698622);
            pw8.m8565b(ec4.m2880a((dl8) xj8.f40422I.getValue(), new Object[0], k93Var2), null, f7975b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
            k93Var2 = k93Var;
            k93Var2.m6090p(false);
        } else {
            k93Var2.m6065c0(-1528484133);
            k93Var2.m6090p(false);
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0239gd(str, i, (byte) 8);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m3018e(final String str, final String str2, final y73 y73Var, final String str3, final y73 y73Var2, final byte[] bArr, final boolean z, final w73 w73Var, final boolean z2, final boolean z3, final String str4, final w73 w73Var2, final w73 w73Var3, final boolean z4, final w73 w73Var4, k93 k93Var, final int i) {
        Object c0162ea;
        str.getClass();
        str2.getClass();
        y73Var.getClass();
        str3.getClass();
        y73Var2.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(-729136439);
        int i2 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(str2) ? 32 : 16) | (k93Var.m6074h(y73Var) ? 256 : 128) | (k93Var.m6070f(str3) ? 2048 : 1024) | (k93Var.m6074h(y73Var2) ? 16384 : 8192) | (k93Var.m6074h(bArr) ? 131072 : 65536) | (k93Var.m6072g(z) ? 1048576 : 524288) | (k93Var.m6074h(w73Var) ? 8388608 : 4194304) | (k93Var.m6072g(z2) ? 67108864 : 33554432) | (k93Var.m6072g(z3) ? 536870912 : 268435456);
        int i3 = (k93Var.m6070f(str4) ? 4 : 2) | (k93Var.m6074h(w73Var2) ? 32 : 16) | (k93Var.m6074h(w73Var3) ? 256 : 128) | (k93Var.m6072g(z4) ? 2048 : 1024) | (k93Var.m6074h(w73Var4) ? 16384 : 8192);
        if (k93Var.m6053T(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 9363) == 9362) ? false : true)) {
            ef5 ef5VarM4851u = i15.m4851u(Boolean.valueOf(z3 && !z4), k93Var);
            ef5 ef5VarM4851u2 = i15.m4851u(w73Var4, k93Var);
            boolean zM6070f = k93Var.m6070f(ef5VarM4851u);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (zM6070f || objM6051Q == obj) {
                objM6051Q = new C0864x9(ef5VarM4851u, (byte) 29);
                k93Var.m6083l0(objM6051Q);
            }
            c98 c98VarM4224C = gp4.m4224C((y73) objM6051Q, k93Var, 6, 0);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            final boolean zM1382b = bz0VarM5341K.m1382b();
            final vv8 vv8VarM9649D = s85.m9649D(str2, k93Var, (i2 >> 3) & 14, 2);
            final vv8 vv8VarM9649D2 = s85.m9649D(str3, k93Var, (i2 >> 9) & 14, 2);
            final ef5 ef5VarM4851u3 = i15.m4851u(y73Var, k93Var);
            final ef5 ef5VarM4851u4 = i15.m4851u(y73Var2, k93Var);
            boolean zM6070f2 = k93Var.m6070f(vv8VarM9649D) | k93Var.m6070f(ef5VarM4851u3);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == obj) {
                objM6051Q2 = new am2(vv8VarM9649D, ef5VarM4851u3, null, (byte) 0);
                k93Var.m6083l0(objM6051Q2);
            }
            ni0.m7556k((m83) objM6051Q2, k93Var, vv8VarM9649D);
            boolean zM6070f3 = k93Var.m6070f(vv8VarM9649D2) | k93Var.m6070f(ef5VarM4851u4);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q3 == obj) {
                objM6051Q3 = new am2(vv8VarM9649D2, ef5VarM4851u4, null, (byte) 1);
                k93Var.m6083l0(objM6051Q3);
            }
            ni0.m7556k((m83) objM6051Q3, k93Var, vv8VarM9649D2);
            Object objM6051Q4 = k93Var.m6051Q();
            if (objM6051Q4 == obj) {
                objM6051Q4 = new qz2();
                k93Var.m6083l0(objM6051Q4);
            }
            final qz2 qz2Var = (qz2) objM6051Q4;
            Object objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == obj) {
                objM6051Q5 = k15.m5965v(e72.m2814h(lb5.f19503i, ot7.m8136b(22.0f)), f7974a, f7976c, null, 12);
                k93Var.m6083l0(objM6051Q5);
            }
            final ob5 ob5Var = (ob5) objM6051Q5;
            Boolean boolValueOf = Boolean.valueOf(z4);
            int i4 = i3 & 7168;
            boolean zM6070f4 = (i4 == 2048) | k93Var.m6070f(bz0VarM5341K) | k93Var.m6070f(ef5VarM4851u2);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q6 == obj) {
                c0162ea = new C0162ea(z4, bz0VarM5341K, ef5VarM4851u2, null, (byte) 3);
                k93Var.m6083l0(c0162ea);
            } else {
                c0162ea = objM6051Q6;
            }
            ni0.m7556k((m83) c0162ea, k93Var, boolValueOf);
            final boolean z5 = (!z2 || z3 || z4 || zM1382b != 0 || nl8.m7654p0(vv8VarM9649D.m11142b().f37527k)) ? false : true;
            mt7 mt7VarM8137c = ot7.m8137c(32.0f, 32.0f, 12);
            long jM1005c = bc1.m1005c(0.78f, bc1.f2448b);
            boolean zM6070f5 = k93Var.m6070f(ef5VarM4851u) | (i4 == 2048);
            Object objM6051Q7 = k93Var.m6051Q();
            if (zM6070f5 || objM6051Q7 == obj) {
                objM6051Q7 = new C0901y9(z4, ef5VarM4851u, (byte) 1);
                k93Var.m6083l0(objM6051Q7);
            }
            iz1.m5362i(w73Var2, c98VarM4224C, bz0VarM5341K, null, (w73) objM6051Q7, 0.0f, false, mt7VarM8137c, f7974a, 0L, jM1005c, null, new qh1((byte) 20), null, e72.m2831y(942131677, new n83() { // from class: wl2
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj2, Object obj3, Object obj4) {
                    vv8 vv8Var;
                    C0769up c0769up;
                    k93 k93Var2 = (k93) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ((yc1) obj2).getClass();
                    if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                        kz2 kz2Var = (kz2) k93Var2.m6078j(oj1.f25526i);
                        qe8 qe8Var = (qe8) k93Var2.m6078j(oj1.f25534q);
                        boolean zM6074h = k93Var2.m6074h(kz2Var) | k93Var2.m6070f(qe8Var);
                        Object objM6051Q8 = k93Var2.m6051Q();
                        C0769up c0769up2 = ti1.f33974a;
                        if (zM6074h || objM6051Q8 == c0769up2) {
                            objM6051Q8 = new yl2(kz2Var, qe8Var, (byte) 0);
                            k93Var2.m6083l0(objM6051Q8);
                        }
                        final w73 w73Var5 = (w73) objM6051Q8;
                        boolean z6 = zM1382b;
                        Boolean boolValueOf2 = Boolean.valueOf(z6);
                        boolean zM6072g = k93Var2.m6072g(z6) | k93Var2.m6070f(w73Var5);
                        Object objM6051Q9 = k93Var2.m6051Q();
                        if (zM6072g || objM6051Q9 == c0769up2) {
                            objM6051Q9 = new bm2(z6, w73Var5, null, (byte) 0);
                            k93Var2.m6083l0(objM6051Q9);
                        }
                        ni0.m7556k((m83) objM6051Q9, k93Var2, boolValueOf2);
                        lb5 lb5Var = lb5.f19503i;
                        ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                        boolean zM6074h2 = k93Var2.m6074h(kz2Var) | k93Var2.m6070f(qe8Var);
                        Object objM6051Q10 = k93Var2.m6051Q();
                        if (zM6074h2 || objM6051Q10 == c0769up2) {
                            objM6051Q10 = new dm2(kz2Var, qe8Var, (byte) 0);
                            k93Var2.m6083l0(objM6051Q10);
                        }
                        ob5 ob5VarM1244b = bp8.m1244b(ob5VarM7962f, kz2Var, qe8Var, (PointerInputEventHandler) objM6051Q10);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                        int iHashCode = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l = k93Var2.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM1244b);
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
                        tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                        qh1 qh1Var2 = fv7.f10074E;
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        qh1 qh1Var3 = fv7.f10076G;
                        tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                        tt4.m10369D(k93Var2);
                        qh1 qh1Var4 = fv7.f10073D;
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                        ob5 ob5VarM7531R = ni0.m7531R(ld0.m6747Q(j15.m5470z(l14.m6477y(ob8.m7962f(lb5Var, 1.0f), new rh1((byte) 3))), ld0.m6740H(k93Var2), false, 14), 24.0f, 0.0f, 2);
                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l2 = k93Var2.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                        ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 24.0f, 0.0f, 20.0f, 5);
                        mx0 mx0Var = fv7.f10109n;
                        s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
                        int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l3 = k93Var2.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l3);
                        ml1.m7232t(iHashCode3, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P3);
                        ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(lb5Var, 36.0f, 4.0f), ot7.m8136b(2.0f));
                        long j = bc1.f2451e;
                        long jM1005c2 = bc1.m1005c(0.5f, j);
                        nk3 nk3Var = e65.f7205r;
                        qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM1005c2, nk3Var), k93Var2, 0);
                        k93Var2.m6090p(true);
                        ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
                        cu7 cu7VarM628a = au7.m628a(new C0964zz(20.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
                        int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l4 = k93Var2.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7962f2);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, cu7VarM628a);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l4);
                        ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
                        boolean z8 = z3;
                        boolean z9 = (z8 || z6) ? false : true;
                        boolean zM6070f6 = k93Var2.m6070f(w73Var5);
                        w73 w73Var6 = w73Var;
                        boolean zM6070f7 = zM6070f6 | k93Var2.m6070f(w73Var6);
                        Object objM6051Q11 = k93Var2.m6051Q();
                        if (zM6070f7 || objM6051Q11 == c0769up2) {
                            objM6051Q11 = new C0311ib(w73Var5, w73Var6, (byte) 2);
                            k93Var2.m6083l0(objM6051Q11);
                        }
                        em2.m3014a(str, bArr, z, z9, (w73) objM6051Q11, k93Var2, 0);
                        vv8 vv8Var2 = vv8VarM9649D;
                        String string = vv8Var2.m11142b().f37527k.toString();
                        final byte b = 1;
                        if4 if4Var = new if4(1.0f, true);
                        Object objM6051Q12 = k93Var2.m6051Q();
                        if (objM6051Q12 == c0769up2) {
                            objM6051Q12 = new yf2((byte) 25);
                            k93Var2.m6083l0(objM6051Q12);
                        }
                        pw8.m8565b(string, e38.m2744b(if4Var, false, (y73) objM6051Q12), j, qu4.m8959o(18), null, null, cp4.m1996C(k93Var2), 0L, null, new ir8(6), qu4.m8959o(24), 2, false, 2, 0, null, null, k93Var2, 24960, 25008, 238440);
                        k93 k93Var3 = k93Var2;
                        ov6.m8170A(k93Var3, true, lb5Var, 20.0f, k93Var3);
                        qz0.m9034a(C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 1.0f), bc1.m1005c(0.05f, j), nk3Var), k93Var3, 6);
                        xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 20.0f));
                        em2.m3016c(ec4.m2880a((dl8) kk8.f18195k0.getValue(), new Object[0], k93Var3), k93Var3, 0);
                        xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 18.0f));
                        xu2 xu2Var = new xu2(new n15(40));
                        boolean z10 = (z8 || z6) ? false : true;
                        ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 60.0f);
                        ob5 ob5Var2 = ob5Var;
                        ob5 ob5VarMo6714D = ob5VarM7964h.mo6714D(ob5Var2);
                        Object objM6051Q13 = k93Var3.m6051Q();
                        if (objM6051Q13 == c0769up2) {
                            objM6051Q13 = new yf2((byte) 26);
                            k93Var3.m6083l0(objM6051Q13);
                        }
                        ob5 ob5VarM2744b = e38.m2744b(ob5VarMo6714D, false, (y73) objM6051Q13);
                        fv7 fv7Var = fv7.f10101f0;
                        lx8 lx8VarM3019f = em2.m3019f(k93Var3);
                        te8 te8Var = new te8(j);
                        boolean z11 = z10;
                        u74 u74Var = new u74(0, 0, 6, 119);
                        Object objM6051Q14 = k93Var3.m6051Q();
                        final qz2 qz2Var2 = qz2Var;
                        if (objM6051Q14 == c0769up2) {
                            objM6051Q14 = new p74() { // from class: vl2
                                @Override // p000.p74
                                /* JADX INFO: renamed from: a */
                                public final void mo5831a(it8 it8Var) {
                                    byte b2 = b;
                                    Object obj5 = qz2Var2;
                                    switch (b2) {
                                        case 0:
                                            ((w73) obj5).mo240b();
                                            break;
                                        default:
                                            qz2.m9038a((qz2) obj5);
                                            break;
                                    }
                                }
                            };
                            k93Var3.m6083l0(objM6051Q14);
                        }
                        final byte b2 = 0;
                        gw0.m4312a(vv8Var2, ob5VarM2744b, z11, false, xu2Var, lx8VarM3019f, u74Var, (p74) objM6051Q14, fv7Var, te8Var, new jl9(vv8Var2, (byte) 9), null, k93Var3, 114843648, 22024);
                        xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 16.0f));
                        em2.m3016c(ec4.m2880a((dl8) tj8.f34113T.getValue(), new Object[0], k93Var3), k93Var3, 0);
                        xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 18.0f));
                        xu2 xu2Var2 = new xu2(new n15(180));
                        boolean z12 = (z8 || z6) ? false : true;
                        ob5 ob5VarM6236p = kf2.m6236p(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 60.0f, 0.0f, 2).mo6714D(ob5Var2), qz2Var2);
                        Object objM6051Q15 = k93Var3.m6051Q();
                        if (objM6051Q15 == c0769up2) {
                            objM6051Q15 = new yf2((byte) 21);
                            k93Var3.m6083l0(objM6051Q15);
                        }
                        ob5 ob5VarM2744b2 = e38.m2744b(ob5VarM6236p, false, (y73) objM6051Q15);
                        lx8 lx8VarM3019f2 = em2.m3019f(k93Var3);
                        te8 te8Var2 = new te8(j);
                        hu8 hu8Var = new hu8(3, 1);
                        u74 u74Var2 = new u74(0, 0, 7, 119);
                        boolean zM6070f8 = k93Var3.m6070f(w73Var5);
                        Object objM6051Q16 = k93Var3.m6051Q();
                        if (zM6070f8 || objM6051Q16 == c0769up2) {
                            objM6051Q16 = new p74() { // from class: vl2
                                @Override // p000.p74
                                /* JADX INFO: renamed from: a */
                                public final void mo5831a(it8 it8Var) {
                                    byte b3 = b2;
                                    Object obj5 = w73Var5;
                                    switch (b3) {
                                        case 0:
                                            ((w73) obj5).mo240b();
                                            break;
                                        default:
                                            qz2.m9038a((qz2) obj5);
                                            break;
                                    }
                                }
                            };
                            k93Var3.m6083l0(objM6051Q16);
                        }
                        vv8 vv8Var3 = vv8VarM9649D2;
                        gw0.m4312a(vv8Var3, ob5VarM2744b2, z12, false, xu2Var2, lx8VarM3019f2, u74Var2, (p74) objM6051Q16, hu8Var, te8Var2, new b0a(vv8Var3), null, k93Var3, 102260736, 22024);
                        String str5 = str4;
                        if (str5 == null || nl8.m7654p0(str5)) {
                            vv8Var = vv8Var3;
                            c0769up = c0769up2;
                            k93Var3.m6065c0(-1969738679);
                            k93Var3.m6090p(false);
                        } else {
                            k93Var3.m6065c0(-1970169207);
                            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 12.0f));
                            Object objM6051Q17 = k93Var3.m6051Q();
                            if (objM6051Q17 == c0769up2) {
                                objM6051Q17 = new yf2((byte) 22);
                                k93Var3.m6083l0(objM6051Q17);
                            }
                            vv8Var = vv8Var3;
                            c0769up = c0769up2;
                            pw8.m8565b(str5, e38.m2744b(lb5Var, false, (y73) objM6051Q17), jo7.m5801h(4294929259L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var3, 24960, 48, 259944);
                            k93Var3 = k93Var3;
                            k93Var3.m6090p(false);
                        }
                        ob5 ob5VarM2814h2 = e72.m2814h(ob8.m7964h(ov6.m8180h(lb5Var, 24.0f, k93Var3, lb5Var, 1.0f), 56.0f), ot7.m8135a(50));
                        boolean z13 = z5;
                        ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM2814h2, (z13 || z8) ? j : jo7.m5801h(4280098077L), nk3Var);
                        tr7 tr7Var = new tr7(0);
                        boolean zM6070f9 = k93Var3.m6070f(w73Var5);
                        ef5 ef5Var = ef5VarM4851u3;
                        boolean zM6070f10 = zM6070f9 | k93Var3.m6070f(ef5Var) | k93Var3.m6070f(vv8Var2);
                        ef5 ef5Var2 = ef5VarM4851u4;
                        vv8 vv8Var4 = vv8Var;
                        boolean zM6070f11 = zM6070f10 | k93Var3.m6070f(ef5Var2) | k93Var3.m6070f(vv8Var4);
                        w73 w73Var7 = w73Var3;
                        boolean zM6070f12 = zM6070f11 | k93Var3.m6070f(w73Var7);
                        Object objM6051Q18 = k93Var3.m6051Q();
                        if (zM6070f12 || objM6051Q18 == c0769up) {
                            vp1 vp1Var = new vp1(w73Var5, vv8Var2, vv8Var4, w73Var7, ef5Var, ef5Var2);
                            k93Var3.m6083l0(vp1Var);
                            objM6051Q18 = vp1Var;
                        }
                        ob5 ob5VarM2498q = ds7.m2498q(ob5VarM11969p, z13, null, tr7Var, (w73) objM6051Q18, 10);
                        s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                        int iHashCode5 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l5 = k93Var3.m6082l();
                        ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var3, ob5VarM2498q);
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(dc4Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var3, s15VarM9036c3);
                        tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l5);
                        ml1.m7232t(iHashCode5, k93Var3, qh1Var3, k93Var3);
                        tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P5);
                        if (z8) {
                            k93Var3.m6065c0(-341411087);
                            la7.m6675a(ob8.m7970n(lb5Var, 22.0f), em2.f7974a, 2.0f, 0L, 0, 0.0f, k93Var3, 438, 56);
                            k93Var3.m6090p(false);
                        } else {
                            k93Var3.m6065c0(-341136148);
                            k93 k93Var4 = k93Var3;
                            pw8.m8565b(ec4.m2880a((dl8) cj8.f4465d0.getValue(), new Object[0], k93Var3), null, z13 ? em2.f7974a : em2.f7975b, qu4.m8959o(14), null, p13.f26603o, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 1597440, 0, 261930);
                            k93Var3 = k93Var4;
                            k93Var3.m6090p(false);
                        }
                        ov6.m8170A(k93Var3, true, lb5Var, 16.0f, k93Var3);
                        k93Var3.m6090p(true);
                        k93Var3.m6090p(true);
                    } else {
                        k93Var2.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, ((i3 >> 3) & 14) | 100663296, 197040, 18024);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(str, str2, y73Var, str3, y73Var2, bArr, z, w73Var, z2, z3, str4, w73Var2, w73Var3, z4, w73Var4, i) { // from class: xl2

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f40533i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f40534j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ y73 f40535k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ String f40536l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ y73 f40537m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ byte[] f40538n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ boolean f40539o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ w73 f40540p;

                /* JADX INFO: renamed from: q */
                public final /* synthetic */ boolean f40541q;

                /* JADX INFO: renamed from: r */
                public final /* synthetic */ boolean f40542r;

                /* JADX INFO: renamed from: s */
                public final /* synthetic */ String f40543s;

                /* JADX INFO: renamed from: t */
                public final /* synthetic */ w73 f40544t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ w73 f40545u;

                /* JADX INFO: renamed from: v */
                public final /* synthetic */ boolean f40546v;

                /* JADX INFO: renamed from: w */
                public final /* synthetic */ w73 f40547w;

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM4828F = i15.m4828F(1);
                    em2.m3018e(this.f40533i, this.f40534j, this.f40535k, this.f40536l, this.f40537m, this.f40538n, this.f40539o, this.f40540p, this.f40541q, this.f40542r, this.f40543s, this.f40544t, this.f40545u, this.f40546v, this.f40547w, (k93) obj2, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f */
    public static final lx8 m3019f(k93 k93Var) {
        q03 q03VarM1997D = cp4.m1997D(k93Var);
        return new lx8(f7975b, qu4.m8959o(13), null, null, q03VarM1997D, 0L, null, null, 0, 0, qu4.m8959o(20), null, 16646108);
    }
}
