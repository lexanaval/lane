package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class el0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7909i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0765ul f7910j;

    public /* synthetic */ el0(C0765ul c0765ul, byte b) {
        this.f7909i = b;
        this.f7910j = c0765ul;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        switch (this.f7909i) {
            case 0:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                int iM5435C = j15.m5435C(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)));
                return u41Var.m10604c(new fk0((Object) this.f7910j, (((long) iM5435C) << 32) | (((long) j15.m5435C(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)))) & 4294967295L), (byte) 1));
            default:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                md2.m7152n0(md2Var, this.f7910j, 0L, 0L, 0L, (((long) ((int) Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)))) & 4294967295L), 0.0f, null, 0, 1006);
                return dc9.f5870a;
        }
    }
}
