package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wi3 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ List f38797i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f38798j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ jh3 f38799k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f38800l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ uj7 f38801m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f38802n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ pg7 f38803o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ y73 f38804p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ y73 f38805q;

    public wi3(List list, String str, jh3 jh3Var, String str2, uj7 uj7Var, boolean z, pg7 pg7Var, y73 y73Var, y73 y73Var2) {
        this.f38797i = list;
        this.f38798j = str;
        this.f38799k = jh3Var;
        this.f38800l = str2;
        this.f38801m = uj7Var;
        this.f38802n = z;
        this.f38803o = pg7Var;
        this.f38804p = y73Var;
        this.f38805q = y73Var2;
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
            rg3 rg3Var = (rg3) this.f38797i.get(iIntValue);
            k93Var.m6065c0(61830622);
            String str = this.f38799k.f16236a;
            ob5 ob5VarM7974r = ob8.m7974r(lb5.f19503i, z14.m12812k(rg3Var.f30435b, "banner") ? 272.0f : 164.0f);
            qg3 qg3Var = rg3.Companion;
            xi3.m12181c(rg3Var, this.f38798j, str, this.f38800l, this.f38801m, this.f38802n, this.f38803o, this.f38804p, this.f38805q, ob5VarM7974r, true, k93Var, 0);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
