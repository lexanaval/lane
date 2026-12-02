package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ia1 extends IllegalStateException {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14126i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia1(String str, Throwable th, byte b) {
        super("Concurrent " + str + " attempts", th);
        this.f14126i = b;
        switch (b) {
            case 3:
                super(str, th);
                break;
            default:
                str.getClass();
                break;
        }
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        switch (this.f14126i) {
            case 0:
                return null;
            default:
                return super.getCause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ia1(String str, byte b) {
        super(str);
        this.f14126i = b;
    }
}
