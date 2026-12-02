package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ud0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35439i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ wd0 f35440j;

    public /* synthetic */ ud0(wd0 wd0Var, byte b) {
        this.f35439i = b;
        this.f35440j = wd0Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f35439i;
        wd0 wd0Var = this.f35440j;
        switch (b) {
            case 0:
                return Long.valueOf(wd0Var.f38570b.m5005n());
            case 1:
                String str = (String) wd0Var.f38570b.f14328v.f32186i.getValue();
                return str == null ? jd4.m5641b(mc4.f21447Q3, new Object[0]) : str;
            default:
                return (String) wd0Var.f38570b.f14328v.f32186i.getValue();
        }
    }
}
