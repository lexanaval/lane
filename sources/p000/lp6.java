package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lp6 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20182i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f20183j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f20184k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f20185l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ef5 f20186m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ef5 f20187n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f20188o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f20189p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ i83 f20190q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f20191r;

    public /* synthetic */ lp6(e42 e42Var, ef5 ef5Var, sq6 sq6Var, jk4 jk4Var, m83 m83Var, ef5 ef5Var2, fs6 fs6Var, ef5 ef5Var3, ef5 ef5Var4) {
        this.f20184k = e42Var;
        this.f20183j = ef5Var;
        this.f20188o = sq6Var;
        this.f20189p = jk4Var;
        this.f20190q = m83Var;
        this.f20185l = ef5Var2;
        this.f20191r = fs6Var;
        this.f20186m = ef5Var3;
        this.f20187n = ef5Var4;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        k93 k93Var;
        boolean z;
        gk4 gk4Var;
        boolean z2;
        hy5 hy5Var;
        byte b = this.f20182i;
        C0769up c0769up = ti1.f33974a;
        dc4 dc4Var = te4.f33812a0;
        Object obj4 = this.f20191r;
        i83 i83Var = this.f20190q;
        Object obj5 = this.f20189p;
        Object obj6 = this.f20188o;
        ef5 ef5Var = this.f20187n;
        ef5 ef5Var2 = this.f20186m;
        Object obj7 = this.f20185l;
        Object obj8 = this.f20184k;
        lb5 lb5Var = lb5.f19503i;
        switch (b) {
            case 0:
                e42 e42Var = (e42) obj8;
                sq6 sq6Var = (sq6) obj6;
                jk4 jk4Var = (jk4) obj5;
                m83 m83Var = (m83) i83Var;
                ef5 ef5Var3 = (ef5) obj7;
                fs6 fs6Var = (fs6) obj4;
                k93 k93Var2 = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((InterfaceC0883xs) obj).getClass();
                if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                    boolean zM6070f = k93Var2.m6070f(e42Var);
                    Object objM6051Q = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new up6(e42Var, this.f20183j, (byte) 0);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7311u = mr9.m7311u(ob5VarM7962f, (y73) objM6051Q);
                    bc1 bc1Var = new bc1(bc1.f2454h);
                    long j = hq6.f13221a;
                    w73 w73Var = null;
                    ob5 ob5VarM7533T = ni0.m7533T(ni0.m7531R(j15.m5470z(C0863x8.m11968o(ob5VarM7311u, new oo4(zl5.m13005E(bc1Var, new bc1(bc1.m1005c(0.96f, j)), new bc1(j)), null, 0L, 2139095040L, 0), null, 6)), 24.0f, 0.0f, 2), 0.0f, 32.0f, 0.0f, 16.0f, 5);
                    xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var2, 6);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7533T);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    if (((Boolean) ef5Var3.getValue()).booleanValue()) {
                        k93Var = k93Var2;
                        k93Var.m6065c0(-720117918);
                        k93Var.m6090p(false);
                    } else {
                        k93Var2.m6065c0(-1824348865);
                        String str = ((rq6) ef5Var.getValue()).f31013f;
                        if (str == null) {
                            k93Var2.m6065c0(-720239966);
                            z2 = false;
                            k93Var2.m6090p(false);
                            k93Var = k93Var2;
                        } else {
                            k93Var2.m6065c0(-720239965);
                            pw8.m8565b(str, null, jo7.m5801h(4294091426L), qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24960, 0, 261994);
                            k93Var = k93Var2;
                            z2 = false;
                            k93Var.m6090p(false);
                        }
                        k93Var.m6090p(z2);
                    }
                    int size = ((rq6) ef5Var.getValue()).f31009b.size();
                    boolean z3 = ((rq6) ef5Var.getValue()).f31010c;
                    ob5 ob5VarM8847f = qp4.m8847f(ob8.m7962f(lb5Var, 1.0f));
                    boolean zM6074h = k93Var.m6074h(sq6Var);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6074h || objM6051Q2 == c0769up) {
                        objM6051Q2 = new uh6(0, sq6Var, sq6.class, "selectAll", "selectAll()V", 0, (byte) 15);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    w83 w83Var = (x83) objM6051Q2;
                    if (jk4Var == null || (gk4Var = jk4Var.f16366p) == null || !gk4Var.f11324b || m83Var == null) {
                        z = false;
                        k93Var.m6065c0(-719529539);
                    } else {
                        k93Var.m6065c0(-719567358);
                        boolean zM6070f2 = k93Var.m6070f(ef5Var3);
                        Object objM6051Q3 = k93Var.m6051Q();
                        if (zM6070f2 || objM6051Q3 == c0769up) {
                            objM6051Q3 = new pp6(ef5Var3, (byte) 4);
                            k93Var.m6083l0(objM6051Q3);
                        }
                        w73Var = (w73) objM6051Q3;
                        z = false;
                    }
                    k93Var.m6090p(z);
                    w73 w73Var2 = w73Var;
                    boolean z4 = (fs6Var.f9947y || ((Boolean) ef5Var2.getValue()).booleanValue()) ? z : true;
                    boolean z5 = ((rq6) ef5Var.getValue()).f31011d;
                    boolean z6 = ((rq6) ef5Var.getValue()).f31012e;
                    w73 w73Var3 = (w73) w83Var;
                    boolean zM6070f3 = k93Var.m6070f(ef5Var2);
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (zM6070f3 || objM6051Q4 == c0769up) {
                        objM6051Q4 = new pp6(ef5Var2, (byte) 5);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    qq6.m8868a(size, z3, w73Var3, (w73) objM6051Q4, w73Var2, ob5VarM8847f, z4, z5, z6, k93Var, 384);
                    k93Var.m6090p(true);
                } else {
                    k93Var2.m6056W();
                }
                break;
            default:
                nk3 nk3Var = e65.f7205r;
                qh1 qh1Var = fv7.f10073D;
                qh1 qh1Var2 = fv7.f10076G;
                qh1 qh1Var3 = fv7.f10074E;
                qh1 qh1Var4 = fv7.f10075F;
                z57 z57Var = (z57) obj8;
                n83 n83Var = (n83) obj7;
                gy5 gy5Var = (gy5) ef5Var2;
                gy5 gy5Var2 = (gy5) ef5Var;
                gy5 gy5Var3 = (gy5) obj6;
                bz0 bz0Var = (bz0) obj5;
                y73 y73Var = (y73) i83Var;
                hy5 hy5Var2 = (hy5) obj4;
                k93 k93Var3 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ob5 ob5VarM7530Q = ni0.m7530Q(j15.m5470z(ld0.m6747Q(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 0.0f, 760.0f, 1), ld0.m6740H(k93Var3), false, 14)), 24.0f, 18.0f);
                    xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
                    int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l2 = k93Var3.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM7530Q);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    hy5 hy5Var3 = hy5Var2;
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var3, xc1VarM11457a2);
                    tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var3, qh1Var2, k93Var3);
                    tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P2);
                    qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob8.m7974r(new gk3(fv7.f10118w), 40.0f), 4.0f), ot7.m8135a(50)), jo7.m5801h(4286677377L), nk3Var), k93Var3, 0);
                    xo4.m12268c(k93Var3, ob8.m7964h(lb5Var, 28.0f));
                    String strM2880a = ec4.m2880a((dl8) bk8.f2881p.getValue(), new Object[0], k93Var3);
                    long j2 = bc1.f2451e;
                    q03 q03VarM1997D = cp4.m1997D(k93Var3);
                    long jM8959o = qu4.m8959o(24);
                    long jM8959o2 = qu4.m8959o(34);
                    Object objM6051Q5 = k93Var3.m6051Q();
                    if (objM6051Q5 == c0769up) {
                        objM6051Q5 = new h67((byte) 23);
                        k93Var3.m6083l0(objM6051Q5);
                    }
                    pw8.m8565b(strM2880a, e38.m2744b(lb5Var, false, (y73) objM6051Q5), j2, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var3, 24960, 48, 259944);
                    k93 k93Var4 = k93Var3;
                    xo4.m12268c(k93Var4, ob8.m7964h(lb5Var, 24.0f));
                    String str2 = z57Var.f42935e;
                    String str3 = z57Var.f42934d;
                    eh0 eh0Var = eh0.f7672m;
                    ef5 ef5Var4 = this.f20183j;
                    List list = (List) ef5Var4.getValue();
                    ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(v15.m10903n(((bc1) it.next()).f2457a));
                        str2 = str2;
                        k93Var4 = k93Var4;
                    }
                    k93 k93Var5 = k93Var4;
                    m15.m7047h(str2, str3, new ch0(eh0Var, (List) arrayList, 4), z57Var.f42938h, ob8.m7970n(lb5Var, 88.0f), k93Var5, 25088, 0);
                    ob5 ob5VarM8180h = ov6.m8180h(lb5Var, 30.0f, k93Var5, lb5Var, 1.0f);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(10.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var5, 6);
                    int iHashCode3 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l3 = k93Var5.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var5, ob5VarM8180h);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(dc4Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var5, cu7VarM628a);
                    tt4.m10372G(qh1Var3, k93Var5, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var5, qh1Var2, k93Var5);
                    tt4.m10372G(qh1Var, k93Var5, ob5VarM11941P3);
                    k93Var5.m6065c0(1491252971);
                    int i = 0;
                    while (i < 3) {
                        ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(new if4(1.0f, true), ot7.m8136b(20.0f)), hy5Var3.m4727h() == i ? bc1.f2451e : jo7.m5801h(4279834905L), nk3Var);
                        boolean zM6066d = k93Var5.m6066d(i);
                        Object objM6051Q6 = k93Var5.m6051Q();
                        if (zM6066d || objM6051Q6 == c0769up) {
                            hy5Var = hy5Var3;
                            objM6051Q6 = new zb4(i, (Object) hy5Var, (byte) 7);
                            k93Var5.m6083l0(objM6051Q6);
                        } else {
                            hy5Var = hy5Var3;
                        }
                        ob5 ob5VarM2744b = e38.m2744b(ob5VarM11969p, false, (y73) objM6051Q6);
                        tr7 tr7Var = new tr7(4);
                        boolean zM6066d2 = k93Var5.m6066d(i);
                        Object objM6051Q7 = k93Var5.m6051Q();
                        if (zM6066d2 || objM6051Q7 == c0769up) {
                            objM6051Q7 = new w50(i, (Object) hy5Var, (byte) 5);
                            k93Var5.m6083l0(objM6051Q7);
                        }
                        ob5 ob5VarM7530Q2 = ni0.m7530Q(qp4.m8834C(ob5VarM2744b, 0.0f, false, null, tr7Var, (w73) objM6051Q7, 7), 8.0f, 16.0f);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                        hy5Var3 = hy5Var;
                        int iHashCode4 = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l4 = k93Var5.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var5, ob5VarM7530Q2);
                        ni1.f23866d.getClass();
                        k93Var5.m6071f0();
                        if (k93Var5.f17469S) {
                            k93Var5.m6080k(dc4Var);
                        } else {
                            k93Var5.m6089o0();
                        }
                        tt4.m10372G(qh1Var4, k93Var5, s15VarM9036c);
                        tt4.m10372G(qh1Var3, k93Var5, n16VarM6082l4);
                        ml1.m7232t(iHashCode4, k93Var5, qh1Var2, k93Var5);
                        tt4.m10372G(qh1Var, k93Var5, ob5VarM11941P4);
                        int i2 = i + 1;
                        pw8.m8565b(ec4.m2880a((dl8) oj8.f25669o0.getValue(), new Object[]{Integer.valueOf(i2)}, k93Var5), null, hy5Var3.m4727h() == i ? bc1.f2448b : jo7.m5801h(4287795858L), qu4.m8959o(14), null, null, cp4.m1997D(k93Var5), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var5, 24576, 48, 259946);
                        k93Var5.m6090p(true);
                        i = i2;
                    }
                    xo4.m12268c(k93Var5, ov6.m8179g(k93Var5, false, true, lb5Var, 20.0f));
                    float fM4324h = gy5Var.m4324h();
                    float fM4324h2 = gy5Var2.m4324h();
                    float fM4324h3 = gy5Var3.m4324h();
                    boolean zM6070f4 = k93Var5.m6070f(n83Var) | k93Var5.m6070f(gy5Var);
                    Object objM6051Q8 = k93Var5.m6051Q();
                    if (zM6070f4 || objM6051Q8 == c0769up) {
                        objM6051Q8 = new iw3((Object) n83Var, (Object) gy5Var, (byte) 23);
                        k93Var5.m6083l0(objM6051Q8);
                    }
                    v15.m10895f(fM4324h, fM4324h2, fM4324h3, (m83) objM6051Q8, e72.m2814h(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 186.0f), ot7.m8136b(26.0f)), k93Var5, 0);
                    xo4.m12268c(k93Var5, ob8.m7964h(lb5Var, 14.0f));
                    float fM4324h4 = gy5Var.m4324h();
                    boolean zM6070f5 = k93Var5.m6070f(n83Var) | k93Var5.m6070f(gy5Var2) | k93Var5.m6070f(gy5Var3);
                    Object objM6051Q9 = k93Var5.m6051Q();
                    if (zM6070f5 || objM6051Q9 == c0769up) {
                        objM6051Q9 = new kf3((Object) n83Var, (Object) gy5Var2, (Object) gy5Var3, (byte) 29);
                        k93Var5.m6083l0(objM6051Q9);
                    }
                    v15.m10890a(fM4324h4, (y73) objM6051Q9, ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 40.0f), k93Var5, 384);
                    xo4.m12268c(k93Var5, ob8.m7964h(lb5Var, 12.0f));
                    boolean zM6074h2 = k93Var5.m6074h(z57Var) | k93Var5.m6070f(bz0Var) | k93Var5.m6070f(y73Var);
                    Object objM6051Q10 = k93Var5.m6051Q();
                    if (zM6074h2 || objM6051Q10 == c0769up) {
                        objM6051Q10 = new C0533oc((Object) z57Var, (Object) bz0Var, ef5Var4, (Object) y73Var, (byte) 24);
                        k93Var5.m6083l0(objM6051Q10);
                    }
                    qp4.m8843b((w73) objM6051Q10, ds7.m2477S(C0863x8.m11969p(e72.m2814h(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 56.0f, 0.0f, 2), ot7.m8135a(50)), bc1.f2451e, nk3Var), "frame_gradient_save"), false, null, null, ds7.f6623e, k93Var5, 196608, 28);
                    k93Var5.m6090p(true);
                } else {
                    k93Var3.m6056W();
                }
                break;
        }
        return dc9.f5870a;
    }

    public /* synthetic */ lp6(z57 z57Var, n83 n83Var, gy5 gy5Var, gy5 gy5Var2, gy5 gy5Var3, bz0 bz0Var, y73 y73Var, ef5 ef5Var, hy5 hy5Var) {
        this.f20184k = z57Var;
        this.f20185l = n83Var;
        this.f20186m = gy5Var;
        this.f20187n = gy5Var2;
        this.f20188o = gy5Var3;
        this.f20189p = bz0Var;
        this.f20190q = y73Var;
        this.f20183j = ef5Var;
        this.f20191r = hy5Var;
    }
}
