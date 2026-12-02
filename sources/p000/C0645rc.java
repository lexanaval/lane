package p000;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: rc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0645rc implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30274i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f30275j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f30276k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f30277l;

    public /* synthetic */ C0645rc(ob5 ob5Var, jq6 jq6Var, e42 e42Var) {
        this.f30274i = (byte) 28;
        this.f30275j = ob5Var;
        this.f30276k = jq6Var;
        this.f30277l = e42Var;
    }

    /* JADX INFO: renamed from: a */
    private final Object m9230a(Object obj, Object obj2, Object obj3) {
        C0769up c0769up;
        Integer num = (Integer) this.f30276k;
        bz0 bz0Var = (bz0) this.f30275j;
        ef5 ef5Var = (ef5) this.f30277l;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yc1) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            String strM2880a = ec4.m2880a((dl8) tk8.f34289l.getValue(), new Object[0], k93Var);
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            long jM8959o = qu4.m8959o(24);
            lb5 lb5Var = lb5.f19503i;
            pw8.m8565b(strM2880a, ni0.m7533T(lb5Var, 24.0f, 0.0f, 0.0f, 20.0f, 6), 0L, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24624, 0, 261996);
            k93 k93Var2 = k93Var;
            k93Var2.m6065c0(-292622799);
            Iterator it = zl5.m13005E(15, 30, 60).iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                c0769up = ti1.f33974a;
                if (!zHasNext) {
                    break;
                }
                int iIntValue2 = ((Number) it.next()).intValue();
                String strM2880a2 = ec4.m2880a((dl8) gk8.f11367P.getValue(), new Object[]{Integer.valueOf(iIntValue2), (num == null || num.intValue() != iIntValue2) ? "" : "  ✓"}, k93Var2);
                q03 q03VarM1997D2 = cp4.m1997D(k93Var2);
                long jM8959o2 = qu4.m8959o(17);
                ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                boolean z = !bz0Var.m1382b();
                boolean zM6070f = k93Var2.m6070f(bz0Var) | k93Var2.m6070f(ef5Var) | k93Var2.m6066d(iIntValue2);
                Object objM6051Q = k93Var2.m6051Q();
                if (zM6070f || objM6051Q == c0769up) {
                    objM6051Q = new ru0(bz0Var, iIntValue2, ef5Var, (byte) 2);
                    k93Var2.m6083l0(objM6051Q);
                }
                k93 k93Var3 = k93Var2;
                pw8.m8565b(strM2880a2, ni0.m7530Q(qp4.m8834C(ob5VarM7962f, 0.0f, z, null, null, (w73) objM6051Q, 13), 24.0f, 18.0f), 0L, jM8959o2, null, null, q03VarM1997D2, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24576, 0, 261996);
                k93Var2 = k93Var3;
            }
            k93Var2.m6090p(false);
            if (num != null) {
                k93Var2.m6065c0(-480951567);
                String strM2880a3 = ec4.m2880a((dl8) gj8.f11260e.getValue(), new Object[0], k93Var2);
                q03 q03VarM1997D3 = cp4.m1997D(k93Var2);
                long jM8959o3 = qu4.m8959o(17);
                ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
                boolean z2 = !bz0Var.m1382b();
                boolean zM6070f2 = k93Var2.m6070f(bz0Var) | k93Var2.m6070f(ef5Var);
                Object objM6051Q2 = k93Var2.m6051Q();
                if (zM6070f2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new u53(bz0Var, ef5Var, (byte) 0);
                    k93Var2.m6083l0(objM6051Q2);
                }
                k93 k93Var4 = k93Var2;
                pw8.m8565b(strM2880a3, ni0.m7530Q(qp4.m8834C(ob5VarM7962f2, 0.0f, z2, null, null, (w73) objM6051Q2, 13), 24.0f, 18.0f), 0L, jM8959o3, null, null, q03VarM1997D3, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 24576, 0, 261996);
                k93Var4.m6090p(false);
            } else {
                k93Var2.m6065c0(-480663267);
                k93Var2.m6090p(false);
            }
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: e */
    private final Object m9231e(Object obj, Object obj2, Object obj3) {
        za3 za3Var = (za3) this.f30276k;
        w73 w73Var = (w73) this.f30275j;
        w73 w73Var2 = (w73) this.f30277l;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yc1) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            xa3.m12002b(za3Var, w73Var, w73Var2, null, k93Var, 8);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: h */
    private final Object m9232h(Object obj, Object obj2, Object obj3) {
        hj3 hj3Var = (hj3) this.f30276k;
        f98 f98Var = (f98) this.f30275j;
        w73 w73Var = (w73) this.f30277l;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((pg4) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 26.0f, 24.0f, 18.0f, 0.0f, 8);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7533T);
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
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
            String strM2880a = ec4.m2880a((dl8) bk8.f2885r.getValue(), new Object[0], k93Var);
            long j = bc1.f2451e;
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            p13 p13Var = p13.f26603o;
            long jM8959o = qu4.m8959o(25);
            if4 if4Var = new if4(1.0f, true);
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new va3((byte) 21);
                k93Var.m6083l0(objM6051Q);
            }
            pw8.m8565b(strM2880a, e38.m2744b(if4Var, false, (y73) objM6051Q), j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261928);
            if (hj3Var.f12901h) {
                k93Var.m6065c0(-488741450);
                lh3.m6817b(56, k93Var, ob8.m7970n(lb5Var, 48.0f), f98Var);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(-488738847);
                z14.m12806d(w73Var, null, false, null, null, l14.f18916l, k93Var, 1572864, 62);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: i */
    private final Object m9233i(Object obj, Object obj2, Object obj3) {
        Integer num = (Integer) this.f30276k;
        w73 w73Var = (w73) this.f30275j;
        C0765ul c0765ul = (C0765ul) this.f30277l;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((pg4) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5.f19503i, 1.0f), 26.0f, 0.0f, 2);
            if (num != null) {
                k93Var.m6065c0(1144142121);
                kg2.m6265b(num.intValue(), w73Var, c0765ul, ob5VarM7531R, k93Var, 3072);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1144276258);
                kg2.m6264a(w73Var, ob5VarM7531R, c0765ul, k93Var, 48);
                k93Var.m6090p(false);
            }
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: j */
    private final Object m9234j(Object obj, Object obj2, Object obj3) {
        String str = (String) this.f30276k;
        w73 w73Var = (w73) this.f30275j;
        pv3 pv3Var = (pv3) this.f30277l;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((pg4) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            pw8.m8565b(str, null, jo7.m5801h(4294091426L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
            o99.m7873s(w73Var, null, !pv3Var.f27938t, null, null, null, yb4.f41627c, k93Var, 805306368, 506);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: k */
    private final Object m9235k(Object obj, Object obj2, Object obj3) {
        String str = (String) this.f30276k;
        w73 w73Var = (w73) this.f30275j;
        z24 z24Var = (z24) this.f30277l;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((pg4) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            if (z24Var.f42754o) {
                w73Var = null;
            }
            tb1.m10135c(str, w73Var, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: n */
    private final Object m9236n(Object obj, Object obj2, Object obj3) {
        xi5 xi5Var = (xi5) this.f30276k;
        ef5 ef5Var = (ef5) this.f30277l;
        ef5 ef5Var2 = (ef5) this.f30275j;
        j39 j39Var = (j39) obj;
        Long l = (Long) obj2;
        w73 w73Var = (w73) obj3;
        j39Var.getClass();
        w73Var.getClass();
        String str = j39Var.f15651a;
        String str2 = j39Var.f15652b;
        str.getClass();
        ef5Var.setValue(null);
        bi5 bi5VarM5113f = xi5Var.f40371b.m5113f();
        ef5Var2.setValue(new r19(str, null, false, l, str2, w73Var, bi5VarM5113f != null ? bi5VarM5113f.f2695n : null));
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: q */
    private final Object m9237q(Object obj, Object obj2, Object obj3) {
        ef5 ef5Var = (ef5) this.f30277l;
        it5 it5Var = (it5) this.f30276k;
        ef5 ef5Var2 = (ef5) this.f30275j;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((InterfaceC0883xs) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            int iIntValue2 = ((Number) ef5Var.getValue()).intValue();
            boolean z = ((gt5) ef5Var2.getValue()) instanceof ft5;
            boolean zM6070f = k93Var.m6070f(ef5Var) | k93Var.m6074h(it5Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new qh5(it5Var, ef5Var, (byte) 9);
                k93Var.m6083l0(objM6051Q);
            }
            y95.m12527e(null, iIntValue2, z, (w73) objM6051Q, k93Var, 384);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: r */
    private final Object m9238r(Object obj, Object obj2, Object obj3) {
        hd6 hd6Var = (hd6) this.f30276k;
        w73 w73Var = (w73) this.f30275j;
        w73 w73Var2 = (w73) this.f30277l;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yc1) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            gd6.m4043e(hd6Var, w73Var, w73Var2, null, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: t */
    private final Object m9239t(Object obj, Object obj2, Object obj3) {
        String strM5641b;
        k93 k93Var;
        boolean z;
        float f;
        bl6 bl6Var = (bl6) this.f30276k;
        w73 w73Var = (w73) this.f30275j;
        w73 w73Var2 = (w73) this.f30277l;
        k93 k93Var2 = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yc1) obj).getClass();
        if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7530Q = ni0.m7530Q(j15.m5470z(ob8.m7962f(lb5Var, 1.0f)), 24.0f, 24.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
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
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(lb5Var, 36.0f, 4.0f), ot7.m8136b(2.0f));
            long j = bc1.f2451e;
            qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.5f, j), e65.f7205r), k93Var2, 0);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 28.0f));
            boolean z3 = bl6Var.f2917a;
            uk5 uk5Var = bl6Var.f2919c;
            if (z3) {
                k93Var2.m6065c0(296285338);
                f = 18.0f;
                la7.m6675a(ob8.m7970n(lb5Var, 24.0f), j, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 18.0f));
                pw8.m8565b(ec4.m2880a((dl8) kk8.f18138G.getValue(), new Object[0], k93Var2), null, j, qu4.m8959o(18), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24960, 0, 261994);
                k93Var = k93Var2;
                k93Var.m6090p(false);
                z = true;
            } else {
                k93Var2.m6065c0(296608885);
                boolean zM12812k = z14.m12812k(uk5Var, qk5.f28926i);
                sk5 sk5Var = sk5.f32500i;
                if (zM12812k) {
                    strM5641b = jd4.m5641b(mc4.f21302G8, new Object[0]);
                } else if (z14.m12812k(uk5Var, sk5Var)) {
                    strM5641b = jd4.m5641b(mc4.f21944wb, new Object[0]);
                } else if (uk5Var instanceof pk5) {
                    mc4 mc4VarM1356x = bv4.m1356x(uk5Var);
                    if (mc4VarM1356x == null) {
                        mc4VarM1356x = mc4.f21611b3;
                    }
                    strM5641b = jd4.m5641b(mc4VarM1356x, new Object[0]);
                } else {
                    strM5641b = jd4.m5641b(mc4.f21611b3, new Object[0]);
                }
                q03 q03VarM1997D = cp4.m1997D(k93Var2);
                long jM8959o = qu4.m8959o(17);
                long jM8959o2 = qu4.m8959o(25);
                Object objM6051Q = k93Var2.m6051Q();
                if (objM6051Q == ti1.f33974a) {
                    objM6051Q = new lk6((byte) 1);
                    k93Var2.m6083l0(objM6051Q);
                }
                pw8.m8565b(strM5641b, e38.m2744b(lb5Var, false, (y73) objM6051Q), j, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259944);
                k93Var = k93Var2;
                ob5 ob5VarM8180h = ov6.m8180h(lb5Var, 24.0f, k93Var, lb5Var, 1.0f);
                cu7 cu7VarM628a = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var, 6);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM8180h);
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
                String strM2880a = ec4.m2880a((dl8) oj8.f25645c0.getValue(), new Object[0], k93Var);
                if (1.0f <= 0.0d) {
                    qy3.m9032a("invalid weight; must be greater than zero");
                }
                qu4.m8945a(strM2880a, w73Var, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), k93Var, 0);
                if (uk5Var == null || z14.m12812k(uk5Var, sk5Var) || bv4.m1356x(uk5Var) != null) {
                    z = true;
                    k93Var.m6065c0(-440271658);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(-440399471);
                    String strM2880a2 = ec4.m2880a((dl8) oj8.f25681u0.getValue(), new Object[0], k93Var);
                    if (1.0f <= 0.0d) {
                        qy3.m9032a("invalid weight; must be greater than zero");
                    }
                    z = true;
                    qu4.m8945a(strM2880a2, w73Var2, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), k93Var, 0);
                    k93Var.m6090p(false);
                }
                k93Var.m6090p(z);
                k93Var.m6090p(false);
                f = 18.0f;
            }
            wv8.m11689h(lb5Var, f, k93Var, z);
        } else {
            k93Var2.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: u */
    private final Object m9240u(Object obj, Object obj2, Object obj3) {
        Boolean bool = (Boolean) this.f30276k;
        fm6 fm6Var = (fm6) this.f30275j;
        y73 y73Var = (y73) this.f30277l;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((pg4) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            sd5.m9728a(bool.booleanValue(), (fm6Var.f9605e || fm6Var.m3583d() == null || fm6Var.f9606f) ? false : true, fm6Var.f9606f, y73Var, ni0.m7533T(lb5.f19503i, 0.0f, 24.0f, 0.0f, 0.0f, 13), k93Var, 24576);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: v */
    private final Object m9241v(Object obj, Object obj2, Object obj3) {
        String str = (String) this.f30276k;
        w73 w73Var = (w73) this.f30275j;
        fm6 fm6Var = (fm6) this.f30277l;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((pg4) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            if (fm6Var.f9610j) {
                w73Var = null;
            }
            tb1.m10135c(str, w73Var, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: w */
    private final Object m9242w(Object obj, Object obj2, Object obj3) {
        jk4 jk4Var = (jk4) this.f30276k;
        br3 br3Var = (br3) this.f30275j;
        y73 y73Var = (y73) this.f30277l;
        wz0 wz0Var = (wz0) obj;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        wz0Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= k93Var.m6070f(wz0Var) ? 4 : 2;
        }
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
            float f = ((gb2) nv4.m7749h(new gb2(wz0Var.m11729d() * 0.72f), new gb2(280.0f))).f10801i;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, f), ot7.m8136b(24.0f)), jo7.m5801h(4279769112L), e65.f7205r);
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
            lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var, 48.0f), hq6.f13222b, k93Var, 3504, 0);
            if (nl8.m7654p0(jk4Var.f16352b)) {
                k93Var.m6065c0(359311103);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(359117384);
                ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                boolean zM6070f = k93Var.m6070f(y73Var);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == ti1.f33974a) {
                    objM6051Q = new C0534od(y73Var, (byte) 11);
                    k93Var.m6083l0(objM6051Q);
                }
                l14.m6457d(br3Var, null, ob5VarM7960d, (y73) objM6051Q, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, 12583344, 0, 8040);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: x */
    private final Object m9243x(Object obj, Object obj2, Object obj3) {
        fs6 fs6Var = (fs6) this.f30276k;
        w73 w73Var = (w73) this.f30277l;
        ob5 ob5Var = (ob5) this.f30275j;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((pg4) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            String strM2880a = fs6Var.f9937o;
            if (strM2880a == null) {
                k93Var.m6065c0(1028394345);
                strM2880a = ec4.m2880a((dl8) tj8.f34141j.getValue(), new Object[0], k93Var);
            } else {
                k93Var.m6065c0(1028393663);
            }
            k93Var.m6090p(false);
            hq6.m4677i(strM2880a, w73Var, ob5Var, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: y */
    private final Object m9244y(Object obj, Object obj2, Object obj3) {
        ob5 ob5Var = (ob5) this.f30275j;
        jq6 jq6Var = (jq6) this.f30276k;
        e42 e42Var = (e42) this.f30277l;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((pg4) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zM6070f = k93Var.m6070f(jq6Var) | k93Var.m6070f(e42Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new ap6(jq6Var, e42Var, (byte) 2);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM6216A = kf2.m6216A(mr9.m7311u(ob5Var, (y73) objM6051Q), null, k93Var, 0, 1);
            xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(18.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM6216A);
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
            k93Var.m6065c0(-501984194);
            for (int i = 0; i < 2; i++) {
                hq6.m4667C(0, k93Var);
            }
            k93Var.m6090p(false);
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v4 */
    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        ?? r12;
        boolean z;
        boolean z2;
        byte b = this.f30274i;
        lb5 lb5Var = lb5.f19503i;
        w73 w73Var = te4.f33812a0;
        Object obj4 = ti1.f33974a;
        Object obj5 = this.f30275j;
        dc9 dc9Var = dc9.f5870a;
        int i = 3;
        Object obj6 = this.f30277l;
        Object obj7 = this.f30276k;
        switch (b) {
            case 0:
                C0421lb c0421lb = (C0421lb) obj7;
                ob5 ob5Var = (ob5) obj5;
                ef5 ef5Var = (ef5) obj6;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    bc1 bc1Var = (bc1) ef5Var.getValue();
                    jo7.m5794a(c0421lb, bc1Var != null ? bc1Var.f2457a : jo7.m5801h(4293252026L), ob5Var, k93Var, 0);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                C0943ze c0943ze = (C0943ze) obj7;
                w73 w73Var2 = (w73) obj6;
                ob5 ob5Var2 = (ob5) obj5;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    String strM2880a = c0943ze.f43211i;
                    if (strM2880a == null) {
                        k93Var2.m6065c0(-1046147916);
                        r12 = 0;
                        strM2880a = ec4.m2880a((dl8) tj8.f34135g.getValue(), new Object[0], k93Var2);
                    } else {
                        r12 = 0;
                        k93Var2.m6065c0(-1046148598);
                    }
                    k93Var2.m6090p(r12);
                    AbstractC0498ne.m7478h(strM2880a, w73Var2, ob5Var2, k93Var2, r12);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                ef5 ef5Var2 = (ef5) obj6;
                kz2 kz2Var = (kz2) obj7;
                ob5 ob5Var3 = (ob5) obj5;
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    String str = (String) ef5Var2.getValue();
                    boolean zM6070f = k93Var3.m6070f(ef5Var2);
                    Object objM6051Q = k93Var3.m6051Q();
                    if (zM6070f || objM6051Q == obj4) {
                        objM6051Q = new C0864x9(ef5Var2, (byte) 2);
                        k93Var3.m6083l0(objM6051Q);
                    }
                    y73 y73Var = (y73) objM6051Q;
                    boolean zM6074h = k93Var3.m6074h(kz2Var);
                    Object objM6051Q2 = k93Var3.m6051Q();
                    if (zM6074h || objM6051Q2 == obj4) {
                        objM6051Q2 = new C0014ad(kz2Var, (byte) 0);
                        k93Var3.m6083l0(objM6051Q2);
                    }
                    AbstractC0498ne.m7487q(str, y73Var, (w73) objM6051Q2, ob5Var3, k93Var3, 0);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 3:
                za4 za4Var = (za4) obj7;
                br3 br3Var = (br3) obj5;
                y73 y73Var2 = (y73) obj6;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var4 = (k93) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= k93Var4.m6070f(wz0Var) ? 4 : 2;
                }
                if (k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, ((gb2) nv4.m7749h(new gb2(wz0Var.m11729d() * 0.72f), new gb2(280.0f))).f10801i), ot7.m8136b(24.0f)), jo7.m5801h(4279769112L), e65.f7205r);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l = k93Var4.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM11969p);
                    ni1.f23866d.getClass();
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(w73Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var4, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var4, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var4, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var4);
                    tt4.m10372G(fv7.f10073D, k93Var4, ob5VarM11941P);
                    lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var, 48.0f), AbstractC0498ne.f23708b, k93Var4, 3504, 0);
                    if (nl8.m7654p0(za4Var.f43076e)) {
                        k93Var4.m6065c0(711465035);
                        k93Var4.m6090p(false);
                    } else {
                        k93Var4.m6065c0(711271316);
                        ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                        boolean zM6070f2 = k93Var4.m6070f(y73Var2);
                        Object objM6051Q3 = k93Var4.m6051Q();
                        if (zM6070f2 || objM6051Q3 == obj4) {
                            objM6051Q3 = new C0534od(y73Var2, (byte) 0);
                            k93Var4.m6083l0(objM6051Q3);
                        }
                        l14.m6457d(br3Var, null, ob5VarM7960d, (y73) objM6051Q3, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var4, 12583344, 0, 8040);
                        k93Var4.m6090p(false);
                    }
                    k93Var4.m6090p(true);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 4:
                qh1 qh1Var = fv7.f10073D;
                qh1 qh1Var2 = fv7.f10076G;
                qh1 qh1Var3 = fv7.f10074E;
                qh1 qh1Var4 = fv7.f10075F;
                r30 r30Var = (r30) obj7;
                bz0 bz0Var = (bz0) obj5;
                y73 y73Var3 = (y73) obj6;
                k93 k93Var5 = (k93) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    ob5 ob5VarM7531R = ni0.m7531R(j15.m5470z(ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var5), false, 14)), 24.0f, 0.0f, 2);
                    C0890xz c0890xz = r00.f29642c;
                    kx0 kx0Var = fv7.f10117v;
                    xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var5, 0);
                    r30 r30Var2 = r30Var;
                    int iHashCode2 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l2 = k93Var5.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    y73 y73Var4 = y73Var3;
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(w73Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var5, xc1VarM11457a);
                    tt4.m10372G(qh1Var3, k93Var5, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var5, qh1Var2, k93Var5);
                    tt4.m10372G(qh1Var, k93Var5, ob5VarM11941P2);
                    ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 20.0f, 0.0f, 34.0f, 5);
                    s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode3 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l3 = k93Var5.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var5, ob5VarM7533T);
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
                    ob5 ob5VarM7971o = ob8.m7971o(lb5Var, 36.0f, 4.0f);
                    long j = bc1.f2451e;
                    qz0.m9034a(C0863x8.m11969p(ob5VarM7971o, bc1.m1005c(0.5f, j), ot7.f26218a), k93Var5, 0);
                    k93Var5.m6090p(true);
                    String strM2880a2 = ec4.m2880a((dl8) tk8.f34234G.getValue(), new Object[0], k93Var5);
                    Object objM6051Q4 = k93Var5.m6051Q();
                    if (objM6051Q4 == obj4) {
                        objM6051Q4 = new C0099cm((byte) 18);
                        k93Var5.m6083l0(objM6051Q4);
                    }
                    pw8.m8565b(strM2880a2, e38.m2744b(lb5Var, false, (y73) objM6051Q4), j, qu4.m8959o(22), null, p13.f26603o, cp4.m1997D(k93Var5), 0L, null, null, qu4.m8959o(28), 0, false, 0, 0, null, null, k93Var5, 1597824, 48, 259880);
                    xo4.m12268c(k93Var5, ob8.m7964h(lb5Var, 16.0f));
                    ob5 ob5VarM4228G = gp4.m4228G(ob8.m7962f(lb5Var, 1.0f));
                    xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var5, 0);
                    int iHashCode4 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l4 = k93Var5.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var5, ob5VarM4228G);
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(w73Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var5, xc1VarM11457a2);
                    tt4.m10372G(qh1Var3, k93Var5, n16VarM6082l4);
                    qh1 qh1Var5 = qh1Var2;
                    ml1.m7232t(iHashCode4, k93Var5, qh1Var5, k93Var5);
                    tt4.m10372G(qh1Var, k93Var5, ob5VarM11941P4);
                    k93Var5.m6065c0(-1024698828);
                    Iterator it = r30.f29870l.iterator();
                    while (it.hasNext()) {
                        r30 r30Var3 = (r30) it.next();
                        r30 r30Var4 = r30Var2;
                        boolean z3 = r30Var4 == r30Var3;
                        ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 52.0f, 0.0f, 2);
                        boolean z4 = !bz0Var.m1382b();
                        tr7 tr7Var = new tr7(i);
                        y73 y73Var5 = y73Var4;
                        boolean zM6070f3 = k93Var5.m6070f(bz0Var) | k93Var5.m6070f(y73Var5) | k93Var5.m6066d(r30Var3.ordinal());
                        Object objM6051Q5 = k93Var5.m6051Q();
                        if (zM6070f3 || objM6051Q5 == obj4) {
                            objM6051Q5 = new C0053bc(bz0Var, y73Var5, r30Var3, (byte) 5);
                            k93Var5.m6083l0(objM6051Q5);
                        }
                        ob5 ob5VarM4742C0 = hz0.m4742C0(ob5VarM7966j, z3, z4, tr7Var, (w73) objM6051Q5, 8);
                        boolean z5 = z3;
                        Iterator it2 = it;
                        ob5 ob5VarM7531R2 = ni0.m7531R(ob5VarM4742C0, 0.0f, 12.0f, 1);
                        cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var5, 48);
                        qh1 qh1Var6 = qh1Var5;
                        int iHashCode5 = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l5 = k93Var5.m6082l();
                        ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var5, ob5VarM7531R2);
                        ni1.f23866d.getClass();
                        k93Var5.m6071f0();
                        if (k93Var5.f17469S) {
                            k93Var5.m6080k(w73Var);
                        } else {
                            k93Var5.m6089o0();
                        }
                        tt4.m10372G(qh1Var4, k93Var5, cu7VarM628a);
                        tt4.m10372G(qh1Var3, k93Var5, n16VarM6082l5);
                        qh1Var5 = qh1Var6;
                        ml1.m7232t(iHashCode5, k93Var5, qh1Var5, k93Var5);
                        tt4.m10372G(qh1Var, k93Var5, ob5VarM11941P5);
                        pw8.m8565b(ec4.m2880a(r30Var3.f29871i, new Object[0], k93Var5), new if4(1.0f, true), z5 ? bc1.f2451e : w20.f37983c, qu4.m8959o(16), null, z5 ? p13.f26604p : p13.f26602n, cp4.m1997D(k93Var5), 0L, null, null, qu4.m8959o(24), 0, false, 0, 0, null, null, k93Var5, 24576, 48, 259880);
                        if (z5) {
                            k93Var5.m6065c0(28410406);
                            lq3.m6935a(hz0.m4781o0(), null, ob8.m7970n(lb5Var, 24.0f), bc1.f2451e, k93Var5, 3504, 0);
                            k93Var5.m6090p(false);
                        } else {
                            k93Var5.m6065c0(28533414);
                            k93Var5.m6090p(false);
                        }
                        k93Var5.m6090p(true);
                        it = it2;
                        y73Var4 = y73Var5;
                        r30Var2 = r30Var4;
                        i = 3;
                    }
                    xo4.m12268c(k93Var5, ov6.m8179g(k93Var5, false, true, lb5Var, 8.0f));
                    k93Var5.m6090p(true);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                e10 e10Var = (e10) obj7;
                m83 m83Var = (m83) obj5;
                ef5 ef5Var3 = (ef5) obj6;
                k93 k93Var6 = (k93) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var6.m6053T(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    xc1 xc1VarM11457a3 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var6, 0);
                    int iHashCode6 = Long.hashCode(k93Var6.f17470T);
                    n16 n16VarM6082l6 = k93Var6.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var6, lb5Var);
                    ni1.f23866d.getClass();
                    k93Var6.m6071f0();
                    if (k93Var6.f17469S) {
                        k93Var6.m6080k(w73Var);
                    } else {
                        k93Var6.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var6, xc1VarM11457a3);
                    tt4.m10372G(fv7.f10074E, k93Var6, n16VarM6082l6);
                    tt4.m10372G(fv7.f10076G, k93Var6, Integer.valueOf(iHashCode6));
                    tt4.m10369D(k93Var6);
                    tt4.m10372G(fv7.f10073D, k93Var6, ob5VarM11941P6);
                    pw8.m8565b(e10Var.f7005e, null, bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var6), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var6, 384, 0, 262010);
                    boolean zM6070f4 = k93Var6.m6070f(m83Var) | k93Var6.m6070f(ef5Var3);
                    Object objM6051Q6 = k93Var6.m6051Q();
                    if (zM6070f4 || objM6051Q6 == obj4) {
                        objM6051Q6 = new i40(m83Var, ef5Var3, (byte) 0);
                        k93Var6.m6083l0(objM6051Q6);
                    }
                    o99.m7873s((w73) objM6051Q6, null, false, null, null, null, r00.f29647h, k93Var6, 805306368, 510);
                    k93Var6.m6090p(true);
                } else {
                    k93Var6.m6056W();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                wa4 wa4Var = (wa4) obj7;
                kz2 kz2Var2 = (kz2) obj5;
                y73 y73Var6 = (y73) obj6;
                k93 k93Var7 = (k93) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var7.m6053T(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    boolean zM6074h2 = k93Var7.m6074h(kz2Var2) | k93Var7.m6070f(y73Var6) | k93Var7.m6074h(wa4Var);
                    Object objM6051Q7 = k93Var7.m6051Q();
                    if (zM6074h2 || objM6051Q7 == obj4) {
                        objM6051Q7 = new C0053bc(kz2Var2, y73Var6, wa4Var, (byte) 6);
                        k93Var7.m6083l0(objM6051Q7);
                    }
                    va4 va4Var = wa4.Companion;
                    t40.m10060c(wa4Var, true, (w73) objM6051Q7, k93Var7, 48, 0);
                } else {
                    k93Var7.m6056W();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str2 = (String) obj7;
                y73 y73Var7 = (y73) obj5;
                String str3 = (String) obj6;
                m83 m83Var2 = (m83) obj;
                k93 k93Var8 = (k93) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                m83Var2.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= k93Var8.m6074h(m83Var2) ? 4 : 2;
                }
                if (k93Var8.m6053T(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 18.0f, 0.0f, 4.0f, 0.0f, 10);
                    cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var8, 48);
                    int iHashCode7 = Long.hashCode(k93Var8.f17470T);
                    n16 n16VarM6082l7 = k93Var8.m6082l();
                    ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var8, ob5VarM7533T2);
                    ni1.f23866d.getClass();
                    k93Var8.m6071f0();
                    if (k93Var8.f17469S) {
                        k93Var8.m6080k(w73Var);
                    } else {
                        k93Var8.m6089o0();
                    }
                    qh1 qh1Var7 = fv7.f10075F;
                    tt4.m10372G(qh1Var7, k93Var8, cu7VarM628a2);
                    qh1 qh1Var8 = fv7.f10074E;
                    tt4.m10372G(qh1Var8, k93Var8, n16VarM6082l7);
                    Integer numValueOf = Integer.valueOf(iHashCode7);
                    qh1 qh1Var9 = fv7.f10076G;
                    tt4.m10372G(qh1Var9, k93Var8, numValueOf);
                    tt4.m10369D(k93Var8);
                    qh1 qh1Var10 = fv7.f10073D;
                    tt4.m10372G(qh1Var10, k93Var8, ob5VarM11941P7);
                    pr3 pr3VarM12505A = y95.m12505A();
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 22.0f);
                    long j2 = xr0.f40799b;
                    lq3.m6935a(pr3VarM12505A, null, ob5VarM7970n, j2, k93Var8, 3504, 0);
                    ob5 ob5VarM7531R3 = ni0.m7531R(tc5.m10165h(lb5Var, 12.0f, k93Var8, 1.0f, true), 0.0f, 12.0f, 1);
                    s15 s15VarM9036c3 = qz0.m9036c(fv7.f10108m, false);
                    int iHashCode8 = Long.hashCode(k93Var8.f17470T);
                    n16 n16VarM6082l8 = k93Var8.m6082l();
                    ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var8, ob5VarM7531R3);
                    k93Var8.m6071f0();
                    if (k93Var8.f17469S) {
                        k93Var8.m6080k(w73Var);
                    } else {
                        k93Var8.m6089o0();
                    }
                    tt4.m10372G(qh1Var7, k93Var8, s15VarM9036c3);
                    tt4.m10372G(qh1Var8, k93Var8, n16VarM6082l8);
                    ml1.m7232t(iHashCode8, k93Var8, qh1Var9, k93Var8);
                    tt4.m10372G(qh1Var10, k93Var8, ob5VarM11941P8);
                    if (str2.length() == 0) {
                        k93Var8.m6065c0(-1490455714);
                        pw8.m8565b(str3, null, j2, qu4.m8959o(14), null, null, cp4.m1997D(k93Var8), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var8, 24960, 0, 261994);
                        z = false;
                    } else {
                        z = false;
                        k93Var8.m6065c0(-1490378834);
                    }
                    k93Var8.m6090p(z);
                    m83Var2.mo5o(k93Var8, Integer.valueOf(iIntValue8 & 14));
                    k93Var8.m6090p(true);
                    if (str2.length() > 0) {
                        k93Var8.m6065c0(-1268704152);
                        boolean zM6070f5 = k93Var8.m6070f(y73Var7);
                        Object objM6051Q8 = k93Var8.m6051Q();
                        if (zM6070f5 || objM6051Q8 == obj4) {
                            objM6051Q8 = new C0313id(y73Var7, (byte) 11);
                            k93Var8.m6083l0(objM6051Q8);
                        }
                        z14.m12806d((w73) objM6051Q8, null, false, null, null, zl5.f43542c, k93Var8, 1572864, 62);
                        k93Var8.m6090p(false);
                    } else {
                        k93Var8.m6065c0(-674925080);
                        k93Var8.m6090p(false);
                    }
                    k93Var8.m6090p(true);
                } else {
                    k93Var8.m6056W();
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                f28 f28Var = (f28) obj6;
                if (obj7 != h11.f12028l) {
                    f95.m3338f(null, obj7, f28Var.f8759i);
                }
                return dc9Var;
            case 9:
                za2 za2Var = (za2) obj7;
                w73 w73Var3 = (w73) obj5;
                w73 w73Var4 = (w73) obj6;
                k93 k93Var9 = (k93) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var9.m6053T(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    wa2.m11442a(za2Var, w73Var3, w73Var4, null, k93Var9, 0);
                } else {
                    k93Var9.m6056W();
                }
                return dc9Var;
            case 10:
                C0765ul c0765ul = (C0765ul) obj7;
                if2 if2Var = (if2) obj5;
                Long l = (Long) obj6;
                wz0 wz0Var2 = (wz0) obj;
                k93 k93Var10 = (k93) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                wz0Var2.getClass();
                if ((iIntValue10 & 6) == 0) {
                    iIntValue10 |= k93Var10.m6070f(wz0Var2) ? 4 : 2;
                }
                if (k93Var10.m6053T(iIntValue10 & 1, (iIntValue10 & 19) != 18)) {
                    float fM11729d = wz0Var2.m11729d();
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarMo10593a = wz0Var2.mo10593a(lb5Var2);
                    s15 s15VarM9036c4 = qz0.m9036c(fv7.f10110o, false);
                    int iHashCode9 = Long.hashCode(k93Var10.f17470T);
                    n16 n16VarM6082l9 = k93Var10.m6082l();
                    ob5 ob5VarM11941P9 = C0863x8.m11941P(k93Var10, ob5VarMo10593a);
                    ni1.f23866d.getClass();
                    k93Var10.m6071f0();
                    if (k93Var10.f17469S) {
                        k93Var10.m6080k(w73Var);
                    } else {
                        k93Var10.m6089o0();
                    }
                    qh1 qh1Var11 = fv7.f10075F;
                    tt4.m10372G(qh1Var11, k93Var10, s15VarM9036c4);
                    qh1 qh1Var12 = fv7.f10074E;
                    tt4.m10372G(qh1Var12, k93Var10, n16VarM6082l9);
                    Integer numValueOf2 = Integer.valueOf(iHashCode9);
                    qh1 qh1Var13 = fv7.f10076G;
                    tt4.m10372G(qh1Var13, k93Var10, numValueOf2);
                    tt4.m10369D(k93Var10);
                    qh1 qh1Var14 = fv7.f10073D;
                    tt4.m10372G(qh1Var14, k93Var10, ob5VarM11941P9);
                    gk2.m4123d(c0765ul, true, e72.m2814h(ob8.m7967k(jo7.m5784G(lb5Var2, 0.255f * fM11729d, 0.0f, 2), fM11729d * 0.77f), ot7.f26218a), k93Var10, 48);
                    k93Var10.m6090p(true);
                    ob5 ob5VarM7532S = ni0.m7532S(ob8.m7966j(ob8.m7974r(lb5Var2, 0.49f * fM11729d), fM11729d / 1.56f, 0.0f, 2), 18.0f, 26.0f, 4.0f, 24.0f);
                    C0431ll c0431ll = r00.f29645f;
                    kx0 kx0Var2 = fv7.f10117v;
                    xc1 xc1VarM11457a4 = wc1.m11457a(c0431ll, kx0Var2, k93Var10, 6);
                    int iHashCode10 = Long.hashCode(k93Var10.f17470T);
                    n16 n16VarM6082l10 = k93Var10.m6082l();
                    ob5 ob5VarM11941P10 = C0863x8.m11941P(k93Var10, ob5VarM7532S);
                    k93Var10.m6071f0();
                    if (k93Var10.f17469S) {
                        k93Var10.m6080k(w73Var);
                    } else {
                        k93Var10.m6089o0();
                    }
                    tt4.m10372G(qh1Var11, k93Var10, xc1VarM11457a4);
                    tt4.m10372G(qh1Var12, k93Var10, n16VarM6082l10);
                    ml1.m7232t(iHashCode10, k93Var10, qh1Var13, k93Var10);
                    tt4.m10372G(qh1Var14, k93Var10, ob5VarM11941P10);
                    pw8.m8565b(ec4.m2880a((dl8) tj8.f34092I0.getValue(), new Object[0], k93Var10), null, jo7.m5801h(4289574320L), qu4.m8959o(17), null, null, cp4.m1997D(k93Var10), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var10, 24960, 48, 259946);
                    ob5 ob5VarM7533T3 = ni0.m7533T(lb5Var2, 0.0f, 16.0f, 0.0f, 0.0f, 13);
                    xc1 xc1VarM11457a5 = wc1.m11457a(r00.f29642c, kx0Var2, k93Var10, 0);
                    int iHashCode11 = Long.hashCode(k93Var10.f17470T);
                    n16 n16VarM6082l11 = k93Var10.m6082l();
                    ob5 ob5VarM11941P11 = C0863x8.m11941P(k93Var10, ob5VarM7533T3);
                    k93Var10.m6071f0();
                    if (k93Var10.f17469S) {
                        k93Var10.m6080k(w73Var);
                    } else {
                        k93Var10.m6089o0();
                    }
                    tt4.m10372G(qh1Var11, k93Var10, xc1VarM11457a5);
                    tt4.m10372G(qh1Var12, k93Var10, n16VarM6082l11);
                    ml1.m7232t(iHashCode11, k93Var10, qh1Var13, k93Var10);
                    tt4.m10372G(qh1Var14, k93Var10, ob5VarM11941P11);
                    String str4 = if2Var.f14472b;
                    long j3 = bc1.f2451e;
                    q03 q03VarM1997D = cp4.m1997D(k93Var10);
                    p13 p13Var = p13.f26604p;
                    pw8.m8565b(str4, null, j3, qu4.m8959o(17), null, p13Var, q03VarM1997D, 0L, null, null, qu4.m8959o(22), 2, false, 3, 0, null, null, k93Var10, 1597824, 25008, 239402);
                    if (l != null) {
                        k93Var10.m6065c0(-1963076205);
                        pw8.m8565b(gk2.m4124e(l.longValue(), if2Var.f14475e == null), ni0.m7533T(lb5Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13), gk2.f11319c, qu4.m8959o(18), null, p13Var, cp4.m1997D(k93Var10), 0L, null, null, qu4.m8959o(23), 0, false, 0, 0, null, null, k93Var10, 1597872, 48, 259880);
                        pw8.m8565b(ec4.m2880a((dl8) tj8.f34094J0.getValue(), new Object[]{gk2.m4125f(l.longValue(), k93Var10)}, k93Var10), ni0.m7533T(lb5Var2, 0.0f, 2.0f, 0.0f, 0.0f, 13), jo7.m5801h(4289574320L), qu4.m8959o(17), null, null, cp4.m1997D(k93Var10), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var10, 25008, 48, 259944);
                        z2 = false;
                        k93Var10.m6090p(false);
                    } else {
                        z2 = false;
                        k93Var10.m6065c0(-1962519786);
                        k93Var10.m6090p(false);
                    }
                    Long l2 = if2Var.f14474d;
                    if (l2 == null) {
                        k93Var10.m6065c0(-1962482494);
                        k93Var10.m6090p(z2);
                    } else {
                        k93Var10.m6065c0(-1962482493);
                        pw8.m8565b(fw8.m3707b(l2.longValue()), ni0.m7533T(lb5Var2, 0.0f, 6.0f, 0.0f, 0.0f, 13), gk2.f11319c, qu4.m8959o(13), null, null, cp4.m1997D(k93Var10), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var10, 25008, 48, 259944);
                        k93Var10.m6090p(false);
                    }
                    k93Var10.m6090p(true);
                    k93Var10.m6090p(true);
                } else {
                    k93Var10.m6056W();
                }
                return dc9Var;
            case 11:
                wj2 wj2Var = (wj2) obj7;
                Map map = (Map) obj5;
                ug2 ug2Var = (ug2) obj6;
                k93 k93Var11 = (k93) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var11.m6053T(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    lk2.m6865c(ec4.m2880a((dl8) xj8.f40461h.getValue(), new Object[0], k93Var11), null, false, k93Var11, 0, 6);
                    lk2.m6868f(wj2Var.f38837b, wj2Var.f38838c, (C0765ul) map.get(wj2Var.f38841f), "", null, false, k93Var11, 3072, 48);
                    lk2.m6866d(ug2Var.f35637b, false, k93Var11, 48);
                } else {
                    k93Var11.m6056W();
                }
                return dc9Var;
            case 12:
                sh2 sh2Var = (sh2) obj7;
                w73 w73Var5 = (w73) obj5;
                oi8 oi8Var = (oi8) obj6;
                k93 k93Var12 = (k93) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var12.m6053T(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    C0863x8.m11960g(sh2Var.f32274d, w73Var5, oi8Var.f25512d, null, k93Var12, 0);
                } else {
                    k93Var12.m6056W();
                }
                return dc9Var;
            case 13:
                op9 op9Var = (op9) obj7;
                ef5 ef5Var4 = (ef5) obj6;
                w73 w73Var6 = (w73) obj5;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                k93 k93Var13 = (k93) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                if ((iIntValue13 & 6) == 0) {
                    iIntValue13 |= k93Var13.m6072g(zBooleanValue) ? 4 : 2;
                }
                if (k93Var13.m6053T(iIntValue13 & 1, (iIntValue13 & 19) != 18)) {
                    boolean zM6070f6 = k93Var13.m6070f(ef5Var4);
                    Object objM6051Q9 = k93Var13.m6051Q();
                    if (zM6070f6 || objM6051Q9 == obj4) {
                        objM6051Q9 = new zq0(ef5Var4, (byte) 20);
                        k93Var13.m6083l0(objM6051Q9);
                    }
                    m15.m7052m(op9Var, zBooleanValue, (w73) objM6051Q9, w73Var6, k93Var13, ((iIntValue13 << 3) & 112) | 8);
                } else {
                    k93Var13.m6056W();
                }
                return dc9Var;
            case 14:
                return m9230a(obj, obj2, obj3);
            case 15:
                return m9231e(obj, obj2, obj3);
            case 16:
                return m9232h(obj, obj2, obj3);
            case 17:
                return m9233i(obj, obj2, obj3);
            case 18:
                return m9234j(obj, obj2, obj3);
            case 19:
                return m9235k(obj, obj2, obj3);
            case 20:
                return m9236n(obj, obj2, obj3);
            case 21:
                return m9237q(obj, obj2, obj3);
            case 22:
                return m9238r(obj, obj2, obj3);
            case 23:
                return m9239t(obj, obj2, obj3);
            case 24:
                return m9240u(obj, obj2, obj3);
            case 25:
                return m9241v(obj, obj2, obj3);
            case 26:
                return m9242w(obj, obj2, obj3);
            case 27:
                return m9243x(obj, obj2, obj3);
            case 28:
                return m9244y(obj, obj2, obj3);
            default:
                az6 az6Var = (az6) obj7;
                w73 w73Var7 = (w73) obj5;
                fz6 fz6Var = (fz6) obj6;
                k93 k93Var14 = (k93) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((InterfaceC0883xs) obj).getClass();
                if (k93Var14.m6053T(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    boolean zM6074h3 = k93Var14.m6074h(fz6Var);
                    Object objM6051Q10 = k93Var14.m6051Q();
                    if (zM6074h3 || objM6051Q10 == obj4) {
                        objM6051Q10 = new bt5(1, fz6Var, fz6.class, "selectPlan", "selectPlan(Lcom/skiy/lane/ui/screens/premium/PremiumPlan;)V", 0, (byte) 29);
                        k93Var14.m6083l0(objM6051Q10);
                    }
                    y73 y73Var8 = (y73) ((x83) objM6051Q10);
                    boolean zM6074h4 = k93Var14.m6074h(fz6Var) | k93Var14.m6074h(az6Var);
                    Object objM6051Q11 = k93Var14.m6051Q();
                    if (zM6074h4 || objM6051Q11 == obj4) {
                        objM6051Q11 = new eg6(fz6Var, az6Var, (byte) 18);
                        k93Var14.m6083l0(objM6051Q11);
                    }
                    y73 y73Var9 = (y73) objM6051Q11;
                    boolean zM6074h5 = k93Var14.m6074h(fz6Var);
                    Object objM6051Q12 = k93Var14.m6051Q();
                    if (zM6074h5 || objM6051Q12 == obj4) {
                        objM6051Q12 = new uh6(0, fz6Var, fz6.class, "submit", "submit()V", 0, (byte) 18);
                        k93Var14.m6083l0(objM6051Q12);
                    }
                    w73 w73Var8 = (w73) ((x83) objM6051Q12);
                    boolean zM6074h6 = k93Var14.m6074h(fz6Var);
                    Object objM6051Q13 = k93Var14.m6051Q();
                    if (zM6074h6 || objM6051Q13 == obj4) {
                        objM6051Q13 = new uh6(0, fz6Var, fz6.class, "retryPricing", "retryPricing()V", 0, (byte) 19);
                        k93Var14.m6083l0(objM6051Q13);
                    }
                    zy6.m13165f(az6Var, w73Var7, y73Var8, y73Var9, w73Var8, (w73) ((x83) objM6051Q13), null, k93Var14, 0);
                } else {
                    k93Var14.m6056W();
                }
                return dc9Var;
        }
    }

    public /* synthetic */ C0645rc(byte b, Object obj, Object obj2, Object obj3, boolean z) {
        this.f30274i = b;
        this.f30276k = obj;
        this.f30277l = obj2;
        this.f30275j = obj3;
    }

    public /* synthetic */ C0645rc(byte b, ef5 ef5Var, Object obj, Object obj2) {
        this.f30274i = b;
        this.f30277l = ef5Var;
        this.f30276k = obj;
        this.f30275j = obj2;
    }

    public /* synthetic */ C0645rc(Object obj, Object obj2, Object obj3, byte b) {
        this.f30274i = b;
        this.f30276k = obj;
        this.f30275j = obj2;
        this.f30277l = obj3;
    }
}
