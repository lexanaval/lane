package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h47 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12169i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f12170j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ short f12171k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f12172l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f12173m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ n83 f12174n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h47(Object obj, boolean z, n83 n83Var, int i, int i2, byte b) {
        this.f12169i = b;
        this.f12173m = obj;
        this.f12170j = z;
        this.f12174n = n83Var;
        this.f12171k = i;
        this.f12172l = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12169i;
        dc9 dc9Var = dc9.f5870a;
        short s = this.f12171k;
        Object obj3 = this.f12173m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(s | 1);
                i47.m4875g((ob5) obj3, this.f12170j, (bh1) this.f12174n, (k93) obj, iM4828F, this.f12172l);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(s | 1);
                rn8.m9366g((qz6) obj3, this.f12170j, this.f12174n, (k93) obj, iM4828F2, this.f12172l);
                break;
        }
        return dc9Var;
    }
}
