package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: dz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0150dz implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6908i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f6909j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f6910k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f6911l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f6912m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f6913n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f6914o;

    public /* synthetic */ C0150dz(ch0 ch0Var, List list, List list2, String str, String str2, ef5 ef5Var) {
        this.f6908i = (byte) 4;
        this.f6909j = ch0Var;
        this.f6910k = list;
        this.f6911l = list2;
        this.f6913n = str;
        this.f6914o = str2;
        this.f6912m = ef5Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        k93 k93Var;
        m83 m83Var;
        zo1 zo1Var;
        Object obj4;
        pr3 pr3VarM8957m;
        int i;
        String upperCase;
        byte b = this.f6908i;
        dc4 dc4Var = te4.f33812a0;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        Object obj5 = this.f6914o;
        Object obj6 = this.f6913n;
        Object obj7 = this.f6912m;
        Object obj8 = this.f6911l;
        Object obj9 = this.f6910k;
        Object obj10 = this.f6909j;
        switch (b) {
            case 0:
                cq2 cq2Var = (cq2) obj10;
                zo1 zo1Var2 = (zo1) obj9;
                m83 m83Var2 = (m83) obj8;
                ef5 ef5Var = (ef5) obj7;
                ef5 ef5Var2 = (ef5) obj6;
                n83 n83Var = (n83) obj5;
                k93 k93Var2 = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    cq2Var.getClass();
                    C0002a1 c0002a1 = new C0002a1(cq2Var, (byte) 0);
                    int i2 = 0;
                    while (c0002a1.hasNext()) {
                        Object next = c0002a1.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            zl5.m13018R();
                            throw null;
                        }
                        if (i2 > 0) {
                            k93Var2.m6065c0(-1757074313);
                            k93 k93Var3 = k93Var2;
                            fy5.m3815d(null, 0.5f, bc1.m1005c(0.035f, bc1.f2451e), k93Var3, 432, 1);
                            k93Var = k93Var3;
                            k93Var.m6090p(false);
                        } else {
                            k93Var = k93Var2;
                            k93Var.m6065c0(-1756959954);
                            k93Var.m6090p(false);
                        }
                        boolean zM12812k = z14.m12812k(next, ef5Var.getValue());
                        ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 60.0f, 0.0f, 2);
                        tr7 tr7Var = new tr7(3);
                        boolean zM6074h = k93Var.m6074h(zo1Var2) | k93Var.m6074h(m83Var2) | k93Var.m6074h(next);
                        Object objM6051Q = k93Var.m6051Q();
                        if (zM6074h || objM6051Q == c0769up) {
                            m83Var = m83Var2;
                            zo1Var = zo1Var2;
                            objM6051Q = new C0533oc((Object) zo1Var, m83Var, next, ef5Var2, (byte) 3);
                            obj4 = next;
                            k93Var.m6083l0(objM6051Q);
                        } else {
                            m83Var = m83Var2;
                            obj4 = next;
                            zo1Var = zo1Var2;
                        }
                        ob5 ob5VarM7530Q = ni0.m7530Q(hz0.m4741B0(ob5VarM7966j, zM12812k, null, null, true, tr7Var, (w73) objM6051Q), 20.0f, 14.0f);
                        cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                        C0769up c0769up2 = c0769up;
                        int iHashCode = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l = k93Var.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7530Q);
                        ni1.f23866d.getClass();
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(dc4Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(fv7.f10075F, k93Var, cu7VarM628a);
                        tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                        tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                        tt4.m10369D(k93Var);
                        tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                        String str = (String) n83Var.mo25g(obj4, k93Var, 0);
                        if4 if4Var = new if4(1.0f, true);
                        long j = bc1.f2451e;
                        pw8.m8565b(str, if4Var, j, qu4.m8959o(16), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var, 24960, 48, 259944);
                        xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 12.0f));
                        if (zM12812k) {
                            pr3VarM8957m = ld0.m6771x();
                        } else {
                            pr3VarM8957m = qu4.m8957m();
                            j = AbstractC0298hz.f13510c;
                        }
                        lq3.m6935a(pr3VarM8957m, null, ob8.m7970n(lb5Var, 20.0f), j, k93Var, 432, 0);
                        k93Var.m6090p(true);
                        k93Var2 = k93Var;
                        i2 = i3;
                        zo1Var2 = zo1Var;
                        m83Var2 = m83Var;
                        c0769up = c0769up2;
                    }
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 1:
                w73 w73Var = (w73) obj10;
                jv3 jv3Var = (jv3) obj9;
                String str2 = (String) obj8;
                bz0 bz0Var = (bz0) obj7;
                w73 w73Var2 = (w73) obj6;
                w73 w73Var3 = (w73) obj5;
                k93 k93Var4 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var4.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    C0860x5.m11852e(0, 2, w73Var, k93Var4, false);
                    boolean zM6070f = k93Var4.m6070f(bz0Var) | k93Var4.m6070f(w73Var2) | k93Var4.m6070f(w73Var3);
                    Object objM6051Q2 = k93Var4.m6051Q();
                    if (zM6070f || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0274hb(bz0Var, w73Var2, w73Var3, (byte) 3);
                        k93Var4.m6083l0(objM6051Q2);
                    }
                    dz0.m2630J(jv3Var, str2, w73Var, null, (w73) objM6051Q2, k93Var4, 0);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 2:
                pv3 pv3Var = (pv3) obj10;
                bz0 bz0Var2 = (bz0) obj9;
                w73 w73Var4 = (w73) obj8;
                w73 w73Var5 = (w73) obj7;
                y73 y73Var = (y73) obj6;
                w73 w73Var6 = (w73) obj5;
                k93 k93Var5 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var5.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7531R = ni0.m7531R(j15.m5470z(ob8.m7962f(lb5Var2, 1.0f)), 24.0f, 0.0f, 2);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var5, 0);
                    int iHashCode2 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l2 = k93Var5.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var5, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(dc4Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var5, xc1VarM11457a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var5, numValueOf);
                    tt4.m10369D(k93Var5);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P2);
                    ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 20.0f, 0.0f, 24.0f, 5);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode3 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l3 = k93Var5.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var5, ob5VarM7533T);
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(dc4Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var5, s15VarM9036c);
                    tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var5, qh1Var3, k93Var5);
                    tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P3);
                    ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(lb5Var2, 36.0f, 4.0f), ot7.m8136b(2.0f));
                    long j2 = nv3.f24433a;
                    qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, j2, e65.f7205r), k93Var5, 0);
                    k93Var5.m6090p(true);
                    String strM2880a = ec4.m2880a((dl8) bk8.f2829M.getValue(), new Object[0], k93Var5);
                    long j3 = bc1.f2451e;
                    pw8.m8565b(strM2880a, null, j3, qu4.m8959o(22), null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var5, 24960, 0, 261994);
                    xo4.m12268c(k93Var5, ob8.m7964h(lb5Var2, 20.0f));
                    if (pv3Var.f27938t) {
                        k93Var5.m6065c0(-1837804809);
                        ob5 ob5VarM7531R2 = ni0.m7531R(lb5Var2, 0.0f, 12.0f, 1);
                        cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var5, 48);
                        int iHashCode4 = Long.hashCode(k93Var5.f17470T);
                        n16 n16VarM6082l4 = k93Var5.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var5, ob5VarM7531R2);
                        k93Var5.m6071f0();
                        if (k93Var5.f17469S) {
                            k93Var5.m6080k(dc4Var);
                        } else {
                            k93Var5.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var5, cu7VarM628a2);
                        tt4.m10372G(qh1Var2, k93Var5, n16VarM6082l4);
                        ml1.m7232t(iHashCode4, k93Var5, qh1Var3, k93Var5);
                        tt4.m10372G(qh1Var4, k93Var5, ob5VarM11941P4);
                        la7.m6675a(ob8.m7970n(lb5Var2, 22.0f), j3, 2.0f, 0L, 0, 0.0f, k93Var5, 438, 56);
                        pw8.m8565b(ec4.m2880a((dl8) cj8.f4413B.getValue(), new Object[0], k93Var5), ni0.m7533T(lb5Var2, 12.0f, 0.0f, 0.0f, 0.0f, 14), j2, 0L, null, null, cp4.m1997D(k93Var5), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var5, 48, 0, 262008);
                        i = 1;
                        k93Var5.m6090p(true);
                        k93Var5.m6090p(false);
                    } else {
                        i = 1;
                        k93Var5.m6065c0(-1837406955);
                        k93Var5.m6090p(false);
                    }
                    ob5 ob5VarM7966j2 = ob8.m7966j(ob8.m7962f(lb5Var2, 1.0f), 0.0f, 400.0f, i);
                    iw5 iw5VarM7566p = ni0.m7566p(0.0f, 0.0f, 0.0f, 16.0f, 7);
                    boolean zM6074h2 = k93Var5.m6074h(pv3Var) | k93Var5.m6070f(bz0Var2) | k93Var5.m6070f(w73Var4) | k93Var5.m6070f(w73Var5) | k93Var5.m6070f(y73Var) | k93Var5.m6070f(w73Var6);
                    Object objM6051Q3 = k93Var5.m6051Q();
                    if (zM6074h2 || objM6051Q3 == c0769up) {
                        sr0 sr0Var = new sr0(pv3Var, bz0Var2, w73Var4, w73Var5, y73Var, w73Var6);
                        k93Var5.m6083l0(sr0Var);
                        objM6051Q3 = sr0Var;
                    }
                    zl5.m13026e(ob5VarM7966j2, null, iw5VarM7566p, null, null, null, false, null, (y73) objM6051Q3, k93Var5, 390, 506);
                    k93Var5.m6090p(true);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case 3:
                qh1 qh1Var5 = fv7.f10073D;
                qh1 qh1Var6 = fv7.f10076G;
                qh1 qh1Var7 = fv7.f10074E;
                qh1 qh1Var8 = fv7.f10075F;
                String str3 = (String) obj10;
                List list = (List) obj9;
                es6 es6Var = (es6) obj8;
                bz0 bz0Var3 = (bz0) obj7;
                y73 y73Var2 = (y73) obj6;
                y73 y73Var3 = (y73) obj5;
                k93 k93Var6 = (k93) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (!k93Var6.m6053T(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    k93Var6.m6056W();
                    return dc9Var;
                }
                ob5 ob5VarM7531R3 = ni0.m7531R(j15.m5470z(ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var6), false, 14)), 24.0f, 0.0f, 2);
                C0890xz c0890xz = r00.f29642c;
                kx0 kx0Var = fv7.f10117v;
                y73 y73Var4 = y73Var3;
                xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var6, 0);
                es6 es6Var2 = es6Var;
                int iHashCode5 = Long.hashCode(k93Var6.f17470T);
                n16 n16VarM6082l5 = k93Var6.m6082l();
                ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var6, ob5VarM7531R3);
                ni1.f23866d.getClass();
                k93Var6.m6071f0();
                y73 y73Var5 = y73Var2;
                if (k93Var6.f17469S) {
                    k93Var6.m6080k(dc4Var);
                } else {
                    k93Var6.m6089o0();
                }
                tt4.m10372G(qh1Var8, k93Var6, xc1VarM11457a2);
                tt4.m10372G(qh1Var7, k93Var6, n16VarM6082l5);
                ml1.m7232t(iHashCode5, k93Var6, qh1Var6, k93Var6);
                tt4.m10372G(qh1Var5, k93Var6, ob5VarM11941P5);
                ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 20.0f, 0.0f, 34.0f, 5);
                s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                int iHashCode6 = Long.hashCode(k93Var6.f17470T);
                n16 n16VarM6082l6 = k93Var6.m6082l();
                ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var6, ob5VarM7533T2);
                k93Var6.m6071f0();
                if (k93Var6.f17469S) {
                    k93Var6.m6080k(dc4Var);
                } else {
                    k93Var6.m6089o0();
                }
                tt4.m10372G(qh1Var8, k93Var6, s15VarM9036c2);
                tt4.m10372G(qh1Var7, k93Var6, n16VarM6082l6);
                ml1.m7232t(iHashCode6, k93Var6, qh1Var6, k93Var6);
                tt4.m10372G(qh1Var5, k93Var6, ob5VarM11941P6);
                ob5 ob5VarM2814h2 = e72.m2814h(ob8.m7971o(lb5Var, 36.0f, 4.0f), ot7.m8136b(2.0f));
                long j4 = bc1.f2451e;
                qz0.m9034a(C0863x8.m11969p(ob5VarM2814h2, bc1.m1005c(0.5f, j4), e65.f7205r), k93Var6, 0);
                k93Var6.m6090p(true);
                Object objM6051Q4 = k93Var6.m6051Q();
                byte b2 = 28;
                if (objM6051Q4 == c0769up) {
                    objM6051Q4 = new lk6(b2);
                    k93Var6.m6083l0(objM6051Q4);
                }
                pw8.m8565b(str3, e38.m2744b(lb5Var, false, (y73) objM6051Q4), j4, qu4.m8959o(22), null, p13.f26603o, cp4.m1997D(k93Var6), 0L, null, null, qu4.m8959o(28), 0, false, 0, 0, null, null, k93Var6, 1597824, 48, 259880);
                xo4.m12268c(k93Var6, ob8.m7964h(lb5Var, 16.0f));
                ob5 ob5VarM4228G = gp4.m4228G(ob8.m7962f(lb5Var, 1.0f));
                xc1 xc1VarM11457a3 = wc1.m11457a(c0890xz, kx0Var, k93Var6, 0);
                int iHashCode7 = Long.hashCode(k93Var6.f17470T);
                n16 n16VarM6082l7 = k93Var6.m6082l();
                ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var6, ob5VarM4228G);
                k93Var6.m6071f0();
                if (k93Var6.f17469S) {
                    k93Var6.m6080k(dc4Var);
                } else {
                    k93Var6.m6089o0();
                }
                tt4.m10372G(qh1Var8, k93Var6, xc1VarM11457a3);
                tt4.m10372G(qh1Var7, k93Var6, n16VarM6082l7);
                ml1.m7232t(iHashCode7, k93Var6, qh1Var6, k93Var6);
                Iterator itM8190r = ov6.m8190r(k93Var6, ob5VarM11941P7, qh1Var5, 1023146927, list);
                while (itM8190r.hasNext()) {
                    es6 es6Var3 = (es6) itM8190r.next();
                    es6 es6Var4 = es6Var2;
                    boolean z = es6Var4 == es6Var3;
                    ob5 ob5VarM7966j3 = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 52.0f, 0.0f, 2);
                    boolean z2 = !bz0Var3.m1382b();
                    tr7 tr7Var2 = new tr7(3);
                    y73 y73Var6 = y73Var5;
                    y73 y73Var7 = y73Var4;
                    Iterator it = itM8190r;
                    boolean zM6070f2 = k93Var6.m6070f(y73Var6) | k93Var6.m6070f(y73Var7) | k93Var6.m6066d(es6Var3.ordinal());
                    Object objM6051Q5 = k93Var6.m6051Q();
                    if (zM6070f2 || objM6051Q5 == c0769up) {
                        objM6051Q5 = new qw4((Object) y73Var6, (Object) y73Var7, (Object) es6Var3, (byte) 16);
                        k93Var6.m6083l0(objM6051Q5);
                    }
                    ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7966j3, 0.98f, z2, null, tr7Var2, (w73) objM6051Q5, 4);
                    boolean zM6072g = k93Var6.m6072g(z);
                    Object objM6051Q6 = k93Var6.m6051Q();
                    if (zM6072g || objM6051Q6 == c0769up) {
                        objM6051Q6 = new h20((byte) 28, z);
                        k93Var6.m6083l0(objM6051Q6);
                    }
                    ob5 ob5VarM7531R4 = ni0.m7531R(e38.m2744b(ob5VarM8834C, false, (y73) objM6051Q6), 0.0f, 12.0f, 1);
                    cu7 cu7VarM628a3 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var6, 48);
                    boolean z3 = z;
                    int iHashCode8 = Long.hashCode(k93Var6.f17470T);
                    n16 n16VarM6082l8 = k93Var6.m6082l();
                    ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var6, ob5VarM7531R4);
                    ni1.f23866d.getClass();
                    k93Var6.m6071f0();
                    es6Var2 = es6Var4;
                    if (k93Var6.f17469S) {
                        k93Var6.m6080k(dc4Var);
                    } else {
                        k93Var6.m6089o0();
                    }
                    tt4.m10372G(qh1Var8, k93Var6, cu7VarM628a3);
                    tt4.m10372G(qh1Var7, k93Var6, n16VarM6082l8);
                    ml1.m7232t(iHashCode8, k93Var6, qh1Var6, k93Var6);
                    tt4.m10372G(qh1Var5, k93Var6, ob5VarM11941P8);
                    pw8.m8565b(k15.m5953j(es6Var3), new if4(1.0f, true), z3 ? bc1.f2451e : jo7.m5801h(4287203721L), qu4.m8959o(16), null, z3 ? p13.f26604p : p13.f26602n, cp4.m1997D(k93Var6), 0L, null, null, qu4.m8959o(24), 0, false, 0, 0, null, null, k93Var6, 24576, 48, 259880);
                    if (z3) {
                        k93Var6.m6065c0(779911657);
                        lq3.m6935a(hz0.m4781o0(), null, ob8.m7970n(lb5Var, 24.0f), bc1.f2451e, k93Var6, 3504, 0);
                        k93Var6.m6090p(false);
                    } else {
                        k93Var6.m6065c0(780017212);
                        k93Var6.m6090p(false);
                    }
                    k93Var6.m6090p(true);
                    itM8190r = it;
                    y73Var5 = y73Var6;
                    y73Var4 = y73Var7;
                }
                xo4.m12268c(k93Var6, ov6.m8179g(k93Var6, false, true, lb5Var, 8.0f));
                k93Var6.m6090p(true);
                return dc9Var;
            case 4:
                ch0 ch0Var = (ch0) obj10;
                List list2 = (List) obj9;
                List list3 = (List) obj8;
                String str4 = (String) obj6;
                String str5 = (String) obj5;
                ef5 ef5Var3 = (ef5) obj7;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var7 = (k93) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                wz0Var.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= k93Var7.m6070f(wz0Var) ? 4 : 2;
                }
                if (k93Var7.m6053T(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    float fM11729d = wz0Var.m11729d();
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    eh0 eh0Var = ch0Var.f4273a;
                    eh0 eh0Var2 = eh0.f7669j;
                    ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ni0.m7529P(ob5VarM7960d, eh0Var == eh0Var2 ? 0.0f : 2.5f), ot7.f26218a), jo7.m5801h(4284637794L), e65.f7205r);
                    s15 s15VarM9036c3 = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode9 = Long.hashCode(k93Var7.f17470T);
                    n16 n16VarM6082l9 = k93Var7.m6082l();
                    ob5 ob5VarM11941P9 = C0863x8.m11941P(k93Var7, ob5VarM11969p);
                    ni1.f23866d.getClass();
                    k93Var7.m6071f0();
                    if (k93Var7.f17469S) {
                        k93Var7.m6080k(dc4Var);
                    } else {
                        k93Var7.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var7, s15VarM9036c3);
                    tt4.m10372G(fv7.f10074E, k93Var7, n16VarM6082l9);
                    tt4.m10372G(fv7.f10076G, k93Var7, Integer.valueOf(iHashCode9));
                    tt4.m10369D(k93Var7);
                    tt4.m10372G(fv7.f10073D, k93Var7, ob5VarM11941P9);
                    Character chM7648j0 = nl8.m7648j0(str4);
                    if (chM7648j0 != null) {
                        String strValueOf = String.valueOf(chM7648j0.charValue());
                        strValueOf.getClass();
                        upperCase = strValueOf.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                    } else {
                        upperCase = "?";
                    }
                    pw8.m8565b(upperCase, null, bc1.f2451e, qu4.m8963s(0.386f * fM11729d, 4294967296L), null, null, cp4.m1997D(k93Var7), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var7, 384, 0, 261994);
                    if (nl8.m7654p0(str5)) {
                        k93Var7.m6065c0(-767340292);
                        k93Var7.m6090p(false);
                    } else {
                        k93Var7.m6065c0(-767543497);
                        String strM2880a2 = ec4.m2880a((dl8) ok8.f25754R.getValue(), new Object[]{str4}, k93Var7);
                        ob5 ob5VarM7960d2 = ob8.m7960d(lb5Var, 1.0f);
                        boolean zM6070f3 = k93Var7.m6070f(ef5Var3);
                        Object objM6051Q7 = k93Var7.m6051Q();
                        if (zM6070f3 || objM6051Q7 == c0769up) {
                            objM6051Q7 = new v26(ef5Var3, (byte) 12);
                            k93Var7.m6083l0(objM6051Q7);
                        }
                        l14.m6457d(str5, strM2880a2, ob5VarM7960d2, (y73) objM6051Q7, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var7, 12583296, 0, 8040);
                        k93Var7.m6090p(false);
                    }
                    k93Var7.m6090p(true);
                    if (ch0Var.f4273a != eh0Var2) {
                        k93Var7.m6065c0(1469940392);
                        ob5 ob5VarM7960d3 = ob8.m7960d(lb5Var, 1.0f);
                        boolean zM6074h3 = k93Var7.m6074h(ch0Var) | k93Var7.m6074h(list2);
                        Object objM6051Q8 = k93Var7.m6051Q();
                        if (zM6074h3 || objM6051Q8 == c0769up) {
                            objM6051Q8 = new eg6((Object) ch0Var, (Object) list2, (byte) 20);
                            k93Var7.m6083l0(objM6051Q8);
                        }
                        z14.m12803a(ob5VarM7960d3, (y73) objM6051Q8, k93Var7, 6);
                        k93Var7.m6090p(false);
                    } else {
                        k93Var7.m6065c0(-1676092170);
                        k93Var7.m6090p(false);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj11 : list3) {
                        int i4 = ((fh0) obj11).f9416a;
                        if (i4 == 1 || i4 == 2) {
                            arrayList.add(obj11);
                        }
                    }
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj12 = arrayList.get(i5);
                        i5++;
                        fh0 fh0Var = (fh0) obj12;
                        boolean z4 = fh0Var.f9416a == 1;
                        float f = (z4 ? 0.82f : 0.52f) * fM11729d;
                        float f2 = (z4 ? 0.48f : 0.52f) * fM11729d;
                        if (nl8.m7654p0(fh0Var.f9417b)) {
                            k93Var7.m6065c0(-820420404);
                            k93Var7.m6090p(false);
                        } else {
                            k93Var7.m6065c0(-820958564);
                            String str6 = fh0Var.f9417b;
                            k93Var7.m6065c0(389160697);
                            String strM2880a3 = fh0Var.f9419d;
                            if (nl8.m7654p0(strM2880a3)) {
                                strM2880a3 = ec4.m2880a((dl8) kj8.f18041S0.getValue(), new Object[]{Integer.valueOf(fh0Var.f9416a)}, k93Var7);
                            }
                            String str7 = strM2880a3;
                            k93Var7.m6090p(false);
                            ob5 ob5VarM7971o = ob8.m7971o(jo7.m5783F(wz0Var.m11727b(lb5Var, z4 ? fv7.f10105j : fv7.f10113r), fM11729d * (z4 ? -0.12f : 0.1f), (z4 ? -0.16f : 0.1f) * fM11729d), f, f2);
                            boolean zM6070f4 = k93Var7.m6070f(fh0Var);
                            Object objM6051Q9 = k93Var7.m6051Q();
                            if (zM6070f4 || objM6051Q9 == c0769up) {
                                objM6051Q9 = new j17(fh0Var, (byte) 4);
                                k93Var7.m6083l0(objM6051Q9);
                            }
                            l14.m6457d(str6, str7, z14.m12788B(ob5VarM7971o, (y73) objM6051Q9), null, null, null, tm1.f34372b, 0.0f, null, 0, false, null, k93Var7, 12582912, 48, 6008);
                            k93Var7.m6090p(false);
                        }
                    }
                } else {
                    k93Var7.m6056W();
                }
                return dc9Var;
            default:
                lh7 lh7Var = (lh7) obj10;
                y73 y73Var8 = (y73) obj9;
                w73 w73Var7 = (w73) obj8;
                w73 w73Var8 = (w73) obj7;
                bz0 bz0Var4 = (bz0) obj6;
                w73 w73Var9 = (w73) obj5;
                k93 k93Var8 = (k93) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var8.m6053T(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    boolean zM6070f5 = k93Var8.m6070f(bz0Var4) | k93Var8.m6070f(w73Var9);
                    Object objM6051Q10 = k93Var8.m6051Q();
                    if (zM6070f5 || objM6051Q10 == c0769up) {
                        objM6051Q10 = new r20(bz0Var4, w73Var9, (byte) 8);
                        k93Var8.m6083l0(objM6051Q10);
                    }
                    jh7.m5704b(lh7Var, y73Var8, w73Var7, w73Var8, (w73) objM6051Q10, ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var8), false, 14), k93Var8, 0);
                } else {
                    k93Var8.m6056W();
                }
                return dc9Var;
        }
    }

    public /* synthetic */ C0150dz(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, i83 i83Var, byte b) {
        this.f6908i = b;
        this.f6909j = obj;
        this.f6910k = obj2;
        this.f6911l = obj3;
        this.f6912m = obj4;
        this.f6913n = obj5;
        this.f6914o = i83Var;
    }
}
