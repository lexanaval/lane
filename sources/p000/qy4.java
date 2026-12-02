package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qy4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f29570i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f29571j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f29572k;

    public /* synthetic */ qy4(jg8 jg8Var, w73 w73Var, byte b) {
        this.f29570i = b;
        this.f29571j = jg8Var;
        this.f29572k = w73Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f29570i;
        w73 w73Var = this.f29572k;
        jg8 jg8Var = this.f29571j;
        switch (b) {
            case 0:
                return Float.valueOf(((Number) w73Var.mo240b()).floatValue() * nv4.m7751j(((Number) jg8Var.getValue()).floatValue(), 0.0f, 1.0f) * 0.4f);
            default:
                if (((Number) jg8Var.getValue()).floatValue() < 0.33333334f) {
                    w73Var.mo240b();
                }
                return dc9.f5870a;
        }
    }
}
