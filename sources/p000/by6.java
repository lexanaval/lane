package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class by6 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f3446i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f3447j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f3448k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ob5 f3449l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ float f3450m;

    public /* synthetic */ by6(String str, String str2, ob5 ob5Var, float f, int i, byte b) {
        this.f3446i = b;
        this.f3447j = str;
        this.f3448k = str2;
        this.f3449l = ob5Var;
        this.f3450m = f;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f3446i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                cy6.m2167d(this.f3447j, this.f3448k, this.f3449l, this.f3450m, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                cy6.m2164a(this.f3447j, this.f3448k, this.f3449l, this.f3450m, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }
}
