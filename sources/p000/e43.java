package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e43 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7093i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f7094j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ List f7095k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f7096l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f7097m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f7098n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f7099o;

    public /* synthetic */ e43(yi4 yi4Var, List list, Map map, boolean z, Set set, y73 y73Var) {
        this.f7096l = yi4Var;
        this.f7095k = list;
        this.f7097m = map;
        this.f7094j = z;
        this.f7098n = set;
        this.f7099o = y73Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        ko5 ko5Var;
        pr3 pr3VarM8125e;
        byte b = this.f7093i;
        byte b2 = 3;
        C0769up c0769up = ti1.f33974a;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f7099o;
        Object obj5 = this.f7098n;
        Object obj6 = this.f7097m;
        Object obj7 = this.f7096l;
        switch (b) {
            case 0:
                yi4 yi4Var = (yi4) obj7;
                Map map = (Map) obj6;
                Set set = (Set) obj5;
                y73 y73Var = (y73) obj4;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else {
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                    iw5 iw5VarM7564o = ni0.m7564o(2, 24.0f);
                    C0964zz c0964zz = new C0964zz(6.0f, true, new fr2(b2));
                    List list = this.f7095k;
                    boolean zM6074h = k93Var.m6074h(list) | k93Var.m6074h(map);
                    boolean z = this.f7094j;
                    boolean zM6072g = zM6074h | k93Var.m6072g(z) | k93Var.m6074h(set) | k93Var.m6070f(y73Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6072g || objM6051Q == c0769up) {
                        objM6051Q = new h43((byte) 0, list, map, set, y73Var, z);
                        k93Var.m6083l0(objM6051Q);
                    }
                    zl5.m13027f(ob5VarM7962f, yi4Var, iw5VarM7564o, c0964zz, null, null, false, null, (y73) objM6051Q, k93Var, 24966, 488);
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 22.0f));
                }
                break;
            default:
                ko5 ko5Var2 = (ko5) obj7;
                ef5 ef5Var = (ef5) obj6;
                jg8 jg8Var = (jg8) obj5;
                ef5 ef5Var2 = (ef5) obj4;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((InterfaceC0883xs) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    if (ko5Var2 == null) {
                        ko5Var = (ko5) ef5Var2.getValue();
                        if (ko5Var == null) {
                        }
                    } else {
                        ko5Var = ko5Var2;
                    }
                    ob5 ob5VarM11969p = C0863x8.m11969p(lb5Var, jo7.m5801h(4279703319L), ot7.f26218a);
                    boolean z2 = this.f7094j;
                    boolean z3 = (ko5Var2 == null || z2) ? false : true;
                    String strM5641b = jd4.m5641b(mc4.f21585Z6, new Object[0]);
                    tr7 tr7Var = new tr7(0);
                    boolean zM6070f = k93Var2.m6070f(ef5Var) | k93Var2.m6070f(jg8Var);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6070f || objM6051Q2 == c0769up) {
                        objM6051Q2 = new qh5((Object) jg8Var, (Object) ef5Var, (byte) 21);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    ob5 ob5VarM7530Q = ni0.m7530Q(ob8.m7966j(qp4.m8834C(ob5VarM11969p, 0.0f, z3, strM5641b, tr7Var, (w73) objM6051Q2, 1), 50.0f, 0.0f, 2), 14.0f, 8.0f);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(8.0f, true, new fr2(b2)), fv7.f10115t, k93Var2, 54);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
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
                    hq6.m4694z(ko5Var.f18373a, ob8.m7970n(lb5Var, 24.0f), false, k93Var2, 432);
                    String strM5641b2 = jd4.m5641b(mc4.f21408N9, new Object[0]);
                    long j = bc1.f2451e;
                    pw8.m8565b(strM5641b2, new if4(1.0f, false), j, qu4.m8959o(14), null, p13.f26603o, cp4.m1997D(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var2, 1597824, 24960, 241448);
                    if (z2 && this.f7095k.isEmpty()) {
                        k93Var2.m6065c0(-1942310237);
                        la7.m6675a(ob8.m7970n(lb5Var, 14.0f), j, 1.5f, 0L, 0, 0.0f, k93Var2, 438, 56);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(-1942163669);
                        if (ko5Var.f18374b) {
                            pr3VarM8125e = a25.f77m;
                            if (pr3VarM8125e == null) {
                                or3 or3Var = new or3("Filled.ArrowUpward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i = hi9.f12865a;
                                te8 te8Var = new te8(bc1.f2448b);
                                vk1 vk1Var = new vk1((byte) 14);
                                vk1Var.m11052F(4.0f, 12.0f);
                                vk1Var.m11050D(1.41f, 1.41f);
                                vk1Var.m11049C(11.0f, 7.83f);
                                vk1Var.m11060N(20.0f);
                                vk1Var.m11048B(2.0f);
                                vk1Var.m11060N(7.83f);
                                vk1Var.m11050D(5.58f, 5.59f);
                                vk1Var.m11049C(20.0f, 12.0f);
                                vk1Var.m11050D(-8.0f, -8.0f);
                                vk1Var.m11050D(-8.0f, 8.0f);
                                vk1Var.m11064w();
                                or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                                pr3VarM8125e = or3Var.m8125e();
                                a25.f77m = pr3VarM8125e;
                            }
                        } else {
                            pr3VarM8125e = yb4.f41638n;
                            if (pr3VarM8125e == null) {
                                or3 or3Var2 = new or3("Filled.ArrowDownward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                int i2 = hi9.f12865a;
                                te8 te8Var2 = new te8(bc1.f2448b);
                                vk1 vk1Var2 = new vk1((byte) 14);
                                vk1Var2.m11052F(20.0f, 12.0f);
                                vk1Var2.m11050D(-1.41f, -1.41f);
                                vk1Var2.m11049C(13.0f, 16.17f);
                                vk1Var2.m11060N(4.0f);
                                vk1Var2.m11048B(-2.0f);
                                vk1Var2.m11061O(12.17f);
                                vk1Var2.m11050D(-5.58f, -5.59f);
                                vk1Var2.m11049C(4.0f, 12.0f);
                                vk1Var2.m11050D(8.0f, 8.0f);
                                vk1Var2.m11050D(8.0f, -8.0f);
                                vk1Var2.m11064w();
                                or3.m8122d(or3Var2, (ArrayList) vk1Var2.f37208i, te8Var2);
                                pr3VarM8125e = or3Var2.m8125e();
                                yb4.f41638n = pr3VarM8125e;
                            }
                        }
                        lq3.m6935a(pr3VarM8125e, null, ob8.m7970n(lb5Var, 14.0f), j, k93Var2, 3504, 0);
                        k93Var2.m6090p(false);
                    }
                    k93Var2.m6090p(true);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ e43(ko5 ko5Var, boolean z, ef5 ef5Var, jg8 jg8Var, ef5 ef5Var2, List list) {
        this.f7096l = ko5Var;
        this.f7094j = z;
        this.f7097m = ef5Var;
        this.f7098n = jg8Var;
        this.f7099o = ef5Var2;
        this.f7095k = list;
    }
}
