package p000;

import android.content.Context;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t40 {

    /* JADX INFO: renamed from: a */
    public static final long f33326a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f33327b = jo7.m5801h(4287466893L);

    /* JADX INFO: renamed from: c */
    public static final float f33328c = 56.0f;

    /* JADX INFO: renamed from: d */
    public static final float f33329d = 28.0f;

    /* JADX INFO: renamed from: e */
    public static final float f33330e = 6.0f;

    /* JADX WARN: Code duplicated, block: B:72:0x016c  */
    /* JADX INFO: renamed from: a */
    public static final void m10058a(String str, String str2, float f, w73 w73Var, m83 m83Var, y73 y73Var, y60 y60Var, f10 f10Var, l86 l86Var, k93 k93Var, int i) throws IOException {
        f10 f10Var2;
        l86 l86Var2;
        int i2;
        f10 f10Var3;
        l86 l86Var3;
        String str3;
        String str4;
        int i3;
        Object obj;
        boolean z;
        String str5;
        str.getClass();
        str2.getClass();
        w73Var.getClass();
        m83Var.getClass();
        y73Var.getClass();
        y60Var.getClass();
        k93Var.m6067d0(481514047);
        int i4 = i | (k93Var.m6070f(str) ? 4 : 2) | (k93Var.m6070f(str2) ? 32 : 16) | (k93Var.m6064c(f) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6074h(m83Var) ? 16384 : 8192) | (k93Var.m6074h(y73Var) ? 131072 : 65536) | (k93Var.m6074h(y60Var) ? 1048576 : 524288) | 37748736;
        if (k93Var.m6053T(i4 & 1, (38347923 & i4) != 38347922)) {
            k93Var.m6058Y();
            int i5 = i & 1;
            Object obj2 = ti1.f33974a;
            if (i5 == 0 || k93Var.m6036B()) {
                pk9 pk9VarM13103a = zs4.m13103a(k93Var);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                f10 f10Var4 = (f10) x11.m11772I(fk7.m3566a(f10.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var), null);
                qx7 qx7VarM1626a = c84.m1626a(k93Var);
                boolean zM6070f = k93Var.m6070f(null) | k93Var.m6070f(qx7VarM1626a);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == obj2) {
                    objM6051Q = ov6.m8183k(l86.class, qx7VarM1626a, null, null, k93Var);
                }
                l86 l86Var4 = (l86) objM6051Q;
                i2 = i4 & (-264241153);
                f10Var3 = f10Var4;
                l86Var3 = l86Var4;
            } else {
                k93Var.m6056W();
                f10Var3 = f10Var;
                i2 = i4 & (-264241153);
                l86Var3 = l86Var;
            }
            k93Var.m6091q();
            ef5 ef5VarM3832u = fy5.m3832u(y60Var.f41396d, k93Var, 0);
            ef5 ef5VarM12515L = y95.m12515L(l86Var3, k93Var, 8);
            ef5 ef5VarM3832u2 = fy5.m3832u(f10Var3.f8678c, k93Var, 0);
            int i6 = i2 & 3670016;
            int i7 = i2 & 14;
            boolean z2 = (i6 == 1048576 || k93Var.m6074h(y60Var)) | (i7 == 4);
            Object objM6051Q2 = k93Var.m6051Q();
            if (z2 || objM6051Q2 == obj2) {
                str3 = null;
                objM6051Q2 = new e20(y60Var, str, null, (byte) 2);
                k93Var.m6083l0(objM6051Q2);
            } else {
                str3 = null;
            }
            ni0.m7558l(str, y60Var, (m83) objM6051Q2, k93Var);
            fb4 fb4Var = ((n60) ef5VarM3832u.getValue()).f23308a;
            if (fb4Var == null || (str5 = fb4Var.f9150a) == null) {
                str4 = str2;
            } else {
                if (nl8.m7654p0(str5)) {
                    str5 = str3;
                }
                if (str5 != null) {
                    str4 = str5;
                } else {
                    str4 = str2;
                }
            }
            n60 n60Var = (n60) ef5VarM3832u.getValue();
            e10 e10Var = (e10) ef5VarM3832u2.getValue();
            lh6 lh6Var = (lh6) ef5VarM12515L.getValue();
            boolean z3 = i6 == 1048576 || k93Var.m6074h(y60Var);
            Object objM6051Q3 = k93Var.m6051Q();
            if (z3 || objM6051Q3 == obj2) {
                i3 = i7;
                obj = obj2;
                z = false;
                Object c0015ae = new C0015ae(0, y60Var, y60.class, "retry", "retry()Lkotlin/Unit;", 8, (byte) 2);
                k93Var.m6083l0(c0015ae);
                objM6051Q3 = c0015ae;
            } else {
                obj = obj2;
                i3 = i7;
                z = false;
            }
            w73 w73Var2 = (w73) objM6051Q3;
            boolean zM6074h = k93Var.m6074h(f10Var3) | (i3 != 4 ? z : true);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6074h || objM6051Q4 == obj) {
                objM6051Q4 = new C0090cd(f10Var3, str, (byte) 5);
                k93Var.m6083l0(objM6051Q4);
            }
            int i8 = i3 | (n60.f23307o << 6);
            int i9 = e10.f7000f;
            int i10 = i2 << 9;
            int i11 = i2 << 12;
            m10059b(str, str4, n60Var, e10Var, (m83) objM6051Q4, f, w73Var, w73Var2, m83Var, y73Var, lh6Var, k93Var, i8 | (458752 & i10) | (i10 & 3670016) | (i11 & 234881024) | (i11 & 1879048192));
            f10Var2 = f10Var3;
            l86Var2 = l86Var3;
        } else {
            k93Var.m6056W();
            f10Var2 = f10Var;
            l86Var2 = l86Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new d40(str, str2, f, w73Var, m83Var, y73Var, y60Var, f10Var2, l86Var2, i);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19721. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: b */
    public static final void m10059b(java.lang.String r56, java.lang.String r57, p000.n60 r58, p000.e10 r59, p000.m83 r60, float r61, p000.w73 r62, p000.w73 r63, p000.m83 r64, p000.y73 r65, p000.lh6 r66, p000.k93 r67, int r68) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1972
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.t40.m10059b(java.lang.String, java.lang.String, n60, e10, m83, float, w73, w73, m83, y73, lh6, k93, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:37:0x0115  */
    /* JADX WARN: Code duplicated, block: B:38:0x0119  */
    /* JADX WARN: Code duplicated, block: B:44:0x0190  */
    /* JADX WARN: Code duplicated, block: B:46:0x0198  */
    /* JADX WARN: Code duplicated, block: B:49:0x019e  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:54:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x024f  */
    /* JADX WARN: Code duplicated, block: B:58:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:62:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:64:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:67:0x0304  */
    /* JADX WARN: Code duplicated, block: B:69:0x0343  */
    /* JADX WARN: Code duplicated, block: B:71:0x0357  */
    /* JADX WARN: Code duplicated, block: B:74:0x0361  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x01c0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x024f, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public static final void m10060c(wa4 wa4Var, boolean z, final w73 w73Var, k93 k93Var, final int i, final int i2) {
        boolean z2;
        int i3;
        int i4;
        boolean z3;
        final boolean z4;
        hj7 hj7VarM6095u;
        boolean z5;
        boolean z6;
        dc4 dc4Var;
        String str;
        String str2;
        boolean z7;
        boolean zM6070f;
        Object objM6051Q;
        wl7 wl7VarM7313w;
        int i5;
        Integer num;
        boolean z8;
        String strValueOf;
        int iIntValue;
        Integer num2;
        String strM7316z;
        String str3;
        final wa4 wa4Var2 = wa4Var;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-953903820);
        int i6 = i | (k93Var2.m6070f(wa4Var2) ? 4 : 2);
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i6 |= k93Var2.m6072g(z2) ? 32 : 16;
            }
            if (k93Var2.m6074h(w73Var)) {
                i3 = 256;
            } else {
                i3 = 128;
            }
            i4 = i6 | i3;
            if ((i4 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (k93Var2.m6053T(i4 & 1, z3)) {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                lb5 lb5Var = lb5.f19503i;
                ob5 ob5VarM2498q = ds7.m2498q(ob8.m7962f(lb5Var, 1.0f), false, null, new tr7(0), w73Var, 11);
                cu7 cu7VarM628a = au7.m628a(new C0964zz(24.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
                int iHashCode = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l = k93Var2.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2498q);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                z6 = k93Var2.f17469S;
                dc4Var = te4.f33812a0;
                if (z6) {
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
                String str4 = wa4Var2.f38441e;
                str = wa4Var2.f38440d;
                str2 = wa4Var2.f38442f;
                m10061d(str4, ob8.m7970n(lb5Var, 116.0f), 24.0f, false, k93Var2, 432, 8);
                if4 if4Var = new if4(1.0f, true);
                xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(f33330e, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
                int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l2 = k93Var2.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, if4Var);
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
                z7 = z5;
                pw8.m8565b(wa4Var2.f38437a, yb4.m12582l(ob8.m7962f(lb5Var, 1.0f), Integer.MAX_VALUE, new pv0(24.0f, (byte) 0)), bc1.f2451e, qu4.m8959o(16), null, null, cp4.m1996C(k93Var2), 0L, null, null, 0L, 1, false, 1, 0, null, null, k93Var, 24960, 28032, 233320);
                k93Var2 = k93Var;
                zM6070f = k93Var2.m6070f(str2) | k93Var2.m6070f(str);
                objM6051Q = k93Var2.m6051Q();
                if (!zM6070f || objM6051Q == ti1.f33974a) {
                    if (z14.m12812k(str, "playlist")) {
                        strValueOf = "";
                    } else {
                        str2.getClass();
                        wl7VarM7313w = mr9.m7313w(str2);
                        if (wl7VarM7313w == null) {
                            strValueOf = nl8.m7639L0(str2).toString();
                        } else {
                            i5 = wl7VarM7313w.f38936a;
                            num = wl7VarM7313w.f38937b;
                            if (num != null) {
                                iIntValue = num.intValue();
                                num2 = wl7VarM7313w.f38938c;
                                if (num2 != null) {
                                    z8 = false;
                                    strValueOf = num2.intValue() + " " + zl5.m13005E(jd4.m5641b(mc4.f21510U6, new Object[0]), jd4.m5641b(mc4.f21464R5, new Object[0]), jd4.m5641b(mc4.f21556X7, new Object[0]), jd4.m5641b(mc4.f21473S, new Object[0]), jd4.m5641b(mc4.f21631c8, new Object[0]), jd4.m5641b(mc4.f21600a7, new Object[0]), jd4.m5641b(mc4.f21540W6, new Object[0]), jd4.m5641b(mc4.f21608b0, new Object[0]), jd4.m5641b(mc4.f21634cb, new Object[0]), jd4.m5641b(mc4.f21527V8, new Object[0]), jd4.m5641b(mc4.f21467R8, new Object[0]), jd4.m5641b(mc4.f21283F4, new Object[0])).get(iIntValue - 1) + " " + i5;
                                } else {
                                    z8 = false;
                                    strValueOf = zl5.m13005E(jd4.m5641b(mc4.f21525V6, new Object[0]), jd4.m5641b(mc4.f21479S5, new Object[0]), jd4.m5641b(mc4.f21571Y7, new Object[0]), jd4.m5641b(mc4.f21488T, new Object[0]), jd4.m5641b(mc4.f21646d8, new Object[0]), jd4.m5641b(mc4.f21615b7, new Object[0]), jd4.m5641b(mc4.f21555X6, new Object[0]), jd4.m5641b(mc4.f21623c0, new Object[0]), jd4.m5641b(mc4.f21649db, new Object[0]), jd4.m5641b(mc4.f21542W8, new Object[0]), jd4.m5641b(mc4.f21482S8, new Object[0]), jd4.m5641b(mc4.f21298G4, new Object[0])).get(iIntValue - 1) + " " + i5;
                                }
                            } else {
                                z8 = false;
                                strValueOf = String.valueOf(i5);
                            }
                        }
                        objM6051Q = strValueOf;
                        k93Var2.m6083l0(objM6051Q);
                    }
                    z8 = false;
                    objM6051Q = strValueOf;
                    k93Var2.m6083l0(objM6051Q);
                } else {
                    z8 = false;
                }
                strM7316z = (String) objM6051Q;
                if (z7) {
                    k93Var2.m6065c0(-138900467);
                    va4 va4Var = wa4.Companion;
                    wa4Var2 = wa4Var;
                    strM7316z = mr9.m7316z(wa4Var2, strM7316z, k93Var2);
                } else {
                    wa4Var2 = wa4Var;
                    k93Var2.m6065c0(-138899310);
                }
                k93Var2.m6090p(z8);
                str3 = strM7316z;
                if (nl8.m7654p0(str3)) {
                    k93Var2.m6065c0(-10748748);
                    k93Var2.m6090p(z8);
                } else {
                    k93Var2.m6065c0(-10848165);
                    pw8.m8565b(str3, null, f33327b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                    k93Var2 = k93Var;
                    k93Var2.m6090p(z8);
                }
                k93Var2.m6090p(true);
                k93Var2.m6090p(true);
                z4 = z7;
            } else {
                k93Var2.m6056W();
                z4 = z2;
            }
            hj7VarM6095u = k93Var2.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new m83() { // from class: j40
                    @Override // p000.m83
                    /* JADX INFO: renamed from: o */
                    public final Object mo5o(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        t40.m10060c(wa4Var2, z4, w73Var, (k93) obj, i15.m4828F(i | 1), i2);
                        return dc9.f5870a;
                    }
                };
            }
        }
        i6 |= 48;
        z2 = z;
        if (k93Var2.m6074h(w73Var)) {
            i3 = 256;
        } else {
            i3 = 128;
        }
        i4 = i6 | i3;
        if ((i4 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (k93Var2.m6053T(i4 & 1, z3)) {
            if (i7 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            lb5 lb5Var2 = lb5.f19503i;
            ob5 ob5VarM2498q2 = ds7.m2498q(ob8.m7962f(lb5Var2, 1.0f), false, null, new tr7(0), w73Var, 11);
            cu7 cu7VarM628a2 = au7.m628a(new C0964zz(24.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM2498q2);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            z6 = k93Var2.f17469S;
            dc4Var = te4.f33812a0;
            if (z6) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var5 = fv7.f10075F;
            tt4.m10372G(qh1Var5, k93Var2, cu7VarM628a2);
            qh1 qh1Var6 = fv7.f10074E;
            tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l3);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            qh1 qh1Var7 = fv7.f10076G;
            tt4.m10372G(qh1Var7, k93Var2, numValueOf2);
            tt4.m10369D(k93Var2);
            qh1 qh1Var8 = fv7.f10073D;
            tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P3);
            String str5 = wa4Var2.f38441e;
            str = wa4Var2.f38440d;
            str2 = wa4Var2.f38442f;
            m10061d(str5, ob8.m7970n(lb5Var2, 116.0f), 24.0f, false, k93Var2, 432, 8);
            if4 if4Var2 = new if4(1.0f, true);
            xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(f33330e, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, if4Var2);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var5, k93Var2, xc1VarM11457a2);
            tt4.m10372G(qh1Var6, k93Var2, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var2, qh1Var7, k93Var2);
            tt4.m10372G(qh1Var8, k93Var2, ob5VarM11941P4);
            z7 = z5;
            pw8.m8565b(wa4Var2.f38437a, yb4.m12582l(ob8.m7962f(lb5Var2, 1.0f), Integer.MAX_VALUE, new pv0(24.0f, (byte) 0)), bc1.f2451e, qu4.m8959o(16), null, null, cp4.m1996C(k93Var2), 0L, null, null, 0L, 1, false, 1, 0, null, null, k93Var, 24960, 28032, 233320);
            k93Var2 = k93Var;
            zM6070f = k93Var2.m6070f(str2) | k93Var2.m6070f(str);
            objM6051Q = k93Var2.m6051Q();
            if (zM6070f) {
                if (z14.m12812k(str, "playlist")) {
                    strValueOf = "";
                } else {
                    str2.getClass();
                    wl7VarM7313w = mr9.m7313w(str2);
                    if (wl7VarM7313w == null) {
                        strValueOf = nl8.m7639L0(str2).toString();
                    } else {
                        i5 = wl7VarM7313w.f38936a;
                        num = wl7VarM7313w.f38937b;
                        if (num != null) {
                            iIntValue = num.intValue();
                            num2 = wl7VarM7313w.f38938c;
                            if (num2 != null) {
                                z8 = false;
                                strValueOf = num2.intValue() + " " + zl5.m13005E(jd4.m5641b(mc4.f21510U6, new Object[0]), jd4.m5641b(mc4.f21464R5, new Object[0]), jd4.m5641b(mc4.f21556X7, new Object[0]), jd4.m5641b(mc4.f21473S, new Object[0]), jd4.m5641b(mc4.f21631c8, new Object[0]), jd4.m5641b(mc4.f21600a7, new Object[0]), jd4.m5641b(mc4.f21540W6, new Object[0]), jd4.m5641b(mc4.f21608b0, new Object[0]), jd4.m5641b(mc4.f21634cb, new Object[0]), jd4.m5641b(mc4.f21527V8, new Object[0]), jd4.m5641b(mc4.f21467R8, new Object[0]), jd4.m5641b(mc4.f21283F4, new Object[0])).get(iIntValue - 1) + " " + i5;
                            } else {
                                z8 = false;
                                strValueOf = zl5.m13005E(jd4.m5641b(mc4.f21525V6, new Object[0]), jd4.m5641b(mc4.f21479S5, new Object[0]), jd4.m5641b(mc4.f21571Y7, new Object[0]), jd4.m5641b(mc4.f21488T, new Object[0]), jd4.m5641b(mc4.f21646d8, new Object[0]), jd4.m5641b(mc4.f21615b7, new Object[0]), jd4.m5641b(mc4.f21555X6, new Object[0]), jd4.m5641b(mc4.f21623c0, new Object[0]), jd4.m5641b(mc4.f21649db, new Object[0]), jd4.m5641b(mc4.f21542W8, new Object[0]), jd4.m5641b(mc4.f21482S8, new Object[0]), jd4.m5641b(mc4.f21298G4, new Object[0])).get(iIntValue - 1) + " " + i5;
                            }
                        } else {
                            z8 = false;
                            strValueOf = String.valueOf(i5);
                        }
                    }
                    objM6051Q = strValueOf;
                    k93Var2.m6083l0(objM6051Q);
                }
                z8 = false;
                objM6051Q = strValueOf;
                k93Var2.m6083l0(objM6051Q);
            } else {
                if (z14.m12812k(str, "playlist")) {
                    strValueOf = "";
                } else {
                    str2.getClass();
                    wl7VarM7313w = mr9.m7313w(str2);
                    if (wl7VarM7313w == null) {
                        strValueOf = nl8.m7639L0(str2).toString();
                    } else {
                        i5 = wl7VarM7313w.f38936a;
                        num = wl7VarM7313w.f38937b;
                        if (num != null) {
                            iIntValue = num.intValue();
                            num2 = wl7VarM7313w.f38938c;
                            if (num2 != null) {
                                z8 = false;
                                strValueOf = num2.intValue() + " " + zl5.m13005E(jd4.m5641b(mc4.f21510U6, new Object[0]), jd4.m5641b(mc4.f21464R5, new Object[0]), jd4.m5641b(mc4.f21556X7, new Object[0]), jd4.m5641b(mc4.f21473S, new Object[0]), jd4.m5641b(mc4.f21631c8, new Object[0]), jd4.m5641b(mc4.f21600a7, new Object[0]), jd4.m5641b(mc4.f21540W6, new Object[0]), jd4.m5641b(mc4.f21608b0, new Object[0]), jd4.m5641b(mc4.f21634cb, new Object[0]), jd4.m5641b(mc4.f21527V8, new Object[0]), jd4.m5641b(mc4.f21467R8, new Object[0]), jd4.m5641b(mc4.f21283F4, new Object[0])).get(iIntValue - 1) + " " + i5;
                            } else {
                                z8 = false;
                                strValueOf = zl5.m13005E(jd4.m5641b(mc4.f21525V6, new Object[0]), jd4.m5641b(mc4.f21479S5, new Object[0]), jd4.m5641b(mc4.f21571Y7, new Object[0]), jd4.m5641b(mc4.f21488T, new Object[0]), jd4.m5641b(mc4.f21646d8, new Object[0]), jd4.m5641b(mc4.f21615b7, new Object[0]), jd4.m5641b(mc4.f21555X6, new Object[0]), jd4.m5641b(mc4.f21623c0, new Object[0]), jd4.m5641b(mc4.f21649db, new Object[0]), jd4.m5641b(mc4.f21542W8, new Object[0]), jd4.m5641b(mc4.f21482S8, new Object[0]), jd4.m5641b(mc4.f21298G4, new Object[0])).get(iIntValue - 1) + " " + i5;
                            }
                        } else {
                            z8 = false;
                            strValueOf = String.valueOf(i5);
                        }
                    }
                    objM6051Q = strValueOf;
                    k93Var2.m6083l0(objM6051Q);
                }
                z8 = false;
                objM6051Q = strValueOf;
                k93Var2.m6083l0(objM6051Q);
            }
            strM7316z = (String) objM6051Q;
            if (z7) {
                k93Var2.m6065c0(-138900467);
                va4 va4Var2 = wa4.Companion;
                wa4Var2 = wa4Var;
                strM7316z = mr9.m7316z(wa4Var2, strM7316z, k93Var2);
            } else {
                wa4Var2 = wa4Var;
                k93Var2.m6065c0(-138899310);
            }
            k93Var2.m6090p(z8);
            str3 = strM7316z;
            if (nl8.m7654p0(str3)) {
                k93Var2.m6065c0(-10848165);
                pw8.m8565b(str3, null, f33327b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var2 = k93Var;
                k93Var2.m6090p(z8);
            } else {
                k93Var2.m6065c0(-10748748);
                k93Var2.m6090p(z8);
            }
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            z4 = z7;
        } else {
            k93Var2.m6056W();
            z4 = z2;
        }
        hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: j40
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    t40.m10060c(wa4Var2, z4, w73Var, (k93) obj, i15.m4828F(i | 1), i2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m10061d(final String str, final ob5 ob5Var, final float f, boolean z, k93 k93Var, final int i, final int i2) {
        final boolean z2;
        int i3;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1628084218);
        int i4 = i | (k93Var2.m6070f(str) ? 4 : 2);
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 = i4 | 3072;
            z2 = z;
        } else {
            z2 = z;
            i3 = i4 | (k93Var2.m6072g(z2) ? 2048 : 1024);
        }
        if (k93Var2.m6053T(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z3 = i5 != 0 ? false : z2;
            Context context = (Context) k93Var2.m6078j(AbstractC0097ck.f4513b);
            boolean zM6070f = k93Var2.m6070f(context) | ((i3 & 14) == 4);
            Object objM6051Q = k93Var2.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                yq3 yq3Var = new yq3(context);
                yq3Var.f42225c = str;
                er3.m3149a(yq3Var, 300);
                objM6051Q = yq3Var.m12708a();
                k93Var2.m6083l0(objM6051Q);
            }
            br3 br3Var = (br3) objM6051Q;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob5Var, ot7.m8136b(f)), jo7.m5801h(4280558628L), e65.f7205r);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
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
            pr3 pr3VarM3834w = fy5.m3834w();
            lb5 lb5Var = lb5.f19503i;
            lq3.m6935a(pr3VarM3834w, null, ob8.m7970n(lb5Var, 32.0f), f33327b, k93Var2, 3504, 0);
            if (nl8.m7654p0(str)) {
                k93Var2 = k93Var2;
                k93Var2.m6065c0(-2003152682);
                k93Var2.m6090p(false);
            } else {
                k93Var2.m6065c0(-2003273117);
                k93Var2 = k93Var;
                l14.m6457d(br3Var, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var2, 12583344, 0, 8056);
                k93Var2.m6090p(false);
            }
            boolean z4 = z3;
            tt4.m10380f((i3 >> 9) & 14, k93Var2, uz0.f36301a.mo10593a(lb5Var), z4);
            k93Var2.m6090p(true);
            z2 = z4;
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83(str, ob5Var, f, z2, i, i2) { // from class: k40

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f17253i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ob5 f17254j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ float f17255k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ boolean f17256l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ byte f17257m;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.f17257m = i2;
                }

                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(433);
                    t40.m10061d(this.f17253i, this.f17254j, this.f17255k, this.f17256l, (k93) obj, iM4828F, this.f17257m);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m10062e(int i, k93 k93Var) {
        k93Var.m6067d0(-174785068);
        if (k93Var.m6053T(i & 1, i != 0)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(24.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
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
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7970n(lb5Var, 116.0f), ot7.m8136b(24.0f));
            long jM5801h = jo7.m5801h(4280558628L);
            nk3 nk3Var = e65.f7205r;
            qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM5801h, nk3Var), k93Var, 0);
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(f33330e, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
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
            qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 18.0f), ot7.m8136b(8.0f)), jo7.m5801h(4281348144L), nk3Var), k93Var, 0);
            qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 0.6f), 13.0f), ot7.m8136b(8.0f)), jo7.m5801h(4280558628L), nk3Var), k93Var, 0);
            k93Var.m6090p(true);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0938z9(i, (byte) 24);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m10063f(int i, int i2, k93 k93Var, ob5 ob5Var, String str) {
        int i3;
        ob5 ob5Var2;
        k93Var.m6067d0(-130142352);
        int i4 = i | (k93Var.m6070f(str) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
        } else {
            i3 = i4 | (k93Var.m6070f(ob5Var) ? 32 : 16);
        }
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            ob5 ob5Var3 = i5 != 0 ? lb5.f19503i : ob5Var;
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new C0099cm((byte) 26);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b(str, e38.m2744b(ob5Var3, false, (y73) objM6051Q), bc1.f2451e, qu4.m8959o(18), null, p13.f26603o, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, (i3 & 14) | 1597824, 0, 261928);
            ob5Var2 = ob5Var3;
        } else {
            k93Var.m6056W();
            ob5Var2 = ob5Var;
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0680sa(str, ob5Var2, i, i2, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m10064g(j39 j39Var, String str, String str2, boolean z, w73 w73Var, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(2068966263);
        int i2 = i | ((i & 8) == 0 ? k93Var2.m6070f(j39Var) : k93Var2.m6074h(j39Var) ? 4 : 2) | (k93Var2.m6070f(str) ? 32 : 16) | (k93Var2.m6070f(str2) ? 256 : 128) | (k93Var2.m6072g(z) ? 2048 : 1024) | (k93Var2.m6074h(w73Var) ? 16384 : 8192);
        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7531R = ni0.m7531R(ds7.m2498q(ob8.m7962f(lb5Var, 1.0f), false, null, new tr7(0), w73Var, 11), 0.0f, 4.0f, 1);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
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
            m10061d(j39Var.f15655e, ob8.m7970n(lb5Var, 48.0f), 8.0f, z, k93Var2, (i2 & 7168) | 432, 0);
            if4 if4Var = new if4(1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, if4Var);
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
            pw8.m8565b(j39Var.f15653c, null, bc1.f2451e, qu4.m8959o(16), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
            String strM2880a = ec4.m2880a((dl8) tk8.f34229D0.getValue(), new Object[0], k93Var);
            String str3 = j39Var.f15654d;
            if (nl8.m7654p0(str3)) {
                str3 = str2;
            }
            String str4 = null;
            if (nl8.m7654p0(str3)) {
                str3 = null;
            }
            if (str != null && !nl8.m7654p0(str)) {
                str4 = str;
            }
            pw8.m8565b(xb1.m12066q0(r00.m9055G(new String[]{strM2880a, str3, str4}), " • ", null, null, null, 62), null, f33327b, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new h40(j39Var, str, str2, z, w73Var, i);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m10065h(String str, y73 y73Var, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        y73 y73Var2;
        k93 k93Var2;
        k93 k93Var3 = k93Var;
        k93Var3.m6067d0(-1114185485);
        int i2 = i | (k93Var3.m6070f(str) ? 4 : 2) | (k93Var3.m6074h(y73Var) ? 32 : 16) | (k93Var3.m6074h(w73Var) ? 256 : 128) | (k93Var3.m6070f(ob5Var) ? 2048 : 1024);
        if (k93Var3.m6053T(i2 & 1, (i2 & 1171) != 1170)) {
            Object objM6051Q = k93Var3.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = new qz2();
                k93Var3.m6083l0(objM6051Q);
            }
            qz2 qz2Var = (qz2) objM6051Q;
            mt7 mt7VarM8136b = ot7.m8136b(28.0f);
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob5Var, f33328c), mt7VarM8136b), jo7.m5801h(4279308561L), e65.f7205r);
            long j = bc1.f2451e;
            ob5 ob5VarM6292o = kg3.m6292o(ob5VarM11969p, 1.0f, bc1.m1005c(0.075f, j), mt7VarM8136b);
            Object objM6051Q2 = k93Var.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new g40(qz2Var, (byte) 0);
                k93Var2 = k93Var;
                k93Var2.m6083l0(objM6051Q2);
            } else {
                k93Var2 = k93Var;
            }
            ob5 ob5VarM7533T = ni0.m7533T(ds7.m2498q(ob5VarM6292o, false, null, null, (w73) objM6051Q2, 15), 18.0f, 0.0f, 4.0f, 0.0f, 10);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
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
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            pr3 pr3VarM12505A = y95.m12505A();
            lb5 lb5Var = lb5.f19503i;
            k93 k93Var4 = k93Var2;
            lq3.m6935a(pr3VarM12505A, null, ob8.m7970n(lb5Var, 22.0f), f33327b, k93Var4, 3504, 0);
            ob5 ob5VarM6236p = kf2.m6236p(new if4(1.0f, true), qz2Var);
            lx8 lx8Var = new lx8(j, qu4.m8959o(14), null, null, cp4.m1997D(k93Var4), 0L, null, null, 0, 0, 0L, null, 16777180);
            te8 te8Var = new te8(j);
            u74 u74Var = new u74(0, 0, 3, 119);
            boolean z = (i2 & 896) == 256;
            Object objM6051Q3 = k93Var4.m6051Q();
            if (z || objM6051Q3 == c0769up) {
                objM6051Q3 = new C0790v9(w73Var, (byte) 2);
                k93Var4.m6083l0(objM6051Q3);
            }
            int i3 = i2 & 112;
            k93Var3 = k93Var;
            gw0.m4313b(str, y73Var, ob5VarM6236p, false, lx8Var, u74Var, new s74(null, null, (y73) objM6051Q3, 47), true, 0, 0, null, null, null, te8Var, e72.m2831y(-1116876012, new C0793vc(str, (byte) 3), k93Var4), k93Var3, (i2 & 14) | 102236160 | i3, 221184, 15896);
            y73Var2 = y73Var;
            if (str.length() > 0) {
                k93Var3.m6065c0(1829109901);
                boolean z2 = i3 == 32;
                Object objM6051Q4 = k93Var3.m6051Q();
                if (z2 || objM6051Q4 == c0769up) {
                    objM6051Q4 = new C0313id(y73Var2, (byte) 2);
                    k93Var3.m6083l0(objM6051Q4);
                }
                z14.m12806d((w73) objM6051Q4, null, false, null, null, r00.f29652m, k93Var3, 1572864, 62);
                k93Var3.m6090p(false);
            } else {
                k93Var3.m6065c0(1829300055);
                xo4.m12268c(k93Var3, ob8.m7970n(lb5Var, 14.0f));
                k93Var3.m6090p(false);
            }
            k93Var3.m6090p(true);
        } else {
            y73Var2 = y73Var;
            k93Var3.m6056W();
        }
        hj7 hj7VarM6095u = k93Var3.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0348jd(str, y73Var2, w73Var, ob5Var, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m10066i(String str, nb3 nb3Var, w73 w73Var, k93 k93Var, int i) {
        int i2;
        str.getClass();
        w73Var.getClass();
        k93Var.m6067d0(-1004203635);
        if ((i & 6) == 0) {
            i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? k93Var.m6070f(nb3Var) : k93Var.m6074h(nb3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var.m6074h(w73Var) ? 256 : 128;
        }
        if (k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7964h = ob8.m7964h(ni0.m7533T(ni0.m7531R(j15.m5440H(qp4.m8847f(ob8.m7962f(lb5Var, 1.0f))), 24.0f, 0.0f, 2), 0.0f, 18.0f, 0.0f, 0.0f, 13), 46.0f);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7964h);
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
            int i3 = i2;
            mt7 mt7Var = ot7.f26218a;
            mx0 mx0Var = fv7.f10108m;
            uz0 uz0Var = uz0.f36301a;
            ob5 ob5VarM7970n = ob8.m7970n(uz0Var.m10834b(lb5Var, mx0Var), 46.0f);
            bh1 bh1VarM2831y = e72.m2831y(-1044584947, new C0756uc(w73Var, (byte) 4), k93Var);
            int i4 = nb3.f23497d | 196608 | ((i3 >> 3) & 14);
            e72.m2809c(nb3Var, mt7Var, ob5VarM7970n, null, 0L, bh1VarM2831y, k93Var, i4, 24);
            e72.m2809c(nb3Var, ot7.m8136b(28.0f), ob8.m7975s(ob8.m7964h(uz0Var.m10834b(lb5Var, fv7.f10109n), 46.0f), 0.0f, 190.0f, 1), null, 0L, e72.m2831y(1992576452, new C0793vc(str, (byte) 2), k93Var), k93Var, i4, 24);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new C0727tk(str, nb3Var, w73Var, i, (byte) 3);
        }
    }
}
