package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pp0 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27618i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f27619j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f27620k;

    public /* synthetic */ pp0(List list, Object obj, byte b) {
        this.f27618i = b;
        this.f27619j = list;
        this.f27620k = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v18 */
    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        ?? r11;
        byte b = this.f27618i;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = ti1.f33974a;
        List list = this.f27619j;
        Object obj6 = this.f27620k;
        switch (b) {
            case 0:
                qh1 qh1Var = fv7.f10073D;
                qh1 qh1Var2 = fv7.f10076G;
                qh1 qh1Var3 = fv7.f10074E;
                qh1 qh1Var4 = fv7.f10075F;
                pg4 pg4Var = (pg4) obj;
                int iIntValue = ((Number) obj2).intValue();
                k93 k93Var = (k93) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i2 = (iIntValue2 & 6) == 0 ? iIntValue2 | (k93Var.m6070f(pg4Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= k93Var.m6066d(iIntValue) ? 32 : 16;
                }
                if (!k93Var.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    k93Var.m6056W();
                } else {
                    rp0 rp0Var = (rp0) list.get(iIntValue);
                    k93Var.m6065c0(1894652137);
                    lb5 lb5Var = lb5.f19503i;
                    ob5 ob5VarM7531R = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 22.0f, 0.0f, 2);
                    C0890xz c0890xz = r00.f29642c;
                    kx0 kx0Var = fv7.f10117v;
                    xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var, 0);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    boolean z = k93Var.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
                    tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
                    ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
                    tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
                    if (iIntValue > 0 || !((bp0) obj6).f3060c.isEmpty()) {
                        i = 0;
                        k93Var.m6065c0(-1706930510);
                        fy5.m3815d(null, 0.0f, qp0.f29175c, k93Var, 384, 3);
                        wv8.m11689h(lb5Var, 24.0f, k93Var, false);
                    } else {
                        k93Var.m6065c0(-1706782516);
                        i = 0;
                        k93Var.m6090p(false);
                    }
                    dl8 dl8Var = rp0Var.f30907a;
                    List list2 = rp0Var.f30911e;
                    List list3 = rp0Var.f30909c;
                    List list4 = rp0Var.f30908b;
                    String strM2880a = ec4.m2880a(dl8Var, new Object[i], k93Var);
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                    Object objM6051Q = k93Var.m6051Q();
                    if (objM6051Q == obj5) {
                        objM6051Q = C0767un.f35896k;
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM2744b = e38.m2744b(ob5VarM7962f, i, (y73) objM6051Q);
                    fu0 fu0Var = rp0Var.f30910d;
                    pw8.m8565b(strM2880a, ob5VarM2744b, fu0Var != null ? jo7.m5809p(fu0Var) : bc1.f2451e, qu4.m8959o(16), null, null, cp4.m1996C(k93Var), 0L, null, null, qu4.m8959o(25), 0, false, 0, 0, null, null, k93Var, 24576, 48, 259944);
                    if (list4.isEmpty()) {
                        k93Var.m6065c0(-1706119860);
                        k93Var.m6090p(false);
                    } else {
                        tc5.m10179v(k93Var, -1706264010, lb5Var, 20.0f, k93Var);
                        qp0.m8828f(list4, null, k93Var, 0, 2);
                        k93Var.m6090p(false);
                    }
                    if (list3.isEmpty()) {
                        r11 = 0;
                        k93Var.m6065c0(-1705469108);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-1706042825);
                        xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 24.0f));
                        xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(3.0f, true, new fr2((byte) 3)), kx0Var, k93Var, 6);
                        int iHashCode2 = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l2 = k93Var.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, lb5Var);
                        k93Var.m6071f0();
                        if (k93Var.f17469S) {
                            k93Var.m6080k(dc4Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a2);
                        tt4.m10372G(qh1Var3, k93Var, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var, qh1Var2, k93Var);
                        Iterator itM8190r = ov6.m8190r(k93Var, ob5VarM11941P2, qh1Var, 1846153912, list3);
                        while (itM8190r.hasNext()) {
                            dl8 dl8Var2 = (dl8) itM8190r.next();
                            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var, 1.0f);
                            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10114s, k93Var, 0);
                            int iHashCode3 = Long.hashCode(k93Var.f17470T);
                            n16 n16VarM6082l3 = k93Var.m6082l();
                            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7962f2);
                            ni1.f23866d.getClass();
                            k93Var.m6071f0();
                            if (k93Var.f17469S) {
                                k93Var.m6080k(dc4Var);
                            } else {
                                k93Var.m6089o0();
                            }
                            tt4.m10372G(qh1Var4, k93Var, cu7VarM628a);
                            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l3);
                            ml1.m7232t(iHashCode3, k93Var, qh1Var2, k93Var);
                            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P3);
                            qp0.m8827e(54, 0, k93Var, ob8.m7974r(lb5Var, 18.0f), "•");
                            qp0.m8827e(0, 0, k93Var, new if4(1.0f, true), ec4.m2880a(dl8Var2, new Object[0], k93Var));
                            k93Var.m6090p(true);
                        }
                        r11 = 0;
                        ov6.m8196x(k93Var, false, true, false);
                    }
                    if (list2.isEmpty()) {
                        k93Var.m6065c0(-1705242932);
                        k93Var.m6090p(r11);
                    } else {
                        tc5.m10179v(k93Var, -1705394770, lb5Var, 26.0f, k93Var);
                        qp0.m8828f(list2, null, k93Var, r11, 2);
                        k93Var.m6090p(r11);
                    }
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 24.0f));
                    k93Var.m6090p(true);
                    k93Var.m6090p(r11);
                }
                break;
            default:
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                ef5 ef5Var = (ef5) obj6;
                int i3 = (iIntValue4 & 6) == 0 ? (k93Var2.m6070f(pg4Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i3 |= k93Var2.m6066d(iIntValue3) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    ox5 ox5Var = (ox5) list.get(iIntValue3);
                    k93Var2.m6065c0(-1421876939);
                    String str = (String) ox5Var.f26456i;
                    String str2 = (String) ox5Var.f26457j;
                    boolean zM12812k = z14.m12812k((String) ef5Var.getValue(), str);
                    boolean zM6070f = k93Var2.m6070f(ef5Var) | k93Var2.m6070f(str);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q2 == obj5) {
                        objM6051Q2 = new C0199fa(str, ef5Var, (byte) 23);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    le9.m6786a(str2, zM12812k, (w73) objM6051Q2, k93Var2, 0);
                    k93Var2.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
