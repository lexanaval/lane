package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fy3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10213i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ t42 f10214j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f10215k;

    public /* synthetic */ fy3(t42 t42Var, w73 w73Var, byte b) {
        this.f10213i = b;
        this.f10214j = t42Var;
        this.f10215k = w73Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f10213i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f10215k;
        t42 t42Var = this.f10214j;
        switch (b) {
            case 0:
                t42Var.f33336b = null;
                t42Var.f33337c = null;
                t42Var.f33338d = 0;
                w73Var.mo240b();
                break;
            default:
                az8 az8Var = t42Var.f33335a;
                yy8 yy8Var = t42Var.f33336b;
                re2 re2Var = yy8Var != null ? new re2(yy8.m12773a(yy8Var.f42536i)) : null;
                yy8 yy8Var2 = t42Var.f33337c;
                re2 re2Var2 = yy8Var2 != null ? new re2(yy8.m12773a(yy8Var2.f42536i)) : null;
                if (re2Var == null) {
                    yy8 yy8VarMo720a = az8Var.mo720a();
                    t42Var.f33336b = yy8VarMo720a;
                    t42Var.f33337c = yy8VarMo720a;
                    t42Var.f33338d = 1;
                } else {
                    long j = re2Var.f30355i;
                    if (re2Var2 == null) {
                        yy8 yy8VarMo720a2 = az8Var.mo720a();
                        t42Var.f33336b = yy8VarMo720a2;
                        t42Var.f33337c = yy8VarMo720a2;
                        t42Var.f33338d = 1;
                    } else {
                        long j2 = re2Var2.f30355i;
                        if (re2.m9261g(j) || re2.m9261g(j2)) {
                            yy8 yy8VarMo720a3 = az8Var.mo720a();
                            t42Var.f33336b = yy8VarMo720a3;
                            t42Var.f33337c = yy8VarMo720a3;
                            t42Var.f33338d = 1;
                        } else {
                            ve2 ve2Var = ve2.MILLISECONDS;
                            if (re2.m9257c(j, C0823w5.m11359V(2000, ve2Var)) <= 0 && re2.m9257c(j2, C0823w5.m11359V(600, ve2Var)) <= 0) {
                                t42Var.f33337c = az8Var.mo720a();
                                int i = t42Var.f33338d + 1;
                                t42Var.f33338d = i;
                                if (i >= 5) {
                                    t42Var.f33336b = null;
                                    t42Var.f33337c = null;
                                    t42Var.f33338d = 0;
                                    w73Var.mo240b();
                                }
                            } else {
                                yy8 yy8VarMo720a4 = az8Var.mo720a();
                                t42Var.f33336b = yy8VarMo720a4;
                                t42Var.f33337c = yy8VarMo720a4;
                                t42Var.f33338d = 1;
                            }
                        }
                    }
                }
                break;
        }
        return dc9Var;
    }
}
