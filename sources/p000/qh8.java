package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qh8 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28836i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yh8 f28837j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f28838k;

    public /* synthetic */ qh8(yh8 yh8Var, w73 w73Var, int i, byte b) {
        this.f28836i = b;
        this.f28837j = yh8Var;
        this.f28838k = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28836i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f28838k;
        yh8 yh8Var = this.f28837j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                th8.m10309c(yh8Var, w73Var, k93Var, i15.m4828F(1));
                break;
            default:
                th8.m10311e(yh8Var, w73Var, k93Var, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }
}
