package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z63 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42962i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0585pr f42963j;

    public /* synthetic */ z63(C0585pr c0585pr, byte b) {
        this.f42962i = b;
        this.f42963j = c0585pr;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f42962i;
        dc9 dc9Var = dc9.f5870a;
        C0585pr c0585pr = this.f42963j;
        switch (b) {
            case 0:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fM7751j = nv4.m7751j(((Number) c0585pr.m8478e()).floatValue(), 0.0f, 1.0f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) / 2.0f;
                float fMo859r0 = md2Var.mo859r0(3.0f);
                long j = bc1.f2451e;
                md2.m7139F0(md2Var, bc1.m1005c(0.32f, j), ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), fMo859r0, 1, 480);
                if (fM7751j > 0.0f) {
                    md2.m7139F0(md2Var, bc1.m1005c(0.85f, j), ((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * fM7751j) << 32), fMo859r0, 1, 480);
                }
                break;
            case 1:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(((Number) c0585pr.m8478e()).floatValue());
                break;
            case 2:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                ar7Var2.m562c(((Number) c0585pr.m8478e()).floatValue());
                break;
            case 3:
                ar7 ar7Var3 = (ar7) obj;
                ar7Var3.getClass();
                ar7Var3.m562c(((Number) c0585pr.m8478e()).floatValue());
                break;
            case 4:
                ar7 ar7Var4 = (ar7) obj;
                ar7Var4.getClass();
                ar7Var4.m562c(((Number) c0585pr.m8478e()).floatValue());
                ar7Var4.m560D(ar7Var4.f1547B.mo184b() * 8.0f * (1.0f - ((Number) c0585pr.m8478e()).floatValue()));
                break;
            default:
                ar7 ar7Var5 = (ar7) obj;
                ar7Var5.getClass();
                ar7Var5.m562c(((Number) c0585pr.m8478e()).floatValue());
                break;
        }
        return dc9Var;
    }
}
