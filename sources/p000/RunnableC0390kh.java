package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: renamed from: kh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0390kh implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17892i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0464mh f17893j;

    public /* synthetic */ RunnableC0390kh(C0464mh c0464mh, byte b) {
        this.f17892i = b;
        this.f17893j = c0464mh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f17892i;
        C0464mh c0464mh = this.f17893j;
        switch (b) {
            case 0:
                c0464mh.f22222a.unregisterReceiver(c0464mh.f22225d);
                break;
            case 1:
                C0427lh c0427lh = c0464mh.f22225d;
                IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
                int i = Build.VERSION.SDK_INT;
                Context context = c0464mh.f22222a;
                if (i >= 33) {
                    context.registerReceiver(c0427lh, intentFilter, 2);
                } else {
                    r00.m9086f0(context, c0427lh, intentFilter);
                }
                c0464mh.m7182a();
                break;
            default:
                Uri uri = C0464mh.f22221g;
                c0464mh.m7182a();
                break;
        }
    }
}
