package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hs0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f13268i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ gy5 f13269j;

    public /* synthetic */ hs0(gy5 gy5Var, byte b) {
        this.f13268i = b;
        this.f13269j = gy5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f13268i;
        dc9 dc9Var = dc9.f5870a;
        gy5 gy5Var = this.f13269j;
        switch (b) {
            case 0:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) * 0.4f;
                long j = bc1.f2454h;
                return u41Var.m10605d(new C0578pk((Object) gy5Var, fIntBitsToFloat, (Object) new oo4(zl5.m13005E(new bc1(j), new bc1(bc1.m1005c(0.42f, bc1.f2451e)), new bc1(j)), null, 0L, ((long) Float.floatToRawIntBits(fIntBitsToFloat >= 1.0f ? fIntBitsToFloat : 1.0f)) << 32, 0), (byte) 1));
            case 1:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(1.0f - nv4.m7751j((gy5Var != null ? ((Number) gy5Var.getValue()).floatValue() : 0.0f) / 0.16f, 0.0f, 1.0f));
                return dc9Var;
            case 2:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, jd4.m5641b(mc4.f21982z4, new Object[0]));
                m38.m7100r(o38Var, jd4.m5641b(mc4.f21514Ua, Integer.valueOf(j15.m5435C(gy5Var.m4324h()))));
                return dc9Var;
            default:
                gy5Var.m4325i(j15.m5435C(((Float) obj).floatValue()));
                return dc9Var;
        }
    }
}
