package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r77 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30093i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f30094j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f30095k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f30096l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ w73 f30097m;

    public /* synthetic */ r77(String str, boolean z, boolean z2, w73 w73Var, int i, byte b) {
        this.f30093i = b;
        this.f30094j = str;
        this.f30095k = z;
        this.f30096l = z2;
        this.f30097m = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f30093i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                u77.m10654e(this.f30094j, this.f30095k, this.f30096l, this.f30097m, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                kn8.m6352a(this.f30094j, this.f30095k, this.f30096l, this.f30097m, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }
}
