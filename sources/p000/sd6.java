package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sd6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32147i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f32148j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f32149k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f32150l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f32151m;

    public /* synthetic */ sd6(String str, float f, ef5 ef5Var, int i) {
        this.f32147i = (byte) 0;
        this.f32150l = str;
        this.f32149k = f;
        this.f32151m = ef5Var;
        this.f32148j = i;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f32147i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f32151m;
        float f = this.f32149k;
        int i = this.f32148j;
        Object obj3 = this.f32150l;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, (String) obj3);
                m38.m7100r(o38Var, jd4.m5641b(mc4.f21268E4, Float.valueOf(j15.m5435C(f * 10.0f) / 10.0f)));
                m38.m7096n(o38Var, new da7(f, new fb1(-12.0f, 12.0f), 0));
                m38.m7095m(o38Var, new zb4(obj2, i, (byte) 4));
                break;
            case 1:
                sw8 sw8Var = (sw8) obj2;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fM3841d = fy6.m3841d(i, ((Number) ((jg8) obj3).getValue()).floatValue());
                long jM5801h = jo7.m5801h(4280295456L);
                long j = bc1.f2451e;
                long jM5779B = jo7.m5779B(jM5801h, j, fM3841d);
                float fMo859r0 = md2Var.mo859r0(16.0f * f);
                md2.m7142N0(md2Var, jM5779B, 0L, 0L, (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), null, 246);
                rq4.m9394l(md2Var, sw8Var, jo7.m5779B(j, bc1.f2448b, fM3841d), (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - ((int) (sw8Var.f32984c >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) - ((int) (sw8Var.f32984c & 4294967295L))) / 2.0f)) & 4294967295L), 0.0f, 248);
                break;
            default:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                float fM2191c = d07.m2191c(i, ((Number) ((jg8) obj3).getValue()).floatValue());
                ar7Var.m560D((-(ar7Var.f1547B.mo184b() * 10.0f)) * f * fM2191c);
                ar7Var.m572q((0.035f * fM2191c) + 1.0f);
                ar7Var.m573r(ar7Var.f1554j);
                ar7Var.m562c((fM2191c * 0.24f) + 0.76f);
                ar7Var.m571n(((td7) obj2).f33784c * f);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ sd6(jg8 jg8Var, int i, float f, Object obj, byte b) {
        this.f32147i = b;
        this.f32150l = jg8Var;
        this.f32148j = i;
        this.f32149k = f;
        this.f32151m = obj;
    }
}
