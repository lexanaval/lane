package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v32 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36495i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ x32 f36496j;

    public /* synthetic */ v32(x32 x32Var, byte b) {
        this.f36495i = b;
        this.f36496j = x32Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f36495i;
        x32 x32Var = this.f36496j;
        switch (b) {
            case 0:
                nr7 nr7Var = (nr7) z14.m12822v(x32Var, qr7.f29265a);
                C0361jp c0361jp = x32Var.f39665C;
                if (nr7Var == null) {
                    if (c0361jp != null) {
                        x32Var.m5994o1(c0361jp);
                    }
                    x32Var.f39665C = null;
                } else if (c0361jp == null) {
                    w32 w32Var = new w32(x32Var, (byte) 0);
                    v32 v32Var = new v32(x32Var, (byte) 1);
                    ee5 ee5Var = x32Var.f39666y;
                    boolean z = x32Var.f39667z;
                    float f = x32Var.f39663A;
                    k99 k99Var = rr7.f31059a;
                    C0361jp c0361jp2 = new C0361jp(ee5Var, z, f, w32Var, v32Var);
                    x32Var.m5993n1(c0361jp2);
                    x32Var.f39665C = c0361jp2;
                }
                return dc9.f5870a;
            default:
                return zl5.f43561v;
        }
    }
}
