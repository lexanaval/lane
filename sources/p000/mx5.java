package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class mx5 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final lx5 f22955i;

    /* JADX INFO: renamed from: j */
    public final mx0 f22956j;

    /* JADX INFO: renamed from: k */
    public final um1 f22957k;

    /* JADX INFO: renamed from: l */
    public final float f22958l;

    /* JADX INFO: renamed from: m */
    public final fc1 f22959m;

    public mx5(lx5 lx5Var, mx0 mx0Var, um1 um1Var, float f, fc1 fc1Var) {
        this.f22955i = lx5Var;
        this.f22956j = mx0Var;
        this.f22957k = um1Var;
        this.f22958l = f;
        this.f22959m = fc1Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        nx5 nx5Var = new nx5();
        nx5Var.f24530w = this.f22955i;
        nx5Var.f24531x = true;
        nx5Var.f24532y = this.f22956j;
        nx5Var.f24533z = this.f22957k;
        nx5Var.f24528A = this.f22958l;
        nx5Var.f24529B = this.f22959m;
        return nx5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        nx5 nx5Var = (nx5) nb5Var;
        boolean z = nx5Var.f24531x;
        lx5 lx5Var = this.f22955i;
        boolean z2 = (z && ib8.m4952a(nx5Var.f24530w.mo713i(), lx5Var.mo713i())) ? false : true;
        nx5Var.f24530w = lx5Var;
        nx5Var.f24531x = true;
        nx5Var.f24532y = this.f22956j;
        nx5Var.f24533z = this.f22957k;
        nx5Var.f24528A = this.f22958l;
        nx5Var.f24529B = this.f22959m;
        if (z2) {
            yb4.m12594x(nx5Var);
        }
        x11.m11768C(nx5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mx5)) {
            return false;
        }
        mx5 mx5Var = (mx5) obj;
        return z14.m12812k(this.f22955i, mx5Var.f22955i) && z14.m12812k(this.f22956j, mx5Var.f22956j) && z14.m12812k(this.f22957k, mx5Var.f22957k) && Float.compare(this.f22958l, mx5Var.f22958l) == 0 && z14.m12812k(this.f22959m, mx5Var.f22959m);
    }

    public final int hashCode() {
        int iM7213a = ml1.m7213a(this.f22958l, (this.f22957k.hashCode() + ((this.f22956j.hashCode() + (((this.f22955i.hashCode() * 31) + 1231) * 31)) * 31)) * 31, 31);
        fc1 fc1Var = this.f22959m;
        return iM7213a + (fc1Var == null ? 0 : fc1Var.hashCode());
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f22955i + ", sizeToIntrinsics=true, alignment=" + this.f22956j + ", contentScale=" + this.f22957k + ", alpha=" + this.f22958l + ", colorFilter=" + this.f22959m + ")";
    }
}
