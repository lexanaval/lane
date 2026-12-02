package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ux4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36252i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ae6 f36253j;

    public /* synthetic */ ux4(ae6 ae6Var, byte b) {
        this.f36252i = b;
        this.f36253j = ae6Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        boolean zM267c;
        byte b = this.f36252i;
        boolean z = true;
        ae6 ae6Var = this.f36253j;
        switch (b) {
            case 0:
                zM267c = ae6Var.m267c();
                break;
            case 1:
                zM267c = ae6Var.m267c();
                break;
            case 2:
                zM267c = ae6Var.m267c();
                break;
            default:
                if (ae6Var.m267c() && !ae6Var.m268d()) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
        return Boolean.valueOf(!zM267c);
    }
}
