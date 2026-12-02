package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zh8 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43398i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ai8 f43399j;

    public /* synthetic */ zh8(ai8 ai8Var, byte b) {
        this.f43398i = b;
        this.f43399j = ai8Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f43398i;
        ai8 ai8Var = this.f43399j;
        switch (b) {
            case 0:
                return ai8Var.f872c.m5004m();
            default:
                return Long.valueOf(ai8Var.f872c.m5005n());
        }
    }
}
