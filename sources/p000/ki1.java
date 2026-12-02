package p000;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ki1 implements CancellationSignal.OnCancelListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f17919a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17920b;

    public /* synthetic */ ki1(Object obj, byte b) {
        this.f17919a = b;
        this.f17920b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        byte b = this.f17919a;
        Object obj = this.f17920b;
        switch (b) {
            case 0:
                ((xf8) obj).mo895i(null);
                break;
            case 1:
                yu8 yu8Var = (yu8) obj;
                if (yu8Var != null) {
                    sj4 sj4Var = yu8Var.f42384d;
                    if (sj4Var != null) {
                        sj4Var.m9872e(dx8.f6868b);
                    }
                    sj4 sj4Var2 = yu8Var.f42384d;
                    if (sj4Var2 != null) {
                        sj4Var2.m9873f(dx8.f6868b);
                    }
                }
                break;
            default:
                p79 p79Var = (p79) obj;
                vv8 vv8Var = p79Var.f26926a;
                xu2 xu2Var = p79Var.f26927b;
                vv8Var.f37686b.m10795a().m3129v();
                us8 us8Var = vv8Var.f37686b;
                us8Var.f36098r = null;
                p79Var.m8333l(us8Var);
                vv8Var.m11141a(xu2Var, true, rt8.f31130i);
                vv8Var.m11145e(true);
                vv8Var.m11144d(vv8Var.f37686b.f36093m);
                break;
        }
    }
}
