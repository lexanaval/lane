package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pj6 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ List f27387i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ uj6 f27388j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f27389k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f27390l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ y73 f27391m;

    public pj6(List list, uj6 uj6Var, boolean z, boolean z2, y73 y73Var) {
        this.f27387i = list;
        this.f27388j = uj6Var;
        this.f27389k = z;
        this.f27390l = z2;
        this.f27391m = y73Var;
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
            j39 j39Var = (j39) this.f27387i.get(iIntValue);
            k93Var.m6065c0(-1604242294);
            s39 s39VarM6950j = lq4.m6950j(j39Var);
            uj6 uj6Var = this.f27388j;
            boolean zContains = uj6Var.f35783d.contains(s39VarM6950j);
            boolean z = this.f27389k && (!this.f27390l || uj6Var.f35784e.contains(s39VarM6950j));
            y73 y73Var = this.f27391m;
            boolean zM6070f = k93Var.m6070f(y73Var) | k93Var.m6074h(s39VarM6950j);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0199fa(y73Var, s39VarM6950j, (byte) 14);
                k93Var.m6083l0(objM6051Q);
            }
            qj6.m8734h(j39Var, zContains, z, (w73) objM6051Q, k93Var, j39.f15649n);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
