package p000;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jv4 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final C0790v9 f16821i;

    /* JADX INFO: renamed from: j */
    public final up6 f16822j;

    /* JADX INFO: renamed from: k */
    public final k46 f16823k;

    public jv4(C0790v9 c0790v9, up6 up6Var, k46 k46Var) {
        this.f16821i = c0790v9;
        this.f16822j = up6Var;
        this.f16823k = k46Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new lv4(this.f16821i, this.f16822j, this.f16823k);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        lv4 lv4Var = (lv4) nb5Var;
        float f = lv4Var.f20438y;
        long j = lv4Var.f20423A;
        float f2 = lv4Var.f20424B;
        boolean z = lv4Var.f20439z;
        float f3 = lv4Var.f20425C;
        boolean z2 = lv4Var.f20426D;
        k46 k46Var = lv4Var.f20427E;
        View view = lv4Var.f20428F;
        e42 e42Var = lv4Var.f20429G;
        lv4Var.f20436w = this.f16821i;
        lv4Var.f20438y = Float.NaN;
        lv4Var.f20439z = true;
        lv4Var.f20423A = 9205357640488583168L;
        lv4Var.f20424B = Float.NaN;
        lv4Var.f20425C = Float.NaN;
        lv4Var.f20426D = true;
        lv4Var.f20437x = this.f16822j;
        k46 k46Var2 = this.f16823k;
        lv4Var.f20427E = k46Var2;
        View viewM6449D = l14.m6449D(lv4Var);
        e42 e42Var2 = C0823w5.m11355R(lv4Var).f33821G;
        if (lv4Var.f20430H != null) {
            n38 n38Var = mv4.f22822a;
            if ((!Float.isNaN(f) && Float.NaN != f && !k46Var2.mo6019a()) || 9205357640488583168L != j || !gb2.m3991c(Float.NaN, f2) || !gb2.m3991c(Float.NaN, f3) || true != z || true != z2 || !k46Var2.equals(k46Var) || !viewM6449D.equals(view) || !z14.m12812k(e42Var2, e42Var)) {
                lv4Var.m6995o1();
            }
        }
        lv4Var.m6996p1();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return this.f16823k.hashCode() + ((this.f16822j.hashCode() + (((((((((((this.f16821i.hashCode() * 961) + 2143289344) * 31) + 1231) * 961) + 2143289344) * 31) + 2143289344) * 31) + 1231) * 31)) * 31);
    }
}
