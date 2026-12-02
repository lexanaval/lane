package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g35 implements xp4, z35, m65, tl1 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10444i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f10445j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f10446k;

    public /* synthetic */ g35(int i, int i2, byte b) {
        this.f10444i = b;
        this.f10445j = i;
        this.f10446k = i2;
    }

    @Override // p000.z35
    /* JADX INFO: renamed from: a */
    public final void mo2860a(r35 r35Var) {
        r35Var.m9183y(this.f10445j, this.f10446k);
    }

    @Override // p000.tl1
    public final void accept(Object obj) {
        switch (this.f10444i) {
            case 3:
                ((kh6) obj).mo1014B(this.f10445j, this.f10446k);
                break;
            default:
                ((kh6) obj).mo1089r0(this.f10445j, this.f10446k);
                break;
        }
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        ((zb6) obj).mo1456H(this.f10445j, this.f10446k);
    }

    @Override // p000.m65
    /* JADX INFO: renamed from: d */
    public final void mo2862d(n55 n55Var, int i) {
        n55Var.mo5529c(i, this.f10445j, this.f10446k);
    }
}
