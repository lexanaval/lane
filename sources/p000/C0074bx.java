package p000;

import java.util.Set;

/* JADX INFO: renamed from: bx */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0074bx extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public boolean f3367m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ String f3368n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ String f3369o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0185ex f3370p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ String f3371q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f3372r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f3373s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f3374t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0074bx(C0185ex c0185ex, String str, String str2, String str3, String str4, nn1 nn1Var) {
        super(3, nn1Var);
        this.f3370p = c0185ex;
        this.f3371q = str;
        this.f3372r = str2;
        this.f3373s = str3;
        this.f3374t = str4;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        String str = this.f3373s;
        String str2 = this.f3374t;
        C0074bx c0074bx = new C0074bx(this.f3370p, this.f3371q, this.f3372r, str, str2, (nn1) obj3);
        c0074bx.f3368n = (String) obj;
        c0074bx.f3369o = (String) obj2;
        return c0074bx.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str = this.f3368n;
        String str2 = this.f3369o;
        boolean z = this.f3367m;
        nn1 nn1Var = null;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        Set set = C0185ex.f8511g;
        this.f3370p.getClass();
        String str3 = this.f3371q;
        if (C0185ex.m3200d(str3) && !str3.equals(str) && C0185ex.f8511g.contains(this.f3372r)) {
            String str4 = this.f3373s;
            if ((str4 != null ? str4.length() : 0) <= 1000) {
                xk7 xk7Var = C0185ex.f8514j;
                String str5 = this.f3374t;
                if (xk7Var.m12222d(str5)) {
                    StringBuilder sb = new StringBuilder();
                    int length = str5.length();
                    for (int i = 0; i < length; i++) {
                        char cCharAt = str5.charAt(i);
                        if (cCharAt != '-') {
                            sb.append(cCharAt);
                        }
                    }
                    String string = sb.toString();
                    for (int i2 = 0; i2 < string.length(); i2++) {
                        if (string.charAt(i2) != '0') {
                            String str6 = this.f3374t;
                            String str7 = this.f3371q;
                            String str8 = this.f3372r;
                            String str9 = this.f3373s;
                            C0185ex c0185ex = this.f3370p;
                            C0037ax c0037ax = new C0037ax(str7, str8, str9, str6, c0185ex, str2, null);
                            fp3 fp3Var = fp3.f9750l;
                            byte b = 2;
                            C0768uo c0768uo = new C0768uo(b, nn1Var, b);
                            C0557p c0557p = new C0557p(1, this.f3370p, C0185ex.class, "validSession", "validSession(Lcom/skiy/lane/data/model/CreatedPaymentSession;)Z", 0, (byte) 8);
                            this.f3368n = null;
                            this.f3369o = null;
                            this.f3367m = true;
                            Object objM3201a = c0185ex.m3201a(c0037ax, fp3Var, c0768uo, c0557p, this);
                            ap1 ap1Var = ap1.f1423i;
                            return objM3201a == ap1Var ? ap1Var : objM3201a;
                        }
                    }
                }
            }
        }
        return new nq7(new pk5(400, "Invalid Premium gift request", null, null, 12));
    }
}
