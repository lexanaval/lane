package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l53 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19147i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f19148j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f19149k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ float f19150l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f19151m;

    public /* synthetic */ l53(float f, float f2, float f3, z31 z31Var) {
        this.f19148j = f;
        this.f19149k = f2;
        this.f19150l = f3;
        this.f19151m = z31Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f19147i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f19151m;
        float f = this.f19150l;
        float f2 = this.f19149k;
        float f3 = this.f19148j;
        switch (b) {
            case 0:
                oo4 oo4Var = (oo4) obj2;
                ve4 ve4Var = (ve4) obj;
                ve4Var.getClass();
                ve4Var.m11009a();
                md2.m7144Q0(ve4Var, oo4Var, -4611686015206162432L, (((long) Float.floatToRawIntBits(f2 + 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32), 0.0f, null, null, 6, 56);
                md2.m7144Q0(ve4Var, oo4Var, (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (-4611686018427387904L), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (ve4Var.f36969i.mo7155h() & 4294967295L)) - f) + 2.0f)) & 4294967295L), 0.0f, null, null, 6, 56);
                return dc9Var;
            default:
                z31 z31Var = (z31) obj2;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float f4 = -f3;
                float f5 = -f2;
                float f6 = -f;
                ((ct7) md2Var.mo194y0().f25076j).m2124q(f4, f5, f4, f6);
                try {
                    z31Var.mo37c(md2Var);
                    return dc9Var;
                } finally {
                    float f7 = -f4;
                    ((ct7) md2Var.mo194y0().f25076j).m2124q(f7, -f5, f7, -f6);
                }
        }
    }

    public /* synthetic */ l53(oo4 oo4Var, float f, float f2, float f3) {
        this.f19151m = oo4Var;
        this.f19148j = f;
        this.f19149k = f2;
        this.f19150l = f3;
    }
}
