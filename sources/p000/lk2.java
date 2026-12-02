package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lk2 {

    /* JADX INFO: renamed from: a */
    public static final long f19982a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f19983b = jo7.m5801h(4288256409L);

    /* JADX INFO: renamed from: c */
    public static final long f19984c = jo7.m5801h(4293768779L);

    /* JADX INFO: renamed from: d */
    public static final List f19985d = zl5.m13004D(new pe8(jo7.m5801h(4284169490L), 4538187274892072714L, 0.94f, 0.91f, 0.86f));

    /* JADX INFO: renamed from: a */
    public static final void m6863a(int i, int i2, k93 k93Var, ob5 ob5Var, String str) {
        int i3;
        ob5 ob5Var2;
        k93Var.m6067d0(1739563140);
        if ((i & 6) == 0) {
            i3 = i | (k93Var.m6070f(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= k93Var.m6070f(ob5Var) ? 32 : 16;
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            ob5 ob5Var3 = i4 != 0 ? lb5.f19503i : ob5Var;
            pw8.m8565b(str, ob5Var3, f19983b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var, (i3 & 14) | 24960 | (i3 & 112), 48, 259944);
            ob5Var2 = ob5Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new pm0(str, ob5Var2, i, i2, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x02df  */
    /* JADX WARN: Code duplicated, block: B:112:0x0374  */
    /* JADX WARN: Code duplicated, block: B:113:0x0378  */
    /* JADX WARN: Code duplicated, block: B:116:0x03b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:120:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:85:0x027c  */
    /* JADX WARN: Code duplicated, block: B:86:0x027e  */
    /* JADX WARN: Code duplicated, block: B:89:0x028a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0292  */
    /* JADX WARN: Code duplicated, block: B:92:0x0295  */
    /* JADX WARN: Code duplicated, block: B:95:0x029d A[PHI: r4 r17
  0x029d: PHI (r4v40 oi8) = (r4v35 oi8), (r4v41 oi8) binds: [B:94:0x029b, B:91:0x0292] A[DONT_GENERATE, DONT_INLINE]
  0x029d: PHI (r17v6 qh1) = (r17v1 qh1), (r17v8 qh1) binds: [B:94:0x029b, B:91:0x0292] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:96:0x029f  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ad  */
    /* JADX INFO: renamed from: b */
    public static final void m6864b(fh2 fh2Var, w73 w73Var, w73 w73Var2, ob5 ob5Var, oi8 oi8Var, k93 k93Var, int i) {
        int i2;
        ob5 ob5Var2;
        ob5 ob5Var3;
        C0769up c0769up;
        boolean z;
        oi8 oi8Var2;
        qh1 qh1Var;
        boolean z2;
        boolean z3;
        boolean zM6074h;
        Object objM6051Q;
        boolean zM6070f;
        Object objM6051Q2;
        C0769up c0769up2;
        Object objM6051Q3;
        w73 w73Var3 = w73Var;
        k93 k93Var2 = k93Var;
        fh2Var.getClass();
        w73Var3.getClass();
        w73Var2.getClass();
        k93Var2.m6067d0(896036356);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(fh2Var) : k93Var2.m6074h(fh2Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= (32768 & i) == 0 ? k93Var2.m6070f(oi8Var) : k93Var2.m6074h(oi8Var) ? 16384 : 8192;
        }
        int i4 = i3;
        if (k93Var2.m6053T(i4 & 1, (i4 & 9363) != 9362)) {
            k93Var2.m6058Y();
            int i5 = i & 1;
            lb5 lb5Var = lb5.f19503i;
            if (i5 == 0 || k93Var2.m6036B()) {
                ob5Var3 = lb5Var;
            } else {
                k93Var2.m6056W();
                ob5Var3 = ob5Var;
            }
            k93Var2.m6091q();
            sh2 sh2Var = fh2Var.f9421a;
            boolean zM6070f2 = k93Var2.m6070f(sh2Var);
            Object objM6051Q4 = k93Var2.m6051Q();
            C0769up c0769up3 = ti1.f33974a;
            if (zM6070f2 || objM6051Q4 == c0769up3) {
                objM6051Q4 = new jj2(sh2Var, null, xn2.f40641i);
                k93Var2.m6083l0(objM6051Q4);
            }
            jj2 jj2Var = (jj2) objM6051Q4;
            boolean z4 = !sh2Var.f32288r.contains("Minutes");
            Object[] objArr = {sh2Var.f32272b, sh2Var.f32273c};
            Object objM6051Q5 = k93Var2.m6051Q();
            if (objM6051Q5 == c0769up3) {
                objM6051Q5 = new xj2((byte) 1);
                k93Var2.m6083l0(objM6051Q5);
            }
            ef5 ef5Var = (ef5) cp4.m2007N(objArr, (w73) objM6051Q5, k93Var2, 48);
            yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var2);
            WeakHashMap weakHashMap = nn9.f24117w;
            float fM11163d = z14.m12814m(s05.m9513l(k93Var2).f24123f, k93Var2).m11163d();
            vz3 vz3VarM12814m = z14.m12814m(s05.m9513l(k93Var2).f24129l, k93Var2);
            ce4 ce4Var = (ce4) k93Var2.m6078j(oj1.f25531n);
            boolean zM6070f3 = k93Var2.m6070f(yi4VarM322a);
            Object objM6051Q6 = k93Var2.m6051Q();
            if (zM6070f3 || objM6051Q6 == c0769up3) {
                objM6051Q6 = new ik2(yi4VarM322a, (byte) 0);
                k93Var2.m6083l0(objM6051Q6);
            }
            jg8 jg8VarM10874F = v15.m10874F((y73) objM6051Q6, k93Var2);
            ob5 ob5VarM7960d = ob8.m7960d(ob5Var3, 1.0f);
            nk3 nk3Var = e65.f7205r;
            ob5 ob5Var4 = ob5Var3;
            long j = f19982a;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM7960d, j, nk3Var);
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z5 = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z5) {
                k93Var2.m6080k(dc4Var);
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
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
            boolean zM6070f4 = k93Var2.m6070f(yi4VarM322a);
            Object objM6051Q7 = k93Var2.m6051Q();
            if (zM6070f4 || objM6051Q7 == c0769up3) {
                objM6051Q7 = new C0128dc(yi4VarM322a, (byte) 9);
                k93Var2.m6083l0(objM6051Q7);
            }
            w73 w73Var4 = (w73) objM6051Q7;
            boolean zM6070f5 = k93Var2.m6070f(jg8VarM10874F);
            Object objM6051Q8 = k93Var2.m6051Q();
            if (zM6070f5 || objM6051Q8 == c0769up3) {
                objM6051Q8 = new h50(jg8VarM10874F, (byte) 7);
                k93Var2.m6083l0(objM6051Q8);
            }
            float f = fM11163d + 108.0f;
            ob5 ob5VarM9648C = s85.m9648C(ob5VarM7960d2, w73Var4, (w73) objM6051Q8, f, j, (fM11163d + 58.0f) / f, null, 0L, 208);
            s15 s15VarM9036c2 = qz0.m9036c(mx0Var, false);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM9648C);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var2, s15VarM9036c2);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var4, k93Var2);
            tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P2);
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), fM11163d + 390.0f);
            boolean zM6070f6 = k93Var2.m6070f(jg8VarM10874F);
            Object objM6051Q9 = k93Var2.m6051Q();
            if (zM6070f6) {
                c0769up = c0769up3;
            } else {
                c0769up = c0769up3;
                if (objM6051Q9 == c0769up) {
                }
                qz0.m9034a(k15.m5965v(z14.m12788B(ob5VarM7964h, (y73) objM6051Q9), bc1.f2454h, f19985d, null, 12), k93Var2, 0);
                ob5 ob5VarM7960d3 = ob8.m7960d(lb5Var, 1.0f);
                iw5 iw5Var = new iw5(ni0.m7574v(vz3VarM12814m, ce4Var) + 20.0f, fM11163d + 100.0f, ni0.m7573u(vz3VarM12814m, ce4Var) + 20.0f, vz3VarM12814m.mo1367a() + 36.0f);
                boolean zM6074h2 = k93Var2.m6074h(sh2Var);
                if ((i4 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z6 = zM6074h2 | z;
                if (((57344 & i4) ^ 24576) > 16384) {
                    oi8Var2 = oi8Var;
                    if (k93Var2.m6074h(oi8Var2)) {
                        qh1Var = qh1Var2;
                    }
                    z2 = true;
                    boolean zM6072g = z6 | z2 | k93Var2.m6072g(z4);
                    if ((i4 & 14) != 4 || ((i4 & 8) != 0 && k93Var2.m6074h(fh2Var))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    zM6074h = zM6072g | z3 | k93Var2.m6074h(jj2Var) | k93Var2.m6070f(ef5Var);
                    objM6051Q = k93Var2.m6051Q();
                    if (zM6074h || objM6051Q == c0769up) {
                        objM6051Q = new kk2(z4, sh2Var, jj2Var, fh2Var, oi8Var2, w73Var2, ef5Var, (byte) 0);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    qh1 qh1Var6 = qh1Var;
                    zl5.m13026e(ob5VarM7960d3, yi4VarM322a, iw5Var, null, null, null, false, null, (y73) objM6051Q, k93Var, 6, 504);
                    k93Var.m6090p(true);
                    ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(yb4.m12570D(ob8.m7962f(lb5Var, 1.0f), new do4(s05.m9513l(k93Var).f24129l, i15.f13608b | 16)), 20.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 0.0f, 13);
                    s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                    int iHashCode3 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l3 = k93Var.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7533T);
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var6, k93Var, s15VarM9036c3);
                    tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var, qh1Var4, k93Var);
                    tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P3);
                    mx0 mx0Var2 = fv7.f10108m;
                    uz0 uz0Var = uz0.f36301a;
                    w73Var3 = w73Var;
                    gn0.m4167c(w73Var3, uz0Var.m10834b(lb5Var, mx0Var2), k93Var, (i4 >> 3) & 14, 0);
                    mt7 mt7Var = ot7.f26218a;
                    ob5 ob5VarM7964h2 = ob8.m7964h(uz0Var.m10834b(lb5Var, fv7.f10109n), 46.0f);
                    zM6070f = k93Var.m6070f(jg8VarM10874F);
                    objM6051Q2 = k93Var.m6051Q();
                    c0769up2 = c0769up;
                    if (zM6070f || objM6051Q2 == c0769up2) {
                        objM6051Q2 = new ip0(jg8VarM10874F, (byte) 5);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM12788B = z14.m12788B(ob5VarM7964h2, (y73) objM6051Q2);
                    objM6051Q3 = k93Var.m6051Q();
                    if (objM6051Q3 == c0769up2) {
                        objM6051Q3 = new yf2((byte) 16);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    e72.m2809c(null, mt7Var, e38.m2743a(ob5VarM12788B, (y73) objM6051Q3), null, bc1.m1005c(0.64f, jo7.m5801h(4280756007L)), dz0.f6917c, k93Var, 221190, 8);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(true);
                    ob5Var2 = ob5Var4;
                } else {
                    oi8Var2 = oi8Var;
                }
                qh1Var = qh1Var2;
                if ((i4 & 24576) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zM6072g2 = z6 | z2 | k93Var2.m6072g(z4);
                if ((i4 & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                zM6074h = zM6072g2 | z3 | k93Var2.m6074h(jj2Var) | k93Var2.m6070f(ef5Var);
                objM6051Q = k93Var2.m6051Q();
                if (zM6074h) {
                    objM6051Q = new kk2(z4, sh2Var, jj2Var, fh2Var, oi8Var2, w73Var2, ef5Var, (byte) 0);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new kk2(z4, sh2Var, jj2Var, fh2Var, oi8Var2, w73Var2, ef5Var, (byte) 0);
                    k93Var2.m6083l0(objM6051Q);
                }
                qh1 qh1Var7 = qh1Var;
                zl5.m13026e(ob5VarM7960d3, yi4VarM322a, iw5Var, null, null, null, false, null, (y73) objM6051Q, k93Var, 6, 504);
                k93Var.m6090p(true);
                ob5 ob5VarM7533T2 = ni0.m7533T(ni0.m7531R(yb4.m12570D(ob8.m7962f(lb5Var, 1.0f), new do4(s05.m9513l(k93Var).f24129l, i15.f13608b | 16)), 20.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 0.0f, 13);
                s15 s15VarM9036c4 = qz0.m9036c(mx0Var, false);
                int iHashCode4 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l4 = k93Var.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, ob5VarM7533T2);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var7, k93Var, s15VarM9036c4);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var, qh1Var4, k93Var);
                tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P4);
                mx0 mx0Var3 = fv7.f10108m;
                uz0 uz0Var2 = uz0.f36301a;
                w73Var3 = w73Var;
                gn0.m4167c(w73Var3, uz0Var2.m10834b(lb5Var, mx0Var3), k93Var, (i4 >> 3) & 14, 0);
                mt7 mt7Var2 = ot7.f26218a;
                ob5 ob5VarM7964h3 = ob8.m7964h(uz0Var2.m10834b(lb5Var, fv7.f10109n), 46.0f);
                zM6070f = k93Var.m6070f(jg8VarM10874F);
                objM6051Q2 = k93Var.m6051Q();
                c0769up2 = c0769up;
                if (zM6070f) {
                    objM6051Q2 = new ip0(jg8VarM10874F, (byte) 5);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new ip0(jg8VarM10874F, (byte) 5);
                    k93Var.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM12788B2 = z14.m12788B(ob5VarM7964h3, (y73) objM6051Q2);
                objM6051Q3 = k93Var.m6051Q();
                if (objM6051Q3 == c0769up2) {
                    objM6051Q3 = new yf2((byte) 16);
                    k93Var.m6083l0(objM6051Q3);
                }
                e72.m2809c(null, mt7Var2, e38.m2743a(ob5VarM12788B2, (y73) objM6051Q3), null, bc1.m1005c(0.64f, jo7.m5801h(4280756007L)), dz0.f6917c, k93Var, 221190, 8);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                k93Var2.m6090p(true);
                ob5Var2 = ob5Var4;
            }
            objM6051Q9 = new ip0(jg8VarM10874F, (byte) 4);
            k93Var2.m6083l0(objM6051Q9);
            qz0.m9034a(k15.m5965v(z14.m12788B(ob5VarM7964h, (y73) objM6051Q9), bc1.f2454h, f19985d, null, 12), k93Var2, 0);
            ob5 ob5VarM7960d4 = ob8.m7960d(lb5Var, 1.0f);
            iw5 iw5Var2 = new iw5(ni0.m7574v(vz3VarM12814m, ce4Var) + 20.0f, fM11163d + 100.0f, ni0.m7573u(vz3VarM12814m, ce4Var) + 20.0f, vz3VarM12814m.mo1367a() + 36.0f);
            boolean zM6074h3 = k93Var2.m6074h(sh2Var);
            if ((i4 & 896) == 256) {
                z = true;
            } else {
                z = false;
            }
            boolean z7 = zM6074h3 | z;
            if (((57344 & i4) ^ 24576) > 16384) {
                oi8Var2 = oi8Var;
                if (k93Var2.m6074h(oi8Var2)) {
                    qh1Var = qh1Var2;
                }
                z2 = true;
                boolean zM6072g3 = z7 | z2 | k93Var2.m6072g(z4);
                if ((i4 & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                zM6074h = zM6072g3 | z3 | k93Var2.m6074h(jj2Var) | k93Var2.m6070f(ef5Var);
                objM6051Q = k93Var2.m6051Q();
                if (zM6074h) {
                    objM6051Q = new kk2(z4, sh2Var, jj2Var, fh2Var, oi8Var2, w73Var2, ef5Var, (byte) 0);
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    objM6051Q = new kk2(z4, sh2Var, jj2Var, fh2Var, oi8Var2, w73Var2, ef5Var, (byte) 0);
                    k93Var2.m6083l0(objM6051Q);
                }
                qh1 qh1Var8 = qh1Var;
                zl5.m13026e(ob5VarM7960d4, yi4VarM322a, iw5Var2, null, null, null, false, null, (y73) objM6051Q, k93Var, 6, 504);
                k93Var.m6090p(true);
                ob5 ob5VarM7533T3 = ni0.m7533T(ni0.m7531R(yb4.m12570D(ob8.m7962f(lb5Var, 1.0f), new do4(s05.m9513l(k93Var).f24129l, i15.f13608b | 16)), 20.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 0.0f, 13);
                s15 s15VarM9036c5 = qz0.m9036c(mx0Var, false);
                int iHashCode5 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l5 = k93Var.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, ob5VarM7533T3);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var8, k93Var, s15VarM9036c5);
                tt4.m10372G(qh1Var3, k93Var, n16VarM6082l5);
                ml1.m7232t(iHashCode5, k93Var, qh1Var4, k93Var);
                tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P5);
                mx0 mx0Var4 = fv7.f10108m;
                uz0 uz0Var3 = uz0.f36301a;
                w73Var3 = w73Var;
                gn0.m4167c(w73Var3, uz0Var3.m10834b(lb5Var, mx0Var4), k93Var, (i4 >> 3) & 14, 0);
                mt7 mt7Var3 = ot7.f26218a;
                ob5 ob5VarM7964h4 = ob8.m7964h(uz0Var3.m10834b(lb5Var, fv7.f10109n), 46.0f);
                zM6070f = k93Var.m6070f(jg8VarM10874F);
                objM6051Q2 = k93Var.m6051Q();
                c0769up2 = c0769up;
                if (zM6070f) {
                    objM6051Q2 = new ip0(jg8VarM10874F, (byte) 5);
                    k93Var.m6083l0(objM6051Q2);
                } else {
                    objM6051Q2 = new ip0(jg8VarM10874F, (byte) 5);
                    k93Var.m6083l0(objM6051Q2);
                }
                ob5 ob5VarM12788B3 = z14.m12788B(ob5VarM7964h4, (y73) objM6051Q2);
                objM6051Q3 = k93Var.m6051Q();
                if (objM6051Q3 == c0769up2) {
                    objM6051Q3 = new yf2((byte) 16);
                    k93Var.m6083l0(objM6051Q3);
                }
                e72.m2809c(null, mt7Var3, e38.m2743a(ob5VarM12788B3, (y73) objM6051Q3), null, bc1.m1005c(0.64f, jo7.m5801h(4280756007L)), dz0.f6917c, k93Var, 221190, 8);
                k93Var2 = k93Var;
                k93Var2.m6090p(true);
                k93Var2.m6090p(true);
                ob5Var2 = ob5Var4;
            } else {
                oi8Var2 = oi8Var;
            }
            qh1Var = qh1Var2;
            if ((i4 & 24576) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zM6072g4 = z7 | z2 | k93Var2.m6072g(z4);
            if ((i4 & 14) != 4) {
                z3 = true;
            } else {
                z3 = true;
            }
            zM6074h = zM6072g4 | z3 | k93Var2.m6074h(jj2Var) | k93Var2.m6070f(ef5Var);
            objM6051Q = k93Var2.m6051Q();
            if (zM6074h) {
                objM6051Q = new kk2(z4, sh2Var, jj2Var, fh2Var, oi8Var2, w73Var2, ef5Var, (byte) 0);
                k93Var2.m6083l0(objM6051Q);
            } else {
                objM6051Q = new kk2(z4, sh2Var, jj2Var, fh2Var, oi8Var2, w73Var2, ef5Var, (byte) 0);
                k93Var2.m6083l0(objM6051Q);
            }
            qh1 qh1Var9 = qh1Var;
            zl5.m13026e(ob5VarM7960d4, yi4VarM322a, iw5Var2, null, null, null, false, null, (y73) objM6051Q, k93Var, 6, 504);
            k93Var.m6090p(true);
            ob5 ob5VarM7533T4 = ni0.m7533T(ni0.m7531R(yb4.m12570D(ob8.m7962f(lb5Var, 1.0f), new do4(s05.m9513l(k93Var).f24129l, i15.f13608b | 16)), 20.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 0.0f, 13);
            s15 s15VarM9036c6 = qz0.m9036c(mx0Var, false);
            int iHashCode6 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l6 = k93Var.m6082l();
            ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, ob5VarM7533T4);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var9, k93Var, s15VarM9036c6);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l6);
            ml1.m7232t(iHashCode6, k93Var, qh1Var4, k93Var);
            tt4.m10372G(qh1Var5, k93Var, ob5VarM11941P6);
            mx0 mx0Var5 = fv7.f10108m;
            uz0 uz0Var4 = uz0.f36301a;
            w73Var3 = w73Var;
            gn0.m4167c(w73Var3, uz0Var4.m10834b(lb5Var, mx0Var5), k93Var, (i4 >> 3) & 14, 0);
            mt7 mt7Var4 = ot7.f26218a;
            ob5 ob5VarM7964h5 = ob8.m7964h(uz0Var4.m10834b(lb5Var, fv7.f10109n), 46.0f);
            zM6070f = k93Var.m6070f(jg8VarM10874F);
            objM6051Q2 = k93Var.m6051Q();
            c0769up2 = c0769up;
            if (zM6070f) {
                objM6051Q2 = new ip0(jg8VarM10874F, (byte) 5);
                k93Var.m6083l0(objM6051Q2);
            } else {
                objM6051Q2 = new ip0(jg8VarM10874F, (byte) 5);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM12788B4 = z14.m12788B(ob5VarM7964h5, (y73) objM6051Q2);
            objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == c0769up2) {
                objM6051Q3 = new yf2((byte) 16);
                k93Var.m6083l0(objM6051Q3);
            }
            e72.m2809c(null, mt7Var4, e38.m2743a(ob5VarM12788B4, (y73) objM6051Q3), null, bc1.m1005c(0.64f, jo7.m5801h(4280756007L)), dz0.f6917c, k93Var, 221190, 8);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            ob5Var2 = ob5Var4;
        } else {
            k93Var2.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0830wc(fh2Var, w73Var3, w73Var2, ob5Var2, oi8Var, i);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6865c(String str, zq0 zq0Var, boolean z, k93 k93Var, int i, int i2) {
        zq0 zq0Var2;
        int i3;
        boolean z2;
        int i4;
        zq0 zq0Var3;
        boolean z3;
        pr3 pr3VarM6737E;
        str.getClass();
        k93Var.m6067d0(1430624427);
        int i5 = i | (k93Var.m6070f(str) ? 4 : 2);
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i5 | 48;
            zq0Var2 = zq0Var;
        } else {
            zq0Var2 = zq0Var;
            i3 = i5 | (k93Var.m6074h(zq0Var2) ? 32 : 16);
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i4 = i3 | 384;
            z2 = z;
        } else {
            z2 = z;
            i4 = i3 | (k93Var.m6072g(z2) ? 256 : 128);
        }
        int i8 = i4;
        if (k93Var.m6053T(i8 & 1, (i8 & 147) != 146)) {
            zq0 zq0Var4 = i6 != 0 ? null : zq0Var2;
            boolean z4 = i7 != 0 ? false : z2;
            long j = bc1.f2451e;
            fy5.m3815d(null, 0.5f, bc1.m1005c(0.12f, j), k93Var, 432, 1);
            lb5 lb5Var = lb5.f19503i;
            zq0 zq0Var5 = zq0Var4;
            ob5 ob5VarMo6714D = ob8.m7962f(lb5Var, 1.0f).mo6714D(zq0Var4 == null ? lb5Var : ds7.m2498q(lb5Var, false, null, new tr7(0), zq0Var4, 11));
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new yf2((byte) 15);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM7531R = ni0.m7531R(e38.m2744b(ob5VarMo6714D, false, (y73) objM6051Q), 0.0f, 22.0f, 1);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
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
            tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var);
            pw8.m8565b(str, tc5.m10164g(k93Var, ob5VarM11941P, fv7.f10073D, 1.0f, true), j, qu4.m8959o(18), null, p13.f26604p, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(24), 0, false, 0, 0, null, null, k93Var, (i8 & 14) | 1597824, 48, 259880);
            k93 k93Var2 = k93Var;
            if (zq0Var5 != null) {
                k93Var2.m6065c0(-129874987);
                if (z4) {
                    pr3VarM6737E = x11.f39572u;
                    if (pr3VarM6737E == null) {
                        or3 or3Var = new or3("Filled.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i9 = hi9.f12865a;
                        te8 te8Var = new te8(bc1.f2448b);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new oz5(7.41f, 15.41f));
                        arrayList.add(new nz5(12.0f, 10.83f));
                        arrayList.add(new vz5(4.59f, 4.58f));
                        arrayList.add(new nz5(18.0f, 14.0f));
                        arrayList.add(new vz5(-6.0f, -6.0f));
                        arrayList.add(new vz5(-6.0f, 6.0f));
                        arrayList.add(kz5.f18863c);
                        or3.m8122d(or3Var, arrayList, te8Var);
                        pr3VarM6737E = or3Var.m8125e();
                        x11.f39572u = pr3VarM6737E;
                    }
                } else {
                    pr3VarM6737E = ld0.m6737E();
                }
                lq3.m6935a(pr3VarM6737E, ec4.m2880a(z4 ? (dl8) tj8.f34078B0.getValue() : (dl8) tj8.f34084E0.getValue(), new Object[0], k93Var2), ob8.m7970n(lb5Var, 20.0f), f19983b, k93Var, 3456, 0);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-129600141);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
            z3 = z4;
            zq0Var3 = zq0Var5;
        } else {
            k93Var.m6056W();
            zq0Var3 = zq0Var2;
            z3 = z2;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0620qp(str, zq0Var3, z3, i, i2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m6866d(final long j, final boolean z, k93 k93Var, final int i) {
        boolean z2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1495383943);
        int i2 = i | (k93Var2.m6068e(j) ? 4 : 2);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ob5 ob5VarM7530Q = ni0.m7530Q(C0863x8.m11969p(e72.m2814h(ni0.m7533T(ob8.m7962f(lb5.f19503i, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7), ot7.m8136b(16.0f)), jo7.m5801h(4280819990L), e65.f7205r), 14.0f, 10.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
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
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            if (z) {
                k93Var2.m6065c0(774630867);
                z2 = true;
                pw8.m8565b(ec4.m2880a((dl8) xj8.f40461h.getValue(), new Object[0], k93Var2), null, f19984c, qu4.m8959o(14), null, p13.f26604p, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261930);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
            } else {
                z2 = true;
                k93Var2.m6065c0(-1756091215);
                k93Var2.m6090p(false);
            }
            k93 k93Var3 = k93Var2;
            pw8.m8565b(ec4.m2880a((dl8) xj8.f40471m.getValue(), new Object[]{fv7.m3686o(j)}, k93Var2), null, bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var3, 24960, 48, 259946);
            k93Var2 = k93Var3;
            k93Var2.m6090p(z2);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(i, j, z) { // from class: jk2

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ long f16344i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f16345j;

                {
                    this.f16344i = j;
                    this.f16345j = z;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(49);
                    lk2.m6866d(this.f16344i, this.f16345j, (k93) obj, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX INFO: renamed from: e */
    public static final void m6867e(xg2 xg2Var, String str, boolean z, boolean z2, k93 k93Var, int i) {
        k93 k93Var2;
        int i2;
        String strM2880a;
        k93Var.m6067d0(-1792514724);
        int i3 = i | (k93Var.m6070f(xg2Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128) | (k93Var.m6072g(z2) ? 2048 : 1024);
        if (k93Var.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = xg2Var.f40270a;
            Long l = xg2Var.f40272c;
            Long l2 = xg2Var.f40271b;
            String strM3706a = fw8.m3706a(i4);
            if (strM3706a.length() > 0) {
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(strM3706a.charAt(0));
                strValueOf.getClass();
                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                sb.append((Object) upperCase);
                sb.append(strM3706a.substring(1));
                strM3706a = sb.toString();
            }
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 0.0f, 7.0f, 1);
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z3 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z3) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7962f);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            if4 if4VarM10164g = tc5.m10164g(k93Var, ob5VarM11941P2, qh1Var4, 1.0f, true);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, if4VarM10164g);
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
            pw8.m8565b(strM3706a, null, (z2 && z) ? f19984c : bc1.f2451e, qu4.m8959o(15), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24576, 0, 261994);
            k93Var2 = k93Var;
            if (str != null) {
                k93Var2.m6065c0(-2068714661);
                m6863a((i3 >> 3) & 14, 2, k93Var2, null, str);
                i2 = 0;
            } else {
                i2 = 0;
                k93Var2.m6065c0(294369366);
            }
            k93Var2.m6090p(i2);
            k93Var2.m6090p(true);
            xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz, fv7.f10119x, k93Var2, 48);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, lb5Var);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, xc1VarM11457a3);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
            if (z) {
                k93Var2.m6065c0(773809597);
                if (l2 == null) {
                    k93Var2.m6065c0(1271889949);
                    strM2880a = ec4.m2880a((dl8) xj8.f40467k.getValue(), new Object[i2], k93Var2);
                    k93Var2.m6090p(i2);
                } else if (l == null) {
                    k93Var2.m6065c0(1271893978);
                    strM2880a = ec4.m2880a((dl8) xj8.f40465j.getValue(), new Object[i2], k93Var2);
                    k93Var2.m6090p(i2);
                } else {
                    k93Var2.m6065c0(1271896786);
                    long jLongValue = l.longValue();
                    dl8 dl8Var = (dl8) xj8.f40463i.getValue();
                    if (jLongValue < 0) {
                        jLongValue = 0;
                    }
                    strM2880a = "≈ " + ec4.m2880a(dl8Var, new Object[]{fv7.m3686o(jLongValue / 60)}, k93Var2);
                    k93Var2.m6090p(i2);
                }
                m6863a(i2, 2, k93Var2, null, strM2880a);
                k93Var2.m6090p(i2);
            } else {
                k93Var2.m6065c0(774180543);
                k93Var2.m6090p(i2);
            }
            if (l2 == null) {
                k93Var2.m6065c0(774211263);
            } else {
                k93Var2.m6065c0(774211264);
                m6863a(i2, 2, k93Var2, null, fw8.m3707b(l2.longValue()));
            }
            k93Var2.m6090p(i2);
            ov6.m8196x(k93Var2, true, true, true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new gm0(xg2Var, str, z, z2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:61:0x0104  */
    /* JADX WARN: Code duplicated, block: B:63:0x016f  */
    /* JADX WARN: Code duplicated, block: B:66:0x018d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0190  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x0227  */
    /* JADX WARN: Code duplicated, block: B:77:0x023c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0249  */
    /* JADX WARN: Code duplicated, block: B:82:0x0290  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:87:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX INFO: renamed from: f */
    public static final void m6868f(String str, String str2, C0765ul c0765ul, String str3, Integer num, boolean z, k93 k93Var, int i, int i2) {
        Integer num2;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        Integer num3;
        boolean z4;
        k93 k93Var2;
        hj7 hj7VarM6095u;
        Integer num4;
        lb5 lb5Var;
        boolean z5;
        boolean z6;
        w73 w73Var;
        qh1 qh1Var;
        qh1 qh1Var2;
        qh1 qh1Var3;
        qh1 qh1Var4;
        qh1 qh1Var5;
        lb5 lb5Var2;
        qh1 qh1Var6;
        w73 w73Var2;
        qh1 qh1Var7;
        qh1 qh1Var8;
        ?? r1;
        k93 k93Var3;
        mt7 mt7VarM8136b;
        k93 k93Var4;
        k93 k93Var5;
        k93Var.m6067d0(1079313132);
        int i5 = (k93Var.m6070f(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i5 |= k93Var.m6070f(str2) ? 32 : 16;
        }
        int i6 = i5 | (k93Var.m6070f(c0765ul) ? 256 : 128);
        if ((i & 3072) == 0) {
            i6 |= k93Var.m6070f(str3) ? 2048 : 1024;
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i3 = i6 | 24576;
            num2 = num;
        } else {
            num2 = num;
            i3 = i6 | (k93Var.m6070f(num2) ? 16384 : 8192);
        }
        int i8 = i2 & 32;
        if (i8 == 0) {
            if ((196608 & i) == 0) {
                z2 = z;
                i3 |= k93Var.m6072g(z2) ? 131072 : 65536;
            }
            i4 = i3;
            if ((i4 & 74899) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var.m6053T(i4 & 1, z3)) {
                if (i7 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                lb5Var = lb5.f19503i;
                ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 0.0f, 7.0f, 1);
                cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                z5 = k93Var.f17469S;
                z6 = z2;
                w73Var = te4.f33812a0;
                if (z5) {
                    k93Var.m6080k(w73Var);
                } else {
                    k93Var.m6089o0();
                }
                qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
                qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
                Integer numValueOf = Integer.valueOf(iHashCode);
                qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var, numValueOf);
                tt4.m10369D(k93Var);
                qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
                if (num4 != null) {
                    k93Var.m6065c0(-1700598986);
                    qh1Var5 = qh1Var2;
                    qh1Var8 = qh1Var;
                    r1 = 0;
                    qh1Var6 = qh1Var4;
                    lb5Var2 = lb5Var;
                    w73Var2 = w73Var;
                    qh1Var7 = qh1Var3;
                    pw8.m8565b(nl8.m7659u0(2, String.valueOf(num4.intValue())), null, f19984c, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                    k93Var3 = k93Var;
                } else {
                    k93 k93Var6 = k93Var;
                    qh1Var5 = qh1Var2;
                    lb5Var2 = lb5Var;
                    qh1Var6 = qh1Var4;
                    w73Var2 = w73Var;
                    qh1Var7 = qh1Var3;
                    qh1Var8 = qh1Var;
                    r1 = 0;
                    k93Var6.m6065c0(-1178862990);
                    k93Var3 = k93Var6;
                }
                k93Var3.m6090p(r1);
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var2, 46.0f);
                if (z6 != 0) {
                    mt7VarM8136b = ot7.f26218a;
                } else {
                    mt7VarM8136b = ot7.m8136b(9.0f);
                }
                gk2.m4123d(c0765ul, z6, e72.m2814h(ob5VarM7970n, mt7VarM8136b), k93Var3, ((i4 >> 6) & 14) | ((i4 >> 12) & 112));
                if4 if4Var = new if4(1.0f, true);
                xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, r1);
                int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                n16 n16VarM6082l2 = k93Var3.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, if4Var);
                k93Var3.m6071f0();
                if (k93Var3.f17469S) {
                    k93Var3.m6080k(w73Var2);
                } else {
                    k93Var3.m6089o0();
                }
                tt4.m10372G(qh1Var8, k93Var3, xc1VarM11457a);
                tt4.m10372G(qh1Var5, k93Var3, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var3, qh1Var7, k93Var3);
                tt4.m10372G(qh1Var6, k93Var3, ob5VarM11941P2);
                k93 k93Var7 = k93Var3;
                pw8.m8565b(str, null, bc1.f2451e, qu4.m8959o(15), null, p13.f26603o, cp4.m1997D(k93Var3), 0L, null, null, 0L, 2, false, 2, 0, null, null, k93Var7, (i4 & 14) | 1597824, 24960, 241450);
                k93Var4 = k93Var7;
                if (str2.length() > 0) {
                    k93Var4.m6065c0(-427544006);
                    m6863a((i4 >> 3) & 14, 2, k93Var4, null, str2);
                } else {
                    k93Var4.m6065c0(-368943076);
                }
                k93Var4.m6090p(r1);
                if (str3.length() > 0) {
                    k93Var4.m6065c0(-368902404);
                    pw8.m8565b(str3, null, f19984c, qu4.m8959o(13), null, null, cp4.m1997D(k93Var4), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var4, ((i4 >> 9) & 14) | 24960, 48, 259946);
                    k93Var5 = k93Var4;
                } else {
                    k93Var4.m6065c0(-368810148);
                    k93Var5 = k93Var4;
                }
                k93Var5.m6090p(r1);
                k93Var5.m6090p(true);
                k93Var5.m6090p(true);
                z4 = z6;
                num3 = num4;
                k93Var2 = k93Var5;
            } else {
                k93 k93Var8 = k93Var;
                k93Var8.m6056W();
                num3 = num2;
                z4 = z2;
                k93Var2 = k93Var8;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new z50(str, str2, c0765ul, str3, num3, z4, i, i2);
            }
        }
        i3 |= 196608;
        z2 = z;
        i4 = i3;
        if ((i4 & 74899) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var.m6053T(i4 & 1, z3)) {
            if (i7 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            if (i8 != 0) {
                z2 = false;
            }
            lb5Var = lb5.f19503i;
            ob5 ob5VarM7531R2 = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 0.0f, 7.0f, 1);
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7531R2);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            z5 = k93Var.f17469S;
            z6 = z2;
            w73Var = te4.f33812a0;
            if (z5) {
                k93Var.m6080k(w73Var);
            } else {
                k93Var.m6089o0();
            }
            qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a2);
            qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf2);
            tt4.m10369D(k93Var);
            qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            if (num4 != null) {
                k93Var.m6065c0(-1700598986);
                qh1Var5 = qh1Var2;
                qh1Var8 = qh1Var;
                r1 = 0;
                qh1Var6 = qh1Var4;
                lb5Var2 = lb5Var;
                w73Var2 = w73Var;
                qh1Var7 = qh1Var3;
                pw8.m8565b(nl8.m7659u0(2, String.valueOf(num4.intValue())), null, f19984c, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var3 = k93Var;
            } else {
                k93 k93Var9 = k93Var;
                qh1Var5 = qh1Var2;
                lb5Var2 = lb5Var;
                qh1Var6 = qh1Var4;
                w73Var2 = w73Var;
                qh1Var7 = qh1Var3;
                qh1Var8 = qh1Var;
                r1 = 0;
                k93Var9.m6065c0(-1178862990);
                k93Var3 = k93Var9;
            }
            k93Var3.m6090p(r1);
            ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var2, 46.0f);
            if (z6 != 0) {
                mt7VarM8136b = ot7.f26218a;
            } else {
                mt7VarM8136b = ot7.m8136b(9.0f);
            }
            gk2.m4123d(c0765ul, z6, e72.m2814h(ob5VarM7970n2, mt7VarM8136b), k93Var3, ((i4 >> 6) & 14) | ((i4 >> 12) & 112));
            if4 if4Var2 = new if4(1.0f, true);
            xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, r1);
            int iHashCode4 = Long.hashCode(k93Var3.f17470T);
            n16 n16VarM6082l4 = k93Var3.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, if4Var2);
            k93Var3.m6071f0();
            if (k93Var3.f17469S) {
                k93Var3.m6080k(w73Var2);
            } else {
                k93Var3.m6089o0();
            }
            tt4.m10372G(qh1Var8, k93Var3, xc1VarM11457a2);
            tt4.m10372G(qh1Var5, k93Var3, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var3, qh1Var7, k93Var3);
            tt4.m10372G(qh1Var6, k93Var3, ob5VarM11941P4);
            k93 k93Var10 = k93Var3;
            pw8.m8565b(str, null, bc1.f2451e, qu4.m8959o(15), null, p13.f26603o, cp4.m1997D(k93Var3), 0L, null, null, 0L, 2, false, 2, 0, null, null, k93Var10, (i4 & 14) | 1597824, 24960, 241450);
            k93Var4 = k93Var10;
            if (str2.length() > 0) {
                k93Var4.m6065c0(-427544006);
                m6863a((i4 >> 3) & 14, 2, k93Var4, null, str2);
            } else {
                k93Var4.m6065c0(-368943076);
            }
            k93Var4.m6090p(r1);
            if (str3.length() > 0) {
                k93Var4.m6065c0(-368902404);
                pw8.m8565b(str3, null, f19984c, qu4.m8959o(13), null, null, cp4.m1997D(k93Var4), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var4, ((i4 >> 9) & 14) | 24960, 48, 259946);
                k93Var5 = k93Var4;
            } else {
                k93Var4.m6065c0(-368810148);
                k93Var5 = k93Var4;
            }
            k93Var5.m6090p(r1);
            k93Var5.m6090p(true);
            k93Var5.m6090p(true);
            z4 = z6;
            num3 = num4;
            k93Var2 = k93Var5;
        } else {
            k93 k93Var11 = k93Var;
            k93Var11.m6056W();
            num3 = num2;
            z4 = z2;
            k93Var2 = k93Var11;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new z50(str, str2, c0765ul, str3, num3, z4, i, i2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final k03 m6869g(k93 k93Var) {
        C0206fh c0206fhM9085f = r00.m9085f((b13) i03.f13575c.getValue(), p13.f26602n, k93Var);
        C0206fh c0206fhM9085f2 = r00.m9085f((b13) i03.f13574b.getValue(), p13.f26605q, k93Var);
        boolean zM6070f = k93Var.m6070f(c0206fhM9085f) | k93Var.m6070f(c0206fhM9085f2);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            List listAsList = Arrays.asList(c0206fhM9085f, c0206fhM9085f2);
            listAsList.getClass();
            objM6051Q = new q03(listAsList);
            k93Var.m6083l0(objM6051Q);
        }
        return (k03) objM6051Q;
    }
}
