package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class c32 extends qa4 implements w73 {

    /* JADX INFO: renamed from: k */
    public static final c32 f3601k;

    /* JADX INFO: renamed from: l */
    public static final c32 f3602l;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f3603j;

    static {
        int i = 0;
        f3601k = new c32(i, (byte) 0);
        f3602l = new c32(i, (byte) 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c32(int i, byte b) {
        super(i);
        this.f3603j = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f3603j) {
            case 0:
                return null;
            default:
                return Boolean.TRUE;
        }
    }
}
