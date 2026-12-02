package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dm6 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6380i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f6381j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ fm6 f6382k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f6383l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ef5 f6384m;

    public /* synthetic */ dm6(List list, fm6 fm6Var, y73 y73Var, ef5 ef5Var, byte b) {
        this.f6380i = b;
        this.f6381j = list;
        this.f6382k = fm6Var;
        this.f6383l = y73Var;
        this.f6384m = ef5Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f6380i;
        dc9 dc9Var = dc9.f5870a;
        C0769up c0769up = ti1.f33974a;
        List list = this.f6381j;
        ef5 ef5Var = this.f6384m;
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
                    re9 re9Var = (re9) list.get(iIntValue);
                    k93Var.m6065c0(254072761);
                    boolean zM6070f = k93Var.m6070f(ef5Var) | k93Var.m6074h(re9Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new C0199fa(re9Var, ef5Var, (byte) 16);
                        k93Var.m6083l0(objM6051Q);
                    }
                    sd5.m9737j(re9Var, this.f6382k, this.f6383l, (w73) objM6051Q, k93Var, re9.f30381p | (fm6.f9600p << 3));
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
                    d16 d16Var = (d16) list.get(iIntValue3);
                    k93Var2.m6065c0(-1076068127);
                    boolean zM6070f2 = k93Var2.m6070f(ef5Var) | k93Var2.m6074h(d16Var);
                    Object objM6051Q2 = k93Var2.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0199fa(d16Var, ef5Var, (byte) 15);
                        k93Var2.m6083l0(objM6051Q2);
                    }
                    sd5.m9738k(d16Var, this.f6382k, this.f6383l, (w73) objM6051Q2, k93Var2, d16.f5357e | (fm6.f9600p << 3));
                    k93Var2.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
