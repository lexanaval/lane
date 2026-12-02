package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q01 implements dw8 {

    /* JADX INFO: renamed from: a */
    public final d78 f28180a;

    /* JADX INFO: renamed from: b */
    public final float f28181b;

    public q01(d78 d78Var, float f) {
        this.f28180a = d78Var;
        this.f28181b = f;
    }

    @Override // p000.dw8
    /* JADX INFO: renamed from: a */
    public final float mo2153a() {
        return this.f28181b;
    }

    @Override // p000.dw8
    /* JADX INFO: renamed from: b */
    public final long mo2154b() {
        int i = bc1.f2456j;
        return bc1.f2455i;
    }

    @Override // p000.dw8
    /* JADX INFO: renamed from: c */
    public final o01 mo2155c() {
        return this.f28180a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q01)) {
            return false;
        }
        q01 q01Var = (q01) obj;
        return this.f28180a.equals(q01Var.f28180a) && Float.compare(this.f28181b, q01Var.f28181b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f28181b) + (this.f28180a.hashCode() * 31);
    }

    public final String toString() {
        return "BrushStyle(value=" + this.f28180a + ", alpha=" + this.f28181b + ")";
    }
}
