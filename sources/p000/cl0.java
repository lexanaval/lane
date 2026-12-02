package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cl0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4596i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ List f4597j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f4598k;

    public /* synthetic */ cl0(List list, ob5 ob5Var, int i, byte b) {
        this.f4596i = b;
        this.f4597j = list;
        this.f4598k = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f4596i;
        dc9 dc9Var = dc9.f5870a;
        ob5 ob5Var = this.f4598k;
        List list = this.f4597j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                gl0.m4138c(list, ob5Var, k93Var, i15.m4828F(1));
                break;
            default:
                sd5.m9736i(list, ob5Var, k93Var, i15.m4828F(49));
                break;
        }
        return dc9Var;
    }
}
