package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hw6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13415i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f13416j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f13417k;

    public /* synthetic */ hw6(jg8 jg8Var, int i, byte b) {
        this.f13415i = b;
        this.f13416j = jg8Var;
        this.f13417k = i;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f13415i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f13417k;
        jg8 jg8Var = this.f13416j;
        ar7 ar7Var = (ar7) obj;
        ar7Var.getClass();
        switch (b) {
            case 0:
                float f = i * 0.045f;
                ar7Var.m562c(cp4.m2005L(((Number) jg8Var.getValue()).floatValue(), 0.31f + f, f + 0.76f));
                ar7Var.m560D((1.0f - ar7Var.f1556l) * ar7Var.f1547B.mo184b() * 20.0f);
                break;
            default:
                float fFloatValue = ((Number) jg8Var.getValue()).floatValue();
                ar7Var.m571n(((float) Math.sin((i * 0.8f) + (fFloatValue * 2.0f * 3.1415927f))) * (1.0f - cp4.m2005L(fFloatValue, 0.8f, 0.92f)) * cp4.m2005L(fFloatValue, 0.08f, 0.2f) * 2.2f);
                break;
        }
        return dc9Var;
    }
}
