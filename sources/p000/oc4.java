package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oc4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25205i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ c98 f25206j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bz0 f25207k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f25208l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ w73 f25209m;

    public /* synthetic */ oc4(bz0 bz0Var, w73 w73Var, c98 c98Var, w73 w73Var2) {
        this.f25207k = bz0Var;
        this.f25208l = w73Var;
        this.f25206j = c98Var;
        this.f25209m = w73Var2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f25205i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f25209m;
        w73 w73Var2 = this.f25208l;
        bz0 bz0Var = this.f25207k;
        c98 c98Var = this.f25206j;
        switch (b) {
            case 0:
                if (!bz0Var.m1382b() && ((Boolean) w73Var2.mo240b()).booleanValue()) {
                    if (!c98Var.m1637e()) {
                        w73Var.getClass();
                        bz0Var.m1383c(false, w73Var);
                    } else {
                        bz0Var.m1381a(w73Var);
                    }
                }
                break;
            default:
                if (((d98) c98Var.f3936d.getValue()) != d98.f5742i) {
                    bz0Var.m1383c(true, new C0311ib(w73Var2, w73Var, (byte) 6));
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ oc4(c98 c98Var, bz0 bz0Var, w73 w73Var, w73 w73Var2) {
        this.f25206j = c98Var;
        this.f25207k = bz0Var;
        this.f25208l = w73Var;
        this.f25209m = w73Var2;
    }
}
