package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xh0 {

    /* JADX INFO: renamed from: a */
    public final s58 f40293a;

    /* JADX INFO: renamed from: b */
    public final ur5 f40294b;

    public xh0(s58 s58Var, ur5 ur5Var) {
        this.f40293a = s58Var;
        this.f40294b = ur5Var;
        if ((s58Var == null ? ur5Var : s58Var) != null) {
            return;
        }
        fr2.m3618q("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final void m12142a(AbstractC0375k2 abstractC0375k2) {
        s58 s58Var = this.f40293a;
        if (s58Var != null) {
            s58.m9592i(s58Var, (vh0) abstractC0375k2.f17150k);
            return;
        }
        ur5 ur5Var = this.f40294b;
        if (ur5Var == null) {
            fr2.m3619r("Unreachable");
            return;
        }
        wh0 wh0Var = (wh0) abstractC0375k2.f17149j;
        wh0Var.getClass();
        pr5 pr5Var = new pr5(wh0Var, new qr5(wh0Var, null));
        wh0Var.f38722a.add(pr5Var);
        s58.m9592i(ur5Var.m10791b().f32766c, pr5Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m12143b(AbstractC0375k2 abstractC0375k2) throws Exception {
        if (this.f40293a != null) {
            ((vh0) abstractC0375k2.f17150k).m7208e();
        } else if (this.f40294b != null) {
            ((wh0) abstractC0375k2.f17149j).m11514d();
        } else {
            fr2.m3619r("Unreachable");
        }
    }
}
