package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lk3 {

    /* JADX INFO: renamed from: a */
    public final m83 f19986a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte f19987b;

    public lk3(m83 m83Var, byte b) {
        this.f19987b = b;
        this.f19986a = m83Var;
    }

    /* JADX INFO: renamed from: a */
    public final float m6870a(float f, be4 be4Var, be4 be4Var2) {
        switch (this.f19987b) {
            case 0:
                return Float.intBitsToFloat((int) (be4Var2.mo632J(be4Var, (((long) Float.floatToRawIntBits(((int) (be4Var.mo642k() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L)) & 4294967295L));
            default:
                return Float.intBitsToFloat((int) (be4Var2.mo632J(be4Var, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(((int) (be4Var.mo642k() & 4294967295L)) / 2.0f)) & 4294967295L)) >> 32));
        }
    }
}
