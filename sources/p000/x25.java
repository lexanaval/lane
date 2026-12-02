package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x25 implements p35 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39621i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f39622j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f39623k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f39624l;

    public /* synthetic */ x25(Object obj, int i, int i2, byte b) {
        this.f39621i = b;
        this.f39622j = obj;
        this.f39623k = i;
        this.f39624l = i2;
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        byte b = this.f39621i;
        int i2 = this.f39624l;
        int i3 = this.f39623k;
        Object obj = this.f39622j;
        switch (b) {
            case 0:
                dq3Var.mo1252H(((r35) obj).f29894c, i, i3, i2);
                break;
            case 1:
                dq3Var.mo1289q(((r35) obj).f29894c, i, i3, i2);
                break;
            case 2:
                dq3Var.mo1298u0(((r35) obj).f29894c, i, i3, i2);
                break;
            default:
                dq3Var.mo1255L(((q35) obj).f28306i.f29894c, i, i3, i2);
                break;
        }
    }
}
