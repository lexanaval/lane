package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h22 implements iy7 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ i22 f12067a;

    public h22(i22 i22Var) {
        this.f12067a = i22Var;
    }

    @Override // p000.iy7
    /* JADX INFO: renamed from: a */
    public final float mo4360a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        i22 i22Var = this.f12067a;
        float fFloatValue = ((Number) i22Var.f13639a.mo37c(Float.valueOf(f))).floatValue();
        i22Var.f13643e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
        i22Var.f13644f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}
