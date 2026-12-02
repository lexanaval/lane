package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h40 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12129i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f12130j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f12131k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f12132l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f12133m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f12134n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f12135o;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h40(j39 j39Var, String str, String str2, boolean z, w73 w73Var, int i) {
        this.f12134n = j39Var;
        this.f12130j = str;
        this.f12135o = str2;
        this.f12132l = z;
        this.f12131k = w73Var;
        this.f12133m = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f12129i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f12135o;
        Object obj4 = this.f12134n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(this.f12133m | 1);
                t40.m10064g((j39) obj4, this.f12130j, (String) obj3, this.f12132l, this.f12131k, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(24577);
                zu0.m13142c(this.f12130j, this.f12131k, this.f12132l, (w73) obj4, (bh1) obj3, (k93) obj, iM4828F2, this.f12133m);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h40(String str, w73 w73Var, boolean z, w73 w73Var2, bh1 bh1Var, int i, int i2) {
        this.f12130j = str;
        this.f12131k = w73Var;
        this.f12132l = z;
        this.f12134n = w73Var2;
        this.f12135o = bh1Var;
        this.f12133m = i2;
    }
}
