package p000;

import java.time.ZoneId;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jp9 {

    /* JADX INFO: renamed from: a */
    public static final long f16648a = jo7.m5801h(4279045389L);

    /* JADX INFO: renamed from: b */
    public static final long f16649b = jo7.m5801h(4288321171L);

    /* JADX INFO: renamed from: c */
    public static final long f16650c = jo7.m5801h(4294963929L);

    /* JADX INFO: renamed from: d */
    public static final long f16651d = jo7.m5801h(4290028176L);

    /* JADX INFO: renamed from: e */
    public static final long f16652e = bc1.m1005c(0.09f, bc1.f2451e);

    /* JADX INFO: renamed from: f */
    public static final List f16653f = zl5.m13005E(new pe8(jo7.m5801h(4284039476L), 4477658895650903818L, 1.1f, 0.72f, 0.88f), new pe8(jo7.m5801h(4285947980L), 4561245704508743352L, 0.98f, 0.57f, 0.55f));

    /* JADX INFO: renamed from: a */
    public static final void m5825a(wo9 wo9Var, w73 w73Var, k93 k93Var, int i) {
        k93 k93Var2;
        k93 k93Var3;
        int i2;
        dl8 dl8Var;
        Object obj = wo9Var;
        k93Var.m6067d0(1768773521);
        int i3 = i | ((i & 8) == 0 ? k93Var.m6070f(obj) : k93Var.m6074h(obj) ? 4 : 2) | (k93Var.m6074h(w73Var) ? 32 : 16);
        if (k93Var.m6053T(i3 & 1, (i3 & 19) != 18)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7529P = ni0.m7529P(ds7.m2498q(C0863x8.m11969p(e72.m2814h(ob8.m7962f(ni0.m7533T(lb5Var, 0.0f, 3.0f, 0.0f, 16.0f, 5), 1.0f), ot7.m8136b(24.0f)), jo7.m5801h(4281016862L), e65.f7205r), false, ec4.m2880a((dl8) gj8.f11246U.getValue(), new Object[0], k93Var), new tr7(0), w73Var, 9), 16.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7529P);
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
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            lx0 lx0Var = fv7.f10115t;
            C0853wz c0853wz = r00.f29640a;
            cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var, 48);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, lb5Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            String strM2880a = ec4.m2880a((dl8) gj8.f11263f0.getValue(), new Object[0], k93Var);
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            if4 if4Var = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long jM8959o = qu4.m8959o(13);
            long j = f16649b;
            pw8.m8565b(strM2880a, if4Var, j, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
            lq3.m6935a(a25.m58l(), null, ob8.m7970n(lb5Var, 18.0f), j, k93Var, 3504, 0);
            k93Var.m6090p(true);
            String str = wo9Var.f39085b;
            boolean z2 = wo9Var.f39086c;
            ob5 ob5VarM7533T = ni0.m7533T(lb5Var, 0.0f, 11.0f, 0.0f, 0.0f, 13);
            long j2 = bc1.f2451e;
            pw8.m8565b(str, ob5VarM7533T, j2, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 25008, 48, 259944);
            ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 18.0f, 0.0f, 0.0f, 13);
            cu7 cu7VarM628a2 = au7.m628a(c0853wz, lx0Var, k93Var, 48);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7533T2);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            if (z2) {
                k93Var.m6065c0(-131373505);
                k93Var3 = k93Var;
                lq3.m6935a(jt4.m5861i(), null, ob8.m7970n(ni0.m7533T(lb5Var, 0.0f, 0.0f, 6.0f, 0.0f, 11), 14.0f), f16651d, k93Var3, 3504, 0);
                i2 = 0;
                k93Var3.m6090p(false);
                dl8Var = (dl8) gj8.f11267h0.getValue();
            } else {
                k93Var3 = k93Var;
                i2 = 0;
                k93Var3.m6065c0(222479938);
                k93Var3.m6090p(false);
                dl8Var = (dl8) gj8.f11269i0.getValue();
            }
            String strM2880a2 = ec4.m2880a(dl8Var, new Object[i2], k93Var3);
            if (1.0f <= 0.0d) {
                qy3.m9032a("invalid weight; must be greater than zero");
            }
            pw8.m8565b(strM2880a2, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f16651d, qu4.m8959o(12), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
            long j3 = wo9Var.f39087d;
            List list = dp9.f6499a;
            a04 a04Var = a04.f11k;
            a04 a04VarM13112r = C0958zt.m13112r(j3);
            dz8.Companion.getClass();
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            zoneIdSystemDefault.getClass();
            bs4 bs4VarM5841a = vz4.m11174M(a04VarM13112r, cz8.m2183b(zoneIdSystemDefault)).m5841a();
            int dayOfMonth = bs4VarM5841a.f3198i.getDayOfMonth();
            String strM5641b = jd4.m5641b((mc4) dp9.f6499a.get(bs4VarM5841a.m1316a().ordinal()), new Object[i2]);
            obj = wo9Var;
            pw8.m8565b(dayOfMonth + " " + strM5641b, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2 = k93Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new ce1(obj, w73Var, i, (byte) 10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m5826b(wo9 wo9Var, final long j, final y73 y73Var, k93 k93Var, final int i) {
        wo9 wo9Var2;
        lb5 lb5Var;
        ob5 ob5VarM8834C;
        String str;
        int i2;
        lb5 lb5Var2;
        String strM5641b;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1933702599);
        int i3 = i | ((i & 8) == 0 ? k93Var2.m6070f(wo9Var) : k93Var2.m6074h(wo9Var) ? 4 : 2) | (k93Var2.m6068e(j) ? 32 : 16) | (k93Var2.m6074h(y73Var) ? 256 : 128);
        if (k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
            zo9 zo9Var = wo9Var.f39088e;
            k93Var2.m6065c0(1432648264);
            String strM2880a = zo9Var != null ? zo9Var.f43695b : null;
            if (strM2880a == null) {
                strM2880a = "";
            }
            if (nl8.m7654p0(strM2880a)) {
                strM2880a = zo9Var != null ? zo9Var.f43696c : null;
                if (strM2880a == null) {
                    strM2880a = "";
                }
            }
            if (nl8.m7654p0(strM2880a)) {
                strM2880a = ec4.m2880a((dl8) gj8.f11286r.getValue(), new Object[0], k93Var2);
            }
            k93Var2.m6090p(false);
            boolean zM6070f = k93Var2.m6070f(zo9Var);
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                if (zo9Var != null) {
                    ng0 ng0Var = zo9Var.f43699f;
                    if (ng0Var == null || ((ng0Var.f23776d.f4273a == eh0.f7669j && ng0Var.f23777e.isEmpty()) || !og0.m8009e(ng0Var, zo9Var.f43694a))) {
                        ng0Var = null;
                    }
                    objM6051Q = ng0Var;
                } else {
                    objM6051Q = null;
                }
                k93Var2.m6083l0(objM6051Q);
            }
            ng0 ng0Var2 = (ng0) objM6051Q;
            String str2 = zo9Var != null ? zo9Var.f43697d : null;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = zo9Var != null ? zo9Var.f43694a : null;
            lb5 lb5Var3 = lb5.f19503i;
            if (str3 == null || nl8.m7654p0(str3)) {
                lb5Var = lb5Var3;
                k93Var2.m6065c0(1432656161);
                k93Var2.m6090p(false);
                ob5VarM8834C = lb5Var;
            } else {
                k93Var2.m6065c0(1462695220);
                String strM5641b2 = jd4.m5641b(mc4.f21832p9, strM2880a);
                tr7 tr7Var = new tr7(0);
                boolean zM6070f2 = ((i3 & 896) == 256) | k93Var2.m6070f(str3);
                Object objM6051Q2 = k93Var2.m6051Q();
                if (zM6070f2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new hy3((byte) 8, y73Var, str3);
                    k93Var2.m6083l0(objM6051Q2);
                }
                ob5VarM8834C = qp4.m8834C(lb5Var3, 0.0f, false, strM5641b2, tr7Var, (w73) objM6051Q2, 3);
                lb5Var = lb5Var3;
                k93Var2.m6090p(false);
            }
            ob5 ob5VarMo6714D = ob8.m7970n(lb5Var, 40.0f).mo6714D(ob5VarM8834C);
            C0890xz c0890xz = r00.f29642c;
            kx0 kx0Var = fv7.f10117v;
            xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, lb5Var);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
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
            String str4 = str2;
            String str5 = strM2880a;
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 0.0f, 18.0f, 1);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(15.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var2, 6);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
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
            if (ng0Var2 != null) {
                k93Var2.m6065c0(706820835);
                m15.m7046g(str4, str5, ng0Var2, ob5VarMo6714D, k93Var2, ng0.f23771f << 6);
                str = str5;
                i2 = 0;
                k93Var2.m6090p(false);
            } else {
                str = str5;
                i2 = 0;
                k93Var2.m6065c0(706921523);
                hz0.m4755M(str, str4, ob5VarMo6714D, k93Var2, 0);
                k93Var2.m6090p(false);
            }
            eu7 eu7Var = eu7.f8415a;
            ob5 ob5VarMo2574b = eu7Var.mo2574b(lb5Var, 1.0f, true);
            xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var2, i2);
            String str6 = str;
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarMo2574b);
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
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            lx0 lx0Var = fv7.f10115t;
            C0853wz c0853wz = r00.f29640a;
            cu7 cu7VarM628a2 = au7.m628a(c0853wz, lx0Var, k93Var2, 48);
            int iHashCode4 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l4 = k93Var2.m6082l();
            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l4);
            ml1.m7232t(iHashCode4, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P4);
            ob5 ob5VarM7533T = ni0.m7533T(eu7Var.mo2574b(lb5Var, 1.0f, true), 0.0f, 0.0f, 7.0f, 0.0f, 11);
            cu7 cu7VarM628a3 = au7.m628a(c0853wz, lx0Var, k93Var2, 48);
            int iHashCode5 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l5 = k93Var2.m6082l();
            ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM7533T);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var2, cu7VarM628a3);
            tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l5);
            ml1.m7232t(iHashCode5, k93Var2, qh1Var3, k93Var2);
            tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P5);
            ob5 ob5VarMo6714D2 = eu7Var.mo2574b(lb5Var, 1.0f, false).mo6714D(ob5VarM8834C);
            q03 q03VarM1996C = cp4.m1996C(k93Var2);
            long jM8959o = qu4.m8959o(12);
            long j2 = f16649b;
            lb5 lb5Var4 = lb5Var;
            pw8.m8565b(str6, ob5VarMo6714D2, j2, jM8959o, null, null, q03VarM1996C, 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241512);
            k93 k93Var3 = k93Var;
            if (zo9Var == null || !zo9Var.f43698e) {
                lb5Var2 = lb5Var4;
                k93Var3.m6065c0(372580673);
                k93Var3.m6090p(false);
            } else {
                k93Var3.m6065c0(1813128841);
                lb5Var2 = lb5Var4;
                lq3.m6935a(qp4.m8860s(), ec4.m2880a((dl8) gj8.f11302z.getValue(), new Object[0], k93Var3), ob8.m7970n(ni0.m7533T(lb5Var4, 5.0f, 0.0f, 0.0f, 0.0f, 14), 15.0f), j2, k93Var3, 3456, 0);
                j2 = j2;
                k93Var3 = k93Var3;
                k93Var3.m6090p(false);
            }
            k93Var3.m6090p(true);
            wo9Var2 = wo9Var;
            long j3 = wo9Var2.f39087d;
            List list = dp9.f6499a;
            long j4 = j - j3;
            if (j4 < 0) {
                j4 = 0;
            }
            long j5 = j4 / 60000;
            if (j5 < 1) {
                strM5641b = jd4.m5641b(mc4.f21630c7, new Object[0]);
            } else if (j5 < 60) {
                strM5641b = jd4.m5641b(mc4.f21799n8, Long.valueOf(j5));
            } else {
                strM5641b = j5 < 1440 ? jd4.m5641b(mc4.f21984z6, Long.valueOf(j5 / 60)) : jd4.m5641b(mc4.f21223B4, Long.valueOf(j5 / 1440));
            }
            k93 k93Var4 = k93Var3;
            pw8.m8565b(strM5641b, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 24960, 0, 261994);
            k93Var4.m6090p(true);
            pw8.m8565b(wo9Var2.f39085b, ni0.m7533T(lb5Var2, 0.0f, 6.0f, 0.0f, 0.0f, 13), bc1.f2451e, qu4.m8959o(13), null, null, cp4.m1997D(k93Var4), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var4, 25008, 48, 259944);
            k93Var2 = k93Var4;
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
            fy5.m3815d(null, 0.0f, f16652e, k93Var2, 384, 3);
            k93Var2.m6090p(true);
        } else {
            wo9Var2 = wo9Var;
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            final wo9 wo9Var3 = wo9Var2;
            hj7VarM6095u.f12920d = new m83() { // from class: hp9
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    jp9.m5826b(wo9Var3, j, y73Var, (k93) obj, i15.m4828F(i | 1));
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5827c(ep9 ep9Var, y73 y73Var, k93 k93Var, int i) {
        dc4 dc4Var;
        ef5 ef5Var;
        ef5 ef5Var2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1176216909);
        int i2 = i | (k93Var2.m6066d(ep9Var.ordinal()) ? 4 : 2) | (k93Var2.m6074h(y73Var) ? 32 : 16);
        if (k93Var2.m6053T(i2 & 1, (i2 & 19) != 18)) {
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var2.m6083l0(objM6051Q);
            }
            ef5 ef5Var3 = (ef5) objM6051Q;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 62.0f, 0.0f, 2);
            lx0 lx0Var = fv7.f10115t;
            C0853wz c0853wz = r00.f29640a;
            cu7 cu7VarM628a = au7.m628a(c0853wz, lx0Var, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7966j);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var2 = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var2);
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
            String strM2880a = ec4.m2880a((dl8) gj8.f11249X.getValue(), new Object[0], k93Var2);
            if4 if4Var = new if4(1.0f, true);
            Object objM6051Q2 = k93Var2.m6051Q();
            if (objM6051Q2 == c0769up) {
                objM6051Q2 = new gp9((byte) 2);
                k93Var2.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM2744b = e38.m2744b(if4Var, false, (y73) objM6051Q2);
            long j = bc1.f2451e;
            pw8.m8565b(strM2880a, ob5VarM2744b, j, qu4.m8959o(16), null, p13.f26603o, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261928);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10110o, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, lb5Var);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                dc4Var = dc4Var2;
                k93Var.m6080k(dc4Var);
            } else {
                dc4Var = dc4Var2;
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            mt7 mt7Var = ot7.f26218a;
            ob5 ob5VarM2814h = e72.m2814h(lb5Var, mt7Var);
            tr7 tr7Var = new tr7(0);
            Object objM6051Q3 = k93Var.m6051Q();
            if (objM6051Q3 == c0769up) {
                ef5Var = ef5Var3;
                objM6051Q3 = new in8(ef5Var, (byte) 16);
                k93Var.m6083l0(objM6051Q3);
            } else {
                ef5Var = ef5Var3;
            }
            ef5 ef5Var4 = ef5Var;
            ob5 ob5VarM11969p = C0863x8.m11969p(ni0.m7531R(ob8.m7966j(ds7.m2498q(ob5VarM2814h, false, null, tr7Var, (w73) objM6051Q3, 11), 42.0f, 0.0f, 2), 0.0f, 3.0f, 1), bc1.m1005c(0.06f, j), mt7Var);
            long j2 = f16652e;
            ob5 ob5VarM7531R = ni0.m7531R(kg3.m6292o(ob5VarM11969p, 1.0f, j2, mt7Var), 12.0f, 0.0f, 2);
            cu7 cu7VarM628a2 = au7.m628a(c0853wz, lx0Var, k93Var, 48);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7531R);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a2);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            pw8.m8565b(m5830f(ep9Var, k93Var), null, j, qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            lq3.m6935a(ld0.m6737E(), null, ob8.m7970n(ni0.m7533T(lb5Var, 12.0f, 0.0f, 0.0f, 0.0f, 14), 14.0f), j, k93Var, 3504, 0);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            boolean zBooleanValue = ((Boolean) ef5Var4.getValue()).booleanValue();
            ob5 ob5VarM7975s = ob8.m7975s(lb5Var, 146.0f, 0.0f, 2);
            long jM5801h = jo7.m5801h(4279308561L);
            mt7 mt7VarM8136b = ot7.m8136b(22.0f);
            wy0 wy0VarM764b = b04.m764b(1.0f, j2);
            Object objM6051Q4 = k93Var2.m6051Q();
            if (objM6051Q4 == c0769up) {
                ef5Var2 = ef5Var4;
                objM6051Q4 = new in8(ef5Var2, (byte) 17);
                k93Var2.m6083l0(objM6051Q4);
            } else {
                ef5Var2 = ef5Var4;
            }
            AbstractC0395km.m6331a(zBooleanValue, (w73) objM6051Q4, ob5VarM7975s, 1073741824L, null, null, mt7VarM8136b, jM5801h, 0.0f, wy0VarM764b, e72.m2831y(-1526641278, new e47(ep9Var, y73Var, ef5Var2), k93Var2), k93Var2, 918556080);
            k93Var2.m6090p(true);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new rv8(ep9Var, y73Var, i, (byte) 4);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m5828d(Long l, k93 k93Var, int i) {
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1604806183);
        int i2 = i | (k93Var2.m6070f(l) ? 4 : 2);
        if (k93Var2.m6053T(i2 & 1, (i2 & 3) != 2)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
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
            vv6.m11118d(hr3.m4698b((ae2) ud2.f35458Q.getValue(), k93Var2, 0), null, ob8.m7964h(ob8.m7962f(ob8.m7975s(lb5Var, 0.0f, 172.0f, 1), 1.0f), 94.0f), null, null, 0.0f, null, k93Var, 440, 120);
            String strM2880a = ec4.m2880a((dl8) gj8.f11285q0.getValue(), new Object[0], k93Var);
            ob5 ob5VarM7533T = ni0.m7533T(lb5Var, 0.0f, 27.0f, 0.0f, 0.0f, 13);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new gp9((byte) 3);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM7533T, false, (y73) objM6051Q);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long jM8959o = qu4.m8959o(26);
            p13 p13Var = p13.f26603o;
            long j = f16650c;
            pw8.m8565b(strM2880a, ob5VarM2744b, j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261928);
            String strM2880a2 = ec4.m2880a((dl8) gj8.f11250Y.getValue(), new Object[0], k93Var);
            ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7975s(lb5Var, 0.0f, 310.0f, 1), 0.0f, 16.0f, 0.0f, 0.0f, 13);
            q03 q03VarM1997D2 = cp4.m1997D(k93Var);
            long jM8959o2 = qu4.m8959o(16);
            long jM8959o3 = qu4.m8959o(25);
            ir8 ir8Var = new ir8(3);
            long j2 = f16651d;
            pw8.m8565b(strM2880a2, ob5VarM7533T2, j2, jM8959o2, null, null, q03VarM1997D2, 0L, null, ir8Var, jM8959o3, 0, false, 0, 0, null, null, k93Var, 25008, 48, 258920);
            ob5 ob5VarM7533T3 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 26.0f, 0.0f, 22.0f, 5);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7533T3);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            pw8.m8565b(ec4.m2880a((dl8) gj8.f11287r0.getValue(), new Object[0], k93Var), new if4(1.0f, true), j2, qu4.m8959o(16), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
            pw8.m8565b(l != null ? dp9.m2442a(l.longValue()) : "—", null, j, qu4.m8959o(20), null, p13.f26604p, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261930);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
            fy5.m3815d(null, 0.0f, f16652e, k93Var2, 384, 3);
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new as8(l, i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:115:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:118:0x02de  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:126:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:127:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:130:0x0306  */
    /* JADX WARN: Code duplicated, block: B:131:0x0308  */
    /* JADX WARN: Code duplicated, block: B:136:0x0316  */
    /* JADX WARN: Code duplicated, block: B:140:0x036e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0386  */
    /* JADX INFO: renamed from: e */
    public static final void m5829e(kp9 kp9Var, w73 w73Var, y73 y73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, y73 y73Var2, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        ob5 ob5Var2;
        Object j27Var;
        kp9 kp9Var2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objM6051Q;
        boolean zM6070f;
        Object objM6051Q2;
        boolean zM6070f2;
        Object objM6051Q3;
        w73 w73Var5 = w73Var;
        k93 k93Var2 = k93Var;
        kp9Var.getClass();
        w73Var5.getClass();
        y73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        y73Var2.getClass();
        k93Var2.m6067d0(-256257793);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(kp9Var) : k93Var2.m6074h(kp9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6074h(w73Var5) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6074h(y73Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= k93Var2.m6074h(w73Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6074h(w73Var3) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= k93Var2.m6074h(w73Var4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= k93Var2.m6074h(y73Var2) ? 1048576 : 524288;
        }
        int i3 = i2 | 12582912;
        if (k93Var2.m6053T(i3 & 1, (i3 & 4793491) != 4793490)) {
            yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var2);
            WeakHashMap weakHashMap = nn9.f24117w;
            float fM11163d = z14.m12814m(s05.m9513l(k93Var2).f24123f, k93Var2).m11163d() + 18.0f + 46.0f;
            ef5 ef5VarM4851u = i15.m4851u(w73Var2, k93Var2);
            Object[] objArr = {yi4VarM322a, kp9Var.f18443d, Boolean.valueOf(kp9Var.f18447h), Integer.valueOf(kp9Var.f18440a.size()), Boolean.valueOf(kp9Var.f18445f), Boolean.valueOf(kp9Var.f18446g), kp9Var.f18448i};
            int i4 = i3 & 14;
            boolean zM6070f3 = (i4 == 4 || ((i3 & 8) != 0 && k93Var2.m6074h(kp9Var))) | k93Var2.m6070f(yi4VarM322a) | k93Var2.m6070f(ef5VarM4851u);
            Object objM6051Q4 = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f3 || objM6051Q4 == c0769up) {
                j27Var = new j27(kp9Var, yi4VarM322a, ef5VarM4851u, (nn1) null, (byte) 26);
                k93Var2.m6083l0(j27Var);
            } else {
                j27Var = objM6051Q4;
            }
            ni0.m7562n(objArr, (m83) j27Var, k93Var2);
            Long lM8182j = ov6.m8182j(c04.f3512a);
            Object objM6051Q5 = k93Var2.m6051Q();
            if (objM6051Q5 == c0769up) {
                objM6051Q5 = new C0768uo(2, (nn1) null, (byte) 19);
                k93Var2.m6083l0(objM6051Q5);
            }
            ef5 ef5VarM11208v = vz4.m11208v((m83) objM6051Q5, k93Var2, lM8182j);
            dd3 dd3VarM4473a = hd3.m4473a(k93Var2);
            Object objM6051Q6 = k93Var2.m6051Q();
            if (objM6051Q6 == c0769up) {
                objM6051Q6 = i15.m4847q(null);
                k93Var2.m6083l0(objM6051Q6);
            }
            ef5 ef5Var = (ef5) objM6051Q6;
            boolean zM6070f4 = k93Var2.m6070f(dd3VarM4473a);
            Object objM6051Q7 = k93Var2.m6051Q();
            if (zM6070f4 || objM6051Q7 == c0769up) {
                objM6051Q7 = new nb3(dd3VarM4473a, new in8(ef5Var, (byte) 15));
                k93Var2.m6083l0(objM6051Q7);
            }
            nb3 nb3Var = (nb3) objM6051Q7;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
            nk3 nk3Var = e65.f7205r;
            long j = f16648a;
            ob5 ob5VarM11969p = C0863x8.m11969p(ob5VarM7960d, j, nk3Var);
            mx0 mx0Var = fv7.f10105j;
            s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM11969p);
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
            ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
            Object objM6051Q8 = k93Var2.m6051Q();
            if (objM6051Q8 == c0769up) {
                objM6051Q8 = new h19(ef5Var, (byte) 15);
                k93Var2.m6083l0(objM6051Q8);
            }
            ob5 ob5VarM7846Q = o99.m7846Q(ob5VarM7960d2, (y73) objM6051Q8);
            boolean zM6070f5 = k93Var2.m6070f(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x021d: INVOKE (r2v12 'zM6070f5' boolean) = (r9v0 'k93Var2' k93), (r2v5 java.lang.Object) VIRTUAL call: k93.f(java.lang.Object):boolean A[DECLARE_VAR, MD:(java.lang.Object):boolean (m)] (LINE:542) in method: jp9.e(kp9, w73, y73, w73, w73, w73, y73, ob5, k93, int):void, file: classes.dex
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
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r2v5 java.lang.Object
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 997
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p000.jp9.m5829e(kp9, w73, y73, w73, w73, w73, y73, ob5, k93, int):void");
        }

        /* JADX INFO: renamed from: f */
        public static final String m5830f(ep9 ep9Var, k93 k93Var) {
            return ec4.m2880a(ep9Var == ep9.f8177j ? (dl8) gj8.f11259d0.getValue() : (dl8) gj8.f11261e0.getValue(), new Object[0], k93Var);
        }
    }
