package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ge6 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10968i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f10969j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f10970k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f10971l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ob5 f10972m;

    public /* synthetic */ ge6(String str, long j, boolean z, ob5 ob5Var, int i) {
        this.f10969j = str;
        this.f10970k = j;
        this.f10971l = z;
        this.f10972m = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f10968i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                yy4.m12750c(i15.m4828F(3073), this.f10970k, (k93) obj, this.f10972m, this.f10969j, this.f10971l);
                break;
            default:
                ((Integer) obj2).getClass();
                hq6.m4672d(i15.m4828F(1), this.f10970k, (k93) obj, this.f10972m, this.f10969j, this.f10971l);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ ge6(boolean z, long j, String str, ob5 ob5Var, int i) {
        this.f10971l = z;
        this.f10970k = j;
        this.f10969j = str;
        this.f10972m = ob5Var;
    }
}
