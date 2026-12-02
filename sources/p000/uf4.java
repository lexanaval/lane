package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uf4 extends ra7 implements y64 {

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ byte f35602p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uf4(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.f35602p = b;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        return get();
    }

    @Override // p000.y51
    /* JADX INFO: renamed from: e */
    public final p64 mo8688e() {
        fk7.f9542a.getClass();
        return this;
    }

    @Override // p000.y64
    public final Object get() {
        byte b = this.f35602p;
        Object obj = this.f41330j;
        switch (b) {
            case 0:
                return ((jg8) obj).getValue();
            case 1:
                return ((jg8) obj).getValue();
            case 2:
                return ((jg8) obj).getValue();
            default:
                return obj.getClass().getSimpleName();
        }
    }
}
