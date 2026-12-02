package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hb3 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12485i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f12486j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f12487k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ float f12488l;

    public /* synthetic */ hb3(float f, float f2, jg8 jg8Var, byte b) {
        this.f12485i = b;
        this.f12487k = f;
        this.f12488l = f2;
        this.f12486j = jg8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f12485i;
        dc9 dc9Var = dc9.f5870a;
        jg8 jg8Var = this.f12486j;
        float f = this.f12488l;
        float f2 = this.f12487k;
        ar7 ar7Var = (ar7) obj;
        ar7Var.getClass();
        switch (b) {
            case 0:
                float fMo1146a = mb3.f21149c.mo1146a(nv4.m7751j(((Number) jg8Var.getValue()).floatValue(), 0.0f, 1.0f));
                float fMo184b = ar7Var.f1547B.mo184b() * 44.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ar7Var.f1570z >> 32));
                if (fIntBitsToFloat < 1.0f) {
                    fIntBitsToFloat = 1.0f;
                }
                float f3 = fMo184b / fIntBitsToFloat;
                ar7Var.m572q(((1.0f - f3) * fMo1146a) + f3);
                ar7Var.m573r(ar7Var.f1554j);
                ar7Var.m560D((1.0f - fMo1146a) * ar7Var.f1547B.mo184b() * ((f2 - 46.0f) - f));
                ar7Var.m562c((fMo1146a * 0.12f) + 0.88f);
                break;
            case 1:
                ar7Var.m559B(ar7Var.f1547B.mo184b() * 36.0f * (((Number) jg8Var.getValue()).floatValue() - f2) * f);
                break;
            case 2:
                ar7Var.m560D((1.0f - ((Number) jg8Var.getValue()).floatValue()) * ar7Var.f1547B.mo184b() * (f2 - f));
                break;
            default:
                ar7Var.m560D((1.0f - ((Number) jg8Var.getValue()).floatValue()) * ar7Var.f1547B.mo184b() * (f2 - f));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ hb3(jg8 jg8Var, float f, float f2, byte b) {
        this.f12485i = b;
        this.f12486j = jg8Var;
        this.f12487k = f;
        this.f12488l = f2;
    }
}
