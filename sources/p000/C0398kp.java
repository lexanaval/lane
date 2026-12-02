package p000;

/* JADX INFO: renamed from: kp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0398kp implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18392i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f18393j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f18394k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f18395l;

    public /* synthetic */ C0398kp(yq5 yq5Var, boolean z, boolean z2) {
        this.f18395l = yq5Var;
        this.f18393j = z;
        this.f18394k = z2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f18392i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f18394k;
        Object obj2 = this.f18395l;
        boolean z2 = this.f18393j;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                long jMo3197a = ((yq5) obj2).mo3197a();
                o38Var.mo1515a(w28.f38054a, new v28(z2 ? ce3.f4127j : ce3.f4128k, jMo3197a, z ? u28.f35024i : u28.f35026k, (9223372034707292159L & jMo3197a) != 9205357640488583168L));
                return dc9Var;
            case 1:
                jg8 jg8Var = (jg8) obj2;
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c((z2 || !z) ? 1.0f - ((Number) jg8Var.getValue()).floatValue() : 0.0f);
                return dc9Var;
            default:
                eo5 eo5Var = (eo5) obj2;
                return fo5.m3597a((fo5) obj, null, null, z2 && eo5Var.f8105v.isEmpty(), z2 && !eo5Var.f8105v.isEmpty(), this.f18394k, null, null, false, null, null, 995);
        }
    }

    public /* synthetic */ C0398kp(boolean z, eo5 eo5Var, boolean z2) {
        this.f18393j = z;
        this.f18395l = eo5Var;
        this.f18394k = z2;
    }

    public /* synthetic */ C0398kp(boolean z, boolean z2, jg8 jg8Var) {
        this.f18393j = z;
        this.f18394k = z2;
        this.f18395l = jg8Var;
    }
}
