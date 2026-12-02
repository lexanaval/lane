package p000;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bl1 implements al1 {

    /* JADX INFO: renamed from: b */
    public final ConnectivityManager f2907b;

    public bl1(ConnectivityManager connectivityManager) {
        this.f2907b = connectivityManager;
    }

    @Override // p000.al1
    /* JADX INFO: renamed from: a */
    public final boolean mo360a() {
        ConnectivityManager connectivityManager = this.f2907b;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        return networkCapabilities != null && networkCapabilities.hasCapability(12);
    }
}
