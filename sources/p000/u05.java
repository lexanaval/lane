package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class u05 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final int f34939i;

    /* JADX INFO: renamed from: j */
    public final pv0 f34940j;

    /* JADX INFO: renamed from: k */
    public final float f34941k;

    public u05(int i, pv0 pv0Var, float f) {
        this.f34939i = i;
        this.f34940j = pv0Var;
        this.f34941k = f;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new x05(this.f34939i, this.f34940j, this.f34941k);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        x05 x05Var = (x05) nb5Var;
        x05Var.f39507F.setValue(this.f34940j);
        x05Var.f39508G.setValue(new t05());
        int i = x05Var.f39511w;
        int i2 = this.f34939i;
        float f = this.f34941k;
        if (i == i2 && x05Var.f39512x == 1800 && x05Var.f39513y == 1800 && gb2.m3991c(x05Var.f39514z, f)) {
            return;
        }
        x05Var.f39511w = i2;
        x05Var.f39512x = (short) 1800;
        x05Var.f39513y = (short) 1800;
        x05Var.f39514z = f;
        x05Var.m11752o1();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u05) {
            u05 u05Var = (u05) obj;
            if (this.f34939i == u05Var.f34939i && this.f34940j == u05Var.f34940j && gb2.m3991c(this.f34941k, u05Var.f34941k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f34941k) + ((this.f34940j.hashCode() + (((((Integer.hashCode(this.f34939i) * 961) + 1800) * 31) + 1800) * 31)) * 31);
    }

    public final String toString() {
        String strM3992d = gb2.m3992d(this.f34941k);
        StringBuilder sb = new StringBuilder("MarqueeModifierElement(iterations=");
        sb.append(this.f34939i);
        sb.append(", animationMode=Immediately, delayMillis=1800, initialDelayMillis=1800, spacing=");
        sb.append(this.f34940j);
        sb.append(", velocity=");
        return ov6.m8187o(sb, strM3992d, ")");
    }
}
