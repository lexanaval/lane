package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pi1 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27312i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ri1 f27313j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0429lj f27314k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ bh1 f27315l;

    public /* synthetic */ pi1(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, ri1 ri1Var, bh1 bh1Var) {
        this.f27314k = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f27313j = ri1Var;
        this.f27315l = bh1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27312i;
        dc9 dc9Var = dc9.f5870a;
        bh1 bh1Var = this.f27315l;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f27314k;
        ri1 ri1Var = this.f27313j;
        k93 k93Var = (k93) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    k93Var.m6065c0(866651995);
                    oj1.m8042a(viewTreeObserverOnGlobalLayoutListenerC0429lj, ri1Var.f30527l, bh1Var, k93Var, 0);
                    k93Var.m6090p(false);
                }
                break;
            default:
                num.getClass();
                ri1Var.m9285a(viewTreeObserverOnGlobalLayoutListenerC0429lj, bh1Var, k93Var, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ pi1(ri1 ri1Var, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, bh1 bh1Var, int i) {
        this.f27313j = ri1Var;
        this.f27314k = viewTreeObserverOnGlobalLayoutListenerC0429lj;
        this.f27315l = bh1Var;
    }
}
