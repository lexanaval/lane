package p000;

import java.util.List;

/* JADX INFO: renamed from: ud */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0757ud implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35436i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f35437j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f35438k;

    public /* synthetic */ C0757ud(List list, y73 y73Var, byte b) {
        this.f35436i = b;
        this.f35437j = list;
        this.f35438k = y73Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f35436i;
        lb5 lb5Var = lb5.f19503i;
        C0769up c0769up = ti1.f33974a;
        dc9 dc9Var = dc9.f5870a;
        List list = this.f35437j;
        y73 y73Var = this.f35438k;
        byte b2 = 2;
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
                    ol7 ol7Var = (ol7) list.get(iIntValue);
                    k93Var.m6065c0(-193765844);
                    ob5 ob5VarM7974r = ob8.m7974r(lb5Var, 132.0f);
                    tr7 tr7Var = new tr7(0);
                    boolean zM6070f = k93Var.m6070f(y73Var) | k93Var.m6074h(ol7Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new C0199fa(y73Var, ol7Var, b2);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM2498q = ds7.m2498q(ob5VarM7974r, false, null, tr7Var, (w73) objM6051Q, 11);
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2498q);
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
                    AbstractC0498ne.m7488r(ol7Var.f25853c, ob8.m7970n(lb5Var, 132.0f), 22.0f, false, k93Var, 432, 8);
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 8.0f));
                    pw8.m8565b(ol7Var.f25852b, yb4.m12582l(ob8.m7962f(lb5Var, 1.0f), Integer.MAX_VALUE, new pv0(24.0f, (byte) 0)), bc1.f2451e, qu4.m8959o(15), null, null, cp4.m1996C(k93Var), 0L, null, null, 0L, 1, false, 1, 0, null, null, k93Var, 24960, 28032, 233320);
                    xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 4.0f));
                    pw8.m8565b(ol7Var.f25854d, null, AbstractC0498ne.f23708b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                    k93Var.m6090p(true);
                    k93Var.m6090p(false);
                }
                break;
            case 1:
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? (k93Var2.m6070f(pg4Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= k93Var2.m6066d(iIntValue3) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    rl7 rl7Var = (rl7) list.get(iIntValue3);
                    k93Var2.m6065c0(40384620);
                    o99.m7872r(rl7Var, y73Var, k93Var2, 0);
                    k93Var2.m6090p(false);
                }
                break;
            case 2:
                pg4 pg4Var3 = (pg4) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                k93 k93Var3 = (k93) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                int i3 = (iIntValue6 & 6) == 0 ? (k93Var3.m6070f(pg4Var3) ? 4 : 2) | iIntValue6 : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i3 |= k93Var3.m6066d(iIntValue5) ? 32 : 16;
                }
                if (!k93Var3.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    k93Var3.m6056W();
                } else {
                    lr0 lr0Var = (lr0) list.get(iIntValue5);
                    k93Var3.m6065c0(-1480737174);
                    xr0.m12305a(lr0Var, y73Var, k93Var3, 0);
                    k93Var3.m6090p(false);
                }
                break;
            case 3:
                pg4 pg4Var4 = (pg4) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                k93 k93Var4 = (k93) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                int i4 = (iIntValue8 & 6) == 0 ? (k93Var4.m6070f(pg4Var4) ? 4 : 2) | iIntValue8 : iIntValue8;
                if ((iIntValue8 & 48) == 0) {
                    i4 |= k93Var4.m6066d(iIntValue7) ? 32 : 16;
                }
                if (!k93Var4.m6053T(i4 & 1, (i4 & 147) != 146)) {
                    k93Var4.m6056W();
                } else {
                    String str = (String) list.get(iIntValue7);
                    k93Var4.m6065c0(-877641422);
                    boolean zM6070f2 = k93Var4.m6070f(y73Var) | k93Var4.m6070f(str);
                    Object objM6051Q2 = k93Var4.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0199fa(y73Var, str, (byte) 19);
                        k93Var4.m6083l0(objM6051Q2);
                    }
                    c18.m1429k(str, (w73) objM6051Q2, k93Var4, 0);
                    k93Var4.m6090p(false);
                }
                break;
            default:
                vf4 vf4Var = (vf4) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                k93 k93Var5 = (k93) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                int i5 = (iIntValue10 & 6) == 0 ? iIntValue10 | (k93Var5.m6070f(vf4Var) ? 4 : 2) : iIntValue10;
                if ((iIntValue10 & 48) == 0) {
                    i5 |= k93Var5.m6066d(iIntValue9) ? 32 : 16;
                }
                if (!k93Var5.m6053T(i5 & 1, (i5 & 147) != 146)) {
                    k93Var5.m6056W();
                } else {
                    yp0 yp0Var = (yp0) list.get(iIntValue9);
                    k93Var5.m6065c0(-1840276497);
                    ob5 ob5VarM771i = b04.m771i(ob8.m7962f(lb5Var, 1.0f), 0.8f);
                    boolean zM6070f3 = k93Var5.m6070f(y73Var) | k93Var5.m6074h(yp0Var);
                    Object objM6051Q3 = k93Var5.m6051Q();
                    if (zM6070f3 || objM6051Q3 == c0769up) {
                        objM6051Q3 = new k67(y73Var, yp0Var, (byte) 2);
                        k93Var5.m6083l0(objM6051Q3);
                    }
                    le9.m6791f(yp0Var, ob5VarM771i, (w73) objM6051Q3, k93Var5, 48);
                    k93Var5.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
