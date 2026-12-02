package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class dd1 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final ee5 f5877i;

    /* JADX INFO: renamed from: j */
    public final g37 f5878j;

    /* JADX INFO: renamed from: k */
    public final boolean f5879k;

    /* JADX INFO: renamed from: l */
    public final String f5880l;

    /* JADX INFO: renamed from: m */
    public final tr7 f5881m;

    /* JADX INFO: renamed from: n */
    public final w73 f5882n;

    /* JADX INFO: renamed from: o */
    public final String f5883o;

    /* JADX INFO: renamed from: p */
    public final w73 f5884p;

    public dd1(w73 w73Var, w73 w73Var2, ee5 ee5Var, g37 g37Var, tr7 tr7Var, String str, String str2, boolean z) {
        this.f5877i = ee5Var;
        this.f5878j = g37Var;
        this.f5879k = z;
        this.f5880l = str;
        this.f5881m = tr7Var;
        this.f5882n = w73Var;
        this.f5883o = str2;
        this.f5884p = w73Var2;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        String str = this.f5880l;
        return new gd1(this.f5882n, this.f5884p, this.f5877i, this.f5878j, this.f5881m, this.f5883o, str, this.f5879k);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        boolean z;
        gd1 gd1Var = (gd1) nb5Var;
        gd1Var.f10893U = true;
        String str = gd1Var.f10891S;
        String str2 = this.f5883o;
        if (!z14.m12812k(str, str2)) {
            gd1Var.f10891S = str2;
            tt4.m10367B(gd1Var);
        }
        boolean z2 = gd1Var.f10892T == null;
        w73 w73Var = this.f5884p;
        if (z2 != (w73Var == null)) {
            gd1Var.m11222s1();
            tt4.m10367B(gd1Var);
            z = true;
        } else {
            z = false;
        }
        gd1Var.f10892T = w73Var;
        boolean z3 = !gd1Var.f37866D ? true : z;
        gd1Var.m11220D1(this.f5877i, this.f5878j, this.f5879k, true, this.f5880l, this.f5881m, this.f5882n);
        if (z3) {
            gd1Var.m4024E1(false);
            gd1Var.m4024E1(true);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dd1.class != obj.getClass()) {
            return false;
        }
        dd1 dd1Var = (dd1) obj;
        return z14.m12812k(this.f5877i, dd1Var.f5877i) && z14.m12812k(this.f5878j, dd1Var.f5878j) && this.f5879k == dd1Var.f5879k && z14.m12812k(this.f5880l, dd1Var.f5880l) && z14.m12812k(this.f5881m, dd1Var.f5881m) && this.f5882n == dd1Var.f5882n && z14.m12812k(this.f5883o, dd1Var.f5883o) && this.f5884p == dd1Var.f5884p;
    }

    public final int hashCode() {
        ee5 ee5Var = this.f5877i;
        int iHashCode = (ee5Var != null ? ee5Var.hashCode() : 0) * 31;
        g37 g37Var = this.f5878j;
        int iHashCode2 = (((Boolean.hashCode(this.f5879k) + ((iHashCode + (g37Var != null ? Float.hashCode(g37Var.f10450a) : 0)) * 31)) * 31) + 1231) * 31;
        String str = this.f5880l;
        int iHashCode3 = (iHashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        tr7 tr7Var = this.f5881m;
        int iHashCode4 = (this.f5882n.hashCode() + ((iHashCode3 + (tr7Var != null ? Integer.hashCode(tr7Var.f34579a) : 0)) * 31)) * 31;
        String str2 = this.f5883o;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        w73 w73Var = this.f5884p;
        return ((iHashCode5 + (w73Var != null ? w73Var.hashCode() : 0)) * 961) + 1231;
    }
}
