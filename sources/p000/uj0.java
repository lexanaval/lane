package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uj0 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35750i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f35751j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f35752k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f35753l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f35754m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f35755n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f35756o;

    public /* synthetic */ uj0(v52 v52Var, w73 w73Var, y73 y73Var, long j, w73 w73Var2, y73 y73Var2) {
        this.f35753l = v52Var;
        this.f35751j = w73Var;
        this.f35754m = y73Var;
        this.f35752k = j;
        this.f35755n = w73Var2;
        this.f35756o = y73Var2;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        boolean z;
        boolean z2;
        n52 n52Var;
        y73 y73Var;
        long j;
        List list;
        Object next;
        k93 k93Var;
        byte b = this.f35750i;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f35756o;
        Object obj5 = this.f35755n;
        Object obj6 = this.f35754m;
        Object obj7 = this.f35753l;
        lb5 lb5Var = lb5.f19503i;
        boolean z3 = true;
        switch (b) {
            case 0:
                String str = (String) obj7;
                yp0 yp0Var = (yp0) obj4;
                oo0 oo0Var = yp0Var.f42176b;
                String str2 = (String) obj6;
                String str3 = (String) obj5;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var2 = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= k93Var2.m6070f(wz0Var) ? 4 : 2;
                }
                if (!k93Var2.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                    k93Var2.m6056W();
                } else {
                    if (gb2.m3990b(wz0Var.m11729d(), 320.0f) < 0) {
                        k93Var2.m6065c0(57101919);
                        k93Var2.m6090p(false);
                        z = true;
                    } else {
                        k93Var2.m6065c0(-1799272667);
                        z = ((e42) k93Var2.m6078j(oj1.f25525h)).mo188k0() >= 1.3f;
                        k93Var2.m6090p(false);
                    }
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                    C0890xz c0890xz = r00.f29642c;
                    kx0 kx0Var = fv7.f10117v;
                    xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var2, 0);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7962f);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    boolean z4 = k93Var2.f17469S;
                    boolean z5 = z;
                    dc4 dc4Var = te4.f33812a0;
                    if (z4) {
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
                    if (z5) {
                        k93Var2.m6065c0(411280971);
                        yj0.m12656c(0, k93Var2);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 12.0f));
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(411375149);
                        k93Var2.m6090p(false);
                    }
                    ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(18.0f, true, new fr2((byte) 3)), fv7.f10116u, k93Var2, 54);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7962f2);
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
                    if (z5) {
                        k93Var2.m6065c0(287658259);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(287541978);
                        yj0.m12656c(0, k93Var2);
                        xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 8.0f));
                        k93Var2.m6090p(false);
                    }
                    pw8.m8565b(ho0.m4634g(oo0Var.f25974b), null, this.f35752k, qu4.m8959o(20), null, null, cp4.m1996C(k93Var2), 0L, null, null, qu4.m8959o(28), 0, false, 0, 0, null, null, k93Var2, 24576, 48, 259946);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 8.0f));
                    hz0.m4759Q(null, new C0964zz(4.0f, true, new fr2((byte) 3)), new C0964zz(2.0f, true, new fr2((byte) 3)), null, 0, 0, e72.m2831y(2108822100, new wj0(str2, str3, (byte) 0), k93Var2), k93Var2, 1573296, 57);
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
                    jo7.m5797d(oo0Var.f25984l, null, false, k93Var2, 0);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 12.0f));
                    String strM2880a = ec4.m2880a((dl8) tj8.f34099M.getValue(), new Object[0], k93Var2);
                    long j2 = yj0.f41957a;
                    pw8.m8565b(strM2880a, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259946);
                    xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 6.0f));
                    long j3 = yp0Var.f42175a.f37400h;
                    a04 a04Var = a04.f11k;
                    List listM7664z0 = nl8.m7664z0(nl8.m7634G0(C0958zt.m13112r(j3).toString(), 'T'), new char[]{'-'});
                    String str4 = listM7664z0.size() == 3 ? listM7664z0.get(2) + "." + listM7664z0.get(1) + "." + nl8.m7638K0((String) listM7664z0.get(0)) : "—";
                    long j4 = bc1.f2451e;
                    pw8.m8565b(str4, null, j4, qu4.m8959o(13), null, null, cp4.m1997D(k93Var2), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var2, 24960, 48, 259946);
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(true);
                    if (str == null) {
                        k93Var2.m6065c0(414013434);
                        k93Var2.m6090p(false);
                        z2 = true;
                    } else {
                        tc5.m10179v(k93Var2, 414013435, lb5Var, 12.0f, k93Var2);
                        pw8.m8565b(str, null, j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, new ir8(3), qu4.m8959o(18), 0, false, 0, 0, null, null, k93Var2, 24960, 48, 258922);
                        ob5 ob5VarM8834C = qp4.m8834C(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 48.0f, 0.0f, 2), 0.0f, false, null, new tr7(0), this.f35751j, 7);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                        int iHashCode5 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l5 = k93Var2.m6082l();
                        ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var2, ob5VarM8834C);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l5);
                        ml1.m7232t(iHashCode5, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P5);
                        pw8.m8565b(ec4.m2880a((dl8) oj8.f25681u0.getValue(), new Object[0], k93Var2), null, j4, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24960, 0, 261994);
                        z2 = true;
                        k93Var2.m6090p(true);
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(z2);
                }
                break;
            default:
                v52 v52Var = (v52) obj7;
                y73 y73Var2 = (y73) obj6;
                w73 w73Var = (w73) obj5;
                y73 y73Var3 = (y73) obj4;
                k93 k93Var3 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (!k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var3.m6056W();
                } else {
                    od0 od0Var = v52Var.f36605a;
                    uk5 uk5Var = v52Var.f36608d;
                    w73 w73Var2 = this.f35751j;
                    if (od0Var != null) {
                        k93Var3.m6065c0(-618886734);
                        k93Var3.m6090p(false);
                        od0 od0Var2 = v52Var.f36605a;
                        if (od0Var2 == null || (list = od0Var2.f25231c) == null) {
                            n52Var = null;
                        } else {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    boolean z6 = z3;
                                    if (!z14.m12812k(((n52) next).f23252a, od0Var2.f25230b)) {
                                        z3 = z6;
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            n52Var = (n52) next;
                        }
                        long j5 = this.f35752k;
                        if (n52Var == null) {
                            k93Var3.m6065c0(-618815993);
                            k93Var3.m6090p(false);
                            j = j5;
                            y73Var = y73Var2;
                        } else {
                            k93Var3.m6065c0(-618815992);
                            y73Var = y73Var2;
                            j = j5;
                            m15.m7049j(null, e72.m2831y(1952882606, new C0088cb(n52Var, y73Var, j, v52Var, w73Var), k93Var3), k93Var3, 48);
                            k93Var3.m6090p(false);
                        }
                        boolean zIsEmpty = v52Var.m10954b().isEmpty();
                        C0769up c0769up = ti1.f33974a;
                        if (zIsEmpty) {
                            k93Var3.m6065c0(-616846190);
                            k93Var3.m6090p(false);
                        } else {
                            tc5.m10179v(k93Var3, -617538110, lb5Var, 24.0f, k93Var3);
                            xo4.m12268c(k93Var3, C0863x8.m11969p(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 0.5f), bc1.m1005c(0.055f, bc1.f2451e), e65.f7205r));
                            xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 14.0f));
                            ArrayList arrayListM10954b = v52Var.m10954b();
                            int size = arrayListM10954b.size();
                            int i = 0;
                            while (i < size) {
                                Object obj8 = arrayListM10954b.get(i);
                                i++;
                                n52 n52Var2 = (n52) obj8;
                                boolean zM12812k = z14.m12812k(v52Var.f36610f, n52Var2.f23252a);
                                boolean z7 = !v52Var.m10955c();
                                boolean zM6070f = k93Var3.m6070f(y73Var3) | k93Var3.m6074h(n52Var2);
                                Object objM6051Q = k93Var3.m6051Q();
                                if (zM6070f || objM6051Q == c0769up) {
                                    objM6051Q = new ee1(y73Var3, n52Var2, (byte) 8);
                                    k93Var3.m6083l0(objM6051Q);
                                }
                                y73 y73Var4 = y73Var;
                                long j6 = j;
                                s52.m9587b(n52Var2, y73Var4, j6, false, zM12812k, z7, (w73) objM6051Q, k93Var3, 3072, 0);
                                j = j6;
                                y73Var = y73Var4;
                                xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 12.0f));
                            }
                            k93Var3.m6090p(false);
                        }
                        if (v52Var.f36607c) {
                            tc5.m10179v(k93Var3, -616804929, lb5Var, 12.0f, k93Var3);
                            String strM2880a2 = ec4.m2880a((dl8) kk8.f18157P0.getValue(), new Object[0], k93Var3);
                            long j7 = s52.f31600a;
                            q03 q03VarM1997D = cp4.m1997D(k93Var3);
                            long jM8959o = qu4.m8959o(12);
                            Object objM6051Q2 = k93Var3.m6051Q();
                            if (objM6051Q2 == c0769up) {
                                objM6051Q2 = new xp1((byte) 21);
                                k93Var3.m6083l0(objM6051Q2);
                            }
                            pw8.m8565b(strM2880a2, e38.m2744b(lb5Var, false, (y73) objM6051Q2), j7, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24960, 0, 261992);
                            k93Var3.m6090p(false);
                        } else {
                            k93Var3.m6065c0(-616540654);
                            k93Var3.m6090p(false);
                        }
                        if (uk5Var == null) {
                            k93Var3.m6065c0(-616512383);
                            k93Var3.m6090p(false);
                        } else {
                            tc5.m10179v(k93Var3, -616512382, lb5Var, 14.0f, k93Var3);
                            m15.m7050k(uk5Var, ec4.m2880a((dl8) tj8.f34163u.getValue(), new Object[0], k93Var3), !v52Var.m10955c() ? w73Var2 : null, null, k93Var3, 0);
                            k93Var3.m6090p(false);
                        }
                        uk5 uk5Var2 = v52Var.f36609e;
                        if (uk5Var2 != null) {
                            tc5.m10179v(k93Var3, -616279169, lb5Var, 14.0f, k93Var3);
                            m15.m7050k(uk5Var2, ec4.m2880a((dl8) oj8.f25612I0.getValue(), new Object[0], k93Var3), null, null, k93Var3, 384);
                            k93Var3.m6090p(false);
                        } else {
                            k93Var3.m6065c0(-616279170);
                            k93Var3.m6090p(false);
                        }
                    } else {
                        k93Var3.m6065c0(-619439309);
                        if (v52Var.f36606b) {
                            k93Var3.m6065c0(257114138);
                            m15.m7049j(null, AbstractC0021ak.f925c, k93Var3, 48);
                            k93Var3.m6090p(false);
                            k93Var = k93Var3;
                        } else if (uk5Var != null) {
                            k93Var3.m6065c0(257120783);
                            m15.m7050k(v52Var.f36608d, ec4.m2880a((dl8) oj8.f25622N0.getValue(), new Object[0], k93Var3), w73Var2, null, k93Var3, 0);
                            k93Var3.m6090p(false);
                            k93Var = k93Var3;
                        } else {
                            k93Var3.m6065c0(-619070347);
                            pw8.m8565b(ec4.m2880a((dl8) gk8.f11417q0.getValue(), new Object[0], k93Var3), null, s52.f31600a, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24960, 0, 261994);
                            k93Var = k93Var3;
                            k93Var.m6090p(false);
                        }
                        k93Var.m6090p(false);
                    }
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ uj0(String str, yp0 yp0Var, long j, String str2, String str3, w73 w73Var) {
        this.f35753l = str;
        this.f35756o = yp0Var;
        this.f35752k = j;
        this.f35754m = str2;
        this.f35755n = str3;
        this.f35751j = w73Var;
    }
}
