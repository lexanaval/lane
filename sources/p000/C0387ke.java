package p000;

/* JADX INFO: renamed from: ke */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0387ke implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17705i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ m83 f17706j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lh6 f17707k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f17708l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f17709m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f17710n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f17711o;

    public /* synthetic */ C0387ke(Object obj, Object obj2, Object obj3, m83 m83Var, Object obj4, lh6 lh6Var, byte b) {
        this.f17705i = b;
        this.f17708l = obj;
        this.f17709m = obj2;
        this.f17710n = obj3;
        this.f17706j = m83Var;
        this.f17711o = obj4;
        this.f17707k = lh6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17705i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f17711o;
        C0769up c0769up = ti1.f33974a;
        Object obj4 = this.f17709m;
        Object obj5 = this.f17710n;
        m83 m83Var = this.f17706j;
        Object obj6 = this.f17708l;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Number) obj2).intValue();
                ef5 ef5Var = (ef5) obj3;
                kz2 kz2Var = (kz2) obj5;
                ix3 ix3Var = (ix3) obj6;
                Object obj7 = ix3Var.f15338b;
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    j39 j39Var = (j39) obj7;
                    String str = ((za4) obj4).f43076e;
                    boolean zM6074h = k93Var.m6074h(kz2Var) | k93Var.m6070f(m83Var) | k93Var.m6074h(ix3Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6074h || objM6051Q == c0769up) {
                        objM6051Q = new C0754ua(kz2Var, m83Var, ix3Var, (byte) 1);
                        k93Var.m6083l0(objM6051Q);
                    }
                    w73 w73Var = (w73) objM6051Q;
                    boolean zM6074h2 = k93Var.m6074h(kz2Var) | k93Var.m6070f(ef5Var) | k93Var.m6074h(ix3Var);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6074h2 || objM6051Q2 == c0769up) {
                        objM6051Q2 = new C0754ua(kz2Var, ix3Var, ef5Var, (byte) 2);
                        k93Var.m6083l0(objM6051Q2);
                    }
                    w73 w73Var2 = (w73) objM6051Q2;
                    lh6 lh6Var = this.f17707k;
                    AbstractC0498ne.m7490t(j39.f15649n, w73Var, w73Var2, k93Var, j39Var, str, lh6Var != null && lh6Var.m6821a((j39) obj7));
                }
                break;
            default:
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                e18 e18Var = (e18) obj5;
                n83 n83Var = (n83) obj4;
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    cd8 cd8Var = (cd8) obj6;
                    boolean zM6074h3 = k93Var2.m6074h(cd8Var) | k93Var2.m6070f(n83Var) | k93Var2.m6074h(e18Var) | k93Var2.m6070f(m83Var);
                    cd8 cd8Var2 = (cd8) obj6;
                    Object objM6051Q3 = k93Var2.m6051Q();
                    if (zM6074h3 || objM6051Q3 == c0769up) {
                        objM6051Q3 = new v08(cd8Var2, n83Var, e18Var, m83Var);
                        k93Var2.m6083l0(objM6051Q3);
                    }
                    c18.m1420b(cd8Var, (w73) objM6051Q3, null, false, (y73) obj3, this.f17707k, k93Var2, 0, 12);
                }
                break;
        }
        return dc9Var;
    }
}
