package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ri3 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ List f30548i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ hj3 f30549j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ uj7 f30550k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f30551l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ pg7 f30552m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ y73 f30553n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ y73 f30554o;

    public ri3(List list, hj3 hj3Var, uj7 uj7Var, boolean z, pg7 pg7Var, y73 y73Var, y73 y73Var2) {
        this.f30548i = list;
        this.f30549j = hj3Var;
        this.f30550k = uj7Var;
        this.f30551l = z;
        this.f30552m = pg7Var;
        this.f30553n = y73Var;
        this.f30554o = y73Var2;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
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
            yi3 yi3Var = (yi3) this.f30548i.get(iIntValue);
            k93Var.m6065c0(-1252594667);
            jh3 jh3Var = yi3Var.f41909a;
            String str = yi3Var.f41910b;
            String str2 = this.f30549j.f12895b;
            ih3 ih3Var = jh3.Companion;
            xi3.m12187i(jh3Var, str, str2, this.f30550k, this.f30551l, this.f30552m, this.f30553n, this.f30554o, k93Var, 0);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
