package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: wa */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0828wa implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38410i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f38411j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bz0 f38412k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f38413l;

    public /* synthetic */ C0828wa(List list, bz0 bz0Var, y73 y73Var, byte b) {
        this.f38410i = b;
        this.f38411j = list;
        this.f38412k = bz0Var;
        this.f38413l = y73Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        byte b = this.f38410i;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        List list = this.f38411j;
        dc4 dc4Var = te4.f33812a0;
        bz0 bz0Var = this.f38412k;
        y73 y73Var = this.f38413l;
        switch (b) {
            case 0:
                pg4 pg4Var = (pg4) obj;
                int iIntValue = ((Number) obj2).intValue();
                k93 k93Var = (k93) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (k93Var.m6070f(pg4Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= k93Var.m6066d(iIntValue) ? 32 : 16;
                }
                if (!k93Var.m6053T(i & 1, (i & 147) != 146)) {
                    k93Var.m6056W();
                } else {
                    C0568pa c0568pa = (C0568pa) list.get(iIntValue);
                    k93Var.m6065c0(998239013);
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                    boolean z2 = !bz0Var.m1382b();
                    tr7 tr7Var = new tr7(0);
                    boolean zM6070f = k93Var.m6070f(bz0Var) | k93Var.m6070f(y73Var) | k93Var.m6074h(c0568pa);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new C0754ua(bz0Var, y73Var, c0568pa, (byte) 0);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM7531R = ni0.m7531R(ds7.m2498q(ob5VarM7962f, z2, null, tr7Var, (w73) objM6051Q, 10), 0.0f, 10.0f, 1);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(14.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var, 54);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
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
                    AbstractC0865xa.m11989a(c0568pa.f26980c, ob8.m7970n(lb5Var, 44.0f), k93Var, 48);
                    if4 if4Var = new if4(1.0f, true);
                    xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(3.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var, 6);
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
                    String str = c0568pa.f26979b;
                    long j = bc1.f2451e;
                    pw8.m8565b(str, null, j, qu4.m8959o(16), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, 24960, 24960, 241514);
                    pw8.m8565b(ec4.m2880a((dl8) cj8.f4481l0.getValue(), new Object[0], k93Var), null, AbstractC0865xa.f39997a, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 1, 0, null, null, k93Var, 24960, 24576, 245610);
                    k93Var.m6090p(true);
                    lq3.m6935a(dz0.m2642W(), null, ob8.m7970n(lb5Var, 24.0f), j, k93Var, 3504, 0);
                    k93Var.m6090p(true);
                    k93Var.m6090p(false);
                }
                break;
            default:
                qh1 qh1Var5 = fv7.f10073D;
                qh1 qh1Var6 = fv7.f10076G;
                qh1 qh1Var7 = fv7.f10074E;
                qh1 qh1Var8 = fv7.f10075F;
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? iIntValue4 | (k93Var2.m6070f(pg4Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= k93Var2.m6066d(iIntValue3) ? 32 : 16;
                }
                int i3 = i2;
                if (!k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    List list2 = (List) list.get(iIntValue3);
                    k93Var2.m6065c0(1410920223);
                    cu7 cu7VarM628a2 = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var2, 6);
                    int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l3 = k93Var2.m6082l();
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, lb5Var2);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var8, k93Var2, cu7VarM628a2);
                    tt4.m10372G(qh1Var7, k93Var2, n16VarM6082l3);
                    ml1.m7232t(iHashCode3, k93Var2, qh1Var6, k93Var2);
                    Iterator itM8190r = ov6.m8190r(k93Var2, ob5VarM11941P3, qh1Var5, -1062484416, list2);
                    while (itM8190r.hasNext()) {
                        yp0 yp0Var = (yp0) itM8190r.next();
                        if (1.0f <= 0.0d) {
                            qy3.m9032a("invalid weight; must be greater than zero");
                        }
                        if4 if4Var2 = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        Iterator it = itM8190r;
                        xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
                        List list3 = list2;
                        int iHashCode4 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l4 = k93Var2.m6082l();
                        ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var2, if4Var2);
                        ni1.f23866d.getClass();
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var8, k93Var2, xc1VarM11457a2);
                        tt4.m10372G(qh1Var7, k93Var2, n16VarM6082l4);
                        ml1.m7232t(iHashCode4, k93Var2, qh1Var6, k93Var2);
                        tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P4);
                        ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var2, 1.0f), 148.0f);
                        boolean zM6070f2 = k93Var2.m6070f(bz0Var) | k93Var2.m6070f(y73Var) | k93Var2.m6074h(yp0Var);
                        Object objM6051Q2 = k93Var2.m6051Q();
                        if (zM6070f2 || objM6051Q2 == c0769up) {
                            objM6051Q2 = new C0754ua(bz0Var, y73Var, yp0Var, (byte) 8);
                            k93Var2.m6083l0(objM6051Q2);
                        }
                        k93 k93Var3 = k93Var2;
                        o67.m7806d(yp0Var, ob5VarM7964h, false, (w73) objM6051Q2, k93Var3, 48, 4);
                        lb5 lb5Var3 = lb5Var2;
                        pw8.m8565b(ho0.m4634g(yp0Var.f42176b.f25974b), ni0.m7533T(lb5Var3, 0.0f, 6.0f, 0.0f, 0.0f, 13), bc1.f2451e, qu4.m8959o(12), null, null, cp4.m1997D(k93Var3), 0L, null, null, qu4.m8959o(18), 2, false, 2, 0, null, null, k93Var3, 25008, 25008, 239464);
                        k93Var3.m6090p(true);
                        lb5Var2 = lb5Var3;
                        k93Var2 = k93Var3;
                        itM8190r = it;
                        list2 = list3;
                    }
                    List list4 = list2;
                    k93 k93Var4 = k93Var2;
                    boolean z3 = true;
                    k93Var4.m6090p(false);
                    if (list4.size() == 1) {
                        k93Var4.m6065c0(-1062463610);
                        if (1.0f <= 0.0d) {
                            qy3.m9032a("invalid weight; must be greater than zero");
                        }
                        z3 = true;
                        xo4.m12268c(k93Var4, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                        z = false;
                    } else {
                        z = false;
                        k93Var4.m6065c0(1423392407);
                    }
                    k93Var4.m6090p(z);
                    k93Var4.m6090p(z3);
                    k93Var4.m6090p(z);
                }
                break;
        }
        return dc9Var;
    }
}
