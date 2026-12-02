package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cb5 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4033i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ c98 f4034j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ zo1 f4035k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f4036l;

    public /* synthetic */ cb5(c98 c98Var, w73 w73Var, zo1 zo1Var) {
        this.f4033i = (byte) 2;
        this.f4034j = c98Var;
        this.f4036l = w73Var;
        this.f4035k = zo1Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f4033i;
        d98 d98Var = d98.f5742i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f4036l;
        zo1 zo1Var = this.f4035k;
        c98 c98Var = this.f4034j;
        switch (b) {
            case 0:
                if (((Boolean) c98Var.f3935c.mo37c(d98Var)).booleanValue()) {
                    e65.m2776G(zo1Var, null, null, new pc4(c98Var, null, (byte) 2), 3).mo878S(new fb5(c98Var, w73Var, (byte) 0));
                }
                break;
            case 1:
                if (c98Var.m1635c() == d98.f5743j && c98Var.f3937e.m10299c().m4810c(d98.f5744k)) {
                    e65.m2776G(zo1Var, null, null, new pc4(c98Var, null, (byte) 3), 3);
                } else {
                    e65.m2776G(zo1Var, null, null, new pc4(c98Var, null, (byte) 4), 3).mo878S(new C0790v9(w73Var, (byte) 6));
                }
                break;
            case 2:
                int iOrdinal = c98Var.m1635c().ordinal();
                if (iOrdinal == 1) {
                    w73Var.mo240b();
                } else if (iOrdinal == 2) {
                    e65.m2776G(zo1Var, null, null, new pc4(c98Var, null, (byte) 7), 3);
                } else {
                    e65.m2776G(zo1Var, null, null, new pc4(c98Var, null, (byte) 8), 3);
                }
                break;
            default:
                if (((Boolean) c98Var.f3935c.mo37c(d98Var)).booleanValue()) {
                    e65.m2776G(zo1Var, null, null, new pc4(c98Var, null, (byte) 11), 3).mo878S(new fb5(c98Var, w73Var, (byte) 2));
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ cb5(c98 c98Var, zo1 zo1Var, w73 w73Var, byte b) {
        this.f4033i = b;
        this.f4034j = c98Var;
        this.f4035k = zo1Var;
        this.f4036l = w73Var;
    }
}
