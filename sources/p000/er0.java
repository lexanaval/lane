package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class er0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8243i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Float f8244j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f8245k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0471mo f8246l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ef5 f8247m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ef5 f8248n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f8249o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f8250p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f8251q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ef5 f8252r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f8253s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f8254t;

    public /* synthetic */ er0(Float f, String str, C0471mo c0471mo, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, ef5 ef5Var6, ef5 ef5Var7, ef5 ef5Var8, byte b) {
        this.f8243i = b;
        this.f8244j = f;
        this.f8245k = str;
        this.f8246l = c0471mo;
        this.f8247m = ef5Var;
        this.f8248n = ef5Var2;
        this.f8249o = ef5Var3;
        this.f8250p = ef5Var4;
        this.f8251q = ef5Var5;
        this.f8252r = ef5Var6;
        this.f8253s = ef5Var7;
        this.f8254t = ef5Var8;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        switch (this.f8243i) {
            case 0:
                Context context = (Context) obj;
                context.getClass();
                return new mq0(context, new er0(this.f8244j, this.f8245k, this.f8246l, this.f8247m, this.f8248n, this.f8249o, this.f8250p, this.f8251q, this.f8252r, this.f8253s, this.f8254t, (byte) 1));
            default:
                nu0 nu0Var = (nu0) obj;
                nu0Var.getClass();
                Float f = this.f8244j;
                if (f == null) {
                    nu0Var.setContentDescription(this.f8245k);
                }
                nu0Var.setAlpha(0.0f);
                nu0Var.f24371i = new fr0(nu0Var, this.f8246l, f, this.f8247m, this.f8248n, this.f8249o, this.f8250p, this.f8251q, this.f8252r, this.f8253s, this.f8254t);
                return dc9.f5870a;
        }
    }
}
