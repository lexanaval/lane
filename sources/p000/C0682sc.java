package p000;

/* JADX INFO: renamed from: sc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0682sc implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32065i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ zo1 f32066j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f32067k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ v78 f32068l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ String f32069m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ y73 f32070n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f32071o;

    public /* synthetic */ C0682sc(zo1 zo1Var, ef5 ef5Var, v78 v78Var, String str, y73 y73Var, ef5 ef5Var2, byte b) {
        this.f32065i = b;
        this.f32066j = zo1Var;
        this.f32067k = ef5Var;
        this.f32068l = v78Var;
        this.f32069m = str;
        this.f32070n = y73Var;
        this.f32071o = ef5Var2;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f32065i;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = this.f32066j;
        switch (b) {
            case 0:
                ef5 ef5Var = this.f32067k;
                if (!((Boolean) ef5Var.getValue()).booleanValue()) {
                    e65.m2776G(zo1Var, null, null, new C0831wd(this.f32068l, this.f32069m, this.f32070n, ef5Var, this.f32071o, null, (byte) 0), 3);
                }
                break;
            default:
                ef5 ef5Var2 = this.f32067k;
                if (!((Boolean) ef5Var2.getValue()).booleanValue()) {
                    e65.m2776G(zo1Var, null, null, new C0831wd(this.f32068l, this.f32069m, this.f32070n, ef5Var2, this.f32071o, null, (byte) 1), 3);
                }
                break;
        }
        return dc9Var;
    }
}
