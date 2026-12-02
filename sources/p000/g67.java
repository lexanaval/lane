package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g67 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10627i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f10628j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f10629k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f10630l;

    public /* synthetic */ g67(String str, boolean z, w73 w73Var, int i, byte b) {
        this.f10627i = b;
        this.f10628j = str;
        this.f10629k = z;
        this.f10630l = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f10627i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f10630l;
        boolean z = this.f10629k;
        String str = this.f10628j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                o67.m7805c(str, z, w73Var, k93Var, i15.m4828F(1));
                break;
            case 1:
                kn8.m6353b(str, z, w73Var, k93Var, i15.m4828F(1));
                break;
            case 2:
                s29.m9562f(str, z, w73Var, k93Var, i15.m4828F(1));
                break;
            default:
                le9.m6786a(str, z, w73Var, k93Var, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }
}
