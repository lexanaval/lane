package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e86 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ l86 f7311p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f7312q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ kb6 f7313r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f7314s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f7315t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e86(l86 l86Var, long j, kb6 kb6Var, String str, String str2) {
        super(0, C0863x8.class, "isCurrentRequest", "invokeSuspend$isCurrentRequest(Lcom/skiy/lane/player/PlaybackController;JLcom/skiy/lane/player/PlaybackWaveRequest;Ljava/lang/String;Ljava/lang/String;)Z", 0);
        this.f7311p = l86Var;
        this.f7312q = j;
        this.f7313r = kb6Var;
        this.f7314s = str;
        this.f7315t = str2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        return Boolean.valueOf(g86.m3968A(this.f7311p, this.f7312q, this.f7313r, this.f7314s, this.f7315t));
    }
}
