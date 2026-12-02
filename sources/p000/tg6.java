package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tg6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33925i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ mm7 f33926j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f33927k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ float f33928l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ jg8 f33929m;

    public tg6(mm7 mm7Var, String str, float f, jg8 jg8Var) {
        this.f33926j = mm7Var;
        this.f33927k = str;
        this.f33928l = f;
        this.f33929m = jg8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f33925i;
        dc9 dc9Var = dc9.f5870a;
        float f = this.f33928l;
        jg8 jg8Var = this.f33929m;
        String str = this.f33927k;
        mm7 mm7Var = this.f33926j;
        switch (b) {
            case 0:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m560D(mm7Var.m7242d(str));
                float fFloatValue = ((Number) jg8Var.getValue()).floatValue();
                float f2 = (0.012f * fFloatValue) + 1.0f;
                ar7Var.m572q(f2);
                ar7Var.m573r(f2);
                ar7Var.m574s(fFloatValue * f);
                ar7Var.m575u(ot7.m8136b(12.0f));
                break;
            default:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                ar7Var2.m560D(mm7Var.m7242d(str));
                int i = um7.f35894d;
                ar7Var2.m572q((((Number) jg8Var.getValue()).floatValue() * 0.015f) + 1.0f);
                ar7Var2.m573r((((Number) jg8Var.getValue()).floatValue() * 0.015f) + 1.0f);
                ar7Var2.m574s(((Number) jg8Var.getValue()).floatValue() * f);
                ar7Var2.m575u(ot7.m8136b(12.0f));
                break;
        }
        return dc9Var;
    }

    public tg6(mm7 mm7Var, String str, jg8 jg8Var, float f) {
        this.f33926j = mm7Var;
        this.f33927k = str;
        this.f33929m = jg8Var;
        this.f33928l = f;
    }
}
