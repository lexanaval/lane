package p000;

/* JADX INFO: renamed from: ed */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0165ed implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7524i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f7525j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f7526k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ob5 f7527l;

    public /* synthetic */ C0165ed(String str, w73 w73Var, ob5 ob5Var, int i, byte b) {
        this.f7524i = b;
        this.f7525j = str;
        this.f7526k = w73Var;
        this.f7527l = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f7524i;
        dc9 dc9Var = dc9.f5870a;
        ob5 ob5Var = this.f7527l;
        w73 w73Var = this.f7526k;
        String str = this.f7525j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                AbstractC0498ne.m7478h(str, w73Var, ob5Var, k93Var, i15.m4828F(1));
                break;
            case 1:
                o99.m7863i(str, w73Var, ob5Var, k93Var, i15.m4828F(1));
                break;
            case 2:
                o99.m7863i(str, w73Var, ob5Var, k93Var, i15.m4828F(1));
                break;
            case 3:
                qu4.m8945a(str, w73Var, ob5Var, k93Var, i15.m4828F(1));
                break;
            case 4:
                hq6.m4677i(str, w73Var, ob5Var, k93Var, i15.m4828F(1));
                break;
            default:
                s85.m9655b(str, w73Var, ob5Var, k93Var, i15.m4828F(49));
                break;
        }
        return dc9Var;
    }
}
