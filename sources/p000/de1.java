package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class de1 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5935i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f5936j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ jg8 f5937k;

    public /* synthetic */ de1(boolean z, jg8 jg8Var, byte b) {
        this.f5935i = b;
        this.f5936j = z;
        this.f5937k = jg8Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f5935i;
        dc9 dc9Var = dc9.f5870a;
        jg8 jg8Var = this.f5937k;
        boolean z = this.f5936j;
        switch (b) {
            case 0:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                md2.m7150h0(md2Var, z ? bc1.f2451e : fe1.f9263b, ib8.m4954c(md2Var.mo7155h()) * 0.44f, 0L, 0.0f, new vl8(md2Var.mo859r0(1.6f), 0.0f, 0, 0, null, 30), 108);
                md2.m7150h0(md2Var, bc1.m1005c(((Number) jg8Var.getValue()).floatValue(), bc1.f2451e), ib8.m4954c(md2Var.mo7155h()) * 0.23f, 0L, 0.0f, null, 124);
                break;
            case 1:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                float f = z ? 1.0f : 0.5f;
                long j = bc1.f2451e;
                md2.m7150h0(md2Var2, bc1.m1005c(0.28f * f, j), 0.0f, 0L, 0.0f, new vl8(md2Var2.mo859r0(1.4f), 0.0f, 0, 0, null, 30), 110);
                if (((Number) jg8Var.getValue()).floatValue() > 0.0f) {
                    md2.m7150h0(md2Var2, bc1.m1005c(((Number) jg8Var.getValue()).floatValue() * f, j), 0.0f, 0L, 0.0f, new vl8(md2Var2.mo859r0(1.4f), 0.0f, 0, 0, null, 30), 110);
                    md2.m7150h0(md2Var2, bc1.m1005c(((Number) jg8Var.getValue()).floatValue() * f, j), ((Number) jg8Var.getValue()).floatValue() * md2Var2.mo859r0(5.5f), 0L, 0.0f, null, 124);
                }
                break;
            case 2:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(z ? 0.0f : nv4.m7751j(1.0f - (((Number) jg8Var.getValue()).floatValue() * 3.0f), 0.0f, 1.0f));
                break;
            case 3:
                md2 md2Var3 = (md2) obj;
                md2Var3.getClass();
                long j2 = bc1.f2451e;
                md2.m7150h0(md2Var3, bc1.m1005c(z ? 1.0f : 0.32f, j2), ib8.m4954c(md2Var3.mo7155h()) * 0.43f, 0L, 0.0f, new vl8(md2Var3.mo859r0(1.4f), 0.0f, 0, 0, null, 30), 108);
                C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                c0951zmM1818a.m13056h(Float.intBitsToFloat((int) (md2Var3.mo7155h() >> 32)) * 0.28f, Float.intBitsToFloat((int) (md2Var3.mo7155h() & 4294967295L)) * 0.51f);
                c0951zmM1818a.m13055g(Float.intBitsToFloat((int) (md2Var3.mo7155h() >> 32)) * 0.44f, Float.intBitsToFloat((int) (md2Var3.mo7155h() & 4294967295L)) * 0.67f);
                c0951zmM1818a.m13055g(Float.intBitsToFloat((int) (md2Var3.mo7155h() >> 32)) * 0.74f, Float.intBitsToFloat((int) (md2Var3.mo7155h() & 4294967295L)) * 0.34f);
                md2.m7147Z0(md2Var3, c0951zmM1818a, bc1.m1005c(((Number) jg8Var.getValue()).floatValue(), j2), 0.0f, new vl8(md2Var3.mo859r0(1.7f), 0.0f, 1, 1, null, 18), 52);
                break;
            default:
                md2 md2Var4 = (md2) obj;
                md2Var4.getClass();
                long j3 = bc1.f2451e;
                md2.m7150h0(md2Var4, bc1.m1005c(z ? 1.0f : 0.32f, j3), ib8.m4954c(md2Var4.mo7155h()) * 0.43f, 0L, 0.0f, new vl8(md2Var4.mo859r0(1.4f), 0.0f, 0, 0, null, 30), 108);
                C0951zm c0951zmM1818a2 = AbstractC0100cn.m1818a();
                c0951zmM1818a2.m13056h(Float.intBitsToFloat((int) (md2Var4.mo7155h() >> 32)) * 0.28f, Float.intBitsToFloat((int) (md2Var4.mo7155h() & 4294967295L)) * 0.51f);
                c0951zmM1818a2.m13055g(Float.intBitsToFloat((int) (md2Var4.mo7155h() >> 32)) * 0.44f, Float.intBitsToFloat((int) (md2Var4.mo7155h() & 4294967295L)) * 0.67f);
                c0951zmM1818a2.m13055g(Float.intBitsToFloat((int) (md2Var4.mo7155h() >> 32)) * 0.74f, Float.intBitsToFloat((int) (md2Var4.mo7155h() & 4294967295L)) * 0.34f);
                md2.m7147Z0(md2Var4, c0951zmM1818a2, bc1.m1005c(((Number) jg8Var.getValue()).floatValue(), j3), 0.0f, new vl8(md2Var4.mo859r0(1.7f), 0.0f, 1, 1, null, 18), 52);
                break;
        }
        return dc9Var;
    }
}
