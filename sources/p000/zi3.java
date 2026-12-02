package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zi3 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43422i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f43423j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ej3 f43424k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f43425l;

    public /* synthetic */ zi3(long j, ej3 ej3Var, String str) {
        this.f43423j = j;
        this.f43424k = ej3Var;
        this.f43425l = str;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f43422i;
        boolean z = false;
        String str = this.f43425l;
        ej3 ej3Var = this.f43424k;
        long j = this.f43423j;
        switch (b) {
            case 0:
                if (ej3Var.f7793A == j && ((hj3) ej3Var.f7829t.getValue()).f12894a == null && ej3Var.m2945c(str)) {
                    z = true;
                }
                break;
            default:
                if (j == ej3Var.f7794B && ej3Var.f7804L == null && ej3Var.m2945c(str)) {
                    z = true;
                }
                break;
        }
        return Boolean.valueOf(z);
    }

    public /* synthetic */ zi3(ej3 ej3Var, long j, String str) {
        this.f43424k = ej3Var;
        this.f43423j = j;
        this.f43425l = str;
    }
}
