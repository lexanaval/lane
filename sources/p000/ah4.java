package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ah4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f779i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ dd3 f780j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ch4 f781k;

    public /* synthetic */ ah4(dd3 dd3Var, ch4 ch4Var, byte b) {
        this.f779i = b;
        this.f780j = dd3Var;
        this.f781k = ch4Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f779i;
        dc9 dc9Var = dc9.f5870a;
        ch4 ch4Var = this.f781k;
        dd3 dd3Var = this.f780j;
        C0585pr c0585pr = (C0585pr) obj;
        switch (b) {
            case 0:
                dd3Var.m2340g(((Number) c0585pr.m8478e()).floatValue());
                ch4Var.f4294c.mo240b();
                break;
            default:
                dd3Var.m2340g(((Number) c0585pr.m8478e()).floatValue());
                ch4Var.f4294c.mo240b();
                break;
        }
        return dc9Var;
    }
}
