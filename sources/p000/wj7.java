package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wj7 extends hq7 {

    /* JADX INFO: renamed from: j */
    public final String f38848j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj7(v02 v02Var, String str) {
        super(v02Var, str);
        v02Var.getClass();
        str.getClass();
        this.f38848j = "Unhandled redirect: " + v02Var.m10857H().m7668d().getMethod().f30818a + ' ' + v02Var.m10857H().m7668d().getUrl() + ". Status: " + v02Var.m10861e() + ". Text: \"" + str + '\"';
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f38848j;
    }
}
