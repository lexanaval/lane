package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ch1 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4276i;

    public /* synthetic */ ch1(byte b) {
        this.f4276i = b;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f4276i;
        lb5 lb5Var = lb5.f19503i;
        nn1 nn1Var = null;
        byte b2 = 3;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                k93 k93Var = (k93) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((pg4) obj).getClass();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 129) != 128)) {
                    t40.m10062e(0, k93Var);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((pg4) obj).getClass();
                if ((iIntValue3 & 48) == 0) {
                    iIntValue3 |= k93Var2.m6066d(iIntValue2) ? 32 : 16;
                }
                if (k93Var2.m6053T(iIntValue3 & 1, (iIntValue3 & 145) != 144)) {
                    i60.m4885i(iIntValue2, k93Var2, (iIntValue3 >> 3) & 14);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                bi5 bi5Var = (bi5) obj2;
                k93 k93Var3 = (k93) obj3;
                ((Integer) obj4).getClass();
                ((C0143ds) obj).getClass();
                bi5Var.getClass();
                os5 os5Var = (os5) i15.m4827E(bi5Var, fk7.m3566a(os5.class));
                pk9 pk9VarM13103a = zs4.m13103a(k93Var3);
                if (pk9VarM13103a == null) {
                    fr2.m3619r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return null;
                }
                it5 it5Var = (it5) x11.m11772I(fk7.m3566a(it5.class), pk9VarM13103a.mo1183e(), null, kf2.m6234n(pk9VarM13103a), c84.m1626a(k93Var3), null);
                boolean zM6074h = k93Var3.m6074h(it5Var) | k93Var3.m6074h(os5Var);
                Object objM6051Q = k93Var3.m6051Q();
                if (zM6074h || objM6051Q == ti1.f33974a) {
                    objM6051Q = new C0905yd(it5Var, os5Var, nn1Var, (byte) 7);
                    k93Var3.m6083l0(objM6051Q);
                }
                ni0.m7556k((m83) objM6051Q, k93Var3, dc9Var);
                y95.m12528f(it5Var, k93Var3, 8);
                return dc9Var;
            case 3:
                ((Integer) obj2).getClass();
                k93 k93Var4 = (k93) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((pg4) obj).getClass();
                if (k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 129) != 128)) {
                    ob5 ob5VarM7974r = ob8.m7974r(lb5Var, 164.0f);
                    C0964zz c0964zz = new C0964zz(10.0f, true, new fr2(b2));
                    kx0 kx0Var = fv7.f10117v;
                    xc1 xc1VarM11457a = wc1.m11457a(c0964zz, kx0Var, k93Var4, 6);
                    int iHashCode = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l = k93Var4.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var4, ob5VarM7974r);
                    ni1.f23866d.getClass();
                    k93Var4.m6071f0();
                    boolean z = k93Var4.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var4, xc1VarM11457a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var4, numValueOf);
                    tt4.m10369D(k93Var4);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P);
                    lh3.m6819d(ob8.m7970n(lb5Var, 164.0f), ot7.m8136b(16.0f), k93Var4, 6, 0);
                    xc1 xc1VarM11457a2 = wc1.m11457a(new C0964zz(6.0f, true, new fr2(b2)), kx0Var, k93Var4, 6);
                    int iHashCode2 = Long.hashCode(k93Var4.f17470T);
                    n16 n16VarM6082l2 = k93Var4.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var4, lb5Var);
                    k93Var4.m6071f0();
                    if (k93Var4.f17469S) {
                        k93Var4.m6080k(dc4Var);
                    } else {
                        k93Var4.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var4, xc1VarM11457a2);
                    tt4.m10372G(qh1Var2, k93Var4, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var4, qh1Var3, k93Var4);
                    tt4.m10372G(qh1Var4, k93Var4, ob5VarM11941P2);
                    lh3.m6819d(ob8.m7964h(ob8.m7974r(lb5Var, 132.0f), 15.0f), null, k93Var4, 6, 2);
                    lh3.m6819d(ob8.m7964h(ob8.m7974r(lb5Var, 84.0f), 12.0f), null, k93Var4, 6, 2);
                    k93Var4.m6090p(true);
                    k93Var4.m6090p(true);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 4:
                ((Integer) obj2).intValue();
                k93 k93Var5 = (k93) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((vf4) obj).getClass();
                if (k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 129) != 128)) {
                    y95.m12531i(0, k93Var5);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                k93 k93Var6 = (k93) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((uw5) obj).getClass();
                if (k93Var6.m6053T(iIntValue6 & 1, (iIntValue6 & 129) != 128)) {
                    qz0.m9034a(ob8.m7960d(lb5Var, 1.0f), k93Var6, 6);
                } else {
                    k93Var6.m6056W();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                int iIntValue7 = ((Integer) obj2).intValue();
                k93 k93Var7 = (k93) obj3;
                int iIntValue8 = ((Integer) obj4).intValue();
                ((pg4) obj).getClass();
                if ((iIntValue8 & 48) == 0) {
                    iIntValue8 |= k93Var7.m6066d(iIntValue7) ? 32 : 16;
                }
                if (k93Var7.m6053T(iIntValue8 & 1, (iIntValue8 & 145) != 144)) {
                    c18.m1430l(iIntValue7, k93Var7, (iIntValue8 >> 3) & 14);
                } else {
                    k93Var7.m6056W();
                }
                return dc9Var;
            default:
                return new a56((qo1) obj, (Context) obj2, (k28) obj3, (bt4) obj4);
        }
    }
}
