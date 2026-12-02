package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n10 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23101i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f23102j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f23103k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n10(Object obj, int i, byte b) {
        this.f23101i = b;
        this.f23103k = obj;
        this.f23102j = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f23101i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f23102j;
        Object obj3 = this.f23103k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                fy5.m3826o((w00) obj3, (k93) obj, i15.m4828F(b2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                du4.m2541a(i15.m4828F(b2 | 1), (w73) obj3, (k93) obj);
                break;
            default:
                ((Integer) obj2).getClass();
                um7.m10765a((jk4) obj3, (k93) obj, i15.m4828F(b2 | 1));
                break;
        }
        return dc9Var;
    }
}
