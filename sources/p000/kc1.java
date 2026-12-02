package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kc1 extends lx5 {

    /* JADX INFO: renamed from: n */
    public final long f17588n;

    /* JADX INFO: renamed from: o */
    public float f17589o = 1.0f;

    /* JADX INFO: renamed from: p */
    public fc1 f17590p;

    public kc1(long j) {
        this.f17588n = j;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: d */
    public final boolean mo710d(float f) {
        this.f17589o = f;
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: e */
    public final boolean mo711e(fc1 fc1Var) {
        this.f17590p = fc1Var;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kc1)) {
            return false;
        }
        long j = ((kc1) obj).f17588n;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f17588n, j);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Long.hashCode(this.f17588n);
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: j */
    public final void mo714j(md2 md2Var) {
        md2.m7146Y(md2Var, this.f17588n, 0L, 0L, this.f17589o, null, this.f17590p, 86);
    }

    public final String toString() {
        return ml1.m7224l("ColorPainter(color=", bc1.m1011i(this.f17588n), ")");
    }
}
