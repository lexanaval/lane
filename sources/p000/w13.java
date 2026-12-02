package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w13 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37950i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f37951j;

    public /* synthetic */ w13(Object obj, byte b) {
        this.f37950i = b;
        this.f37951j = obj;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() throws Exception {
        byte b = this.f37950i;
        Object obj = this.f37951j;
        switch (b) {
            case 0:
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                t01 t01Var = new t01();
                t01Var.m9983y(length, bArr);
                return t01Var;
            case 1:
                return ((af8) obj).peek();
            case 2:
                ((af8) obj).close();
                return dc9.f5870a;
            default:
                return obj;
        }
    }
}
