package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uq4 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36015i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ f98 f36016j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f36017k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uq4(f98 f98Var, int i, int i2, byte b) {
        this.f36015i = b;
        this.f36016j = f98Var;
        this.f36017k = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36015i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f36017k;
        f98 f98Var = this.f36016j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                ar4.m550a(f98Var, b2, k93Var, i15.m4828F(57));
                break;
            case 1:
                zn5.m13070e(f98Var, b2, k93Var, i15.m4828F(57));
                break;
            case 2:
                e77.m2835b(f98Var, b2, k93Var, i15.m4828F(57));
                break;
            default:
                s29.m9561e(f98Var, b2, k93Var, i15.m4828F(57));
                break;
        }
        return dc9Var;
    }
}
