package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pz4 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f28148p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ uz4 f28149q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f28150r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f28151s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ long f28152t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz4(long j, uz4 uz4Var, String str, long j2, long j3) {
        super(0, C0863x8.class, "isCurrent", "playProfileListeningTrack$isCurrent(JLcom/skiy/lane/ui/screens/main/MainViewModel;Ljava/lang/String;JJ)Z", 0);
        this.f28148p = j;
        this.f28149q = uz4Var;
        this.f28150r = str;
        this.f28151s = j2;
        this.f28152t = j3;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        return Boolean.valueOf(uz4.m10840z(this.f28148p, this.f28149q, this.f28150r, this.f28151s, this.f28152t));
    }
}
