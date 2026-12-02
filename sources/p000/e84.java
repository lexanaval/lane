package p000;

import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e84 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7303i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Context f7304j;

    public /* synthetic */ e84(Context context, byte b) {
        this.f7303i = b;
        this.f7304j = context;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        Activity activity;
        byte b = this.f7303i;
        Context baseContext = this.f7304j;
        switch (b) {
            case 0:
                ((qx7) obj).getClass();
                ((by5) obj2).getClass();
                return (Application) baseContext;
            case 1:
                ((qx7) obj).getClass();
                ((by5) obj2).getClass();
                return baseContext;
            default:
                String str = (String) obj;
                y73 y73Var = (y73) obj2;
                str.getClass();
                y73Var.getClass();
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        activity = null;
                    } else if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        baseContext.getClass();
                    }
                }
                if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                    y73Var.mo37c(Boolean.FALSE);
                } else {
                    boolean z = false;
                    try {
                        activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                        z = true;
                    } catch (ActivityNotFoundException | IllegalArgumentException | SecurityException unused) {
                    }
                    y73Var.mo37c(Boolean.valueOf(z));
                }
                return dc9.f5870a;
        }
    }
}
