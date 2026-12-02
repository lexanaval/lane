package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pv0 implements xp4, tl1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27904i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f27905j;

    public /* synthetic */ pv0(float f, byte b) {
        this.f27904i = b;
        this.f27905j = f;
    }

    @Override // p000.tl1
    public final void accept(Object obj) {
        byte b = this.f27904i;
        float f = this.f27905j;
        kh6 kh6Var = (kh6) obj;
        switch (b) {
            case 3:
                kh6Var.mo1040O(f);
                break;
            default:
                kh6Var.mo1036M(f);
                break;
        }
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        byte b = this.f27904i;
        float f = this.f27905j;
        zb6 zb6Var = (zb6) obj;
        switch (b) {
            case 1:
                zb6Var.mo1468k(f);
                break;
            default:
                zb6Var.mo1468k(f);
                break;
        }
    }
}
