package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k16 implements no1 {

    /* JADX INFO: renamed from: a */
    public final float f17136a;

    public k16(float f) {
        this.f17136a = f;
        if (f < 0.0f || f > 100.0f) {
            vy3.m11157a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p000.no1
    /* JADX INFO: renamed from: a */
    public final float mo4470a(long j, e42 e42Var) {
        return (this.f17136a / 100.0f) * ib8.m4954c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k16) && Float.compare(this.f17136a, ((k16) obj).f17136a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f17136a);
    }

    public final String toString() {
        return ov6.m8184l(this.f17136a, "CornerSize(size = ", "%)");
    }
}
