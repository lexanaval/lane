package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e79 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7288i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f7289j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f7290k;

    public /* synthetic */ e79(Object obj, Object obj2, byte b) {
        this.f7288i = b;
        this.f7289j = obj;
        this.f7290k = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7288i) {
            case 0:
                Runnable runnable = (Runnable) this.f7289j;
                f79 f79Var = (f79) this.f7290k;
                try {
                    runnable.run();
                    return;
                } finally {
                    f79Var.m3319a();
                }
            case 1:
                r68 r68Var = (r68) this.f7289j;
                up4 up4Var = (up4) this.f7290k;
                if (r68Var.f36339i instanceof C0335j0) {
                    up4Var.cancel(false);
                    return;
                }
                return;
            default:
                hq9 hq9Var = (hq9) this.f7289j;
                qn4 qn4Var = (qn4) this.f7290k;
                if (hq9Var.f13232k) {
                    return;
                }
                hq9Var.f13233l = qn4Var;
                qn4Var.m8800a(hq9Var);
                return;
        }
    }
}
