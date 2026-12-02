package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qa1 extends hq7 {

    /* JADX INFO: renamed from: j */
    public final String f28555j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa1(v02 v02Var, String str) {
        super(v02Var, str);
        v02Var.getClass();
        str.getClass();
        this.f28555j = "Client request(" + v02Var.m10857H().m7668d().getMethod().f30818a + ' ' + v02Var.m10857H().m7668d().getUrl() + ") invalid: " + v02Var.m10861e() + ". Text: \"" + str + '\"';
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f28555j;
    }
}
