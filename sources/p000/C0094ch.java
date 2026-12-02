package p000;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: renamed from: ch */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0094ch extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f4268a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xj7 f4269b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ck7 f4270c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ y47 f4271d;

    public C0094ch(Object obj, xj7 xj7Var, ck7 ck7Var, y47 y47Var) {
        this.f4268a = obj;
        this.f4269b = xj7Var;
        this.f4270c = ck7Var;
        this.f4271d = y47Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        network.getClass();
        Object obj = this.f4268a;
        xj7 xj7Var = this.f4269b;
        ck7 ck7Var = this.f4270c;
        y47 y47Var = this.f4271d;
        synchronized (obj) {
            xj7Var.f40405i = true;
            C0914ym c0914ym = (C0914ym) ck7Var.f4584i;
            c0914ym.getClass();
            if (!z14.m12812k(c0914ym.f42038a, network)) {
                c0914ym = new C0914ym(network, (NetworkCapabilities) null, (LinkProperties) null, 14);
            }
            ck7Var.f4584i = c0914ym;
            y47Var.mo3253d(c0914ym.m12672b());
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z) {
        network.getClass();
        Object obj = this.f4268a;
        xj7 xj7Var = this.f4269b;
        ck7 ck7Var = this.f4270c;
        y47 y47Var = this.f4271d;
        synchronized (obj) {
            xj7Var.f40405i = true;
            C0914ym c0914ymM12671a = (C0914ym) ck7Var.f4584i;
            c0914ymM12671a.getClass();
            if (z14.m12812k(c0914ymM12671a.f42038a, network)) {
                c0914ymM12671a = C0914ym.m12671a(c0914ymM12671a, null, null, z, 7);
            }
            ck7Var.f4584i = c0914ymM12671a;
            y47Var.mo3253d(c0914ymM12671a.m12672b());
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        Object obj = this.f4268a;
        xj7 xj7Var = this.f4269b;
        ck7 ck7Var = this.f4270c;
        y47 y47Var = this.f4271d;
        synchronized (obj) {
            xj7Var.f40405i = true;
            C0914ym c0914ymM12671a = (C0914ym) ck7Var.f4584i;
            c0914ymM12671a.getClass();
            if (z14.m12812k(c0914ymM12671a.f42038a, network)) {
                c0914ymM12671a = C0914ym.m12671a(c0914ymM12671a, new NetworkCapabilities(networkCapabilities), null, false, 13);
            }
            ck7Var.f4584i = c0914ymM12671a;
            y47Var.mo3253d(c0914ymM12671a.m12672b());
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        network.getClass();
        linkProperties.getClass();
        Object obj = this.f4268a;
        xj7 xj7Var = this.f4269b;
        ck7 ck7Var = this.f4270c;
        y47 y47Var = this.f4271d;
        synchronized (obj) {
            xj7Var.f40405i = true;
            C0914ym c0914ymM12671a = (C0914ym) ck7Var.f4584i;
            c0914ymM12671a.getClass();
            if (z14.m12812k(c0914ymM12671a.f42038a, network)) {
                c0914ymM12671a = C0914ym.m12671a(c0914ymM12671a, null, linkProperties, false, 11);
            }
            ck7Var.f4584i = c0914ymM12671a;
            y47Var.mo3253d(c0914ymM12671a.m12672b());
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        Object obj = this.f4268a;
        xj7 xj7Var = this.f4269b;
        ck7 ck7Var = this.f4270c;
        y47 y47Var = this.f4271d;
        synchronized (obj) {
            xj7Var.f40405i = true;
            C0914ym c0914ym = (C0914ym) ck7Var.f4584i;
            c0914ym.getClass();
            if (z14.m12812k(c0914ym.f42038a, network)) {
                c0914ym = new C0914ym((Network) null, (NetworkCapabilities) null, (LinkProperties) null, 15);
            }
            ck7Var.f4584i = c0914ym;
            y47Var.mo3253d(c0914ym.m12672b());
        }
    }
}
