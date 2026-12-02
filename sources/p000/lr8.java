package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lr8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final C0699st f20279i;

    /* JADX INFO: renamed from: j */
    public final lx8 f20280j;

    /* JADX INFO: renamed from: k */
    public final j03 f20281k;

    /* JADX INFO: renamed from: l */
    public final y73 f20282l;

    /* JADX INFO: renamed from: m */
    public final int f20283m;

    /* JADX INFO: renamed from: n */
    public final boolean f20284n;

    /* JADX INFO: renamed from: o */
    public final int f20285o;

    /* JADX INFO: renamed from: p */
    public final int f20286p;

    /* JADX INFO: renamed from: q */
    public final List f20287q;

    /* JADX INFO: renamed from: r */
    public final y73 f20288r;

    /* JADX INFO: renamed from: s */
    public final lc1 f20289s;

    /* JADX INFO: renamed from: t */
    public final bf0 f20290t;

    /* JADX INFO: renamed from: u */
    public final y73 f20291u;

    public lr8(C0699st c0699st, lx8 lx8Var, j03 j03Var, y73 y73Var, int i, boolean z, int i2, int i3, List list, y73 y73Var2, lc1 lc1Var, bf0 bf0Var, y73 y73Var3) {
        this.f20279i = c0699st;
        this.f20280j = lx8Var;
        this.f20281k = j03Var;
        this.f20282l = y73Var;
        this.f20283m = i;
        this.f20284n = z;
        this.f20285o = i2;
        this.f20286p = i3;
        this.f20287q = list;
        this.f20288r = y73Var2;
        this.f20289s = lc1Var;
        this.f20290t = bf0Var;
        this.f20291u = y73Var3;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        or8 or8Var = new or8();
        or8Var.f26149w = this.f20279i;
        or8Var.f26150x = this.f20280j;
        or8Var.f26151y = this.f20281k;
        or8Var.f26152z = this.f20282l;
        or8Var.f26136A = this.f20283m;
        or8Var.f26137B = this.f20284n;
        or8Var.f26138C = this.f20285o;
        or8Var.f26139D = this.f20286p;
        or8Var.f26140E = this.f20287q;
        or8Var.f26141F = this.f20288r;
        or8Var.f26142G = this.f20289s;
        or8Var.f26143H = this.f20290t;
        or8Var.f26144I = this.f20291u;
        return or8Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        boolean z;
        or8 or8Var = (or8) nb5Var;
        lc1 lc1Var = or8Var.f26142G;
        lc1 lc1Var2 = this.f20289s;
        boolean zM12812k = z14.m12812k(lc1Var2, lc1Var);
        or8Var.f26142G = lc1Var2;
        boolean z2 = false;
        boolean z3 = true;
        lx8 lx8Var = this.f20280j;
        if (zM12812k) {
            lx8 lx8Var2 = or8Var.f26150x;
            if (lx8Var == lx8Var2) {
                lx8Var.getClass();
            } else if (!lx8Var.f20533a.m3498b(lx8Var2.f20533a)) {
                z = true;
            }
            z = false;
        } else {
            z = true;
        }
        String str = or8Var.f26149w.f32825j;
        C0699st c0699st = this.f20279i;
        boolean zM12812k2 = z14.m12812k(str, c0699st.f32825j);
        boolean z4 = (zM12812k2 && z14.m12812k(or8Var.f26149w.f32824i, c0699st.f32824i)) ? false : true;
        if (z4) {
            or8Var.f26149w = c0699st;
        }
        if (!zM12812k2) {
            or8Var.f26148M = null;
        }
        boolean z5 = !or8Var.f26150x.m7015d(lx8Var);
        or8Var.f26150x = lx8Var;
        List list = or8Var.f26140E;
        List list2 = this.f20287q;
        if (!z14.m12812k(list, list2)) {
            or8Var.f26140E = list2;
            z5 = true;
        }
        int i = or8Var.f26139D;
        int i2 = this.f20286p;
        if (i != i2) {
            or8Var.f26139D = i2;
            z5 = true;
        }
        int i3 = or8Var.f26138C;
        int i4 = this.f20285o;
        if (i3 != i4) {
            or8Var.f26138C = i4;
            z5 = true;
        }
        boolean z6 = or8Var.f26137B;
        boolean z7 = this.f20284n;
        if (z6 != z7) {
            or8Var.f26137B = z7;
            z5 = true;
        }
        j03 j03Var = or8Var.f26151y;
        j03 j03Var2 = this.f20281k;
        if (!z14.m12812k(j03Var, j03Var2)) {
            or8Var.f26151y = j03Var2;
            z5 = true;
        }
        int i5 = or8Var.f26136A;
        int i6 = this.f20283m;
        if (i5 != i6) {
            or8Var.f26136A = i6;
            z5 = true;
        }
        bf0 bf0Var = or8Var.f26143H;
        bf0 bf0Var2 = this.f20290t;
        if (!z14.m12812k(bf0Var, bf0Var2)) {
            or8Var.f26143H = bf0Var2;
            z5 = true;
        }
        y73 y73Var = or8Var.f26152z;
        y73 y73Var2 = this.f20282l;
        if (y73Var != y73Var2) {
            or8Var.f26152z = y73Var2;
            z2 = true;
        }
        y73 y73Var3 = or8Var.f26141F;
        y73 y73Var4 = this.f20288r;
        if (y73Var3 != y73Var4) {
            or8Var.f26141F = y73Var4;
            z2 = true;
        }
        y73 y73Var5 = or8Var.f26144I;
        y73 y73Var6 = this.f20291u;
        if (y73Var5 != y73Var6) {
            or8Var.f26144I = y73Var6;
        } else {
            z3 = z2;
        }
        if (z4 || z5 || z3) {
            id5 id5VarM8127n1 = or8Var.m8127n1();
            C0699st c0699st2 = or8Var.f26149w;
            lx8 lx8Var3 = or8Var.f26150x;
            j03 j03Var3 = or8Var.f26151y;
            int i7 = or8Var.f26136A;
            boolean z8 = or8Var.f26137B;
            int i8 = or8Var.f26138C;
            int i9 = or8Var.f26139D;
            List list3 = or8Var.f26140E;
            bf0 bf0Var3 = or8Var.f26143H;
            id5VarM8127n1.f14374a = c0699st2;
            id5VarM8127n1.m5030f(lx8Var3);
            id5VarM8127n1.f14375b = j03Var3;
            id5VarM8127n1.f14376c = i7;
            id5VarM8127n1.f14377d = z8;
            id5VarM8127n1.f14378e = i8;
            id5VarM8127n1.f14379f = i9;
            id5VarM8127n1.f14380g = list3;
            id5VarM8127n1.f14381h = bf0Var3;
            id5VarM8127n1.f14392s = (id5VarM8127n1.f14392s << 2) | 2;
            id5VarM8127n1.f14386m = null;
            id5VarM8127n1.f14388o = null;
            id5VarM8127n1.f14390q = -1;
            id5VarM8127n1.f14389p = -1;
            id5VarM8127n1.f14391r = null;
        }
        if (or8Var.f23514v) {
            if (z4 || (z && or8Var.f26147L != null)) {
                tt4.m10367B(or8Var);
            }
            if (z4 || z5 || z3) {
                yb4.m12594x(or8Var);
                x11.m11768C(or8Var);
            }
            if (z) {
                x11.m11768C(or8Var);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lr8)) {
            return false;
        }
        lr8 lr8Var = (lr8) obj;
        return z14.m12812k(this.f20289s, lr8Var.f20289s) && z14.m12812k(this.f20279i, lr8Var.f20279i) && z14.m12812k(this.f20280j, lr8Var.f20280j) && z14.m12812k(this.f20287q, lr8Var.f20287q) && z14.m12812k(this.f20281k, lr8Var.f20281k) && this.f20282l == lr8Var.f20282l && this.f20291u == lr8Var.f20291u && this.f20283m == lr8Var.f20283m && this.f20284n == lr8Var.f20284n && this.f20285o == lr8Var.f20285o && this.f20286p == lr8Var.f20286p && this.f20288r == lr8Var.f20288r;
    }

    public final int hashCode() {
        int iHashCode = (this.f20281k.hashCode() + wv8.m11685d(this.f20280j, this.f20279i.hashCode() * 31, 31)) * 31;
        y73 y73Var = this.f20282l;
        int iM11683b = (((wv8.m11683b(tc5.m10160c(this.f20283m, (iHashCode + (y73Var != null ? y73Var.hashCode() : 0)) * 31, 31), 31, this.f20284n) + this.f20285o) * 31) + this.f20286p) * 31;
        List list = this.f20287q;
        int iHashCode2 = (iM11683b + (list != null ? list.hashCode() : 0)) * 31;
        y73 y73Var2 = this.f20288r;
        int iHashCode3 = (iHashCode2 + (y73Var2 != null ? y73Var2.hashCode() : 0)) * 961;
        lc1 lc1Var = this.f20289s;
        int iHashCode4 = (iHashCode3 + (lc1Var != null ? lc1Var.hashCode() : 0)) * 31;
        y73 y73Var3 = this.f20291u;
        return iHashCode4 + (y73Var3 != null ? y73Var3.hashCode() : 0);
    }
}
