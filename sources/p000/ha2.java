package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ha2 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12441i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f12442j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f12443k;

    public /* synthetic */ ha2(float f, long j) {
        this.f12443k = f;
        this.f12442j = j;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f12441i;
        float f = this.f12443k;
        switch (b) {
            case 0:
                md2 md2Var = (md2) obj;
                float fMo859r0 = md2Var.mo859r0(f);
                md2.m7139F0(md2Var, this.f12442j, ((long) Float.floatToRawIntBits(md2Var.mo859r0(f) / 2.0f)) & 4294967295L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(md2Var.mo859r0(f) / 2.0f)) & 4294967295L), fMo859r0, 0, 496);
                return dc9.f5870a;
            default:
                return Long.valueOf((long) ((((Long) obj).longValue() - this.f12442j) / ((double) f)));
        }
    }

    public /* synthetic */ ha2(long j, float f) {
        this.f12442j = j;
        this.f12443k = f;
    }
}
