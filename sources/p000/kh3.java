package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kh3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17897i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ f98 f17898j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f17899k;

    public /* synthetic */ kh3(f98 f98Var, ob5 ob5Var, int i, byte b) {
        this.f17897i = b;
        this.f17898j = f98Var;
        this.f17899k = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17897i;
        dc9 dc9Var = dc9.f5870a;
        ob5 ob5Var = this.f17899k;
        f98 f98Var = this.f17898j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                lh3.m6816a(i15.m4828F(9), k93Var, ob5Var, f98Var);
                break;
            default:
                lh3.m6817b(i15.m4828F(57), k93Var, ob5Var, f98Var);
                break;
        }
        return dc9Var;
    }
}
