package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w50 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38223i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f38224j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f38225k;

    public /* synthetic */ w50(int i, Object obj, byte b) {
        this.f38223i = b;
        this.f38224j = i;
        this.f38225k = obj;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f38223i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f38224j;
        Object obj = this.f38225k;
        switch (b) {
            case 0:
                ((y73) obj).mo37c(Integer.valueOf(i));
                return dc9Var;
            case 1:
                ((y73) ((ef5) obj).getValue()).mo37c(Integer.valueOf(i));
                return dc9Var;
            case 2:
                return new l12(i, 0.0f, (w73) obj);
            case 3:
                float fFloatValue = ((Number) ((jg8) obj).getValue()).floatValue();
                float fM2005L = fFloatValue < 0.94f ? cp4.m2005L(fFloatValue, 0.08f, 0.64f) : 0.0f;
                return new ab2(j15.m5435C(i * fM2005L), j15.m5435C(ov6.m8198z((float) Math.sin(((double) fFloatValue) * 3.141592653589793d * 4.0d), 0.45f, 3.8f, (1.0f - cp4.m2005L(fFloatValue, 0.59f, 0.64f)) * cp4.m2005L(fFloatValue, 0.08f, 0.17f)) * 10.0f), fM2005L >= 1.0f);
            case 4:
                ((n57) obj).m7416c(i);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((hy5) obj).m4728i(i);
                return dc9Var;
            default:
                return Integer.valueOf(((sw8) ((ob1) obj).f25134e).f32983b.m3456d(i));
        }
    }

    public /* synthetic */ w50(Object obj, int i, byte b) {
        this.f38223i = b;
        this.f38225k = obj;
        this.f38224j = i;
    }
}
