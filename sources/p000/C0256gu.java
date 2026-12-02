package p000;

import android.window.OnBackInvokedCallback;

/* JADX INFO: renamed from: gu */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0256gu implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f11803a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f11804b;

    public /* synthetic */ C0256gu(Object obj, byte b) {
        this.f11803a = b;
        this.f11804b = obj;
    }

    public final void onBackInvoked() {
        byte b = this.f11803a;
        Object obj = this.f11804b;
        switch (b) {
            case 0:
                w73 w73Var = (w73) obj;
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                break;
            case 1:
                ((nr5) obj).m8044a();
                break;
            default:
                ((Runnable) obj).run();
                break;
        }
    }
}
