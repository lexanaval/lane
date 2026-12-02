package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bm5 extends UnsupportedOperationException {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2939i = 1;

    /* JADX INFO: renamed from: j */
    public final Object f2940j;

    public bm5(v02 v02Var, p91 p91Var, p91 p91Var2) {
        this.f2940j = ol8.m8084J("\n        Expected response body of the type '" + p91Var2 + "' but was '" + p91Var + "'\n        In response from `" + v02Var.m10857H().m7668d().getUrl() + "`\n        Response status `" + v02Var.m10861e() + "`\n        Response header `ContentType: " + v02Var.mo671a().mo5733e("Content-Type") + "` \n        Request header `Accept: " + v02Var.m10857H().m7668d().mo671a().mo5733e("Accept") + "`\n        \n        You can read how to resolve NoTransformationFoundException at FAQ: \n        https://ktor.io/docs/faq.html#no-transformation-found-exception\n    ");
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        byte b = this.f2939i;
        Object obj = this.f2940j;
        switch (b) {
            case 0:
                return (String) obj;
            default:
                return "Missing ".concat(String.valueOf((kt2) obj));
        }
    }

    public bm5(kt2 kt2Var) {
        this.f2940j = kt2Var;
    }
}
