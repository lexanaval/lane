package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b35 implements xp4, p35 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2004i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ r35 f2005j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f2006k;

    public /* synthetic */ b35(r35 r35Var, boolean z, byte b) {
        this.f2004i = b;
        this.f2005j = r35Var;
        this.f2006k = z;
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: b */
    public final void mo92b(dq3 dq3Var, int i) {
        byte b = this.f2004i;
        boolean z = this.f2006k;
        r35 r35Var = this.f2005j;
        switch (b) {
            case 1:
                dq3Var.mo1301w0(r35Var.f29894c, i, z);
                break;
            case 2:
                dq3Var.mo1290q0(r35Var.f29894c, i, z);
                break;
            default:
                dq3Var.mo1266a0(r35Var.f29894c, i, z);
                break;
        }
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        byte b = this.f2004i;
        boolean z = this.f2006k;
        r35 r35Var = this.f2005j;
        zb6 zb6Var = (zb6) obj;
        switch (b) {
            case 0:
                zb6Var.mo1477t(r35Var.f29907p.f6011t, z);
                break;
            default:
                zb6Var.mo1477t(r35Var.f29907p.f6011t, z);
                break;
        }
    }
}
