package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n98 extends nb5 implements kd2, sb3 {

    /* JADX INFO: renamed from: w */
    public g98 f23461w;

    /* JADX INFO: renamed from: x */
    public k98 f23462x;

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        a71 a71Var = ve4Var.f36969i;
        k98 k98Var = this.f23462x;
        g98 g98Var = this.f23461w;
        p01 p01Var = k98Var.f17514g;
        float[] fArr = k98Var.f17513f;
        g98Var.getClass();
        if (g98Var.f10743g.m10736j() || g98Var.f10744h.m10736j()) {
            return;
        }
        float fFloatValue = ((Number) k98Var.f17512e.m8478e()).floatValue();
        float f = g98Var.f10741e;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (g98Var.f10742f >> 32)) + (f * fFloatValue) + ((-f) / 2.0f);
        l15.m6483d(fArr);
        l15.m6487h(fArr, Float.intBitsToFloat((int) (g98Var.f10742f >> 32)), Float.intBitsToFloat((int) (g98Var.f10742f & 4294967295L)));
        l15.m6484e(fArr, 15.0f);
        l15.m6487h(fArr, -Float.intBitsToFloat((int) (g98Var.f10742f >> 32)), -Float.intBitsToFloat((int) (g98Var.f10742f & 4294967295L)));
        l15.m6487h(fArr, fIntBitsToFloat, 0.0f);
        p01Var.f5641c = fArr;
        ep3 ep3Var = p01Var.f5639a;
        if (ep3Var != null) {
            ep3Var.m3113b0(fArr);
        }
        uj7 uj7VarM9657d = s85.m9657d(0L, a71Var.mo7155h());
        x61 x61VarM7923v = a71Var.f301j.m7923v();
        try {
            x61VarM7923v.mo9350s(uj7VarM9657d, k98Var.f17515h);
            ve4Var.m11009a();
            md2.m7144Q0(ve4Var, p01Var, 0L, 0L, 0.0f, null, null, 6, 62);
        } finally {
            x61VarM7923v.mo9349q();
        }
    }

    @Override // p000.sb3
    /* JADX INFO: renamed from: p0 */
    public final void mo581p0(im5 im5Var) {
        uj7 uj7Var;
        try {
            long jMo638d = im5Var.mo638d(0L);
            int i = (int) (jMo638d >> 32);
            int i2 = (int) (jMo638d & 4294967295L);
            uj7Var = new uj7(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i) + ((int) (im5Var.f19045k >> 32)), Float.intBitsToFloat(i2) + ((int) (im5Var.f19045k & 4294967295L)));
        } catch (IllegalStateException unused) {
            uj7Var = uj7.f35798e;
        }
        g98 g98Var = this.f23461w;
        g98Var.getClass();
        if (uj7Var.equals(g98Var.f10744h)) {
            return;
        }
        g98Var.f10744h = uj7Var;
        g98Var.m3983a();
    }
}
