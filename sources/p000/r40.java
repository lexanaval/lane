package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r40 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f29956i = 2;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f29957j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ m83 f29958k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ lh6 f29959l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f29960m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f29961n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f29962o;

    public r40(ArrayList arrayList, n83 n83Var, e18 e18Var, m83 m83Var, y73 y73Var, lh6 lh6Var) {
        this.f29957j = arrayList;
        this.f29960m = n83Var;
        this.f29961n = e18Var;
        this.f29958k = m83Var;
        this.f29962o = y73Var;
        this.f29959l = lh6Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        cd8 tc8Var;
        int i3;
        byte b = this.f29956i;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = this.f29962o;
        Object obj6 = this.f29961n;
        List list = this.f29957j;
        Object obj7 = this.f29960m;
        switch (b) {
            case 0:
                pg4 pg4Var = (pg4) obj;
                int iIntValue = ((Number) obj2).intValue();
                k93 k93Var = (k93) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = (k93Var.m6070f(pg4Var) ? 4 : 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= k93Var.m6066d(iIntValue) ? 32 : 16;
                }
                if (k93Var.m6053T(i & 1, (i & 147) != 146)) {
                    l60 l60Var = (l60) list.get(iIntValue);
                    k93Var.m6065c0(742217658);
                    jp8.m5824a((j39) ((List) obj7).get(iIntValue), null, e72.m2831y(-1577216720, new q40((List) obj7, iIntValue, l60Var, (String) obj6, this.f29959l, (kz2) obj5, this.f29958k), k93Var), k93Var, j39.f15649n | 384, 2);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                pg4 pg4Var2 = (pg4) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                k93 k93Var2 = (k93) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (k93Var2.m6070f(pg4Var2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= k93Var2.m6066d(iIntValue3) ? 32 : 16;
                }
                if (!k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    k93Var2.m6056W();
                    return dc9Var;
                }
                wb4 wb4Var = (wb4) list.get(iIntValue3);
                k93Var2.m6065c0(-1842684784);
                if (wb4Var instanceof rb4) {
                    tc8Var = new xc8(((rb4) wb4Var).f30268b);
                } else if (wb4Var instanceof vb4) {
                    tc8Var = new bd8(((vb4) wb4Var).f36830b);
                } else {
                    if (!(wb4Var instanceof ob4)) {
                        fr2.m3615n();
                        return null;
                    }
                    tc8Var = new tc8(((ob4) wb4Var).f25141b);
                }
                bd8 bd8Var = tc8Var instanceof bd8 ? (bd8) tc8Var : null;
                jp8.m5824a(bd8Var != null ? bd8Var.f2533a : null, null, e72.m2831y(-105633761, new o30(tc8Var, (e18) obj7, iIntValue3, this.f29958k, wb4Var, (m83) obj6, (m83) obj5, this.f29959l), k93Var2), k93Var2, j39.f15649n | 384, 2);
                k93Var2.m6090p(false);
                return dc9Var;
            default:
                pg4 pg4Var3 = (pg4) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                k93 k93Var3 = (k93) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = iIntValue6 | (k93Var3.m6070f(pg4Var3) ? 4 : 2);
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= k93Var3.m6066d(iIntValue5) ? 32 : 16;
                }
                if (k93Var3.m6053T(i3 & 1, (i3 & 147) != 146)) {
                    cd8 cd8Var = (cd8) ((ArrayList) list).get(iIntValue5);
                    k93Var3.m6065c0(680473636);
                    bd8 bd8Var2 = cd8Var instanceof bd8 ? (bd8) cd8Var : null;
                    jp8.m5824a(bd8Var2 != null ? bd8Var2.f2533a : null, null, e72.m2831y(588137458, new C0387ke(cd8Var, (n83) obj7, (e18) obj6, this.f29958k, (y73) obj5, this.f29959l, (byte) 1), k93Var3), k93Var3, j39.f15649n | 384, 2);
                    k93Var3.m6090p(false);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
        }
    }

    public r40(List list, e18 e18Var, m83 m83Var, m83 m83Var2, m83 m83Var3, lh6 lh6Var) {
        this.f29957j = list;
        this.f29960m = e18Var;
        this.f29958k = m83Var;
        this.f29961n = m83Var2;
        this.f29962o = m83Var3;
        this.f29959l = lh6Var;
    }

    public r40(List list, List list2, String str, lh6 lh6Var, kz2 kz2Var, m83 m83Var) {
        this.f29957j = list;
        this.f29960m = list2;
        this.f29961n = str;
        this.f29959l = lh6Var;
        this.f29962o = kz2Var;
        this.f29958k = m83Var;
    }
}
