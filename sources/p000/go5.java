package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class go5 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11567i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jo5 f11568j;

    public /* synthetic */ go5(jo5 jo5Var, byte b) {
        this.f11567i = b;
        this.f11568j = jo5Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f11567i;
        jo5 jo5Var = this.f11568j;
        switch (b) {
            case 0:
                return jo5Var.f16514b.m5004m();
            default:
                return Long.valueOf(jo5Var.f16514b.m5005n());
        }
    }
}
