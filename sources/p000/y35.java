package p000;

import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y35 implements z35, tl1, xp4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ int f41250i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f41251j;

    public /* synthetic */ y35(int i, w58 w58Var, Bundle bundle) {
        this.f41250i = i;
        this.f41251j = w58Var;
    }

    @Override // p000.z35
    /* JADX INFO: renamed from: a */
    public final void mo2860a(r35 r35Var) {
        w58 w58Var = (w58) this.f41251j;
        l25 l25Var = r35Var.f29892a;
        if (r35Var.m9178p()) {
            l25Var.getClass();
            int i = 0;
            du4.m2560t(Looper.myLooper() == l25Var.f18998m.getLooper());
            f55 f55Var = l25Var.f18997l;
            f55Var.getClass();
            if (w58Var.f38262b.equals("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY")) {
                e55 e55Var = (e55) f55Var.f8847c.f10529h.get(f55Var.f8846b);
                if (e55Var != null) {
                    e55Var.f7148b = true;
                }
            } else {
                i = -6;
            }
            cs3 cs3VarM351t = AbstractC0021ak.m351t(new b68(i));
            cs3VarM351t.mo2098a(new hg1(r35Var, cs3VarM351t, this.f41250i), y82.f41511i);
        }
    }

    @Override // p000.tl1
    public final void accept(Object obj) {
        gm4 gm4Var;
        gm4 gm4Var2;
        o55 o55Var = (o55) this.f41251j;
        int i = this.f41250i;
        try {
            gm4Var2 = (gm4) ((up4) obj).get();
            du4.m2557q(gm4Var2, "LibraryResult must not be null");
        } catch (InterruptedException e) {
            e = e;
            C0863x8.m11954b0("MediaSessionStub", "Library operation failed", e);
            String str = gm4.f11473g;
            y58 y58Var = new y58("no error message provided", -1, Bundle.EMPTY);
            gm4Var = new gm4(y58Var.f41377a, SystemClock.elapsedRealtime(), null, y58Var, null, 4);
            gm4Var2 = gm4Var;
        } catch (CancellationException e2) {
            C0863x8.m11954b0("MediaSessionStub", "Library operation cancelled", e2);
            String str2 = gm4.f11473g;
            y58 y58Var2 = new y58("no error message provided", 1, Bundle.EMPTY);
            gm4Var = new gm4(y58Var2.f41377a, SystemClock.elapsedRealtime(), null, y58Var2, null, 4);
            gm4Var2 = gm4Var;
        } catch (ExecutionException e3) {
            e = e3;
            C0863x8.m11954b0("MediaSessionStub", "Library operation failed", e);
            String str3 = gm4.f11473g;
            y58 y58Var3 = new y58("no error message provided", -1, Bundle.EMPTY);
            gm4Var = new gm4(y58Var3.f41377a, SystemClock.elapsedRealtime(), null, y58Var3, null, 4);
            gm4Var2 = gm4Var;
        }
        try {
            n55 n55Var = o55Var.f24853e;
            n55Var.getClass();
            n55Var.mo5530g(i, gm4Var2);
        } catch (RemoteException e4) {
            C0863x8.m11954b0("MediaSessionStub", "Failed to send result to browser " + o55Var, e4);
        }
    }

    @Override // p000.xp4
    /* JADX INFO: renamed from: c */
    public final void mo843c(Object obj) {
        zb6 zb6Var = (zb6) obj;
        zb6Var.mo1469l(this.f41250i, (s45) this.f41251j);
    }

    public /* synthetic */ y35(int i, Object obj) {
        this.f41251j = obj;
        this.f41250i = i;
    }
}
