package p000;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yz1 {

    /* JADX INFO: renamed from: a */
    public final o75 f42539a;

    public /* synthetic */ yz1(o75 o75Var) {
        this.f42539a = o75Var;
    }

    /* JADX INFO: renamed from: a */
    public static KeyEvent m12776a(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            try {
                if (extras.containsKey("android.intent.extra.KEY_EVENT")) {
                    return (KeyEvent) extras.getParcelable("android.intent.extra.KEY_EVENT");
                }
            } catch (RuntimeException e) {
                C0863x8.m11954b0("DefaultActionFactory", "Failed to get parcelable key event", e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final up4 m12777b(q55 q55Var) {
        int i = Build.VERSION.SDK_INT;
        if (i < 31 || i >= 33) {
            return AbstractC0021ak.m351t(Boolean.TRUE);
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return !this.f42539a.m7816d().f10533l ? this.f42539a.m7822l(q55Var, true) : AbstractC0021ak.m351t(Boolean.TRUE);
        }
        rg1 rg1Var = new rg1(this, q55Var, (byte) 12);
        Handler handler = this.f42539a.f24920k;
        Objects.requireNonNull(handler);
        h99 h99Var = new h99();
        h99Var.f12435p = new g99(h99Var, rg1Var);
        handler.post(h99Var);
        return h99Var;
    }
}
