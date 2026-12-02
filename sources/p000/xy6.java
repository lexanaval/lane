package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xy6 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41064i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f41065j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ qz6 f41066k;

    public /* synthetic */ xy6(qz6 qz6Var, y73 y73Var) {
        this.f41064i = (byte) 3;
        this.f41066k = qz6Var;
        this.f41065j = y73Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f41064i;
        dc9 dc9Var = dc9.f5870a;
        y73 y73Var = this.f41065j;
        qz6 qz6Var = this.f41066k;
        switch (b) {
            case 0:
                y73Var.mo37c(qz6Var);
                break;
            case 1:
                y73Var.mo37c(qz6Var);
                break;
            case 2:
                y73Var.mo37c(qz6Var);
                break;
            default:
                if (qz6Var != null) {
                    y73Var.mo37c(qz6Var);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ xy6(y73 y73Var, qz6 qz6Var, byte b) {
        this.f41064i = b;
        this.f41065j = y73Var;
        this.f41066k = qz6Var;
    }
}
