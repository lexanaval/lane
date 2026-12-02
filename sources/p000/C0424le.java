package p000;

import java.util.List;

/* JADX INFO: renamed from: le */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0424le implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19615i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f19616j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lh6 f19617k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ m83 f19618l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ kz2 f19619m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f19620n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f19621o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f19622p;

    public C0424le(List list, ob5 ob5Var, za4 za4Var, kz2 kz2Var, m83 m83Var, ef5 ef5Var, lh6 lh6Var) {
        this.f19616j = list;
        this.f19620n = ob5Var;
        this.f19621o = za4Var;
        this.f19619m = kz2Var;
        this.f19618l = m83Var;
        this.f19622p = ef5Var;
        this.f19617k = lh6Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f19615i;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = this.f19622p;
        Object obj6 = this.f19621o;
        Object obj7 = this.f19620n;
        List list = this.f19616j;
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
                    ix3 ix3Var = (ix3) list.get(iIntValue);
                    k93Var.m6065c0(-1167706065);
                    jp8.m5824a((j39) ix3Var.f15338b, (ob5) obj7, e72.m2831y(912807483, new C0387ke(ix3Var, (za4) obj6, this.f19619m, this.f19618l, (ef5) obj5, this.f19617k, (byte) 0), k93Var), k93Var, j39.f15649n | 384, 0);
                    k93Var.m6090p(false);
                }
                break;
            default:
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
                    j39 j39Var = (j39) list.get(iIntValue3);
                    k93Var2.m6065c0(-1993709876);
                    jp8.m5824a(j39Var, null, e72.m2831y(2080781220, new o30(j39Var, (String) obj7, this.f19617k, this.f19618l, (List) obj6, iIntValue3, this.f19619m, (y73) obj5), k93Var2), k93Var2, j39.f15649n | 384, 2);
                    k93Var2.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }

    public C0424le(List list, String str, lh6 lh6Var, m83 m83Var, List list2, kz2 kz2Var, y73 y73Var) {
        this.f19616j = list;
        this.f19620n = str;
        this.f19617k = lh6Var;
        this.f19618l = m83Var;
        this.f19621o = list2;
        this.f19619m = kz2Var;
        this.f19622p = y73Var;
    }
}
