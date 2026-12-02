package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class aq5 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ j39 f1483i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ lh6 f1484j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f1485k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f1486l;

    public aq5(j39 j39Var, lh6 lh6Var, boolean z, y73 y73Var) {
        this.f1483i = j39Var;
        this.f1484j = lh6Var;
        this.f1485k = z;
        this.f1486l = y73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        k93 k93Var = (k93) obj;
        int iIntValue = ((Number) obj2).intValue();
        boolean z = false;
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
            j39 j39Var = this.f1483i;
            lh6 lh6Var = this.f1484j;
            if (lh6Var != null && lh6Var.m6821a(j39Var)) {
                z = true;
            }
            y73 y73Var = this.f1486l;
            boolean zM6070f = k93Var.m6070f(y73Var);
            j39 j39Var2 = this.f1483i;
            boolean zM6074h = zM6070f | k93Var.m6074h(j39Var2);
            Object objM6051Q = k93Var.m6051Q();
            if (zM6074h || objM6051Q == ti1.f33974a) {
                objM6051Q = new C0199fa(y73Var, j39Var2, (byte) 11);
                k93Var.m6083l0(objM6051Q);
            }
            cq5.m2057e(j39Var, z, this.f1485k, (w73) objM6051Q, k93Var, j39.f15649n);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
