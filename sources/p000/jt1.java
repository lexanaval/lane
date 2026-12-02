package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jt1 implements v79 {

    /* JADX INFO: renamed from: b */
    public final short f16759b;

    /* JADX WARN: Multi-variable type inference failed */
    public jt1(int i) {
        this.f16759b = i;
        if (i > 0) {
            return;
        }
        fr2.m3618q("durationMillis must be > 0.");
        throw null;
    }

    @Override // p000.v79
    /* JADX INFO: renamed from: a */
    public final z79 mo5844a(ir3 ir3Var) {
        if (ir3Var instanceof wn8) {
            return ((wn8) ir3Var).f39007c == cv1.f5135i ? new vm5(ir3Var) : new kt1(ir3Var, this.f16759b);
        }
        return new vm5(ir3Var);
    }
}
