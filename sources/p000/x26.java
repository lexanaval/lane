package p000;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x26 extends zo8 implements m83 {

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ ef5 f39625A;

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ ef5 f39626B;

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ ef5 f39627C;

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ ef5 f39628D;

    /* JADX INFO: renamed from: E */
    public final /* synthetic */ C0585pr f39629E;

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ jg8 f39630F;

    /* JADX INFO: renamed from: m */
    public Object f39631m;

    /* JADX INFO: renamed from: n */
    public ef5 f39632n;

    /* JADX INFO: renamed from: o */
    public long f39633o;

    /* JADX INFO: renamed from: p */
    public byte f39634p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ e42 f39635q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ce4 f39636r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ pq3 f39637s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ float f39638t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ float f39639u;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ float f39640v;

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ float f39641w;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ float f39642x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ long f39643y;

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ ef5 f39644z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x26(e42 e42Var, ce4 ce4Var, pq3 pq3Var, float f, float f2, float f3, float f4, float f5, long j, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, ef5 ef5Var4, ef5 ef5Var5, C0585pr c0585pr, jg8 jg8Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f39635q = e42Var;
        this.f39636r = ce4Var;
        this.f39637s = pq3Var;
        this.f39638t = f;
        this.f39639u = f2;
        this.f39640v = f3;
        this.f39641w = f4;
        this.f39642x = f5;
        this.f39643y = j;
        this.f39644z = ef5Var;
        this.f39625A = ef5Var2;
        this.f39626B = ef5Var3;
        this.f39627C = ef5Var4;
        this.f39628D = ef5Var5;
        this.f39629E = c0585pr;
        this.f39630F = jg8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((x26) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new x26(this.f39635q, this.f39636r, this.f39637s, this.f39638t, this.f39639u, this.f39640v, this.f39641w, this.f39642x, this.f39643y, this.f39644z, this.f39625A, this.f39626B, this.f39627C, this.f39628D, this.f39629E, this.f39630F, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        ef5 ef5Var;
        List list;
        C0765ul c0765ul;
        ef5 ef5Var2 = this.f39626B;
        byte b = this.f39634p;
        pq3 pq3Var = this.f39637s;
        ef5 ef5Var3 = this.f39625A;
        bc1 bc1Var = null;
        try {
            if (b == 0) {
                yy4.m12769w(obj);
                lx5 lx5Var = (lx5) this.f39644z.getValue();
                if (lx5Var != null && Float.intBitsToFloat((int) (((ib8) ef5Var3.getValue()).f14199a >> 32)) > 0.0f && Float.intBitsToFloat((int) (((ib8) ef5Var3.getValue()).f14199a & 4294967295L)) > 0.0f) {
                    try {
                        e42 e42Var = this.f39635q;
                        ce4 ce4Var = this.f39636r;
                        this.f39631m = ef5Var2;
                        this.f39632n = ef5Var2;
                        this.f39634p = (byte) 1;
                        obj = e65.m2800y(lx5Var, e42Var, ce4Var, pq3Var, this);
                        ap1 ap1Var = ap1.f1423i;
                        if (obj == ap1Var) {
                            return ap1Var;
                        }
                        ef5Var = ef5Var2;
                        bc1Var = (bc1) obj;
                        ef5Var2.setValue(bc1Var);
                    } catch (Exception unused) {
                    }
                }
            } else if (b != 1) {
                ef5 ef5Var4 = this.f39627C;
                if (b != 2) {
                    try {
                        if (b == 3) {
                            long j = this.f39633o;
                            yy4.m12769w(obj);
                            long j2 = ((ib8) ef5Var3.getValue()).f14199a;
                            ka5.m6120I(j, pq3Var);
                            this.f39631m = null;
                            this.f39633o = j;
                            this.f39634p = (byte) 4;
                            obj = null;
                        } else {
                            if (b != 4) {
                                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            yy4.m12769w(obj);
                        }
                        c0765ul = (C0765ul) obj;
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception unused2) {
                        c0765ul = null;
                    }
                    if (c0765ul != null) {
                        ef5Var4.setValue(new m07(null, c0765ul, 1));
                    }
                } else {
                    try {
                        yy4.m12769w(obj);
                        list = (List) obj;
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Exception e3) {
                        System.out.println((Object) wv8.m11686e("Photo header backdrop preparation failed: ", e3.getMessage()));
                        list = wn2.f38991i;
                    }
                    ef5Var4.setValue(new m07(list, null, 2));
                    this.f39628D.setValue(Boolean.valueOf(list.isEmpty()));
                }
            } else {
                ef5Var2 = this.f39632n;
                ef5Var = (ef5) this.f39631m;
                try {
                    yy4.m12769w(obj);
                    bc1Var = (bc1) obj;
                } catch (Exception unused3) {
                    ef5Var2 = ef5Var;
                }
                ef5Var2.setValue(bc1Var);
            }
            return dc9.f5870a;
        } catch (CancellationException e4) {
            throw e4;
        }
    }
}
