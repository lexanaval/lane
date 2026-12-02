package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yu0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42352i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ c98 f42353j;

    public /* synthetic */ yu0(c98 c98Var, byte b) {
        this.f42352i = b;
        this.f42353j = c98Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f42352i;
        boolean z = false;
        c98 c98Var = this.f42353j;
        switch (b) {
            case 0:
                if (c98Var.m1635c() == d98.f5743j && c98Var.f3937e.f33910h.getValue() == null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                if (((d98) c98Var.f3936d.getValue()) != d98.f5742i) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                C0723tg c0723tg = c98Var.f3937e;
                if (c0723tg.f33910h.getValue() != null) {
                    return (d98) c0723tg.f33907e.getValue();
                }
                float fM4324h = c0723tg.f33908f.m4324h();
                if (Float.isNaN(fM4324h)) {
                    return c98Var.m1635c();
                }
                float fM4813f = c0723tg.m10299c().m4813f(c98Var.m1635c());
                if (Float.isNaN(fM4813f) || fM4324h == fM4813f) {
                    return c98Var.m1635c();
                }
                d98 d98Var = (d98) c0723tg.m10299c().m4808a(fM4324h);
                return d98Var == null ? c98Var.m1635c() : d98Var;
        }
    }
}
