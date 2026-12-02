package p000;

/* JADX INFO: renamed from: pg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0574pg implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27240i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0723tg f27241j;

    public /* synthetic */ C0574pg(C0723tg c0723tg, byte b) {
        this.f27240i = b;
        this.f27241j = c0723tg;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f27240i;
        C0723tg c0723tg = this.f27241j;
        switch (b) {
            case 0:
                Object value = c0723tg.f33910h.getValue();
                if (value != null) {
                    return value;
                }
                float fM4324h = c0723tg.f33908f.m4324h();
                ky5 ky5Var = c0723tg.f33905c;
                if (Float.isNaN(fM4324h)) {
                    return ky5Var.getValue();
                }
                float fM4813f = c0723tg.m10299c().m4813f(ky5Var.getValue());
                if (Float.isNaN(fM4813f) || fM4324h == fM4813f) {
                    return ky5Var.getValue();
                }
                Object objM4808a = c0723tg.m10299c().m4808a(fM4324h);
                return objM4808a == null ? ky5Var.getValue() : objM4808a;
            case 1:
                return c0723tg.m10299c();
            default:
                return new ox5(c0723tg.m10299c(), c0723tg.f33907e.getValue());
        }
    }
}
