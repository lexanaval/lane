package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class y08 implements yj5 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ boolean f41114i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f41115j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ kz7 f41116k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f41117l;

    public y08(boolean z, jg8 jg8Var, kz7 kz7Var, ef5 ef5Var) {
        this.f41114i = z;
        this.f41115j = jg8Var;
        this.f41116k = kz7Var;
        this.f41117l = ef5Var;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    @Override // p000.yj5
    /* JADX INFO: renamed from: I */
    public final long mo589I(long j, int i, long j2) {
        float fIntBitsToFloat;
        if (!this.f41114i) {
            return 0L;
        }
        boolean zBooleanValue = ((Boolean) this.f41115j.getValue()).booleanValue();
        kz7 kz7Var = this.f41116k;
        if (!zBooleanValue) {
            kz7Var.f18866c.setValue(Boolean.FALSE);
            kz7Var.f18867d = 0.0f;
            return 0L;
        }
        if (i != 1) {
            return 0L;
        }
        if (kz7Var.m6430a()) {
            int i2 = (int) (j2 & 4294967295L);
            if (Float.intBitsToFloat(i2) > 0.0f) {
                fIntBitsToFloat = Float.intBitsToFloat(i2) + Float.intBitsToFloat((int) (j & 4294967295L));
            } else {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
            }
        } else {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        }
        boolean zM6430a = kz7Var.m6430a();
        float f = kz7Var.f18867d + fIntBitsToFloat;
        if (!zM6430a ? f > 0.0f : f < 0.0f) {
            f = 0.0f;
        }
        kz7Var.f18867d = f;
        boolean zM6430a2 = kz7Var.m6430a();
        float f2 = kz7Var.f18867d;
        if (zM6430a2) {
            if (f2 < kz7Var.f18865b) {
                return 0L;
            }
        } else if (f2 > (-kz7Var.f18864a)) {
            return 0L;
        }
        kz7Var.f18866c.setValue(Boolean.valueOf(!kz7Var.m6430a()));
        kz7Var.f18867d = 0.0f;
        if (!kz7Var.m6430a()) {
            return 0L;
        }
        ((w73) this.f41117l.getValue()).mo240b();
        return 0L;
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: J0 */
    public final Object mo4003J0(long j, nn1 nn1Var) {
        this.f41116k.f18867d = 0.0f;
        return new wi9(0L);
    }
}
