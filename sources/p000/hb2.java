package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hb2 implements no1 {

    /* JADX INFO: renamed from: a */
    public final float f12484a;

    public hb2(float f) {
        this.f12484a = f;
    }

    @Override // p000.no1
    /* JADX INFO: renamed from: a */
    public final float mo4470a(long j, e42 e42Var) {
        return e42Var.mo859r0(this.f12484a);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof hb2) && gb2.m3991c(this.f12484a, ((hb2) obj).f12484a);
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.f12484a);
    }

    public final String toString() {
        return ov6.m8184l(this.f12484a, "CornerSize(size = ", ".dp)");
    }
}
