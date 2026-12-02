package p000;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i59 extends zo8 implements m83 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ y73 f13799A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ ef5 f13800B;

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ ef5 f13801C;

    /* JADX INFO: renamed from: m */
    public byte f13802m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f13803n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ bz0 f13804o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f13805p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ef5 f13806q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ef5 f13807r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f13808s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ ef5 f13809t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f13810u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ ef5 f13811v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ w73 f13812w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ y73 f13813x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ ef5 f13814y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ ef5 f13815z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i59(boolean z, bz0 bz0Var, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, ef5 ef5Var6, ef5 ef5Var7, w73 w73Var, y73 y73Var, ef5 ef5Var8, ef5 ef5Var9, y73 y73Var2, ef5 ef5Var10, ef5 ef5Var11, nn1 nn1Var) {
        super(2, nn1Var);
        this.f13803n = z;
        this.f13804o = bz0Var;
        this.f13805p = ef5Var;
        this.f13806q = ef5Var2;
        this.f13807r = ef5Var3;
        this.f13808s = ef5Var4;
        this.f13809t = ef5Var5;
        this.f13810u = ef5Var6;
        this.f13811v = ef5Var7;
        this.f13812w = w73Var;
        this.f13813x = y73Var;
        this.f13814y = ef5Var8;
        this.f13815z = ef5Var9;
        this.f13799A = y73Var2;
        this.f13800B = ef5Var10;
        this.f13801C = ef5Var11;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((i59) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new i59(this.f13803n, this.f13804o, this.f13805p, this.f13806q, this.f13807r, this.f13808s, this.f13809t, this.f13810u, this.f13811v, this.f13812w, this.f13813x, this.f13814y, this.f13815z, this.f13799A, this.f13800B, this.f13801C, nn1Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063 A[Catch: Exception -> 0x00d8, CancellationException -> 0x00f8, all -> 0x00fb, TryCatch #3 {CancellationException -> 0x00f8, Exception -> 0x00d8, blocks: (B:6:0x0011, B:28:0x005b, B:30:0x0063, B:32:0x0072, B:34:0x0080, B:36:0x008e, B:38:0x009c, B:40:0x00aa, B:42:0x00c1, B:44:0x00d2, B:43:0x00ca, B:10:0x001c, B:19:0x003c, B:14:0x0027, B:16:0x0033, B:22:0x0045, B:24:0x0051), top: B:58:0x000b, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0072 A[Catch: Exception -> 0x00d8, CancellationException -> 0x00f8, all -> 0x00fb, TryCatch #3 {CancellationException -> 0x00f8, Exception -> 0x00d8, blocks: (B:6:0x0011, B:28:0x005b, B:30:0x0063, B:32:0x0072, B:34:0x0080, B:36:0x008e, B:38:0x009c, B:40:0x00aa, B:42:0x00c1, B:44:0x00d2, B:43:0x00ca, B:10:0x001c, B:19:0x003c, B:14:0x0027, B:16:0x0033, B:22:0x0045, B:24:0x0051), top: B:58:0x000b, outer: #2 }] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f13802m;
        ef5 ef5Var = this.f13800B;
        ef5 ef5Var2 = this.f13801C;
        boolean z = this.f13803n;
        try {
            try {
                if (b != 0) {
                    if (b == 1) {
                        yy4.m12769w(obj);
                        if (((Boolean) obj).booleanValue()) {
                            ef5 ef5Var3 = this.f13807r;
                            Boolean boolValueOf = Boolean.valueOf(!z);
                            List list = j59.f15756f;
                            ef5Var3.setValue(boolValueOf);
                            if (!z) {
                                this.f13804o.m1383c(true, new C0656rn(this.f13812w, this.f13813x, this.f13814y, this.f13815z, this.f13799A));
                            }
                        }
                        ef5Var2.setValue(Boolean.FALSE);
                        return dc9.f5870a;
                    }
                    if (b != 2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    if (((Boolean) obj).booleanValue()) {
                        ef5 ef5Var4 = this.f13807r;
                        Boolean boolValueOf2 = Boolean.valueOf(!z);
                        List list2 = j59.f15756f;
                        ef5Var4.setValue(boolValueOf2);
                        if (!z && ((Boolean) this.f13808s.getValue()).booleanValue() && !((Boolean) this.f13809t.getValue()).booleanValue() && !((Boolean) this.f13810u.getValue()).booleanValue() && !((Boolean) this.f13811v.getValue()).booleanValue()) {
                            this.f13804o.m1383c(true, new C0656rn(this.f13812w, this.f13813x, this.f13814y, this.f13815z, this.f13799A));
                        }
                    }
                    ef5Var2.setValue(Boolean.FALSE);
                    return dc9.f5870a;
                }
                yy4.m12769w(obj);
                ap1 ap1Var = ap1.f1423i;
                if (z) {
                    ef5 ef5Var5 = this.f13805p;
                    List list3 = j59.f15756f;
                    y73 y73Var = (y73) ef5Var5.getValue();
                    if (y73Var != null) {
                        this.f13802m = (byte) 1;
                        Object objMo37c = y73Var.mo37c(this);
                        if (objMo37c != ap1Var) {
                            obj = objMo37c;
                            if (((Boolean) obj).booleanValue()) {
                                ef5 ef5Var6 = this.f13807r;
                                Boolean boolValueOf3 = Boolean.valueOf(!z);
                                List list4 = j59.f15756f;
                                ef5Var6.setValue(boolValueOf3);
                                if (!z) {
                                    this.f13804o.m1383c(true, new C0656rn(this.f13812w, this.f13813x, this.f13814y, this.f13815z, this.f13799A));
                                }
                            }
                        }
                        return ap1Var;
                    }
                } else {
                    ef5 ef5Var7 = this.f13806q;
                    List list5 = j59.f15756f;
                    y73 y73Var2 = (y73) ef5Var7.getValue();
                    if (y73Var2 != null) {
                        this.f13802m = (byte) 2;
                        Object objMo37c2 = y73Var2.mo37c(this);
                        if (objMo37c2 != ap1Var) {
                            obj = objMo37c2;
                            if (((Boolean) obj).booleanValue()) {
                                ef5 ef5Var8 = this.f13807r;
                                Boolean boolValueOf4 = Boolean.valueOf(!z);
                                List list6 = j59.f15756f;
                                ef5Var8.setValue(boolValueOf4);
                                if (!z) {
                                    this.f13804o.m1383c(true, new C0656rn(this.f13812w, this.f13813x, this.f13814y, this.f13815z, this.f13799A));
                                }
                            }
                        }
                        return ap1Var;
                    }
                }
                ef5Var2.setValue(Boolean.FALSE);
                return dc9.f5870a;
                String strM5641b = z ? jd4.m5641b(mc4.f21936w3, new Object[0]) : jd4.m5641b(mc4.f21565Y1, new Object[0]);
                List list7 = j59.f15756f;
                ef5Var.setValue(strM5641b);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                String strM5641b2 = z ? jd4.m5641b(mc4.f21936w3, new Object[0]) : jd4.m5641b(mc4.f21565Y1, new Object[0]);
                List list8 = j59.f15756f;
                ef5Var.setValue(strM5641b2);
            }
            ef5Var2.setValue(Boolean.FALSE);
            return dc9.f5870a;
        } catch (Throwable th) {
            List list9 = j59.f15756f;
            ef5Var2.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
