package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class oy9 extends gz9 {

    /* JADX INFO: renamed from: a */
    public final Context f26494a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ec3 f26495b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy9(ec3 ec3Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper(), (byte) 0);
        this.f26495b = ec3Var;
        this.f26494a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 39);
            sb.append("Don't know how to handle this message: ");
            sb.append(i);
            Log.w("GoogleApiAvailability", sb.toString());
            return;
        }
        int i2 = fc3.f9188a;
        ec3 ec3Var = this.f26495b;
        Context context = this.f26494a;
        int iM3384b = ec3Var.m3384b(context, i2);
        int i3 = pc3.f27105e;
        if (iM3384b == 1 || iM3384b == 2 || iM3384b == 3 || iM3384b == 9) {
            Intent intentMo2876a = ec3Var.mo2876a(iM3384b, context, "n");
            ec3Var.m2879f(context, iM3384b, intentMo2876a == null ? null : PendingIntent.getActivity(context, 0, intentMo2876a, 201326592));
        }
    }
}
