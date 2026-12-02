package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class oq5 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final float f26074i;

    /* JADX INFO: renamed from: j */
    public final float f26075j;

    public oq5(float f, float f2) {
        this.f26074i = f;
        this.f26075j = f2;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        xq5 xq5Var = new xq5();
        xq5Var.f40776w = this.f26074i;
        xq5Var.f40777x = this.f26075j;
        xq5Var.f40778y = true;
        return xq5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        xq5 xq5Var = (xq5) nb5Var;
        float f = xq5Var.f40776w;
        float f2 = this.f26074i;
        boolean zM3991c = gb2.m3991c(f, f2);
        float f3 = this.f26075j;
        if (!zM3991c || !gb2.m3991c(xq5Var.f40777x, f3) || !xq5Var.f40778y) {
            C0823w5.m11355R(xq5Var).m10225X(false);
        }
        xq5Var.f40776w = f2;
        xq5Var.f40777x = f3;
        xq5Var.f40778y = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        oq5 oq5Var = obj instanceof oq5 ? (oq5) obj : null;
        return oq5Var != null && gb2.m3991c(this.f26074i, oq5Var.f26074i) && gb2.m3991c(this.f26075j, oq5Var.f26075j);
    }

    public final int hashCode() {
        return ((Float.hashCode(this.f26075j) + (Float.hashCode(this.f26074i) * 31)) * 31) + 1231;
    }

    public final String toString() {
        return tc5.m10170m("OffsetModifierElement(x=", gb2.m3992d(this.f26074i), ", y=", gb2.m3992d(this.f26075j), ", rtlAware=true)");
    }
}
