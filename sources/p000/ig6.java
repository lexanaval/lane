package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ig6 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14544i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f14545j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f14546k;

    public /* synthetic */ ig6(w73 w73Var, float f, byte b) {
        this.f14544i = b;
        this.f14545j = w73Var;
        this.f14546k = f;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        float fM7751j;
        byte b = this.f14544i;
        float f = this.f14546k;
        w73 w73Var = this.f14545j;
        switch (b) {
            case 0:
                fM7751j = nv4.m7751j(((Number) w73Var.mo240b()).floatValue() / f, 0.0f, 1.0f);
                break;
            default:
                fM7751j = nv4.m7751j(((Number) w73Var.mo240b()).floatValue() / f, 0.0f, 1.0f);
                break;
        }
        return Float.valueOf(fM7751j);
    }
}
