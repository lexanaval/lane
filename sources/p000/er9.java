package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class er9 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final float f8323i;

    public er9(float f) {
        this.f8323i = f;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        hr9 hr9Var = new hr9();
        hr9Var.f13265w = this.f8323i;
        return hr9Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((hr9) nb5Var).f13265w = this.f8323i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof er9) && Float.compare(this.f8323i, ((er9) obj).f8323i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8323i);
    }

    public final String toString() {
        return ov6.m8184l(this.f8323i, "ZIndexElement(zIndex=", ")");
    }
}
