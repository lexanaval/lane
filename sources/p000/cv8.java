package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cv8 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5151i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yu8 f5152j;

    public /* synthetic */ cv8(yu8 yu8Var, byte b) {
        this.f5151i = b;
        this.f5152j = yu8Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f5151i;
        dc9 dc9Var = dc9.f5870a;
        yu8 yu8Var = this.f5152j;
        switch (b) {
            case 0:
                return Boolean.valueOf(!yu8Var.f42380A);
            case 1:
                bw8 bw8VarM12721b = yu8.m12721b(yu8Var.m12732l().f3361a, qr4.m8900c(0, yu8Var.m12732l().f3361a.f32825j.length()));
                yu8Var.f42383c.mo37c(bw8VarM12721b);
                long j = bw8VarM12721b.f3362b;
                yu8Var.f42402v = new dx8(j);
                yu8Var.f42400t = bw8.m1360a(yu8Var.f42400t, null, j, 5);
                yu8Var.m12725e(true);
                return dc9Var;
            default:
                w73 w73Var = yu8Var.f42386f;
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return dc9Var;
        }
    }
}
