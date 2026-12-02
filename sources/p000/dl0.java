package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dl0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f6309i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f6310j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f6311k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dl0(Object obj, int i, byte b) {
        this.f6309i = b;
        this.f6311k = obj;
        this.f6310j = i;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f6309i;
        byte b2 = this.f6310j;
        Object obj2 = this.f6311k;
        switch (b) {
            case 0:
                ((m83) obj2).mo5o(Integer.valueOf(b2), (g80) obj);
                return dc9.f5870a;
            default:
                boolean zM13187v1 = ((zz2) obj).m13187v1(b2);
                ((ck7) obj2).f4584i = Boolean.valueOf(zM13187v1);
                return Boolean.valueOf(zM13187v1);
        }
    }
}
