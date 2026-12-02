package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yt1 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f42321p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ek3 f42322q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f42323r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f42324s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt1(ek3 ek3Var, String str, long j, byte b) {
        super(0, C0863x8.class, "stillCurrent", "updatePrivacy$stillCurrent(Lcom/skiy/lane/data/repository/CurrentUserCache;Ljava/lang/String;J)Z", 0);
        this.f42321p = b;
        switch (b) {
            case 1:
                this.f42322q = ek3Var;
                this.f42323r = str;
                this.f42324s = j;
                super(0, C0863x8.class, "stillCurrent", "updateProfile$stillCurrent(Lcom/skiy/lane/data/repository/CurrentUserCache;Ljava/lang/String;J)Z", 0);
                break;
            case 2:
                this.f42322q = ek3Var;
                this.f42323r = str;
                this.f42324s = j;
                super(0, C0863x8.class, "stillCurrent", "updateStatusTrackId$stillCurrent(Lcom/skiy/lane/data/repository/CurrentUserCache;Ljava/lang/String;J)Z", 0);
                break;
            default:
                this.f42322q = ek3Var;
                this.f42323r = str;
                this.f42324s = j;
                break;
        }
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f42321p;
        long j = this.f42324s;
        String str = this.f42323r;
        ek3 ek3Var = this.f42322q;
        switch (b) {
            case 0:
                return Boolean.valueOf(ek3.m2960r(ek3Var, str, j));
            case 1:
                return Boolean.valueOf(ek3.m2961t(ek3Var, str, j));
            default:
                return Boolean.valueOf(ek3.m2962v(ek3Var, str, j));
        }
    }
}
