package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t10 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33209i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f33210j;

    public /* synthetic */ t10(List list, byte b) {
        this.f33209i = b;
        this.f33210j = list;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f33209i;
        dc9 dc9Var = dc9.f5870a;
        List list = this.f33210j;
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
                    w00 w00Var = (w00) list.get(iIntValue);
                    k93Var.m6065c0(518660585);
                    fy5.m3826o(w00Var, k93Var, w00.f37885e);
                    k93Var.m6090p(false);
                }
                break;
            default:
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
                    h46 h46Var = (h46) list.get(iIntValue3);
                    k93Var2.m6065c0(-1270585340);
                    kg3.m6289l(h46Var, k93Var2, 0);
                    k93Var2.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
