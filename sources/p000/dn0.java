package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dn0 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6390i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f6391j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ rn0 f6392k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f6393l;

    public /* synthetic */ dn0(List list, rn0 rn0Var, y73 y73Var, byte b) {
        this.f6390i = b;
        this.f6391j = list;
        this.f6392k = rn0Var;
        this.f6393l = y73Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f6390i;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        rn0 rn0Var = this.f6392k;
        List list = this.f6391j;
        y73 y73Var = this.f6393l;
        lb5 lb5Var = lb5.f19503i;
        byte b2 = 4;
        switch (b) {
            case 0:
                pg4 pg4Var = (pg4) obj;
                int iIntValue = ((Number) obj2).intValue();
                k93 k93Var = (k93) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? iIntValue2 | (k93Var.m6070f(pg4Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= k93Var.m6066d(iIntValue) ? 32 : 16;
                }
                if (!k93Var.m6053T(i & 1, (i & 147) != 146)) {
                    k93Var.m6056W();
                } else {
                    kl0 kl0Var = (kl0) list.get(iIntValue);
                    k93Var.m6065c0(-1629322794);
                    List list2 = (List) rn0Var.f30791o.get(kl0Var.f18227a);
                    if (list2 == null) {
                        list2 = wn2.f38991i;
                    }
                    List list3 = list2;
                    ob5 ob5VarM7531R = ni0.m7531R(lb5Var, 20.0f, 0.0f, 2);
                    boolean zM6070f = k93Var.m6070f(y73Var) | k93Var.m6074h(kl0Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new C0199fa(y73Var, kl0Var, b2);
                        k93Var.m6083l0(objM6051Q);
                    }
                    gn0.m4169e(kl0Var, list3, ob5VarM7531R, (w73) objM6051Q, k93Var, 384);
                    k93Var.m6090p(false);
                }
                break;
            default:
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? iIntValue4 | (k93Var2.m6070f(pg4Var2) ? (byte) 4 : (byte) 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= k93Var2.m6066d(iIntValue3) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    List list4 = (List) list.get(iIntValue3);
                    k93Var2.m6065c0(-1642048585);
                    ob5 ob5VarM7531R2 = ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 20.0f, 0.0f, 2);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(16.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var2, 6);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R2);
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
                    Iterator itM8190r = ov6.m8190r(k93Var2, ob5VarM11941P, fv7.f10073D, -1044941013, list4);
                    while (itM8190r.hasNext()) {
                        lo0 lo0Var = (lo0) itM8190r.next();
                        String str = (String) rn0Var.f30790n.get(lo0Var.f20109d.f30860n);
                        if (1.0f <= 0.0d) {
                            qy3.m9032a("invalid weight; must be greater than zero");
                        }
                        if4 if4Var = new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        boolean zM6070f2 = k93Var2.m6070f(y73Var) | k93Var2.m6074h(lo0Var);
                        Object objM6051Q2 = k93Var2.m6051Q();
                        if (zM6070f2 || objM6051Q2 == c0769up) {
                            objM6051Q2 = new C0199fa(y73Var, lo0Var, (byte) 5);
                            k93Var2.m6083l0(objM6051Q2);
                        }
                        gn0.m4170f(lo0Var, str, if4Var, (w73) objM6051Q2, k93Var2, 8);
                    }
                    k93Var2.m6090p(false);
                    if (list4.size() == 1) {
                        k93Var2.m6065c0(-1044934591);
                        if (1.0f <= 0.0d) {
                            qy3.m9032a("invalid weight; must be greater than zero");
                        }
                        xo4.m12268c(k93Var2, new if4(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                    } else {
                        k93Var2.m6065c0(1966791996);
                    }
                    k93Var2.m6090p(false);
                    k93Var2.m6090p(true);
                    k93Var2.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
