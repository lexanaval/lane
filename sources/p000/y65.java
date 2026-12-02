package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y65 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41416i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ h75 f41417j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ kh6 f41418k;

    public /* synthetic */ y65(h75 h75Var, kh6 kh6Var, byte b) {
        this.f41416i = b;
        this.f41417j = h75Var;
        this.f41418k = kh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f41416i;
        kh6 kh6Var = this.f41418k;
        h75 h75Var = this.f41417j;
        switch (b) {
            case 0:
                h75Var.f12316o.m2269y(h75Var.m4400F(kh6Var));
                h75Var.f12312k.m2523x(kh6Var.mo1067g().m12077a(17) ? kh6Var.mo1101x0() : kz8.f18868a);
                break;
            default:
                h75Var.f12316o.m2269y(h75Var.m4400F(kh6Var));
                break;
        }
    }
}
