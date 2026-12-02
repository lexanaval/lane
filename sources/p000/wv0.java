package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wv0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39328i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ pv8 f39329j;

    public /* synthetic */ wv0(pv8 pv8Var, int i, byte b) {
        this.f39328i = b;
        this.f39329j = pv8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f39328i;
        dc9 dc9Var = dc9.f5870a;
        pv8 pv8Var = this.f39329j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                gw0.m4316e(pv8Var, k93Var, i15.m4828F(1));
                break;
            default:
                gw0.m4315d(pv8Var, k93Var, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }
}
