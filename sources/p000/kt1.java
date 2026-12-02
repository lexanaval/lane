package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kt1 implements z79 {

    /* JADX INFO: renamed from: a */
    public final ir3 f18561a;

    /* JADX INFO: renamed from: b */
    public final short f18562b;

    /* JADX WARN: Multi-variable type inference failed */
    public kt1(ir3 ir3Var, int i) {
        this.f18561a = ir3Var;
        this.f18562b = i;
        if (i > 0) {
            return;
        }
        fr2.m3618q("durationMillis must be > 0.");
        throw null;
    }

    @Override // p000.z79
    /* JADX INFO: renamed from: a */
    public final void mo6386a() {
        ir3 ir3Var = this.f18561a;
        if (ir3Var.mo2060a() != null) {
            fr2.m3607c();
            return;
        }
        boolean z = ir3Var instanceof wn8;
        et1 et1Var = new et1(ir3Var.mo2061b().f3171o, this.f18562b, (z && ((wn8) ir3Var).f39011g) ? false : true);
        if (z) {
            ld0.m6759l(et1Var);
        } else if (ir3Var instanceof cr2) {
            ld0.m6759l(et1Var);
        } else {
            fr2.m3615n();
        }
    }
}
