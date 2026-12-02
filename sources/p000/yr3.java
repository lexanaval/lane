package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yr3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ String f42275i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f42276j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f42277k;

    public /* synthetic */ yr3(int i, String str, boolean z) {
        this.f42275i = str;
        this.f42276j = i;
        this.f42277k = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        us8 us8Var = (us8) obj;
        dx8 dx8Var = us8Var.f36096p;
        String str = this.f42275i;
        if (dx8Var != null) {
            long j = dx8Var.f6870a;
            ni0.m7522I(us8Var, (int) (j >> 32), (int) (j & 4294967295L), str);
        } else {
            ni0.m7522I(us8Var, dx8.m2614g(us8Var.f36095o), dx8.m2613f(us8Var.f36095o), str);
        }
        int iM2614g = dx8.m2614g(us8Var.f36095o);
        int i = this.f42276j;
        int i2 = iM2614g + i;
        int length = i > 0 ? i2 - 1 : i2 - str.length();
        us8Var.f36093m = this.f42277k;
        int iM7752k = nv4.m7752k(length, 0, us8Var.f36091k.length());
        us8Var.m10800g(qr4.m8900c(iM7752k, iM7752k));
        return dc9.f5870a;
    }
}
