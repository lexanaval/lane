package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hx8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final String f13447i;

    /* JADX INFO: renamed from: j */
    public final lx8 f13448j;

    /* JADX INFO: renamed from: k */
    public final j03 f13449k;

    /* JADX INFO: renamed from: l */
    public final int f13450l;

    /* JADX INFO: renamed from: m */
    public final boolean f13451m;

    /* JADX INFO: renamed from: n */
    public final int f13452n;

    /* JADX INFO: renamed from: o */
    public final int f13453o;

    /* JADX INFO: renamed from: p */
    public final lc1 f13454p;

    public hx8(String str, lx8 lx8Var, j03 j03Var, int i, boolean z, int i2, int i3, lc1 lc1Var) {
        this.f13447i = str;
        this.f13448j = lx8Var;
        this.f13449k = j03Var;
        this.f13450l = i;
        this.f13451m = z;
        this.f13452n = i2;
        this.f13453o = i3;
        this.f13454p = lc1Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        kx8 kx8Var = new kx8();
        kx8Var.f18809w = this.f13447i;
        kx8Var.f18810x = this.f13448j;
        kx8Var.f18811y = this.f13449k;
        kx8Var.f18812z = this.f13450l;
        kx8Var.f18801A = this.f13451m;
        kx8Var.f18802B = this.f13452n;
        kx8Var.f18803C = this.f13453o;
        kx8Var.f18804D = this.f13454p;
        return kx8Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        boolean z;
        boolean z2;
        kx8 kx8Var = (kx8) nb5Var;
        lc1 lc1Var = kx8Var.f18804D;
        lc1 lc1Var2 = this.f13454p;
        boolean zM12812k = z14.m12812k(lc1Var2, lc1Var);
        kx8Var.f18804D = lc1Var2;
        boolean z3 = true;
        lx8 lx8Var = this.f13448j;
        if (zM12812k) {
            lx8 lx8Var2 = kx8Var.f18810x;
            if (lx8Var == lx8Var2) {
                lx8Var.getClass();
            } else if (!lx8Var.f20533a.m3498b(lx8Var2.f20533a)) {
                z = true;
            }
            z = false;
        } else {
            z = true;
        }
        String str = kx8Var.f18809w;
        String str2 = this.f13447i;
        if (z14.m12812k(str, str2)) {
            z2 = false;
        } else {
            kx8Var.f18809w = str2;
            kx8Var.f18808H = null;
            z2 = true;
        }
        boolean z4 = !kx8Var.f18810x.m7015d(lx8Var);
        kx8Var.f18810x = lx8Var;
        int i = kx8Var.f18803C;
        int i2 = this.f13453o;
        if (i != i2) {
            kx8Var.f18803C = i2;
            z4 = true;
        }
        int i3 = kx8Var.f18802B;
        int i4 = this.f13452n;
        if (i3 != i4) {
            kx8Var.f18802B = i4;
            z4 = true;
        }
        boolean z5 = kx8Var.f18801A;
        boolean z6 = this.f13451m;
        if (z5 != z6) {
            kx8Var.f18801A = z6;
            z4 = true;
        }
        j03 j03Var = kx8Var.f18811y;
        j03 j03Var2 = this.f13449k;
        if (!z14.m12812k(j03Var, j03Var2)) {
            kx8Var.f18811y = j03Var2;
            z4 = true;
        }
        int i5 = kx8Var.f18812z;
        int i6 = this.f13450l;
        if (i5 == i6) {
            z3 = z4;
        } else {
            kx8Var.f18812z = i6;
        }
        if (z2 || z3) {
            wx5 wx5VarM6417n1 = kx8Var.m6417n1();
            String str3 = kx8Var.f18809w;
            lx8 lx8Var3 = kx8Var.f18810x;
            j03 j03Var3 = kx8Var.f18811y;
            int i7 = kx8Var.f18812z;
            boolean z7 = kx8Var.f18801A;
            int i8 = kx8Var.f18802B;
            int i9 = kx8Var.f18803C;
            wx5VarM6417n1.f39411a = str3;
            wx5VarM6417n1.f39412b = lx8Var3;
            wx5VarM6417n1.f39413c = j03Var3;
            wx5VarM6417n1.f39414d = i7;
            wx5VarM6417n1.f39415e = z7;
            wx5VarM6417n1.f39416f = i8;
            wx5VarM6417n1.f39417g = i9;
            wx5VarM6417n1.f39429s = (wx5VarM6417n1.f39429s << 2) | 2;
            wx5VarM6417n1.f39420j = null;
            wx5VarM6417n1.f39424n = null;
            wx5VarM6417n1.f39425o = null;
            wx5VarM6417n1.f39427q = -1;
            wx5VarM6417n1.f39428r = -1;
            wx5VarM6417n1.f39426p = ol1.m8078h(0, 0, 0, 0);
            wx5VarM6417n1.f39422l = 0L;
            wx5VarM6417n1.f39421k = false;
        }
        if (kx8Var.f23514v) {
            if (z2 || (z && kx8Var.f18807G != null)) {
                tt4.m10367B(kx8Var);
            }
            if (z2 || z3) {
                yb4.m12594x(kx8Var);
                x11.m11768C(kx8Var);
            }
            if (z) {
                x11.m11768C(kx8Var);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hx8)) {
            return false;
        }
        hx8 hx8Var = (hx8) obj;
        return z14.m12812k(this.f13454p, hx8Var.f13454p) && z14.m12812k(this.f13447i, hx8Var.f13447i) && z14.m12812k(this.f13448j, hx8Var.f13448j) && z14.m12812k(this.f13449k, hx8Var.f13449k) && this.f13450l == hx8Var.f13450l && this.f13451m == hx8Var.f13451m && this.f13452n == hx8Var.f13452n && this.f13453o == hx8Var.f13453o;
    }

    public final int hashCode() {
        int iM11683b = (((wv8.m11683b(tc5.m10160c(this.f13450l, (this.f13449k.hashCode() + wv8.m11685d(this.f13448j, this.f13447i.hashCode() * 31, 31)) * 31, 31), 31, this.f13451m) + this.f13452n) * 31) + this.f13453o) * 31;
        lc1 lc1Var = this.f13454p;
        return iM11683b + (lc1Var != null ? lc1Var.hashCode() : 0);
    }
}
