package p000;

/* JADX INFO: renamed from: ht */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0292ht extends AbstractC0476mt {

    /* JADX INFO: renamed from: a */
    public float f13289a;

    public C0292ht(float f) {
        this.f13289a = f;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: a */
    public final float mo4703a(int i) {
        if (i == 0) {
            return this.f13289a;
        }
        return 0.0f;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: d */
    public final void mo4704d() {
        this.f13289a = 0.0f;
    }

    @Override // p000.AbstractC0476mt
    /* JADX INFO: renamed from: e */
    public final void mo4705e(int i, float f) {
        if (i == 0) {
            this.f13289a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0292ht) && ((C0292ht) obj).f13289a == this.f13289a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f13289a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f13289a;
    }
}
