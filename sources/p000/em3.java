package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class em3 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f7977m;

    /* JADX INFO: renamed from: n */
    public Throwable f7978n;

    /* JADX INFO: renamed from: o */
    public boolean f7979o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ go3 f7980p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ Throwable f7981q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ List f7982r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ em3(List list, nn1 nn1Var, byte b) {
        super(3, nn1Var);
        this.f7977m = b;
        this.f7982r = list;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f7977m;
        dc9 dc9Var = dc9.f5870a;
        List list = this.f7982r;
        go3 go3Var = (go3) obj;
        Throwable th = (Throwable) obj2;
        nn1 nn1Var = (nn1) obj3;
        switch (b) {
            case 0:
                em3 em3Var = new em3(list, nn1Var, (byte) 0);
                em3Var.f7980p = go3Var;
                em3Var.f7981q = th;
                return em3Var.mo7w(dc9Var);
            default:
                em3 em3Var2 = new em3(list, nn1Var, (byte) 1);
                em3Var2.f7980p = go3Var;
                em3Var2.f7981q = th;
                return em3Var2.mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f7977m;
        dc9 dc9Var = dc9.f5870a;
        List list = this.f7982r;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                go3 go3Var = this.f7980p;
                Throwable th = this.f7981q;
                boolean z = this.f7979o;
                if (z) {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th2 = this.f7978n;
                    yy4.m12769w(obj);
                    return th2;
                }
                yy4.m12769w(obj);
                Throwable thM5349S = iz1.m5349S(th);
                this.f7980p = null;
                this.f7981q = null;
                this.f7978n = thM5349S;
                this.f7979o = true;
                im3.m5143a(list, thM5349S, go3Var, this);
                return dc9Var != ap1Var ? thM5349S : ap1Var;
            default:
                go3 go3Var2 = this.f7980p;
                Throwable th3 = this.f7981q;
                boolean z2 = this.f7979o;
                if (z2) {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th4 = this.f7978n;
                    yy4.m12769w(obj);
                    return th4;
                }
                yy4.m12769w(obj);
                Throwable thM5349S2 = iz1.m5349S(th3);
                this.f7980p = null;
                this.f7981q = null;
                this.f7978n = thM5349S2;
                this.f7979o = true;
                im3.m5143a(list, thM5349S2, go3Var2, this);
                return dc9Var != ap1Var ? thM5349S2 : ap1Var;
        }
    }
}
