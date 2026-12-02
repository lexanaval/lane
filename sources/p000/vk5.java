package p000;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vk5 extends x83 implements y73 {

    /* JADX INFO: renamed from: p */
    public static final vk5 f37222p = new vk5(1, C0860x5.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Context applicationContext = ((Context) obj).getApplicationContext();
        ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService(ConnectivityManager.class);
        if (connectivityManager != null && r00.m9091i(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            try {
                return new bl1(connectivityManager);
            } catch (Exception unused) {
            }
        }
        return al1.f1001a;
    }
}
