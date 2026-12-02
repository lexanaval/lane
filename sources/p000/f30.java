package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f30 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8768i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f8769j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ j39 f8770k;

    public /* synthetic */ f30(j39 j39Var, y73 y73Var) {
        this.f8768i = (byte) 3;
        this.f8770k = j39Var;
        this.f8769j = y73Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f8768i;
        dc9 dc9Var = dc9.f5870a;
        j39 j39Var = this.f8770k;
        y73 y73Var = this.f8769j;
        switch (b) {
            case 0:
                y73Var.mo37c(j39Var.f15651a);
                break;
            case 1:
                y73Var.mo37c(j39Var.f15651a);
                break;
            case 2:
                y73Var.mo37c(j39Var.f15651a);
                break;
            case 3:
                if (j39Var != null) {
                    y73Var.mo37c(j39Var);
                }
                break;
            case 4:
                y73Var.mo37c(j39Var);
                break;
            default:
                y73Var.mo37c(j39Var);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ f30(y73 y73Var, j39 j39Var, byte b) {
        this.f8768i = b;
        this.f8769j = y73Var;
        this.f8770k = j39Var;
    }
}
