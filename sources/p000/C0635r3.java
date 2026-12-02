package p000;

/* JADX INFO: renamed from: r3 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0635r3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f29861i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f29862j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f29863k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f29864l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ i83 f29865m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ float f29866n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f29867o;

    public /* synthetic */ C0635r3(String str, x67 x67Var, w73 w73Var, y73 y73Var, float f, l77 l77Var, int i) {
        this.f29861i = (byte) 2;
        this.f29863k = str;
        this.f29864l = x67Var;
        this.f29862j = w73Var;
        this.f29865m = y73Var;
        this.f29866n = f;
        this.f29867o = l77Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f29861i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f29867o;
        i83 i83Var = this.f29865m;
        Object obj4 = this.f29864l;
        Object obj5 = this.f29863k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                kg3.m6282e(this.f29862j, (w73) obj5, (w73) obj4, (w73) i83Var, this.f29866n, (C0120d4) obj3, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                AbstractC0298hz.m4737f(this.f29862j, (w73) obj5, (w73) obj4, (w73) i83Var, this.f29866n, (C0039az) obj3, (k93) obj, iM4828F2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(1);
                yy4.m12755h((String) obj5, (x67) obj4, this.f29862j, (y73) i83Var, this.f29866n, (l77) obj3, (k93) obj, iM4828F3);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0635r3(w73 w73Var, w73 w73Var2, w73 w73Var3, w73 w73Var4, float f, Object obj, int i, byte b) {
        this.f29861i = b;
        this.f29862j = w73Var;
        this.f29863k = w73Var2;
        this.f29864l = w73Var3;
        this.f29865m = w73Var4;
        this.f29866n = f;
        this.f29867o = obj;
    }
}
