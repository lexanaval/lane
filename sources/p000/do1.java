package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class do1 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6429i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ yu8 f6430j;

    public /* synthetic */ do1(yu8 yu8Var, byte b) {
        this.f6429i = b;
        this.f6430j = yu8Var;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0100  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        uj7 uj7Var;
        be4 be4VarM9870c;
        float fIntBitsToFloat;
        be4 be4VarM9870c2;
        be4 be4VarM9870c3;
        be4 be4VarM9870c4;
        be4 be4VarM9870c5;
        byte b = this.f6429i;
        yu8 yu8Var = this.f6430j;
        switch (b) {
            case 0:
                return new C0198f9(yu8Var, (byte) 9);
            case 1:
                yu8Var.m12739s();
                return dc9.f5870a;
            default:
                be4 be4Var = (be4) obj;
                sj4 sj4Var = yu8Var.f42384d;
                if (sj4Var == null) {
                    uj7Var = uj7.f35798e;
                } else {
                    if (sj4Var.f32462p) {
                        sj4Var = null;
                    }
                    if (sj4Var != null) {
                        wq5 wq5Var = yu8Var.f42382b;
                        long j = yu8Var.m12732l().f3362b;
                        int i = dx8.f6869c;
                        int iMo10783l = wq5Var.mo10783l((int) (j >> 32));
                        int iMo10783l2 = yu8Var.f42382b.mo10783l((int) (yu8Var.m12732l().f3362b & 4294967295L));
                        sj4 sj4Var2 = yu8Var.f42384d;
                        long jMo636P = 0;
                        long jMo636P2 = (sj4Var2 == null || (be4VarM9870c5 = sj4Var2.m9870c()) == null) ? 0L : be4VarM9870c5.mo636P(yu8Var.m12730j(true));
                        sj4 sj4Var3 = yu8Var.f42384d;
                        if (sj4Var3 != null && (be4VarM9870c4 = sj4Var3.m9870c()) != null) {
                            jMo636P = be4VarM9870c4.mo636P(yu8Var.m12730j(false));
                        }
                        sj4 sj4Var4 = yu8Var.f42384d;
                        float fIntBitsToFloat2 = 0.0f;
                        if (sj4Var4 == null || (be4VarM9870c3 = sj4Var4.m9870c()) == null) {
                            fIntBitsToFloat = 0.0f;
                        } else {
                            tw8 tw8VarM9871d = sj4Var.m9871d();
                            fIntBitsToFloat = Float.intBitsToFloat((int) (be4VarM9870c3.mo636P(((long) Float.floatToRawIntBits(tw8VarM9871d != null ? tw8VarM9871d.f34799a.m9950c(iMo10783l).f35800b : 0.0f)) & 4294967295L) & 4294967295L));
                        }
                        sj4 sj4Var5 = yu8Var.f42384d;
                        if (sj4Var5 != null && (be4VarM9870c2 = sj4Var5.m9870c()) != null) {
                            tw8 tw8VarM9871d2 = sj4Var.m9871d();
                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (be4VarM9870c2.mo636P(((long) Float.floatToRawIntBits(tw8VarM9871d2 != null ? tw8VarM9871d2.f34799a.m9950c(iMo10783l2).f35800b : 0.0f)) & 4294967295L) & 4294967295L));
                        }
                        int i2 = (int) (jMo636P2 >> 32);
                        int i3 = (int) (jMo636P >> 32);
                        uj7Var = new uj7(Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), (sj4Var.f32447a.f26188d.mo184b() * 25.0f) + Math.max(Float.intBitsToFloat((int) (jMo636P2 & 4294967295L)), Float.intBitsToFloat((int) (jMo636P & 4294967295L))));
                    } else {
                        uj7Var = uj7.f35798e;
                    }
                }
                sj4 sj4Var6 = yu8Var.f42384d;
                if (sj4Var6 == null || (be4VarM9870c = sj4Var6.m9870c()) == null) {
                    return null;
                }
                return ni0.m7565o0(uj7Var, be4VarM9870c, be4Var);
        }
    }
}
