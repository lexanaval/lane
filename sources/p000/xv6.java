package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xv6 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f40960p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ dw6 f40961q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ t07 f40962r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xv6(dw6 dw6Var, t07 t07Var, byte b) {
        super(0, C0863x8.class, "stillCurrent", "acknowledgeActivation$stillCurrent(Lcom/skiy/lane/premium/PremiumAccountSynchronizer;Lcom/skiy/lane/presence/PresenceAuthIdentity;)Z", 0);
        this.f40960p = b;
        switch (b) {
            case 1:
                this.f40961q = dw6Var;
                this.f40962r = t07Var;
                super(0, C0863x8.class, "current", "invokeSuspend$lambda$0$current(Lcom/skiy/lane/premium/PremiumAccountSynchronizer;Lcom/skiy/lane/presence/PresenceAuthIdentity;)Z", 0);
                break;
            default:
                this.f40961q = dw6Var;
                this.f40962r = t07Var;
                break;
        }
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f40960p;
        t07 t07Var = this.f40962r;
        dw6 dw6Var = this.f40961q;
        switch (b) {
            case 0:
                break;
        }
        return Boolean.valueOf(z14.m12812k(dw6Var.f6787b.f32186i.getValue(), t07Var));
    }
}
