package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iy4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15367i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f15368j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ jg8 f15369k;

    public /* synthetic */ iy4(jg8 jg8Var, jg8 jg8Var2, byte b) {
        this.f15367i = b;
        this.f15368j = jg8Var;
        this.f15369k = jg8Var2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f15367i;
        dc9 dc9Var = dc9.f5870a;
        jg8 jg8Var = this.f15369k;
        jg8 jg8Var2 = this.f15368j;
        switch (b) {
            case 0:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                long j = bc1.f2451e;
                md2.m7150h0(md2Var, bc1.m1005c(((Number) jg8Var2.getValue()).floatValue(), j), 0.0f, 0L, 0.0f, null, 126);
                float fMo859r0 = md2Var.mo859r0(1.0f);
                md2.m7150h0(md2Var, bc1.m1005c(((Number) jg8Var.getValue()).floatValue(), j), (ib8.m4954c(md2Var.mo7155h()) - fMo859r0) / 2.0f, 0L, 0.0f, new vl8(fMo859r0, 0.0f, 0, 0, null, 30), 108);
                break;
            case 1:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                float fMo859r1 = md2Var2.mo859r0(2.0f);
                float f = fMo859r1 / 2.0f;
                long j2 = ((bc1) jg8Var2.getValue()).f2457a;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) - fMo859r1;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) - fMo859r1;
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) / 2.0f;
                md2.m7142N0(md2Var2, j2, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L), new vl8(fMo859r1, 0.0f, 0, 0, null, 30), 224);
                float fMo859r2 = md2Var2.mo859r0(3.5f);
                float fMo859r3 = md2Var2.mo859r0(1.0f) + f + fMo859r2;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) - fMo859r3;
                long j3 = ((bc1) jg8Var2.getValue()).f2457a;
                float fFloatValue = (((Number) jg8Var.getValue()).floatValue() * (fIntBitsToFloat4 - fMo859r3)) + fMo859r3;
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) / 2.0f;
                md2.m7150h0(md2Var2, j3, fMo859r2, (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L), 0.0f, null, 120);
                break;
            case 2:
                md2 md2Var3 = (md2) obj;
                md2Var3.getClass();
                md2.m7150h0(md2Var3, ((bc1) jg8Var2.getValue()).f2457a, md2Var3.mo859r0(((Number) jg8Var.getValue()).floatValue()), 0L, 0.0f, null, 124);
                break;
            case 3:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c((1.0f - cp4.m2005L(((Number) jg8Var2.getValue()).floatValue(), 0.86f, 0.92f)) * cp4.m2005L(((Number) jg8Var2.getValue()).floatValue(), 0.64f, 0.68f));
                ar7Var.m572q(((Number) jg8Var.getValue()).floatValue());
                ar7Var.m573r(ar7Var.f1554j);
                ar7Var.m560D(ar7Var.f1547B.mo184b() * 3.0f * (1.0f - ((Number) jg8Var.getValue()).floatValue()));
                break;
            case 4:
                md2 md2Var4 = (md2) obj;
                float fMo859r4 = md2Var4.mo859r0(2.0f);
                float f2 = fMo859r4 / 2.0f;
                md2.m7150h0(md2Var4, ((bc1) jg8Var2.getValue()).f2457a, md2Var4.mo859r0(j15.f15527v / 2.0f) - f2, 0L, 0.0f, new vl8(fMo859r4, 0.0f, 0, 0, null, 30), 108);
                if (gb2.m3990b(((gb2) jg8Var.getValue()).f10801i, 0.0f) > 0) {
                    md2.m7150h0(md2Var4, ((bc1) jg8Var2.getValue()).f2457a, md2Var4.mo859r0(((gb2) jg8Var.getValue()).f10801i) - f2, 0L, 0.0f, uu2.f36135a, 108);
                }
                break;
            default:
                md2 md2Var5 = (md2) obj;
                md2Var5.getClass();
                float fIntBitsToFloat6 = Float.intBitsToFloat((int) (md2Var5.mo7155h() & 4294967295L)) / 2.0f;
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fIntBitsToFloat6)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat6)) & 4294967295L);
                md2.m7142N0(md2Var5, jo7.m5801h(4279834905L), 0L, 0L, jFloatToRawIntBits3, null, 246);
                if (((Number) jg8Var2.getValue()).floatValue() > 0.0f) {
                    long j4 = ((bc1) jg8Var.getValue()).f2457a;
                    long jMo7155h = md2Var5.mo7155h();
                    float fFloatValue2 = ((Number) jg8Var2.getValue()).floatValue() * Float.intBitsToFloat((int) (md2Var5.mo7155h() >> 32));
                    float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jMo7155h & 4294967295L));
                    md2.m7142N0(md2Var5, j4, 0L, (((long) Float.floatToRawIntBits(fFloatValue2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat7)) & 4294967295L), jFloatToRawIntBits3, null, 242);
                }
                break;
        }
        return dc9Var;
    }
}
