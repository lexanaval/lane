package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class jy8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final ee5 f17020i;

    /* JADX INFO: renamed from: j */
    public final boolean f17021j;

    /* JADX INFO: renamed from: k */
    public final tf8 f17022k;

    public jy8(ee5 ee5Var, boolean z, tf8 tf8Var) {
        this.f17020i = ee5Var;
        this.f17021j = z;
        this.f17022k = tf8Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        my8 my8Var = new my8();
        my8Var.f23015w = this.f17020i;
        my8Var.f23016x = this.f17021j;
        my8Var.f23017y = this.f17022k;
        my8Var.f23013C = Float.NaN;
        my8Var.f23014D = Float.NaN;
        return my8Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        my8 my8Var = (my8) nb5Var;
        my8Var.f23015w = this.f17020i;
        boolean z = my8Var.f23016x;
        boolean z2 = this.f17021j;
        if (z != z2) {
            yb4.m12594x(my8Var);
        }
        my8Var.f23016x = z2;
        my8Var.f23017y = this.f17022k;
        if (my8Var.f23012B == null && !Float.isNaN(my8Var.f23014D)) {
            my8Var.f23012B = l14.m6454a(my8Var.f23014D);
        }
        if (my8Var.f23011A != null || Float.isNaN(my8Var.f23013C)) {
            return;
        }
        my8Var.f23011A = l14.m6454a(my8Var.f23013C);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jy8)) {
            return false;
        }
        jy8 jy8Var = (jy8) obj;
        return z14.m12812k(this.f17020i, jy8Var.f17020i) && this.f17021j == jy8Var.f17021j && this.f17022k.equals(jy8Var.f17022k);
    }

    public final int hashCode() {
        return this.f17022k.hashCode() + wv8.m11683b(this.f17020i.hashCode() * 31, 31, this.f17021j);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.f17020i + ", checked=" + this.f17021j + ", animationSpec=" + this.f17022k + ')';
    }
}
