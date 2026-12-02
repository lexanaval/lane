package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oz4 extends x83 implements w73 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f26524p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ uz4 f26525q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f26526r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f26527s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz4(long j, long j2, uz4 uz4Var, String str) {
        super(0, C0863x8.class, "isCurrent", "playHomeTrack$isCurrent(JLcom/skiy/lane/ui/screens/main/MainViewModel;Ljava/lang/String;J)Z", 0);
        this.f26524p = j;
        this.f26525q = uz4Var;
        this.f26526r = str;
        this.f26527s = j2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        String str = this.f26526r;
        return Boolean.valueOf(uz4.m10839x(this.f26524p, this.f26527s, this.f26525q, str));
    }
}
