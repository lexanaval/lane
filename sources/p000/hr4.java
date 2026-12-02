package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hr4 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13252i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ir4 f13253j;

    public /* synthetic */ hr4(ir4 ir4Var, byte b) {
        this.f13252i = b;
        this.f13253j = ir4Var;
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f13252i;
        dc9 dc9Var = dc9.f5870a;
        ir4 ir4Var = this.f13253j;
        switch (b) {
            case 0:
                ir4Var.f15051c.m3157f();
                break;
            default:
                ((Number) obj).longValue();
                er4 er4Var = ir4Var.f15051c;
                if (!er4Var.f8273i && er4Var.f8272h) {
                    xf8 xf8Var = er4Var.f8274j;
                    if (xf8Var != null && xf8Var.mo892g()) {
                        er4Var.f8276l = true;
                    } else {
                        er4Var.m3158g(true);
                    }
                }
                break;
        }
        return dc9Var;
    }
}
