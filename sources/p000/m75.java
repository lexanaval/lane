package p000;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m75 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20965i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ o75 f20966j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ q55 f20967k;

    public /* synthetic */ m75(o75 o75Var, q55 q55Var, byte b) {
        this.f20965i = b;
        this.f20966j = o75Var;
        this.f20967k = q55Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q55 q55Var;
        byte b = this.f20965i;
        o75 o75Var = this.f20966j;
        switch (b) {
            case 0:
                g55 g55VarM7816d = o75Var.m7816d();
                o75 o75Var2 = g55VarM7816d.f10522a;
                HashMap map = g55VarM7816d.f10529h;
                q55 q55Var2 = this.f20967k;
                if (map.containsKey(q55Var2)) {
                    q55Var = q55Var2;
                } else {
                    f55 f55Var = new f55(g55VarM7816d, o75Var2, q55Var2);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("androidx.media3.session.MediaNotificationManager", true);
                    c68 c68Var = q55Var2.f28379a.f23347j;
                    c68Var.getClass();
                    Bundle bundle2 = Bundle.EMPTY;
                    String str = fh9.f9454a;
                    if (Looper.myLooper() == null) {
                        Looper.getMainLooper();
                    }
                    Bundle bundle3 = new Bundle(bundle);
                    Looper mainLooper = Looper.getMainLooper();
                    mainLooper.getClass();
                    p25 p25Var = new p25(mainLooper);
                    fh9.m3531f(new Handler(mainLooper), new k25(p25Var, new l25(o75Var2, c68Var, bundle3, f55Var, mainLooper, p25Var), (byte) 0));
                    map.put(q55Var2, new e55(p25Var));
                    q55Var = q55Var2;
                    p25Var.mo2098a(new z45((Object) g55VarM7816d, (Object) p25Var, (Object) f55Var, (Object) q55Var, (byte) 1), g55VarM7816d.f10526e);
                }
                q55Var.f28379a.f23360w = new yz1(o75Var);
                break;
            default:
                HashMap map2 = o75Var.m7816d().f10529h;
                q55 q55Var3 = this.f20967k;
                e55 e55Var = (e55) map2.remove(q55Var3);
                if (e55Var != null) {
                    p25 p25Var2 = e55Var.f7147a;
                    if (!p25Var2.cancel(false)) {
                        try {
                            ((l25) AbstractC0021ak.m347p(p25Var2)).m6505a();
                        } catch (CancellationException | ExecutionException e) {
                            C0863x8.m11954b0("MediaController", "MediaController future failed (so we couldn't release it)", e);
                        }
                    }
                }
                q55Var3.f28379a.f23360w = null;
                break;
        }
    }
}
