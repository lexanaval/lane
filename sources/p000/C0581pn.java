package p000;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: pn */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0581pn implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27527i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ nu6 f27528j;

    public /* synthetic */ C0581pn(nu6 nu6Var, byte b) {
        this.f27527i = b;
        this.f27528j = nu6Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f27527i;
        dc9 dc9Var = dc9.f5870a;
        nu6 nu6Var = this.f27528j;
        switch (b) {
            case 0:
                nu6Var.m13219setPopupContentSizefhxjrPA((x04) obj);
                nu6Var.m7715r();
                break;
            case 1:
                be4 be4VarMo631B = ((be4) obj).mo631B();
                be4VarMo631B.getClass();
                nu6Var.m7714q(be4VarMo631B);
                break;
            default:
                w73 w73Var = (w73) obj;
                Handler handler = nu6Var.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = nu6Var.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC0134di(w73Var, (byte) 4));
                    }
                } else {
                    w73Var.mo240b();
                }
                break;
        }
        return dc9Var;
    }
}
