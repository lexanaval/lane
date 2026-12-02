package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z87 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ List f43016i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ lx8 f43017j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lx8 f43018k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ float f43019l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ m83 f43020m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ef5 f43021n;

    public z87(List list, lx8 lx8Var, lx8 lx8Var2, float f, m83 m83Var, ef5 ef5Var) {
        this.f43016i = list;
        this.f43017j = lx8Var;
        this.f43018k = lx8Var2;
        this.f43019l = f;
        this.f43020m = m83Var;
        this.f43021n = ef5Var;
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
            w87 w87Var = (w87) this.f43016i.get(iIntValue);
            k93Var.m6065c0(828634308);
            boolean zBooleanValue = ((Boolean) this.f43021n.getValue()).booleanValue();
            m83 m83Var = this.f43020m;
            boolean zM6070f = k93Var.m6070f(m83Var) | k93Var.m6074h(w87Var);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6070f || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0199fa(m83Var, w87Var, (byte) 18);
                k93Var.m6083l0(objM6051Q);
            }
            f95.m3335c(w87Var, zBooleanValue, this.f43017j, this.f43018k, this.f43019l, (w73) objM6051Q, ob8.m7974r(lb5.f19503i, 164.0f), k93Var, 1572864);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
