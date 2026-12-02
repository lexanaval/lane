package p000;

/* JADX INFO: renamed from: mq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0473mq implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22613i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f22614j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f22615k;

    public /* synthetic */ C0473mq(Object obj, long j, byte b) {
        this.f22613i = b;
        this.f22615k = obj;
        this.f22614j = j;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f22613i) {
            case 0:
                return ((d78) ((o01) this.f22615k)).mo321c(this.f22614j);
            default:
                return new vv8(this.f22614j, (String) this.f22615k);
        }
    }
}
