package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ed6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7548i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f7549j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f7550k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ed6(tx9 tx9Var, int i, int i2) {
        this.f7548i = (byte) 2;
        this.f7549j = i;
        this.f7550k = i2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f7548i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f7550k;
        int i = this.f7549j;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, jd4.m5641b(mc4.f21557X8, Integer.valueOf(i), Integer.valueOf(b2)));
                m38.m7096n(o38Var, new da7(i, new fb1(0.0f, b2), b2 - 1));
                break;
            case 1:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float[] fArr = {0.0f, 0.316f, 0.6f};
                float f = i / b2;
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 3; i2 < i4; i4 = 3) {
                    int i5 = i3 + 1;
                    long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * fArr[i2])) << 32;
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)))) & 4294967295L);
                    long jM5801h = f >= ((float) i5) / 3.0f ? ((bc1) gd6.f10939d.get(i3)).f2457a : jo7.m5801h(4281346852L);
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) / 2.0f;
                    md2.m7142N0(md2Var, jM5801h, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), null, 240);
                    long jM1005c = bc1.m1005c(0.65f, jo7.m5801h(4285750336L));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) / 2.0f;
                    md2.m7142N0(md2Var, jM1005c, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), new vl8(md2Var.mo859r0(0.65f), 0.0f, 0, 0, null, 30), 224);
                    i2++;
                    i3 = i5;
                    dc9Var = dc9Var;
                }
                break;
            default:
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/friends/presence");
                k15.m5961r(ho3Var, "page", String.valueOf(i));
                k15.m5961r(ho3Var, "pageSize", String.valueOf((int) b2));
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ed6(int i, int i2, byte b) {
        this.f7548i = b;
        this.f7549j = i;
        this.f7550k = i2;
    }
}
