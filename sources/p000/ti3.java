package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ti3 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33988i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f33989j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f33990k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f33991l;

    public /* synthetic */ ti3(List list, y73 y73Var, y73 y73Var2, byte b) {
        this.f33988i = b;
        this.f33989j = list;
        this.f33990k = y73Var;
        this.f33991l = y73Var2;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        lb5 lb5Var;
        ob5 ob5VarM2498q;
        byte b = this.f33988i;
        dc9 dc9Var = dc9.f5870a;
        y73 y73Var = this.f33991l;
        y73 y73Var2 = this.f33990k;
        List list = this.f33989j;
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
                    rg3 rg3Var = (rg3) list.get(iIntValue);
                    k93Var.m6065c0(-1206836413);
                    fg3 fg3VarM2634N = dz0.m2634N(rg3Var);
                    lb5 lb5Var2 = lb5.f19503i;
                    C0769up c0769up = ti1.f33974a;
                    if (fg3VarM2634N != null) {
                        k93Var.m6065c0(-1147306796);
                        tr7 tr7Var = new tr7(0);
                        boolean zM6070f = k93Var.m6070f(y73Var2) | k93Var.m6074h(rg3Var);
                        Object objM6051Q = k93Var.m6051Q();
                        if (zM6070f || objM6051Q == c0769up) {
                            objM6051Q = new si3(y73Var2, rg3Var);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ob5VarM2498q = ds7.m2498q(lb5Var2, false, null, tr7Var, (w73) objM6051Q, 11);
                        lb5Var = lb5Var2;
                        k93Var.m6090p(false);
                    } else {
                        lb5Var = lb5Var2;
                        k93Var.m6065c0(-1147304674);
                        k93Var.m6090p(false);
                        ob5VarM2498q = lb5Var;
                    }
                    if (z14.m12812k(rg3Var.f30435b, "banner")) {
                        k93Var.m6065c0(-1206644803);
                        ob5 ob5VarM7974r = ob8.m7974r(lb5Var, 272.0f);
                        boolean zM6074h = k93Var.m6074h(rg3Var) | k93Var.m6070f(y73Var);
                        Object objM6051Q2 = k93Var.m6051Q();
                        if (zM6074h || objM6051Q2 == c0769up) {
                            objM6051Q2 = new si3(rg3Var, y73Var);
                            k93Var.m6083l0(objM6051Q2);
                        }
                        qg3 qg3Var = rg3.Companion;
                        xi3.m12180b(rg3Var, ob5VarM7974r, (w73) objM6051Q2, k93Var, 48);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-1147295999);
                        ob5 ob5VarMo6714D = ob8.m7974r(lb5Var, 164.0f).mo6714D(ob5VarM2498q);
                        qg3 qg3Var2 = rg3.Companion;
                        xi3.m12183e(rg3Var, ob5VarMo6714D, true, k93Var, 384);
                        k93Var.m6090p(false);
                    }
                    k93Var.m6090p(false);
                }
                break;
            case 1:
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? iIntValue4 | (k93Var2.m6070f(pg4Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= k93Var2.m6066d(iIntValue3) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    fq4 fq4Var = (fq4) list.get(iIntValue3);
                    k93Var2.m6065c0(-2014385215);
                    j39 j39VarM6959t = lq4.m6959t(fq4Var.f9802a);
                    k99 k99VarM11780Q = x11.m11780Q(200, 0, null, 6);
                    k99 k99VarM11780Q2 = x11.m11780Q(250, 0, null, 6);
                    k99 k99VarM11780Q3 = x11.m11780Q(150, 0, null, 6);
                    pg4Var2.getClass();
                    jp8.m5824a(j39VarM6959t, ni0.m7533T(pg4.m8419a(lb5.f19503i, k99VarM11780Q, k99VarM11780Q2, k99VarM11780Q3), 12.0f, 0.0f, 0.0f, 0.0f, 14), e72.m2831y(-1106250869, new zq4(fq4Var, y73Var2, y73Var, (byte) 0), k93Var2), k93Var2, j39.f15649n | 384, 0);
                    k93Var2.m6090p(false);
                }
                break;
            default:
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
                    w67 w67Var = (w67) list.get(iIntValue5);
                    k93Var3.m6065c0(-1006444538);
                    e77.m2837d(w67Var, y73Var2, y73Var, k93Var3, 8);
                    k93Var3.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
