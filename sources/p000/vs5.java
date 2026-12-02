package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vs5 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37515i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f37516j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f37517k;

    public /* synthetic */ vs5(String str, ob5 ob5Var, int i, byte b) {
        this.f37515i = b;
        this.f37516j = str;
        this.f37517k = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f37515i;
        dc9 dc9Var = dc9.f5870a;
        ob5 ob5Var = this.f37517k;
        String str = this.f37516j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                y95.m12524b(str, ob5Var, k93Var, i15.m4828F(49));
                break;
            case 1:
                mw6.m7351a(str, ob5Var, k93Var, i15.m4828F(1));
                break;
            case 2:
                x57.m11884f(str, ob5Var, k93Var, i15.m4828F(1));
                break;
            case 3:
                u77.m10655f(str, ob5Var, k93Var, i15.m4828F(49));
                break;
            case 4:
                k97.m6102a(str, ob5Var, k93Var, i15.m4828F(49));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                m15.m7051l(str, ob5Var, k93Var, i15.m4828F(49));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                p19.m8257a(str, ob5Var, k93Var, i15.m4828F(1));
                break;
            default:
                be9.m1134a(str, ob5Var, k93Var, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }
}
