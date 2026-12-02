package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v71 extends w71 {

    /* JADX INFO: renamed from: n */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f36685n = AtomicIntegerFieldUpdater.newUpdater(v71.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: l */
    public final f11 f36686l;

    /* JADX INFO: renamed from: m */
    public final boolean f36687m;

    public /* synthetic */ v71(f11 f11Var, boolean z) {
        this(f11Var, z, tn2.f34412i, -3, v01.f36342i);
    }

    @Override // p000.w71, p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) throws Throwable {
        int i = this.f38321j;
        ap1 ap1Var = ap1.f1423i;
        if (i == -3) {
            boolean z = this.f36687m;
            if (z && f36685n.getAndSet(this, 1) == 1) {
                fr2.m3619r("ReceiveChannel.consumeAsFlow can be collected just once");
                return null;
            }
            Object objM11129o = vv6.m11129o(fx2Var, this.f36686l, z, nn1Var);
            if (objM11129o == ap1Var) {
                return objM11129o;
            }
        } else {
            Object objMo418a = super.mo418a(fx2Var, nn1Var);
            if (objMo418a == ap1Var) {
                return objMo418a;
            }
        }
        return dc9.f5870a;
    }

    @Override // p000.w71
    /* JADX INFO: renamed from: c */
    public final String mo10964c() {
        return "channel=" + this.f36686l;
    }

    @Override // p000.w71
    /* JADX INFO: renamed from: d */
    public final Object mo921d(y47 y47Var, nn1 nn1Var) throws Throwable {
        Object objM11129o = vv6.m11129o(new z38(y47Var), this.f36686l, this.f36687m, nn1Var);
        return objM11129o == ap1.f1423i ? objM11129o : dc9.f5870a;
    }

    @Override // p000.w71
    /* JADX INFO: renamed from: e */
    public final w71 mo922e(qo1 qo1Var, int i, v01 v01Var) {
        return new v71(this.f36686l, this.f36687m, qo1Var, i, v01Var);
    }

    @Override // p000.w71
    /* JADX INFO: renamed from: f */
    public final ex2 mo10965f() {
        return new v71(this.f36686l, this.f36687m);
    }

    @Override // p000.w71
    /* JADX INFO: renamed from: g */
    public final u71 mo10966g(zo1 zo1Var) {
        if (!this.f36687m || f36685n.getAndSet(this, 1) != 1) {
            return this.f38321j == -3 ? this.f36686l : super.mo10966g(zo1Var);
        }
        fr2.m3619r("ReceiveChannel.consumeAsFlow can be collected just once");
        return null;
    }

    public v71(f11 f11Var, boolean z, qo1 qo1Var, int i, v01 v01Var) {
        super(qo1Var, i, v01Var);
        this.f36686l = f11Var;
        this.f36687m = z;
    }
}
