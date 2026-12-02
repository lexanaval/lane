package p000;

import android.view.inputmethod.ExtractedText;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m15 {

    /* JADX INFO: renamed from: a */
    public static pr3 f20671a = null;

    /* JADX INFO: renamed from: b */
    public static final float f20672b = 200.0f;

    /* JADX INFO: renamed from: c */
    public static pr3 f20673c;

    /* JADX INFO: renamed from: A */
    public static final jz3 m7036A(InputStream inputStream) {
        inputStream.getClass();
        return new jz3(inputStream, new mz8());
    }

    /* JADX INFO: renamed from: B */
    public static final ExtractedText m7037B(bw8 bw8Var) {
        ExtractedText extractedText = new ExtractedText();
        String str = bw8Var.f3361a.f32825j;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = bw8Var.f3362b;
        extractedText.selectionStart = dx8.m2614g(j);
        extractedText.selectionEnd = dx8.m2613f(j);
        extractedText.flags = !nl8.m7642d0(bw8Var.f3361a.f32825j, '\n') ? 1 : 0;
        return extractedText;
    }

    /* JADX INFO: renamed from: C */
    public static final void m7038C(h38 h38Var, int i, vx7 vx7Var) {
        kf5 kf5Var = new kf5(0, new h38[16]);
        List listM4371i = h38Var.m4371i(false, false);
        while (true) {
            kf5Var.m6250d(kf5Var.f17778k, listM4371i);
            while (true) {
                int i2 = kf5Var.f17778k;
                if (i2 == 0) {
                    return;
                }
                h38 h38Var2 = (h38) kf5Var.m6257k(i2 - 1);
                boolean zM11834C = C0860x5.m11834C(h38Var2);
                c38 c38Var = h38Var2.f12124d;
                xe5 xe5Var = c38Var.f3627i;
                if (!zM11834C && !xe5Var.m12112c(l38.f19080j)) {
                    im5 im5VarM4366d = h38Var2.m4366d();
                    if (im5VarM4366d == null) {
                        throw ov6.m8177e("Expected semantics node to have a coordinator.");
                    }
                    t04 t04VarM4792z0 = hz0.m4792z0(C0863x8.m11972s(im5VarM4366d, true));
                    if (t04VarM4792z0.f33180a < t04VarM4792z0.f33182c && t04VarM4792z0.f33181b < t04VarM4792z0.f33183d) {
                        Object objM12116g = c38Var.f3627i.m12116g(b38.f2019e);
                        if (objM12116g == null) {
                            objM12116g = null;
                        }
                        m83 m83Var = (m83) objM12116g;
                        Object objM12116g2 = xe5Var.m12116g(l38.f19093w);
                        ux7 ux7Var = (ux7) (objM12116g2 != null ? objM12116g2 : null);
                        if (m83Var == null || ux7Var == null || ((Number) ux7Var.f36262b.mo240b()).floatValue() <= 0.0f) {
                            listM4371i = h38Var2.m4371i(false, false);
                        } else {
                            int i3 = 1 + i;
                            vx7Var.mo37c(new xx7(h38Var2, i3, t04VarM4792z0, im5VarM4366d));
                            m7038C(h38Var2, i3, vx7Var);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public static final op9 m7039D(bi5 bi5Var, k93 k93Var, int i) {
        pk9 pk9Var = bi5Var;
        if ((i & 1) != 0) {
            pk9 pk9VarM13103a = zs4.m13103a(k93Var);
            pk9Var = pk9VarM13103a;
            if (pk9VarM13103a == null) {
                fr2.m3619r("Required value was null.");
                return null;
            }
        }
        qx7 qx7VarM1626a = c84.m1626a(k93Var);
        boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
        Object objM6051Q = k93Var.m6051Q();
        if (zM6070f || objM6051Q == ti1.f33974a) {
            objM6051Q = ov6.m8183k(id0.class, qx7VarM1626a, null, null, k93Var);
        }
        t07 t07Var = (t07) fy5.m3832u(((id0) objM6051Q).f14322p, k93Var, 0).getValue();
        return (op9) x11.m11772I(fk7.m3566a(op9.class), pk9Var.mo1183e(), "winter-" + (t07Var != null ? Long.valueOf(t07Var.f33185b) : null), kf2.m6234n(pk9Var), c84.m1626a(k93Var), null);
    }

    /* JADX INFO: renamed from: a */
    public static final void m7040a(int i, jg8 jg8Var, float f, k93 k93Var, int i2) {
        jg8 jg8Var2;
        String strM2880a;
        String strM2880a2;
        boolean z;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-345441351);
        int i3 = i2 | (k93Var2.m6066d(i) ? 4 : 2) | (k93Var2.m6070f(jg8Var) ? 32 : 16) | (k93Var2.m6064c(f) ? 256 : 128);
        if (k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i < 0 ? 0 : i;
            int i5 = i3 & 112;
            boolean zM6066d = k93Var2.m6066d(i4) | (i5 == 32);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6066d || objM6051Q == c0769up) {
                objM6051Q = ae8.m271b(new w50(jg8Var, i4, (byte) 3));
                k93Var2.m6083l0(objM6051Q);
            }
            jg8 jg8Var3 = (jg8) objM6051Q;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(((ab2) jg8Var3.getValue()).f454c ? 1.0f : 0.65f, x11.m11775L(0.78f, 440.0f, null, 4), "downloadCompleteCheck", k93Var2, 3120, 20);
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            int i6 = i4;
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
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
            if (i6 > 0) {
                k93Var2.m6065c0(-870107425);
                strM2880a = ec4.m2880a((dl8) tj8.f34154p0.getValue(), new Object[]{Integer.valueOf(((ab2) jg8Var3.getValue()).f452a), Integer.valueOf(i6)}, k93Var2);
            } else {
                k93Var2.m6065c0(-870105139);
                strM2880a = ec4.m2880a((dl8) kk8.f18141H0.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(false);
            long jM5801h = jo7.m5801h(4293322470L);
            q03 q03VarM1997D = cp4.m1997D(k93Var2);
            float f2 = f * 10.5f;
            long jM8963s = qu4.m8963s(f2, 4294967296L);
            float f3 = 15.0f * f;
            pw8.m8565b(strM2880a, new if4(1.0f, true), jM5801h, jM8963s, null, null, q03VarM1997D, 0L, null, null, qu4.m8963s(f3, 4294967296L), 0, false, 1, 0, null, new lx8(0L, 0L, null, null, null, 0L, null, null, 0, 0, 0L, null, 16777151), k93Var, 384, 12607488, 112488);
            ob5 ob5VarM7964h = ob8.m7964h(ob8.m7974r(lb5Var, 81.0f * f), 17.0f * f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10110o, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7964h);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            if (((ab2) jg8Var3.getValue()).f454c) {
                k93Var.m6065c0(-367186906);
                strM2880a2 = ec4.m2880a((dl8) tj8.f34128c0.getValue(), new Object[0], k93Var);
                k93Var.m6090p(false);
                z = false;
            } else {
                k93Var.m6065c0(-367185542);
                strM2880a2 = ec4.m2880a((dl8) gk8.f11343D.getValue(), new Object[]{Integer.valueOf(((ab2) jg8Var3.getValue()).f453b / 10), Integer.valueOf(((ab2) jg8Var3.getValue()).f453b % 10)}, k93Var);
                z = false;
                k93Var.m6090p(false);
            }
            pw8.m8565b(strM2880a2, ni0.m7533T(lb5Var, 0.0f, 0.0f, 18.0f * f, 0.0f, 11), jo7.m5801h(4288256409L), qu4.m8963s(f2, 4294967296L), null, null, cp4.m1997D(k93Var), 0L, null, new ir8(6), qu4.m8963s(f3, 4294967296L), 0, false, 0, 0, null, new lx8(0L, 0L, null, null, null, 0L, null, null, 0, 0, 0L, null, 16777151), k93Var, 384, 12582912, 127848);
            k93Var2 = k93Var;
            ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 13.0f * f);
            boolean zM6070f = (i5 == 32 ? true : z) | k93Var2.m6070f(jg8VarM8873b);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (zM6070f || objM6051Q2 == c0769up) {
                jg8Var2 = jg8Var;
                objM6051Q2 = new iy4(jg8Var2, jg8VarM8873b, (byte) 3);
                k93Var2.m6083l0(objM6051Q2);
            } else {
                jg8Var2 = jg8Var;
            }
            ob5 ob5VarM12788B = z14.m12788B(ob5VarM7970n, (y73) objM6051Q2);
            Object objM6051Q3 = k93Var2.m6051Q();
            if (objM6051Q3 == c0769up) {
                objM6051Q3 = new mu6((byte) 19);
                k93Var2.m6083l0(objM6051Q3);
            }
            z14.m12803a(ob5VarM12788B, (y73) objM6051Q3, k93Var2, 48);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            jg8Var2 = jg8Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new j20(i, jg8Var2, f, i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m7041b(jg8 jg8Var, ob5 ob5Var, k93 k93Var, int i) {
        k93Var.m6067d0(899319200);
        int i2 = (k93Var.m6070f(jg8Var) ? 4 : 2) | i | (k93Var.m6070f(ob5Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            boolean z = (i2 & 14) == 4;
            Object objM6051Q = k93Var.m6051Q();
            if (z || objM6051Q == ti1.f33974a) {
                objM6051Q = new dx6(jg8Var, (byte) 2);
                k93Var.m6083l0(objM6051Q);
            }
            z14.m12803a(ob5Var, (y73) objM6051Q, k93Var, (i2 >> 3) & 14);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new iw3(jg8Var, ob5Var, i, (byte) 18);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m7042c(a07 a07Var, ob5 ob5Var, k93 k93Var, int i) {
        k93 k93Var2;
        k93Var.m6067d0(810356119);
        int i2 = (k93Var.m6070f(a07Var) ? 4 : 2) | i | (k93Var.m6070f(ob5Var) ? 32 : 16);
        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5Var, ot7.m8136b(5.0f)), jo7.m5801h(4281017884L), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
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
            String str = a07Var.f19c;
            lb5 lb5Var = lb5.f19503i;
            if (str == null || nl8.m7654p0(str)) {
                k93Var2 = k93Var;
                k93Var2.m6065c0(-1002643832);
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 12.0f);
                Object objM6051Q = k93Var2.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new mu6((byte) 18);
                    k93Var2.m6083l0(objM6051Q);
                }
                z14.m12803a(ob5VarM7970n, (y73) objM6051Q, k93Var2, 54);
                k93Var2.m6090p(false);
            } else {
                k93Var.m6065c0(-1002810736);
                k93Var2 = k93Var;
                qr4.m8898a(a07Var.f19c, null, ob8.m7960d(lb5Var, 1.0f), k93Var2, 1573296, 1976);
                k93Var2.m6090p(false);
            }
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new iw3(a07Var, ob5Var, i, (byte) 17);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m7043d(int i, m83 m83Var, k93 k93Var, boolean z) {
        k93Var.m6067d0(1818896922);
        int i2 = (k93Var.m6072g(z) ? 4 : 2) | i | (k93Var.m6074h(m83Var) ? 32 : 16);
        if ((i2 & 19) == 18 && k93Var.m6039E()) {
            k93Var.m6056W();
        } else {
            nv4.m7742a(i2 & 126, m83Var, k93Var, z);
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ci0(z, m83Var, i, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m7044e(a07 a07Var, ob5 ob5Var, boolean z, k93 k93Var, int i) {
        k93 k93Var2;
        a07Var.getClass();
        k93Var.m6067d0(1873188554);
        int i2 = (k93Var.m6070f(a07Var) ? 4 : 2) | i | (k93Var.m6070f(ob5Var) ? 32 : 16) | (k93Var.m6072g(z) ? 256 : 128) | 3072;
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            k93Var.m6065c0(542910253);
            C0255gt c0255gtM2006M = cp4.m2006M((i2 >> 6) & 14, k93Var, z);
            k93Var.m6090p(false);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new mu6((byte) 17);
                k93Var.m6083l0(objM6051Q);
            }
            k93Var2 = k93Var;
            C0863x8.m11953b(e38.m2743a(ob5Var, (y73) objM6051Q), fv7.f10109n, e72.m2831y(-1498367840, new C0821w3(c0255gtM2006M, a07Var, (byte) 24), k93Var), k93Var2, 3120, 4);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0827w9(a07Var, ob5Var, z, i, (byte) 11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static final void m7045f(String str, String str2, ch0 ch0Var, List list, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        Object obj;
        ef5 ef5Var;
        ef5 ef5Var2;
        List listM13004D;
        k93Var.m6067d0(273536386);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? k93Var.m6070f(ch0Var) : k93Var.m6074h(ch0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? k93Var.m6070f(list) : k93Var.m6074h(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var.m6070f(ob5Var) ? 16384 : 8192;
        }
        int i3 = i2;
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objM6051Q = k93Var.m6051Q();
            Object obj2 = ti1.f33974a;
            if (z || objM6051Q == obj2) {
                objM6051Q = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var3 = (ef5) objM6051Q;
            boolean z2 = i4 == 4;
            Object objM6051Q2 = k93Var.m6051Q();
            if (z2 || objM6051Q2 == obj2) {
                objM6051Q2 = i15.m4847q(null);
                k93Var.m6083l0(objM6051Q2);
            }
            ef5 ef5Var4 = (ef5) objM6051Q2;
            e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            ce4 ce4Var = (ce4) k93Var.m6078j(oj1.f25531n);
            Object[] objArr = {(lx5) ef5Var3.getValue(), ch0Var.f4273a, e42Var, ce4Var};
            int i5 = i3 & 896;
            boolean zM6070f = (i5 == 256 || ((i3 & 512) != 0 && k93Var.m6074h(ch0Var))) | k93Var.m6070f(ef5Var3) | k93Var.m6070f(ef5Var4) | k93Var.m6070f(e42Var) | k93Var.m6066d(ce4Var.ordinal());
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f || objM6051Q3 == obj2) {
                obj = obj2;
                ef5Var = ef5Var3;
                ef5Var2 = ef5Var4;
                objM6051Q3 = new C0183ev(ch0Var, e42Var, ce4Var, ef5Var, ef5Var2, null);
                k93Var.m6083l0(objM6051Q3);
            } else {
                ef5Var = ef5Var3;
                obj = obj2;
                ef5Var2 = ef5Var4;
            }
            ni0.m7562n(objArr, (m83) objM6051Q3, k93Var);
            boolean zM6070f2 = (i5 == 256 || ((i3 & 512) != 0 && k93Var.m6070f(ch0Var))) | k93Var.m6070f((bc1) ef5Var2.getValue());
            Object objM6051Q4 = k93Var.m6051Q();
            Object obj3 = objM6051Q4;
            if (zM6070f2 || objM6051Q4 == obj) {
                bc1 bc1Var = (bc1) ef5Var2.getValue();
                List list2 = ch0Var.f4274b;
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    bc1 bc1VarM7055p = m7055p((String) it.next());
                    if (bc1VarM7055p != null) {
                        arrayList.add(bc1VarM7055p);
                    }
                }
                int iOrdinal = ch0Var.f4273a.ordinal();
                if (iOrdinal == 0) {
                    listM13004D = zl5.m13004D(new bc1(bc1.f2454h));
                } else if (iOrdinal == 1) {
                    long jM5801h = bc1Var != null ? bc1Var.f2457a : jo7.m5801h(4290228182L);
                    listM13004D = zl5.m13005E(new bc1(jo7.m5779B(jM5801h, bc1.f2451e, 0.6f)), new bc1(jM5801h), new bc1(jo7.m5779B(jM5801h, jo7.m5801h(4294953639L), 0.55f)));
                } else if (iOrdinal == 2) {
                    bc1 bc1Var2 = (bc1) xb1.m12060k0(arrayList);
                    listM13004D = zl5.m13004D(new bc1(bc1Var2 != null ? bc1Var2.f2457a : bc1.f2451e));
                } else {
                    if (iOrdinal != 3) {
                        fr2.m3615n();
                        return;
                    }
                    boolean zIsEmpty = arrayList.isEmpty();
                    listM13004D = arrayList;
                    if (zIsEmpty) {
                        listM13004D = zl5.m13005E(new bc1(bc1.f2451e), new bc1(jo7.m5801h(4289247981L)));
                    }
                }
                Object objM13005E = listM13004D.size() == 1 ? zl5.m13005E(xb1.m12058i0(listM13004D), xb1.m12058i0(listM13004D)) : listM13004D;
                k93Var.m6083l0(objM13005E);
                obj3 = objM13005E;
            }
            C0863x8.m11953b(b04.m771i(ob5Var, 1.0f), null, e72.m2831y(-436458772, new C0150dz(ch0Var, (List) obj3, list, str2, str, ef5Var), k93Var), k93Var, 3072, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0830wc(str, str2, ch0Var, list, ob5Var, i, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab A[LOOP:0: B:55:0x00a5->B:57:0x00ab, LOOP_END] */
    /* JADX INFO: renamed from: g */
    public static final void m7046g(String str, String str2, ng0 ng0Var, ob5 ob5Var, k93 k93Var, int i) {
        String str3;
        int i2;
        ob5 ob5Var2;
        List<tg0> list;
        ArrayList arrayList;
        Object obj;
        ch0 ch0Var;
        str.getClass();
        str2.getClass();
        k93Var.m6067d0(-1529085515);
        if ((i & 6) == 0) {
            str3 = str;
            i2 = (k93Var.m6070f(str3) ? 4 : 2) | i;
        } else {
            str3 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var.m6070f(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? k93Var.m6070f(ng0Var) : k93Var.m6074h(ng0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            ob5Var2 = ob5Var;
            i2 |= k93Var.m6070f(ob5Var2) ? 2048 : 1024;
        } else {
            ob5Var2 = ob5Var;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            boolean zM6070f = k93Var.m6070f(ng0Var != null ? ng0Var.f23777e : null);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f) {
                if (ng0Var != null) {
                    list = ng0Var.f23777e;
                } else {
                    list = null;
                }
                if (list == null) {
                    list = wn2.f38991i;
                }
                arrayList = new ArrayList(yb1.m12566V(list, 10));
                for (tg0 tg0Var : list) {
                    int i3 = tg0Var.f33913a;
                    arrayList.add(new fh0(tg0Var.f33916d, i3, tg0Var.f33915c, jd4.m5641b(mc4.f21683g0, Integer.valueOf(i3))));
                }
                k93Var.m6083l0(arrayList);
                obj = arrayList;
            } else {
                obj = objM6051Q;
                if (objM6051Q == ti1.f33974a) {
                    if (ng0Var != null) {
                        list = ng0Var.f23777e;
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        list = wn2.f38991i;
                    }
                    arrayList = new ArrayList(yb1.m12566V(list, 10));
                    while (r7.hasNext()) {
                        int i4 = tg0Var.f33913a;
                        arrayList.add(new fh0(tg0Var.f33916d, i4, tg0Var.f33915c, jd4.m5641b(mc4.f21683g0, Integer.valueOf(i4))));
                    }
                    k93Var.m6083l0(arrayList);
                    obj = arrayList;
                }
            }
            List list2 = (List) obj;
            if (ng0Var == null || (ch0Var = ng0Var.f23776d) == null) {
                ch0Var = new ch0((eh0) null, (List) null, 7);
            }
            ch0 ch0Var2 = ch0Var;
            bh0 bh0Var = ch0.Companion;
            m7045f(str3, str2, ch0Var2, list2, ob5Var2, k93Var, (i2 & 126) | 512 | ((i2 << 3) & 57344));
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0278hf((Object) str, (Object) str2, (Object) ng0Var, ob5Var, i, (byte) 18);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:87:0x0106  */
    /* JADX WARN: Code duplicated, block: B:89:0x010b  */
    /* JADX INFO: renamed from: h */
    public static final void m7047h(final String str, final String str2, final ch0 ch0Var, List list, final ob5 ob5Var, k93 k93Var, final int i, final int i2) {
        String str3;
        int i3;
        String str4;
        ob5 ob5Var2;
        final List list2;
        ArrayList arrayList;
        String strM7056q;
        fh0 fh0Var;
        yp0 yp0Var;
        String str5;
        oo0 oo0Var;
        mu0 mu0Var;
        Object obj;
        List list3 = list;
        str.getClass();
        str2.getClass();
        k93Var.m6067d0(-710944338);
        if ((i & 6) == 0) {
            str3 = str;
            i3 = (k93Var.m6070f(str3) ? 4 : 2) | i;
        } else {
            str3 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            str4 = str2;
            i3 |= k93Var.m6070f(str4) ? 32 : 16;
        } else {
            str4 = str2;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? k93Var.m6070f(ch0Var) : k93Var.m6074h(ch0Var) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? k93Var.m6070f(list3) : k93Var.m6074h(list3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            ob5Var2 = ob5Var;
            i3 |= k93Var.m6070f(ob5Var2) ? 16384 : 8192;
        } else {
            ob5Var2 = ob5Var;
        }
        boolean z = false;
        if (k93Var.m6053T(i3 & 1, (i3 & 9363) != 9362)) {
            k93Var.m6058Y();
            if ((i & 1) != 0 && !k93Var.m6036B()) {
                k93Var.m6056W();
            } else if (i4 != 0) {
                list3 = wn2.f38991i;
            }
            List<wg0> list4 = list3;
            k93Var.m6091q();
            if ((i3 & 7168) == 2048 || ((i3 & 4096) != 0 && k93Var.m6070f(list4))) {
                z = true;
            }
            Object objM6051Q = k93Var.m6051Q();
            if (z) {
                arrayList = new ArrayList();
                for (wg0 wg0Var : list4) {
                    strM7056q = m7056q(wg0Var);
                    fh0Var = null;
                    str5 = null;
                    str5 = null;
                    str5 = null;
                    if (strM7056q != null) {
                        int i5 = wg0Var.f38650a;
                        float f = wg0Var.f38653d;
                        yp0Var = wg0Var.f38652c;
                        if (yp0Var != null) {
                            str5 = mu0Var.f22773a;
                            if (nl8.m7654p0(str5)) {
                                str5 = mu0Var.f22775c;
                            }
                        }
                        if (str5 == null) {
                            str5 = "";
                        }
                        fh0Var = new fh0(f, i5, strM7056q, str5);
                    }
                    if (fh0Var != null) {
                        arrayList.add(fh0Var);
                    }
                }
                k93Var.m6083l0(arrayList);
                obj = arrayList;
            } else {
                obj = objM6051Q;
                if (objM6051Q == ti1.f33974a) {
                    arrayList = new ArrayList();
                    while (r6.hasNext()) {
                        strM7056q = m7056q(wg0Var);
                        fh0Var = null;
                        str5 = null;
                        str5 = null;
                        str5 = null;
                        if (strM7056q != null) {
                            int i6 = wg0Var.f38650a;
                            float f2 = wg0Var.f38653d;
                            yp0Var = wg0Var.f38652c;
                            if (yp0Var != null && (oo0Var = yp0Var.f42176b) != null && (mu0Var = oo0Var.f25974b) != null) {
                                str5 = mu0Var.f22773a;
                                if (nl8.m7654p0(str5)) {
                                    str5 = mu0Var.f22775c;
                                }
                            }
                            if (str5 == null) {
                                str5 = "";
                            }
                            fh0Var = new fh0(f2, i6, strM7056q, str5);
                        }
                        if (fh0Var != null) {
                            arrayList.add(fh0Var);
                        }
                    }
                    k93Var.m6083l0(arrayList);
                    obj = arrayList;
                }
            }
            bh0 bh0Var = ch0.Companion;
            m7045f(str3, str4, ch0Var, (List) obj, ob5Var2, k93Var, (i3 & 126) | 512 | (i3 & 896) | (i3 & 57344));
            list2 = list4;
        } else {
            k93Var.m6056W();
            list2 = list3;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: c87
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    m15.m7047h(str, str2, ch0Var, list2, ob5Var, (k93) obj2, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x037e  */
    /* JADX WARN: Code duplicated, block: B:115:0x03af  */
    /* JADX WARN: Code duplicated, block: B:116:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:118:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:119:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:121:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:133:0x0423  */
    /* JADX WARN: Code duplicated, block: B:137:0x043a  */
    /* JADX WARN: Code duplicated, block: B:139:0x0465  */
    /* JADX WARN: Code duplicated, block: B:140:0x0469  */
    /* JADX WARN: Code duplicated, block: B:142:0x0485  */
    /* JADX WARN: Code duplicated, block: B:145:0x049d  */
    /* JADX WARN: Code duplicated, block: B:147:0x04a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x0587  */
    /* JADX WARN: Code duplicated, block: B:171:0x059e  */
    /* JADX WARN: Code duplicated, block: B:172:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:175:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:176:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:179:0x05d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:183:0x05fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:184:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:187:0x061e  */
    /* JADX WARN: Code duplicated, block: B:190:0x063f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0165  */
    /* JADX WARN: Code duplicated, block: B:57:0x0191  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:73:0x021a  */
    /* JADX WARN: Code duplicated, block: B:77:0x023a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0266  */
    /* JADX WARN: Code duplicated, block: B:87:0x029b  */
    /* JADX WARN: Code duplicated, block: B:91:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:94:0x030a  */
    /* JADX WARN: Code duplicated, block: B:95:0x030e  */
    /* JADX WARN: Code duplicated, block: B:98:0x033a  */
    /* JADX INFO: renamed from: i */
    public static final void m7048i(int i, k93 k93Var) {
        t62 t62Var;
        lz6 lz6Var;
        iy6 iy6Var;
        ef5 ef5VarM9512k;
        qx7 qx7VarM1626a;
        boolean zM6070f;
        Object objM6051Q;
        a16 a16Var;
        boolean zM6074h;
        Object objM6051Q2;
        ef5 ef5VarM9512k2;
        ef5 ef5VarM9512k3;
        ef5 ef5VarM9512k4;
        Object objM6051Q3;
        Object objM6051Q4;
        ef5 ef5Var;
        boolean zM6074h2;
        Object objM6051Q5;
        boolean zM6074h3;
        Object objM6051Q6;
        boolean zM6070f2;
        Object objM6051Q7;
        t62 t62Var2;
        boolean zM6074h4;
        Object objM6051Q8;
        boolean zM6070f3;
        Object objM6051Q9;
        lb5 lb5Var;
        mx0 mx0Var;
        boolean z;
        dc4 dc4Var;
        qh1 qh1Var;
        qh1 qh1Var2;
        qh1 qh1Var3;
        qh1 qh1Var4;
        ef5 ef5Var2;
        ef5 ef5Var3;
        boolean z2;
        ef5 ef5Var4;
        jc4 jc4Var;
        hc4 hc4Var;
        gc4 gc4Var;
        boolean z3;
        String str;
        t07 t07Var;
        String str2;
        t07 t07Var2;
        Object objValueOf;
        boolean zM6074h5;
        Object objM6051Q10;
        boolean zM6074h6;
        Object objM6051Q11;
        Object objM6051Q12;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1948827521);
        if (k93Var2.m6053T(i & 1, i != 0)) {
            EnumC0218ft enumC0218ft = (EnumC0218ft) k93Var2.m6078j(qc4.f28609c);
            pk9 pk9VarM13103a = zs4.m13103a(k93Var2);
            if (pk9VarM13103a == null) {
                fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            it7 it7Var = (it7) x11.m11772I(fk7.m3566a(it7.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var2), null);
            qx7 qx7VarM1626a2 = c84.m1626a(k93Var2);
            boolean zM6070f4 = k93Var2.m6070f(null) | k93Var2.m6070f(qx7VarM1626a2);
            Object objM6051Q13 = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f4 || objM6051Q13 == c0769up) {
                objM6051Q13 = ov6.m8183k(ad7.class, qx7VarM1626a2, null, null, k93Var2);
            }
            ad7 ad7Var = (ad7) objM6051Q13;
            pk9 pk9VarM13103a2 = zs4.m13103a(k93Var2);
            if (pk9VarM13103a2 == null) {
                fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            vw3 vw3Var = (vw3) x11.m11772I(fk7.m3566a(vw3.class), pk9VarM13103a2.mo1183e(), null, kf2.m6234n(pk9VarM13103a2), c84.m1626a(k93Var2), null);
            qx7 qx7VarM1626a3 = c84.m1626a(k93Var2);
            boolean zM6070f5 = k93Var2.m6070f(null) | k93Var2.m6070f(qx7VarM1626a3);
            Object objM6051Q14 = k93Var2.m6051Q();
            if (zM6070f5 || objM6051Q14 == c0769up) {
                objM6051Q14 = ov6.m8183k(t62.class, qx7VarM1626a3, null, null, k93Var2);
            }
            t62 t62Var3 = (t62) objM6051Q14;
            qx7 qx7VarM1626a4 = c84.m1626a(k93Var2);
            boolean zM6070f6 = k93Var2.m6070f(null) | k93Var2.m6070f(qx7VarM1626a4);
            Object objM6051Q15 = k93Var2.m6051Q();
            if (zM6070f6 || objM6051Q15 == c0769up) {
                objM6051Q15 = ov6.m8183k(dw6.class, qx7VarM1626a4, null, null, k93Var2);
            }
            dw6 dw6Var = (dw6) objM6051Q15;
            qx7 qx7VarM1626a5 = c84.m1626a(k93Var2);
            boolean zM6070f7 = k93Var2.m6070f(null) | k93Var2.m6070f(qx7VarM1626a5);
            Object objM6051Q16 = k93Var2.m6051Q();
            if (zM6070f7 || objM6051Q16 == c0769up) {
                objM6051Q16 = ov6.m8183k(ya2.class, qx7VarM1626a5, null, null, k93Var2);
            }
            ya2 ya2Var = (ya2) objM6051Q16;
            qx7 qx7VarM1626a6 = c84.m1626a(k93Var2);
            boolean zM6070f8 = k93Var2.m6070f(null) | k93Var2.m6070f(qx7VarM1626a6);
            Object objM6051Q17 = k93Var2.m6051Q();
            if (zM6070f8 || objM6051Q17 == c0769up) {
                objM6051Q17 = ov6.m8183k(ly6.class, qx7VarM1626a6, null, null, k93Var2);
            }
            ly6 ly6Var = (ly6) objM6051Q17;
            ef5 ef5VarM9512k5 = s05.m9512k(ly6Var.f20562f, k93Var2);
            qx7 qx7VarM1626a7 = c84.m1626a(k93Var2);
            boolean zM6070f9 = k93Var2.m6070f(null) | k93Var2.m6070f(qx7VarM1626a7);
            Object objM6051Q18 = k93Var2.m6051Q();
            if (zM6070f9 || objM6051Q18 == c0769up) {
                objM6051Q18 = ov6.m8183k(id0.class, qx7VarM1626a7, null, null, k93Var2);
            }
            se7 se7Var = ((id0) objM6051Q18).f14322p;
            ef5 ef5VarM9511j = s05.m9511j(se7Var, se7Var.getValue(), k93Var2, 0, 0);
            lz6 lz6Var2 = (lz6) ef5VarM9512k5.getValue();
            String str3 = lz6Var2.f20608e;
            t07 t07Var3 = (t07) ef5VarM9511j.getValue();
            if (z14.m12812k(str3, t07Var3 != null ? t07Var3.f33186c : null)) {
                Long l = lz6Var2.f20609f;
                t07 t07Var4 = (t07) ef5VarM9511j.getValue();
                t62Var = t62Var3;
                if (!z14.m12812k(l, t07Var4 != null ? Long.valueOf(t07Var4.f33185b) : null)) {
                }
                if (lz6Var2 == null) {
                    lz6Var2 = new lz6();
                }
                lz6Var = lz6Var2;
                boolean z4 = lz6Var.f20605b;
                iy6Var = lz6Var.f20604a;
                ef5VarM9512k = s05.m9512k(it7Var.f15207r, k93Var2);
                qx7VarM1626a = c84.m1626a(k93Var2);
                zM6070f = k93Var2.m6070f(null) | k93Var2.m6070f(qx7VarM1626a);
                objM6051Q = k93Var2.m6051Q();
                if (zM6070f || objM6051Q == c0769up) {
                    objM6051Q = ov6.m8183k(a16.class, qx7VarM1626a, null, null, k93Var2);
                }
                a16Var = (a16) objM6051Q;
                se7 se7Var2 = (se7) kc4.f17596c.f25078l;
                ef5 ef5VarM9511j2 = s05.m9511j(se7Var2, se7Var2.getValue(), k93Var2, 0, 0);
                zM6074h = k93Var2.m6074h(a16Var) | k93Var2.m6074h(it7Var);
                objM6051Q2 = k93Var2.m6051Q();
                if (zM6074h || objM6051Q2 == c0769up) {
                    objM6051Q2 = new h86(a16Var, it7Var, (nn1) null, (byte) 28);
                    k93Var2.m6083l0(objM6051Q2);
                }
                ni0.m7558l(a16Var, it7Var, (m83) objM6051Q2, k93Var2);
                ef5VarM9512k2 = s05.m9512k(it7Var.f15202m, k93Var2);
                ef5VarM9512k3 = s05.m9512k(dw6Var.f6793h, k93Var2);
                ef5VarM9512k4 = s05.m9512k(it7Var.f15208s, k93Var2);
                objM6051Q3 = k93Var2.m6051Q();
                if (objM6051Q3 == c0769up) {
                    objM6051Q3 = i15.m4847q(Boolean.FALSE);
                    k93Var2.m6083l0(objM6051Q3);
                }
                ef5 ef5Var5 = (ef5) objM6051Q3;
                objM6051Q4 = k93Var2.m6051Q();
                if (objM6051Q4 == c0769up) {
                    objM6051Q4 = i15.m4847q(Boolean.FALSE);
                    k93Var2.m6083l0(objM6051Q4);
                }
                ef5Var = (ef5) objM6051Q4;
                zM6074h2 = k93Var2.m6074h(it7Var);
                objM6051Q5 = k93Var2.m6051Q();
                if (zM6074h2 || objM6051Q5 == c0769up) {
                    objM6051Q5 = new C0935z6(it7Var, null, (byte) 24);
                    k93Var2.m6083l0(objM6051Q5);
                }
                ni0.m7556k((m83) objM6051Q5, k93Var2, it7Var);
                zM6074h3 = k93Var2.m6074h(ad7Var);
                objM6051Q6 = k93Var2.m6051Q();
                if (zM6074h3 || objM6051Q6 == c0769up) {
                    objM6051Q6 = new C0935z6(ad7Var, null, (byte) 25);
                    k93Var2.m6083l0(objM6051Q6);
                }
                ni0.m7556k((m83) objM6051Q6, k93Var2, ad7Var);
                uw6 uw6Var = ((wv6) ef5VarM9512k3.getValue()).f39344a;
                zM6070f2 = k93Var2.m6070f(ef5VarM9512k3) | k93Var2.m6074h(ya2Var);
                objM6051Q7 = k93Var2.m6051Q();
                if (zM6070f2 || objM6051Q7 == c0769up) {
                    objM6051Q7 = new yk6(ya2Var, ef5VarM9512k3, null, (byte) 8);
                    k93Var2.m6083l0(objM6051Q7);
                }
                ni0.m7556k((m83) objM6051Q7, k93Var2, uw6Var);
                t62Var2 = t62Var;
                Object[] objArr = {it7Var, vw3Var, t62Var2, ad7Var};
                zM6074h4 = k93Var2.m6074h(vw3Var) | k93Var2.m6074h(it7Var) | k93Var2.m6074h(ad7Var) | k93Var2.m6074h(t62Var2);
                objM6051Q8 = k93Var2.m6051Q();
                if (zM6074h4 || objM6051Q8 == c0769up) {
                    q57 q57Var = new q57(vw3Var, it7Var, ad7Var, t62Var2, (byte) 3);
                    k93Var2.m6083l0(q57Var);
                    objM6051Q8 = q57Var;
                }
                fy5.m3820i(objArr, null, (y73) objM6051Q8, k93Var2, 0);
                Boolean bool = (Boolean) ef5VarM9512k.getValue();
                zM6070f3 = k93Var2.m6070f(ef5VarM9512k) | k93Var2.m6074h(it7Var);
                objM6051Q9 = k93Var2.m6051Q();
                if (zM6070f3 || objM6051Q9 == c0769up) {
                    objM6051Q9 = new eg6(it7Var, ef5VarM9512k, (byte) 29);
                    k93Var2.m6083l0(objM6051Q9);
                }
                fy5.m3817f(bool, null, (y73) objM6051Q9, k93Var2, 0);
                lb5Var = lb5.f19503i;
                ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                mx0Var = fv7.f10105j;
                s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7960d);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                z = k93Var2.f17469S;
                dc4Var = te4.f33812a0;
                if (z) {
                    k93Var2.m6080k(dc4Var);
                } else {
                    k93Var2.m6089o0();
                }
                qh1Var = fv7.f10075F;
                tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                qh1Var2 = fv7.f10074E;
                tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l);
                Integer numValueOf = Integer.valueOf(iHashCode);
                qh1Var3 = fv7.f10076G;
                tt4.m10372G(qh1Var3, k93Var2, numValueOf);
                tt4.m10369D(k93Var2);
                qh1Var4 = fv7.f10073D;
                tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P);
                we2 we2Var = gk0.f11316a;
                if (((Boolean) ef5VarM9512k2.getValue()).booleanValue()) {
                    ef5Var2 = ef5VarM9512k3;
                    ef5Var3 = ef5VarM9512k;
                    if (!z14.m12812k((Boolean) ef5VarM9512k.getValue(), Boolean.TRUE) && ((b45) ef5VarM9512k4.getValue()) == null && iy6Var == null && !z4 && ((wv6) ef5Var2.getValue()).f39344a == null && !((Boolean) ef5Var5.getValue()).booleanValue() && !((Boolean) ef5Var.getValue()).booleanValue()) {
                        z2 = true;
                    }
                    ef5Var4 = ef5Var3;
                    yb4.m12572b(we2Var.mo1659a(Boolean.valueOf(z2)), e72.m2831y(-84852537, new f47(enumC0218ft, ef5Var4, vw3Var, it7Var, (byte) 6), k93Var2), k93Var2, 56);
                    jc4Var = ((ic4) ef5VarM9511j2.getValue()).f14282a;
                    if (jc4Var == null) {
                        k93Var2.m6065c0(1015976744);
                        z3 = false;
                        k93Var2.m6090p(false);
                        ef5Var4 = ef5Var4;
                    } else {
                        k93Var2.m6065c0(1015976745);
                        hc4Var = jc4Var.f16007a;
                        if (hc4Var instanceof gc4) {
                            gc4Var = (gc4) hc4Var;
                        } else {
                            gc4Var = null;
                        }
                        if (gc4Var == null && jc4Var.f16008b == null) {
                            k93Var2.m6065c0(1407411255);
                            k93Var2.m6061a0(45633008, jc4Var);
                            String str4 = gc4Var.f10849a;
                            boolean zM6074h7 = k93Var2.m6074h(jc4Var);
                            Object objM6051Q19 = k93Var2.m6051Q();
                            if (zM6074h7 || objM6051Q19 == c0769up) {
                                objM6051Q19 = new zj5(jc4Var, (byte) 26);
                                k93Var2.m6083l0(objM6051Q19);
                            }
                            w73 w73Var = (w73) objM6051Q19;
                            boolean zM6074h8 = k93Var2.m6074h(jc4Var);
                            Object objM6051Q20 = k93Var2.m6051Q();
                            if (zM6074h8 || objM6051Q20 == c0769up) {
                                objM6051Q20 = new j17(jc4Var, (byte) 14);
                                k93Var2.m6083l0(objM6051Q20);
                            }
                            z3 = false;
                            e65.m2784h(str4, w73Var, (y73) objM6051Q20, k93Var2, 0);
                            k93Var2.m6090p(false);
                            k93Var2.m6090p(false);
                        } else {
                            ef5Var4 = ef5Var4;
                            z3 = false;
                            k93Var2.m6065c0(1414812567);
                            k93Var2.m6090p(false);
                        }
                        k93Var2.m6090p(z3);
                    }
                    if (((b45) ef5VarM9512k4.getValue()) != null) {
                        k93Var2.m6065c0(1016417627);
                        ob5 ob5VarM2017X = cp4.m2017X(ob8.m7960d(lb5Var, 1.0f), 3.0f);
                        s15 s15VarM9036c2 = qz0.m9036c(mx0Var, z3);
                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l2 = k93Var2.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM2017X);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, s15VarM9036c2);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                        str = null;
                        C0863x8.m11959f(null, k93Var2, 0);
                        k93Var2.m6090p(true);
                        k93Var2.m6090p(false);
                    } else {
                        str = null;
                        k93Var2.m6065c0(1016540635);
                        k93Var2.m6090p(z3);
                    }
                    if (z14.m12812k((Boolean) ef5Var4.getValue(), Boolean.TRUE)) {
                        k93Var2.m6065c0(1016595722);
                        if (iy6Var == null || z4 != 0) {
                            k93Var2.m6065c0(1016961243);
                            k93Var2.m6090p(false);
                        } else {
                            k93Var2.m6065c0(1016652762);
                            wv6 wv6Var = (wv6) ef5Var2.getValue();
                            boolean zBooleanValue = ((Boolean) ef5VarM9512k2.getValue()).booleanValue();
                            boolean zM6074h9 = k93Var2.m6074h(dw6Var);
                            Object objM6051Q21 = k93Var2.m6051Q();
                            if (zM6074h9 || objM6051Q21 == c0769up) {
                                objM6051Q21 = new bs7(0, dw6Var, dw6.class, "dismissActivation", "dismissActivation()V", 0, (byte) 2);
                                k93Var2.m6083l0(objM6051Q21);
                            }
                            w73 w73Var2 = (w73) ((x83) objM6051Q21);
                            boolean zM6074h10 = k93Var2.m6074h(dw6Var);
                            Object objM6051Q22 = k93Var2.m6051Q();
                            if (zM6074h10 || objM6051Q22 == c0769up) {
                                objM6051Q22 = new bs7(0, dw6Var, dw6.class, "retryVerification", "retryVerification()V", 0, (byte) 3);
                                k93Var2.m6083l0(objM6051Q22);
                            }
                            w73 w73Var3 = (w73) ((x83) objM6051Q22);
                            boolean zM6074h11 = k93Var2.m6074h(dw6Var);
                            Object objM6051Q23 = k93Var2.m6051Q();
                            if (zM6074h11 || objM6051Q23 == c0769up) {
                                objM6051Q23 = new bs7(0, dw6Var, dw6.class, "dismissVerification", "dismissVerification()V", 0, (byte) 4);
                                k93Var2.m6083l0(objM6051Q23);
                            }
                            w73 w73Var4 = (w73) ((x83) objM6051Q23);
                            boolean zM6074h12 = k93Var2.m6074h(dw6Var);
                            Object objM6051Q24 = k93Var2.m6051Q();
                            if (zM6074h12 || objM6051Q24 == c0769up) {
                                objM6051Q24 = new bs7(0, dw6Var, dw6.class, "acknowledgeActivation", "acknowledgeActivation()V", 0, (byte) 5);
                                k93Var2.m6083l0(objM6051Q24);
                            }
                            w73 w73Var5 = (w73) ((x83) objM6051Q24);
                            Object objM6051Q25 = k93Var2.m6051Q();
                            if (objM6051Q25 == c0769up) {
                                objM6051Q25 = new v26(ef5Var5, (byte) 21);
                                k93Var2.m6083l0(objM6051Q25);
                            }
                            yy4.m12753f(wv6Var, zBooleanValue, w73Var2, w73Var3, w73Var4, w73Var5, (y73) objM6051Q25, k93Var2, 1572872);
                            k93Var2 = k93Var2;
                            k93Var2.m6090p(false);
                        }
                        t07Var = (t07) ef5VarM9511j.getValue();
                        if (t07Var != null) {
                            str2 = t07Var.f33186c;
                        } else {
                            str2 = str;
                        }
                        t07Var2 = (t07) ef5VarM9511j.getValue();
                        if (t07Var2 != null) {
                            objValueOf = Long.valueOf(t07Var2.f33185b);
                        } else {
                            objValueOf = str;
                        }
                        k93Var2.m6061a0(1833921180, k93Var2.m6042H(str2, objValueOf));
                        boolean zBooleanValue2 = ((Boolean) ef5VarM9512k2.getValue()).booleanValue();
                        zM6074h5 = k93Var2.m6074h(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x05c8: INVOKE (r1v22 'zM6074h5' boolean) = (r6v3 'k93Var2' k93), (r25v0 java.lang.Object) VIRTUAL call: k93.h(java.lang.Object):boolean A[MD:(java.lang.Object):boolean (m)] (LINE:1481) in method: m15.i(int, k93):void, file: classes.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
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
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r25v0 java.lang.Object
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 1643
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.m15.m7048i(int, k93):void");
                    }

                    /* JADX INFO: renamed from: j */
                    public static final void m7049j(ob5 ob5Var, bh1 bh1Var, k93 k93Var, int i) {
                        k93Var.m6067d0(1235577598);
                        int i2 = i | 6;
                        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
                            mt7 mt7VarM8136b = ot7.m8136b(24.0f);
                            lb5 lb5Var = lb5.f19503i;
                            ob5 ob5VarM6292o = kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7962f(lb5Var, 1.0f), mt7VarM8136b), jo7.m5801h(4279308561L), e65.f7205r), 0.5f, bc1.m1005c(0.07f, bc1.f2451e), mt7VarM8136b);
                            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
                            int iHashCode = Long.hashCode(k93Var.f17470T);
                            n16 n16VarM6082l = k93Var.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM6292o);
                            ni1.f23866d.getClass();
                            k93Var.m6071f0();
                            if (k93Var.f17469S) {
                                k93Var.m6080k(te4.f33812a0);
                            } else {
                                k93Var.m6089o0();
                            }
                            tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
                            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                            tt4.m10369D(k93Var);
                            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                            bh1Var.mo25g(yc1.f41668a, k93Var, 54);
                            k93Var.m6090p(true);
                            ob5Var = lb5Var;
                        } else {
                            k93Var.m6056W();
                        }
                        hj7 hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new c78(ob5Var, bh1Var, i, (byte) 0);
                        }
                    }

                    /* JADX INFO: renamed from: k */
                    public static final void m7050k(final uk5 uk5Var, final String str, final w73 w73Var, ob5 ob5Var, k93 k93Var, final int i) {
                        final ob5 ob5Var2;
                        String strM2880a;
                        k93 k93Var2 = k93Var;
                        uk5Var.getClass();
                        str.getClass();
                        k93Var2.m6067d0(-607465745);
                        int i2 = (k93Var2.m6070f(uk5Var) ? 4 : 2) | i | (k93Var2.m6070f(str) ? 32 : 16);
                        if ((i & 384) == 0) {
                            i2 |= k93Var2.m6074h(w73Var) ? 256 : 128;
                        }
                        int i3 = i2 | 3072;
                        if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
                            Object objM6051Q = k93Var2.m6051Q();
                            if (objM6051Q == ti1.f33974a) {
                                objM6051Q = new a78((byte) 0);
                                k93Var2.m6083l0(objM6051Q);
                            }
                            lb5 lb5Var = lb5.f19503i;
                            ob5 ob5VarM2744b = e38.m2744b(lb5Var, false, (y73) objM6051Q);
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
                            boolean zEquals = uk5Var.equals(qk5.f28926i);
                            sk5 sk5Var = sk5.f32500i;
                            if (zEquals) {
                                k93Var2.m6065c0(-2030744498);
                                strM2880a = ec4.m2880a((dl8) gk8.f11350G0.getValue(), new Object[0], k93Var2);
                                k93Var2.m6090p(false);
                            } else if (uk5Var.equals(sk5Var)) {
                                k93Var2.m6065c0(-2030741385);
                                strM2880a = ec4.m2880a((dl8) tk8.f34292m0.getValue(), new Object[0], k93Var2);
                                k93Var2.m6090p(false);
                            } else {
                                k93Var2.m6065c0(-2030738783);
                                k93Var2.m6090p(false);
                                strM2880a = str;
                            }
                            pw8.m8565b(strM2880a, null, jo7.m5801h(4294937483L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(19), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259946);
                            k93Var2 = k93Var;
                            if (w73Var == null || uk5Var.equals(sk5Var)) {
                                k93Var2.m6065c0(1471991817);
                                k93Var2.m6090p(false);
                            } else {
                                k93Var2.m6065c0(1471795773);
                                o99.m7873s(w73Var, null, false, null, null, null, x11.f39560i, k93Var2, ((i3 >> 6) & 14) | 805306368, 510);
                                k93Var2.m6090p(false);
                            }
                            k93Var2.m6090p(true);
                            ob5Var2 = lb5Var;
                        } else {
                            k93Var2.m6056W();
                            ob5Var2 = ob5Var;
                        }
                        hj7 hj7VarM6095u = k93Var2.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: b78
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    m15.m7050k(uk5Var, str, w73Var, ob5Var2, (k93) obj, i15.m4828F(i | 1));
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }

                    /* JADX INFO: renamed from: l */
                    public static final void m7051l(String str, ob5 ob5Var, k93 k93Var, int i) {
                        ob5 ob5VarM6216A;
                        str.getClass();
                        k93Var.m6067d0(1719244295);
                        int i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
                        if (k93Var.m6053T(i2 & 1, (i2 & 19) != 18)) {
                            f98 f98VarM6961v = null;
                            if (((en4) vv6.m11127m(((mn4) k93Var.m6078j(os4.f26174a)).mo1185g(), k93Var).getValue()).compareTo(en4.f8027m) >= 0) {
                                k93Var.m6065c0(-1368633750);
                                f98VarM6961v = lq4.m6961v(null, k93Var, 2);
                            } else {
                                k93Var.m6065c0(522066422);
                            }
                            k93Var.m6090p(false);
                            lb5 lb5Var = lb5.f19503i;
                            if (f98VarM6961v != null) {
                                k93Var.m6065c0(-1368630537);
                                ob5VarM6216A = kf2.m6216A(lb5Var, f98VarM6961v, k93Var, 70, 0);
                                k93Var.m6090p(false);
                            } else {
                                k93Var.m6065c0(-1368629841);
                                k93Var.m6090p(false);
                                ob5VarM6216A = lb5Var;
                            }
                            ob5 ob5VarMo6714D = ob5Var.mo6714D(ob5VarM6216A);
                            boolean z = (i2 & 14) == 4;
                            Object objM6051Q = k93Var.m6051Q();
                            if (z || objM6051Q == ti1.f33974a) {
                                objM6051Q = new s87(str, (byte) 6);
                                k93Var.m6083l0(objM6051Q);
                            }
                            ob5 ob5VarM2743a = e38.m2743a(ob5VarMo6714D, (y73) objM6051Q);
                            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
                            int iHashCode = Long.hashCode(k93Var.f17470T);
                            n16 n16VarM6082l = k93Var.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2743a);
                            ni1.f23866d.getClass();
                            k93Var.m6071f0();
                            if (k93Var.f17469S) {
                                k93Var.m6080k(te4.f33812a0);
                            } else {
                                k93Var.m6089o0();
                            }
                            tt4.m10372G(fv7.f10075F, k93Var, xc1VarM11457a);
                            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                            tt4.m10369D(k93Var);
                            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                            k93Var.m6065c0(1986422558);
                            Iterator it = zl5.m13005E(Float.valueOf(0.44f), Float.valueOf(0.76f), Float.valueOf(0.57f)).iterator();
                            while (it.hasNext()) {
                                xo4.m12268c(k93Var, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, ((Number) it.next()).floatValue()), 14.0f), bc1.m1005c(0.09f, bc1.f2451e), ot7.m8136b(5.0f)));
                            }
                            k93Var.m6090p(false);
                            k93Var.m6090p(true);
                        } else {
                            k93Var.m6056W();
                        }
                        hj7 hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new vs5(str, ob5Var, i, (byte) 5);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v18 */
                    /* JADX WARN: Type inference failed for: r11v19 */
                    /* JADX WARN: Type inference failed for: r11v21 */
                    /* JADX WARN: Type inference failed for: r24v0, types: [k93] */
                    /* JADX WARN: Type inference failed for: r2v10 */
                    /* JADX WARN: Type inference failed for: r2v11, types: [boolean, byte, int] */
                    /* JADX WARN: Type inference failed for: r2v17 */
                    /* JADX INFO: renamed from: m */
                    public static final void m7052m(op9 op9Var, boolean z, w73 w73Var, w73 w73Var2, k93 k93Var, int i) {
                        int i2;
                        ?? r2;
                        boolean z2;
                        boolean z3;
                        ef5 ef5Var;
                        ef5 ef5Var2;
                        String strM2443b;
                        w73Var.getClass();
                        w73Var2.getClass();
                        k93Var.m6067d0(-323005656);
                        if ((i & 6) == 0) {
                            i2 = ((i & 8) == 0 ? k93Var.m6070f(op9Var) : k93Var.m6074h(op9Var) ? 4 : 2) | i;
                        } else {
                            i2 = i;
                        }
                        if ((i & 48) == 0) {
                            i2 |= k93Var.m6072g(z) ? 32 : 16;
                        }
                        if ((i & 384) == 0) {
                            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
                        }
                        if ((i & 3072) == 0) {
                            i2 |= k93Var.m6074h(w73Var2) ? 2048 : 1024;
                        }
                        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
                            ef5 ef5VarM3832u = fy5.m3832u(op9Var.f26055h, k93Var, 0);
                            Object objM6051Q = k93Var.m6051Q();
                            C0769up c0769up = ti1.f33974a;
                            Object obj = objM6051Q;
                            if (objM6051Q == c0769up) {
                                ky5 ky5VarM4847q = i15.m4847q(Boolean.FALSE);
                                k93Var.m6083l0(ky5VarM4847q);
                                obj = ky5VarM4847q;
                            }
                            ef5 ef5Var3 = (ef5) obj;
                            boolean z4 = z && ((Boolean) ef5Var3.getValue()).booleanValue() && !((kp9) ef5VarM3832u.getValue()).f18455p;
                            int i3 = i2 & 14;
                            boolean z5 = i3 == 4 || ((i2 & 8) != 0 && k93Var.m6070f(op9Var));
                            Object objM6051Q2 = k93Var.m6051Q();
                            Object obj2 = objM6051Q2;
                            if (z5 || objM6051Q2 == c0769up) {
                                ky5 ky5VarM4847q2 = i15.m4847q(Boolean.FALSE);
                                k93Var.m6083l0(ky5VarM4847q2);
                                obj2 = ky5VarM4847q2;
                            }
                            ef5 ef5Var4 = (ef5) obj2;
                            Boolean boolValueOf = Boolean.valueOf(z4);
                            boolean zM6072g = k93Var.m6072g(z4) | (i3 == 4 || ((i2 & 8) != 0 && k93Var.m6074h(op9Var)));
                            Object objM6051Q3 = k93Var.m6051Q();
                            Object obj3 = objM6051Q3;
                            if (zM6072g || objM6051Q3 == c0769up) {
                                so9 so9Var = new so9(z4, op9Var, null);
                                k93Var.m6083l0(so9Var);
                                obj3 = so9Var;
                            }
                            ni0.m7558l(op9Var, boolValueOf, (m83) obj3, k93Var);
                            boolean z6 = ((kp9) ef5VarM3832u.getValue()).f18441b != null;
                            uk5 uk5Var = ((kp9) ef5VarM3832u.getValue()).f18448i;
                            if (uk5Var == null || ((kp9) ef5VarM3832u.getValue()).f18444e || z6) {
                                uk5Var = null;
                            }
                            Boolean bool = (Boolean) ef5Var4.getValue();
                            bool.booleanValue();
                            Object[] objArr = {bool, Boolean.valueOf(z4), Boolean.valueOf(z6), Boolean.valueOf(((kp9) ef5VarM3832u.getValue()).f18444e), uk5Var};
                            boolean zM6070f = k93Var.m6070f(ef5Var4) | k93Var.m6072g(z4) | k93Var.m6072g(z6) | ((i2 & 7168) == 2048) | k93Var.m6070f(ef5VarM3832u) | ((i2 & 896) == 256) | k93Var.m6074h(uk5Var);
                            Object objM6051Q4 = k93Var.m6051Q();
                            if (zM6070f || objM6051Q4 == c0769up) {
                                r2 = 0;
                                boolean z7 = z4;
                                z2 = z6;
                                z3 = z7;
                                ef5Var = ef5VarM3832u;
                                pi3 pi3Var = new pi3(z3, z2, w73Var2, w73Var, uk5Var, ef5Var4, ef5Var, null);
                                ef5Var2 = ef5Var4;
                                k93Var.m6083l0(pi3Var);
                                objM6051Q4 = pi3Var;
                            } else {
                                boolean z8 = z4;
                                z2 = z6;
                                z3 = z8;
                                ef5Var = ef5VarM3832u;
                                ef5Var2 = ef5Var4;
                                r2 = 0;
                            }
                            ni0.m7562n(objArr, (m83) objM6051Q4, k93Var);
                            boolean zM6070f2 = k93Var.m6070f(((kp9) ef5Var.getValue()).f18440a);
                            Object objM6051Q5 = k93Var.m6051Q();
                            Object obj4 = objM6051Q5;
                            if (zM6070f2 || objM6051Q5 == c0769up) {
                                List listM2229J0 = d48.m2229J0(new r79(d48.m2228I0(new fa2(d48.m2226G0(xb1.m12047Z(((kp9) ef5Var.getValue()).f18440a), new ei9((byte) 23)), new ei9((byte) 24), r2), 4), new ei9((byte) 25)));
                                k93Var.m6083l0(listM2229J0);
                                obj4 = listM2229J0;
                            }
                            List list = (List) obj4;
                            ob5 ob5VarM7962f = ob8.m7962f(lb5.f19503i, 1.0f);
                            Object objM6051Q6 = k93Var.m6051Q();
                            Object obj5 = objM6051Q6;
                            if (objM6051Q6 == c0769up) {
                                h19 h19Var = new h19(ef5Var3, (byte) 12);
                                k93Var.m6083l0(h19Var);
                                obj5 = h19Var;
                            }
                            ob5 ob5VarM2470L = ds7.m2470L(ob5VarM7962f, (y73) obj5);
                            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, r2);
                            int iHashCode = Long.hashCode(k93Var.f17470T);
                            n16 n16VarM6082l = k93Var.m6082l();
                            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2470L);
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
                            if (uk5Var == null) {
                                k93Var.m6065c0(2049504240);
                                k93Var.m6090p(r2);
                                strM2443b = null;
                            } else {
                                k93Var.m6065c0(2049504241);
                                strM2443b = dp9.m2443b(uk5Var, (dl8) gj8.f11255b0.getValue(), k93Var, r2);
                                k93Var.m6090p(r2);
                            }
                            int i4 = (k93Var.m6072g(z3) ? 1 : 0) | ((i3 == 4 || ((i2 & 8) != 0 && k93Var.m6074h(op9Var))) ? 1 : r2) | (k93Var.m6070f(ef5Var2) ? 1 : 0);
                            Object objM6051Q7 = k93Var.m6051Q();
                            Object obj6 = objM6051Q7;
                            if (i4 != 0 || objM6051Q7 == c0769up) {
                                an0 an0Var = new an0(z3, op9Var, ef5Var2, (byte) 6);
                                k93Var.m6083l0(an0Var);
                                obj6 = an0Var;
                            }
                            vb9.m10986b(list, z2, false, (w73) obj6, null, z3, strM2443b, k93Var, 0);
                            k93Var.m6090p(true);
                        } else {
                            k93Var.m6056W();
                        }
                        hj7 hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new C0608qd(op9Var, z, w73Var, w73Var2, i, (byte) 8);
                        }
                    }

                    /* JADX WARN: Failed to calculate best type for var: r4v31 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v31 ??, new type: boolean
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 7 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v1 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v1 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 6 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v12 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v12 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 6 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v12 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v12 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 7 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v13 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v13 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 6 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v13 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v13 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 7 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v14 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v14 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 6 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v14 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v14 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 7 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v15 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v15 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 6 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v15 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v15 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 7 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v2 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v2 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 6 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v23 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v23 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 6 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r6v23 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v23 ??, new type: k93
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 7 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r9v23 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v23 ??, new type: boolean
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 6 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r9v23 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v23 ??, new type: boolean
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 7 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r9v24 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v24 ??, new type: boolean
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 7 more
                     */
                    /* JADX WARN: Failed to calculate best type for var: r9v25 ??
                    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v25 ??, new type: boolean
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
                    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                    	... 7 more
                     */
                    /*  JADX ERROR: Types fix failed
                        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v23 ??, new type: boolean
                        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
                        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
                        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
                        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
                        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
                        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
                        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
                        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
                        	... 5 more
                        */
                    /* JADX INFO: renamed from: n */
                    public static final void m7053n(p000.xi5 r28, p000.bi5 r29, boolean r30, boolean r31, p000.ul5 r32, p000.k93 r33, int r34) {
                        /*
                            Method dump skipped, instruction units count: 1289
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000.m15.m7053n(xi5, bi5, boolean, boolean, ul5, k93, int):void");
                    }

                    /* JADX INFO: renamed from: o */
                    public static final void m7054o(final op9 op9Var, final boolean z, final w73 w73Var, final w73 w73Var2, k93 k93Var, final int i) {
                        wo9 wo9Var;
                        w73Var.getClass();
                        w73Var2.getClass();
                        k93Var.m6067d0(1363304196);
                        int i2 = (k93Var.m6074h(op9Var) ? 4 : 2) | i;
                        if ((i & 384) == 0) {
                            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
                        }
                        if ((i & 3072) == 0) {
                            i2 |= k93Var.m6074h(w73Var2) ? 2048 : 1024;
                        }
                        if (k93Var.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
                            ef5 ef5VarM3832u = fy5.m3832u(op9Var.f26055h, k93Var, 0);
                            Object objM6051Q = k93Var.m6051Q();
                            Object obj = ti1.f33974a;
                            if (objM6051Q == obj) {
                                objM6051Q = ni0.m7578z(k93Var);
                                k93Var.m6083l0(objM6051Q);
                            }
                            zo1 zo1Var = (zo1) objM6051Q;
                            int i3 = i2 & 14;
                            boolean z2 = i3 == 4 || k93Var.m6074h(op9Var);
                            Object objM6051Q2 = k93Var.m6051Q();
                            if (z2 || objM6051Q2 == obj) {
                                objM6051Q2 = new C0935z6(op9Var, null, (byte) 27);
                                k93Var.m6083l0(objM6051Q2);
                            }
                            ni0.m7556k((m83) objM6051Q2, k93Var, op9Var);
                            boolean z3 = z == (((kp9) ef5VarM3832u.getValue()).f18441b != null);
                            Boolean boolValueOf = Boolean.valueOf(z3);
                            boolean zM6072g = k93Var.m6072g(z3) | ((i2 & 896) == 256);
                            Object objM6051Q3 = k93Var.m6051Q();
                            if (zM6072g || objM6051Q3 == obj) {
                                wo9Var = null;
                                objM6051Q3 = new bm2(z3, w73Var, null, (byte) 1);
                                k93Var.m6083l0(objM6051Q3);
                            } else {
                                wo9Var = null;
                            }
                            ni0.m7556k((m83) objM6051Q3, k93Var, boolValueOf);
                            if (z) {
                                wo9Var = ((kp9) ef5VarM3832u.getValue()).f18441b;
                            }
                            boolean z4 = ((kp9) ef5VarM3832u.getValue()).f18450k;
                            uk5 uk5Var = ((kp9) ef5VarM3832u.getValue()).f18451l;
                            boolean zM6074h = k93Var.m6074h(zo1Var) | (i3 == 4 || k93Var.m6074h(op9Var)) | ((i2 & 7168) == 2048);
                            Object objM6051Q4 = k93Var.m6051Q();
                            if (zM6074h || objM6051Q4 == obj) {
                                objM6051Q4 = new x30(zo1Var, z, op9Var, w73Var2);
                                k93Var.m6083l0(objM6051Q4);
                            }
                            v15.m10898i(wo9Var, z4, uk5Var, (m83) objM6051Q4, w73Var, k93Var, wo9.f39083f | ((i2 << 6) & 57344));
                        } else {
                            k93Var.m6056W();
                        }
                        hj7 hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u != null) {
                            hj7VarM6095u.f12920d = new m83() { // from class: ro9
                                @Override // p000.m83
                                /* JADX INFO: renamed from: o */
                                public final Object mo5o(Object obj2, Object obj3) {
                                    ((Integer) obj3).getClass();
                                    m15.m7054o(op9Var, z, w73Var, w73Var2, (k93) obj2, i15.m4828F(i | 1));
                                    return dc9.f5870a;
                                }
                            };
                        }
                    }

                    /* JADX INFO: renamed from: p */
                    public static final bc1 m7055p(String str) {
                        Long lM10763a0;
                        str.getClass();
                        if (str.length() == 7 && nl8.m7647i0(str) == '#' && (lM10763a0 = ul8.m10763a0(16, nl8.m7644f0(1, str))) != null) {
                            return new bc1(jo7.m5801h(lM10763a0.longValue() | 4278190080L));
                        }
                        return null;
                    }

                    /* JADX INFO: renamed from: q */
                    public static final String m7056q(wg0 wg0Var) {
                        String str;
                        oo0 oo0Var;
                        cj0 cj0Var;
                        String str2;
                        oo0 oo0Var2;
                        cj0 cj0Var2;
                        wg0Var.getClass();
                        yp0 yp0Var = wg0Var.f38652c;
                        String str3 = wg0Var.f38654e;
                        if (str3 != null) {
                            if (nl8.m7654p0(str3)) {
                                str3 = null;
                            }
                            if (str3 != null) {
                                return str3;
                            }
                        }
                        if (yp0Var == null || (oo0Var2 = yp0Var.f42176b) == null || (cj0Var2 = oo0Var2.f25986n) == null || (str = cj0Var2.f4382e) == null || nl8.m7654p0(str)) {
                            str = null;
                        }
                        if (str != null) {
                            return str;
                        }
                        if (yp0Var == null || (oo0Var = yp0Var.f42176b) == null || (cj0Var = oo0Var.f25983k) == null || (str2 = cj0Var.f4382e) == null || nl8.m7654p0(str2)) {
                            return null;
                        }
                        return str2;
                    }

                    /* JADX INFO: renamed from: r */
                    public static final z31 m7057r(long j, long j2, List list, List list2) {
                        long j3;
                        char c;
                        float f;
                        list.getClass();
                        list2.getClass();
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (true) {
                            j3 = 4294967295L;
                            c = ' ';
                            f = 0.0f;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            pe8 pe8Var = (pe8) next;
                            if (Float.intBitsToFloat((int) (j >> 32)) > 0.0f && Float.intBitsToFloat((int) (j & 4294967295L)) > 0.0f && pe8Var.f27204e > 0.0f && pe8Var.f27202c > 0.0f && pe8Var.f27203d > 0.0f) {
                                arrayList.add(next);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(yb1.m12566V(arrayList, 10));
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            pe8 pe8Var2 = (pe8) obj;
                            int i2 = (int) (j >> c);
                            float fIntBitsToFloat = Float.intBitsToFloat(i2);
                            long j4 = pe8Var2.f27201b;
                            long j5 = pe8Var2.f27200a;
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 >> c)) * fIntBitsToFloat;
                            long j6 = j3;
                            int i3 = (int) (j & j6);
                            int i4 = size;
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << c) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (pe8Var2.f27201b & j6)) * Float.intBitsToFloat(i3))) & j6);
                            float fIntBitsToFloat3 = Float.intBitsToFloat(i2) * pe8Var2.f27202c;
                            float fIntBitsToFloat4 = Float.intBitsToFloat(i3) * pe8Var2.f27203d;
                            float fMax = Math.max(fIntBitsToFloat3, fIntBitsToFloat4);
                            float fM7751j = nv4.m7751j(bc1.m1006d(j5) * pe8Var2.f27204e, f, 1.0f);
                            arrayList2.add(new p07(jFloatToRawIntBits, fMax, fIntBitsToFloat3 / fMax, fIntBitsToFloat4 / fMax, C0958zt.m13106C(new ox5[]{new ox5(Float.valueOf(f), new bc1(bc1.m1005c(fM7751j, j5))), new ox5(Float.valueOf(0.2f), new bc1(bc1.m1005c(0.896f * fM7751j, j5))), new ox5(Float.valueOf(0.4f), new bc1(bc1.m1005c(0.648f * fM7751j, j5))), new ox5(Float.valueOf(0.6f), new bc1(bc1.m1005c(0.352f * fM7751j, j5))), new ox5(Float.valueOf(0.8f), new bc1(bc1.m1005c(0.104f * fM7751j, j5))), new ox5(Float.valueOf(1.0f), new bc1(bc1.m1005c(0.0f, j5)))}, jFloatToRawIntBits, fMax)));
                            f = 0.0f;
                            size = i4;
                            j3 = j6;
                            c = ' ';
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = list2.iterator();
                        if (it2.hasNext()) {
                            it2.next().getClass();
                            px7.m8567c();
                            return null;
                        }
                        ArrayList arrayList4 = new ArrayList(yb1.m12566V(arrayList3, 10));
                        Iterator it3 = arrayList3.iterator();
                        if (!it3.hasNext()) {
                            return new z31(j2, arrayList2, arrayList4, zl5.m13028g());
                        }
                        it3.next().getClass();
                        px7.m8567c();
                        return null;
                    }

                    /* JADX INFO: renamed from: s */
                    public static final uj7 m7058s(k36 k36Var, int i, m79 m79Var, sw8 sw8Var, boolean z, int i2) {
                        float f;
                        uj7 uj7VarM9950c = sw8Var != null ? sw8Var.m9950c(m79Var.f20993b.mo10783l(i)) : uj7.f35798e;
                        int iMo849H0 = k36Var.mo849H0(2.0f);
                        float f2 = uj7VarM9950c.f35799a;
                        if (z) {
                            f = i2 - f2;
                            f2 = f - iMo849H0;
                        } else {
                            f = f2 + iMo849H0;
                        }
                        return uj7.m10727b(uj7VarM9950c, f2, f, 10);
                    }

                    /* JADX INFO: renamed from: t */
                    public static final pr3 m7059t() {
                        pr3 pr3Var = f20673c;
                        if (pr3Var != null) {
                            return pr3Var;
                        }
                        or3 or3Var = new or3("Outlined.Tune", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i = hi9.f12865a;
                        te8 te8Var = new te8(bc1.f2448b);
                        vk1 vk1Var = new vk1((byte) 14);
                        vk1Var.m11052F(3.0f, 17.0f);
                        vk1Var.m11061O(2.0f);
                        vk1Var.m11048B(6.0f);
                        vk1Var.m11061O(-2.0f);
                        vk1Var.m11049C(3.0f, 17.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(3.0f, 5.0f);
                        vk1Var.m11061O(2.0f);
                        vk1Var.m11048B(10.0f);
                        vk1Var.m11049C(13.0f, 5.0f);
                        vk1Var.m11049C(3.0f, 5.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(13.0f, 21.0f);
                        vk1Var.m11061O(-2.0f);
                        vk1Var.m11048B(8.0f);
                        vk1Var.m11061O(-2.0f);
                        vk1Var.m11048B(-8.0f);
                        vk1Var.m11061O(-2.0f);
                        vk1Var.m11048B(-2.0f);
                        vk1Var.m11061O(6.0f);
                        vk1Var.m11048B(2.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(7.0f, 9.0f);
                        vk1Var.m11061O(2.0f);
                        vk1Var.m11049C(3.0f, 11.0f);
                        vk1Var.m11061O(2.0f);
                        vk1Var.m11048B(4.0f);
                        vk1Var.m11061O(2.0f);
                        vk1Var.m11048B(2.0f);
                        vk1Var.m11049C(9.0f, 9.0f);
                        vk1Var.m11049C(7.0f, 9.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(21.0f, 13.0f);
                        vk1Var.m11061O(-2.0f);
                        vk1Var.m11049C(11.0f, 11.0f);
                        vk1Var.m11061O(2.0f);
                        vk1Var.m11048B(10.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(15.0f, 9.0f);
                        vk1Var.m11048B(2.0f);
                        vk1Var.m11049C(17.0f, 7.0f);
                        vk1Var.m11048B(4.0f);
                        vk1Var.m11049C(21.0f, 5.0f);
                        vk1Var.m11048B(-4.0f);
                        vk1Var.m11049C(17.0f, 3.0f);
                        vk1Var.m11048B(-2.0f);
                        vk1Var.m11061O(6.0f);
                        vk1Var.m11064w();
                        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                        pr3 pr3VarM8125e = or3Var.m8125e();
                        f20673c = pr3VarM8125e;
                        return pr3VarM8125e;
                    }

                    /* JADX INFO: renamed from: u */
                    public static final int m7060u(int i, int i2) {
                        return (i >> i2) & 31;
                    }

                    /* JADX INFO: renamed from: v */
                    public static final boolean m7061v(float[] fArr) {
                        return fArr.length >= 16 && fArr[0] == 1.0f && fArr[1] == 0.0f && fArr[2] == 0.0f && fArr[3] == 0.0f && fArr[4] == 0.0f && fArr[5] == 1.0f && fArr[6] == 0.0f && fArr[7] == 0.0f && fArr[8] == 0.0f && fArr[9] == 0.0f && fArr[10] == 1.0f && fArr[11] == 0.0f && fArr[12] == 0.0f && fArr[13] == 0.0f && fArr[14] == 0.0f && fArr[15] == 1.0f;
                    }

                    /* JADX INFO: renamed from: w */
                    public static String m7062w(String str, Object... objArr) {
                        int iIndexOf;
                        String string;
                        int i = 0;
                        for (int i2 = 0; i2 < objArr.length; i2++) {
                            Object obj = objArr[i2];
                            if (obj == null) {
                                string = "null";
                            } else {
                                try {
                                    string = obj.toString();
                                } catch (Exception e) {
                                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str2), (Throwable) e);
                                    StringBuilder sbM8188p = ov6.m8188p("<", str2, " threw ");
                                    sbM8188p.append(e.getClass().getName());
                                    sbM8188p.append(">");
                                    string = sbM8188p.toString();
                                }
                            }
                            objArr[i2] = string;
                        }
                        StringBuilder sb = new StringBuilder(str.length() + (objArr.length << 4));
                        int i3 = 0;
                        while (i < objArr.length && (iIndexOf = str.indexOf("%s", i3)) != -1) {
                            sb.append((CharSequence) str, i3, iIndexOf);
                            sb.append(objArr[i]);
                            i3 = iIndexOf + 2;
                            i++;
                        }
                        sb.append((CharSequence) str, i3, str.length());
                        if (i < objArr.length) {
                            sb.append(" [");
                            sb.append(objArr[i]);
                            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                                sb.append(", ");
                                sb.append(objArr[i4]);
                            }
                            sb.append(']');
                        }
                        return sb.toString();
                    }

                    /* JADX INFO: renamed from: x */
                    public static final Long m7063x(String str) {
                        int i = 0;
                        List listM7664z0 = nl8.m7664z0(str, new char[]{':'});
                        int size = listM7664z0.size();
                        if (2 > size || size >= 4) {
                            return null;
                        }
                        Iterator it = listM7664z0.iterator();
                        long j = 0;
                        while (it.hasNext()) {
                            int i2 = i + 1;
                            Long lM10764b0 = ul8.m10764b0((String) it.next());
                            if (lM10764b0 == null) {
                                return null;
                            }
                            long jLongValue = lM10764b0.longValue();
                            if (jLongValue < 0 || jLongValue > 86400) {
                                return null;
                            }
                            if ((i > 0 && jLongValue > 59) || j > (86400 - jLongValue) / 60) {
                                return null;
                            }
                            j = (j * 60) + jLongValue;
                            i = i2;
                        }
                        long j2 = j * 1000;
                        Long lValueOf = Long.valueOf(j2);
                        if (j2 > 0) {
                            return lValueOf;
                        }
                        return null;
                    }

                    /* JADX INFO: renamed from: y */
                    public static final Long m7064y(sa6 sa6Var) {
                        String str;
                        Long lM7063x;
                        long j = sa6Var.f32012f;
                        xa6 xa6Var = sa6Var.f32009c;
                        if (xa6Var == xa6.f40017j || xa6Var == xa6.f40018k) {
                            return null;
                        }
                        if (!sa6Var.f32021o.m2731a()) {
                            if (j < 0) {
                                j = 0;
                            }
                            return Long.valueOf(j);
                        }
                        j39 j39VarM9709c = sa6Var.m9709c();
                        if (j39VarM9709c == null || (str = j39VarM9709c.f15656f) == null || (lM7063x = m7063x(str)) == null) {
                            return null;
                        }
                        long jLongValue = lM7063x.longValue();
                        long j2 = sa6Var.f32013g;
                        if (j2 > 0) {
                            return Long.valueOf(j15.m5436D(nv4.m7750i(j / j2, 0.0d, 1.0d) * jLongValue));
                        }
                        return null;
                    }

                    /* JADX INFO: renamed from: z */
                    public static final xj6 m7065z(ul6 ul6Var, List list) {
                        ul6 ul6Var2;
                        List list2;
                        ul6Var.getClass();
                        ArrayList arrayListM12042V0 = xb1.m12042V0(ul6Var.f35865c);
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        int i = 0;
                        int i2 = 0;
                        while (it.hasNext()) {
                            int i3 = i2 + 1;
                            qr6 qr6Var = (qr6) it.next();
                            String str = qr6Var.f29263b;
                            int iIndexOf = arrayListM12042V0.indexOf(str);
                            String str2 = qr6Var.f29262a;
                            if (z14.m12812k(str2, "remove")) {
                                if (iIndexOf >= 0) {
                                    arrayListM12042V0.remove(iIndexOf);
                                    arrayList.add(qr6Var);
                                }
                                ul6Var2 = ul6Var;
                                list2 = list;
                            } else {
                                if (!z14.m12812k(str2, "move")) {
                                    return new vj6(new mr6(400, "INVALID_PLAYLIST_EDIT_OPERATION", "Unknown playlist operation", Integer.valueOf(i2), ul6Var, list));
                                }
                                if (iIndexOf < 0) {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj : list) {
                                        int i4 = i + 1;
                                        if (i < 0) {
                                            zl5.m13018R();
                                            throw null;
                                        }
                                        if (i != i2) {
                                            arrayList2.add(obj);
                                        }
                                        i = i4;
                                    }
                                    return new vj6(new jr6(str, ul6Var, arrayList2));
                                }
                                String str3 = qr6Var.f29264c;
                                if (str3 != null && !arrayListM12042V0.contains(str3)) {
                                    return new vj6(new ir6(str, str3, ul6Var, list));
                                }
                                if (z14.m12812k(str3, str)) {
                                    return new vj6(new mr6(400, "INVALID_PLAYLIST_EDIT_OPERATION", "A track cannot be moved before itself", Integer.valueOf(i2), ul6Var, list));
                                }
                                ul6Var2 = ul6Var;
                                list2 = list;
                                if (!z14.m12812k(xb1.m12061l0(iIndexOf + 1, arrayListM12042V0), str3) || (str3 == null && iIndexOf != arrayListM12042V0.size() - 1)) {
                                    arrayListM12042V0.remove(iIndexOf);
                                    arrayListM12042V0.add(str3 != null ? arrayListM12042V0.indexOf(str3) : arrayListM12042V0.size(), str);
                                    arrayList.add(qr6Var);
                                }
                            }
                            i2 = i3;
                            ul6Var = ul6Var2;
                            list = list2;
                        }
                        return new wj6(arrayList, arrayListM12042V0);
                    }
                }
