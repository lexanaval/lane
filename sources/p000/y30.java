package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y30 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41243i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f41244j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f41245k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f41246l;

    public y30(List list, y73 y73Var, boolean z) {
        this.f41243i = (byte) 0;
        this.f41244j = list;
        this.f41246l = y73Var;
        this.f41245k = z;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f41243i;
        boolean z = this.f41245k;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        List list = this.f41244j;
        y73 y73Var = this.f41246l;
        byte b2 = 0;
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
                    wa4 wa4Var = (wa4) list.get(iIntValue);
                    k93Var.m6065c0(-356766348);
                    boolean zM6070f = k93Var.m6070f(y73Var) | k93Var.m6074h(wa4Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new C0199fa(y73Var, wa4Var, (byte) 3);
                        k93Var.m6083l0(objM6051Q);
                    }
                    int i2 = z30.f42779b;
                    ob5 ob5VarM7974r = ob8.m7974r(lb5.f19503i, 132.0f);
                    va4 va4Var = wa4.Companion;
                    z30.m12871a(wa4Var, (w73) objM6051Q, this.f41245k, ob5VarM7974r, k93Var, 3072);
                    k93Var.m6090p(false);
                }
                break;
            case 1:
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i3 = (iIntValue4 & 6) == 0 ? (k93Var2.m6070f(pg4Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i3 |= k93Var2.m6066d(iIntValue3) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    k93Var2.m6056W();
                } else {
                    eb2 eb2Var = (eb2) list.get(iIntValue3);
                    k93Var2.m6065c0(-1927547518);
                    boolean zM6070f2 = k93Var2.m6070f(y73Var) | k93Var2.m6074h(eb2Var);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0199fa(y73Var, eb2Var, (byte) 12);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    cq5.m2053a(eb2Var, z, (w73) objM6051Q2, k93Var2, eb2.f7410f);
                    k93Var2.m6090p(false);
                }
                break;
            default:
                pg4 pg4Var3 = (pg4) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                k93 k93Var3 = (k93) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                int i4 = (iIntValue6 & 6) == 0 ? (k93Var3.m6070f(pg4Var3) ? 4 : 2) | iIntValue6 : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i4 |= k93Var3.m6066d(iIntValue5) ? 32 : 16;
                }
                if (!k93Var3.m6053T(i4 & 1, (i4 & 147) != 146)) {
                    k93Var3.m6056W();
                } else {
                    C0716t9 c0716t9 = (C0716t9) ((ArrayList) list).get(iIntValue5);
                    k93Var3.m6065c0(859063035);
                    boolean z2 = !z;
                    boolean zM6070f3 = k93Var3.m6070f(y73Var) | k93Var3.m6070f(c0716t9);
                    Object objM6051Q3 = k93Var3.m6051Q();
                    if (zM6070f3 || objM6051Q3 == c0769up) {
                        objM6051Q3 = new C0199fa(y73Var, c0716t9, b2);
                        k93Var3.m6083l0(objM6051Q3);
                    }
                    AbstractC0310ia.m4921a(c0716t9, z2, (w73) objM6051Q3, k93Var3, 0);
                    k93Var3.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ y30(List list, boolean z, y73 y73Var, byte b) {
        this.f41243i = b;
        this.f41244j = list;
        this.f41245k = z;
        this.f41246l = y73Var;
    }
}
