package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dv8 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6752i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ bk7 f6753j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ bk7 f6754k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ pv8 f6755l;

    public /* synthetic */ dv8(bk7 bk7Var, bk7 bk7Var2, pv8 pv8Var, byte b) {
        this.f6752i = b;
        this.f6753j = bk7Var;
        this.f6754k = bk7Var2;
        this.f6755l = pv8Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f6752i;
        dc9 dc9Var = dc9.f5870a;
        bk7 bk7Var = this.f6754k;
        pv8 pv8Var = this.f6755l;
        bk7 bk7Var2 = this.f6753j;
        switch (b) {
            case 0:
                pv8.m8535h(bk7Var2, bk7Var, pv8Var);
                break;
            case 1:
                pv8.m8534f(bk7Var2, bk7Var, pv8Var);
                break;
            case 2:
                pv8.m8534f(bk7Var2, bk7Var, pv8Var);
                break;
            default:
                pv8.m8535h(bk7Var2, bk7Var, pv8Var);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ dv8(bk7 bk7Var, pv8 pv8Var, bk7 bk7Var2, byte b) {
        this.f6752i = b;
        this.f6753j = bk7Var;
        this.f6755l = pv8Var;
        this.f6754k = bk7Var2;
    }
}
