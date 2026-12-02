package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bw6 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f3356p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f3357q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f3358r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f3359s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw6(dw6 dw6Var, long j, t07 t07Var, byte b) {
        super(0, C0863x8.class, "stillCurrent", "requestRefresh$stillCurrent(Lcom/skiy/lane/premium/PremiumAccountSynchronizer;JLcom/skiy/lane/presence/PresenceAuthIdentity;)Z", 0);
        this.f3356p = b;
        switch (b) {
            case 1:
                this.f3357q = dw6Var;
                this.f3358r = j;
                this.f3359s = t07Var;
                super(0, C0863x8.class, "stillCurrent", "requestRefresh$stillCurrent(Lcom/skiy/lane/premium/PremiumAccountSynchronizer;JLcom/skiy/lane/presence/PresenceAuthIdentity;)Z", 0);
                break;
            default:
                this.f3357q = dw6Var;
                this.f3358r = j;
                this.f3359s = t07Var;
                break;
        }
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f3356p;
        long j = this.f3358r;
        Object obj = this.f3359s;
        Object obj2 = this.f3357q;
        switch (b) {
            case 0:
                return Boolean.valueOf(dw6.m2581f((dw6) obj2, j, (t07) obj));
            case 1:
                return Boolean.valueOf(dw6.m2581f((dw6) obj2, j, (t07) obj));
            default:
                return Boolean.valueOf(xp6.m12294y((String) obj2, (id0) obj, j));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw6(String str, id0 id0Var, long j) {
        super(0, C0863x8.class, "isCurrentSession", "invokeSuspend$isCurrentSession(Ljava/lang/String;Lcom/skiy/lane/data/repository/AuthRepository;J)Z", 0);
        this.f3356p = (byte) 2;
        this.f3357q = str;
        this.f3359s = id0Var;
        this.f3358r = j;
    }
}
