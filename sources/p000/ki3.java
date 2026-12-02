package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ki3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17927i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f17928j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ rg3 f17929k;

    public /* synthetic */ ki3(y73 y73Var, rg3 rg3Var) {
        this.f17928j = y73Var;
        this.f17929k = rg3Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f17927i;
        dc9 dc9Var = dc9.f5870a;
        rg3 rg3Var = this.f17929k;
        y73 y73Var = this.f17928j;
        switch (b) {
            case 0:
                String str = rg3Var.f30446m;
                if (str != null) {
                    if (nl8.m7654p0(str)) {
                        str = null;
                    }
                    if (str != null) {
                        y73Var.mo37c(str);
                    }
                }
                break;
            default:
                y73Var.mo37c(rg3Var);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ ki3(rg3 rg3Var, y73 y73Var) {
        this.f17929k = rg3Var;
        this.f17928j = y73Var;
    }
}
