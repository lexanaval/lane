package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ug6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35649i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ jg8 f35650j;

    public /* synthetic */ ug6(jg8 jg8Var, byte b) {
        this.f35649i = b;
        this.f35650j = jg8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f35649i;
        dc9 dc9Var = dc9.f5870a;
        jg8 jg8Var = this.f35650j;
        switch (b) {
            case 0:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                long jM1005c = bc1.m1005c(((Number) jg8Var.getValue()).floatValue(), jo7.m5801h(4281348144L));
                float fMo859r0 = md2Var.mo859r0(12.0f);
                md2.m7142N0(md2Var, jM1005c, 0L, 0L, (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), null, 246);
                break;
            default:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                long jM5801h = jo7.m5801h(4280624421L);
                int i = um7.f35894d;
                long jM1005c2 = bc1.m1005c(((Number) jg8Var.getValue()).floatValue(), jM5801h);
                float fMo859r1 = md2Var2.mo859r0(12.0f);
                md2.m7142N0(md2Var2, jM1005c2, 0L, 0L, (((long) Float.floatToRawIntBits(fMo859r1)) << 32) | (((long) Float.floatToRawIntBits(fMo859r1)) & 4294967295L), null, 246);
                break;
        }
        return dc9Var;
    }
}
