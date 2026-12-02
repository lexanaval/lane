package p000;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bg1 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2594i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ kg1 f2595j;

    public /* synthetic */ bg1(kg1 kg1Var, byte b) {
        this.f2594i = b;
        this.f2595j = kg1Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f2594i;
        byte b2 = 0;
        kg1 kg1Var = this.f2595j;
        switch (b) {
            case 0:
                kg1Var.reportFullyDrawn();
                return dc9.f5870a;
            case 1:
                return new v73(kg1Var.f17806n, new bg1(kg1Var, b2));
            case 2:
                a92 a92Var = new a92();
                kg1Var.mo6261a().m9621k(a92Var);
                return a92Var;
            case 3:
                return new ow7(kg1Var.getApplication(), kg1Var, kg1Var.getIntent() != null ? kg1Var.getIntent().getExtras() : null);
            default:
                ur5 ur5Var = new ur5(new ag1(kg1Var, (byte) 0));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (z14.m12812k(Looper.myLooper(), Looper.getMainLooper())) {
                        kg1Var.f16181i.m8800a(new dr0(ur5Var, kg1Var, (byte) 1));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new RunnableC0172ek((Object) kg1Var, (Object) ur5Var, (byte) 2));
                    }
                }
                return ur5Var;
        }
    }
}
