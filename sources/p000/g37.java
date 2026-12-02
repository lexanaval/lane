package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g37 implements nx3 {

    /* JADX INFO: renamed from: a */
    public final float f10450a;

    public g37(float f) {
        this.f10450a = f;
        if (f <= 0.0f || f > 1.0f) {
            fr2.m3618q("Failed requirement.");
            throw null;
        }
    }

    @Override // p000.nx3
    /* JADX INFO: renamed from: a */
    public final j32 mo3919a(ee5 ee5Var) {
        ee5Var.getClass();
        return new i37(ee5Var, this.f10450a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g37) && Float.compare(this.f10450a, ((g37) obj).f10450a) == 0;
    }

    @Override // p000.nx3
    public final int hashCode() {
        return Float.hashCode(this.f10450a);
    }

    public final String toString() {
        return ov6.m8184l(this.f10450a, "PressScaleIndication(scaleDown=", ")");
    }
}
