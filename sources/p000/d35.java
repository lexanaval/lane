package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d35 implements xp4, tl1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5432i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f5433j;

    public /* synthetic */ d35(byte b, boolean z) {
        this.f5432i = b;
        this.f5433j = z;
    }

    @Override // p000.tl1
    public final void accept(Object obj) {
        byte b = this.f5432i;
        boolean z = this.f5433j;
        kh6 kh6Var = (kh6) obj;
        switch (b) {
            case 1:
                kh6Var.mo1044Q(z);
                break;
            case 2:
                kh6Var.mo1083o0(z);
                break;
            default:
                kh6Var.mo1076l(z);
                break;
        }
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        ((zb6) obj).mo1472o(this.f5433j);
    }
}
