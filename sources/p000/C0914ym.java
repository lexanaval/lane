package p000;

import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.ProxyInfo;
import android.net.RouteInfo;
import android.os.Build;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ym */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0914ym {

    /* JADX INFO: renamed from: a */
    public final Network f42038a;

    /* JADX INFO: renamed from: b */
    public final NetworkCapabilities f42039b;

    /* JADX INFO: renamed from: c */
    public final LinkProperties f42040c;

    /* JADX INFO: renamed from: d */
    public final boolean f42041d;

    public /* synthetic */ C0914ym(Network network, NetworkCapabilities networkCapabilities, LinkProperties linkProperties, int i) {
        this((i & 1) != 0 ? null : network, (i & 2) != 0 ? null : networkCapabilities, (i & 4) != 0 ? null : linkProperties, false);
    }

    /* JADX INFO: renamed from: a */
    public static C0914ym m12671a(C0914ym c0914ym, NetworkCapabilities networkCapabilities, LinkProperties linkProperties, boolean z, int i) {
        Network network = c0914ym.f42038a;
        if ((i & 2) != 0) {
            networkCapabilities = c0914ym.f42039b;
        }
        if ((i & 4) != 0) {
            linkProperties = c0914ym.f42040c;
        }
        if ((i & 8) != 0) {
            z = c0914ym.f42041d;
        }
        c0914ym.getClass();
        return new C0914ym(network, networkCapabilities, linkProperties, z);
    }

    /* JADX INFO: renamed from: b */
    public final C0665rw m12672b() {
        String str;
        List listM12031K0;
        List listM12031K1;
        List listM12032L0;
        String str2;
        Integer num;
        ProxyInfo httpProxy;
        List<InetAddress> dnsServers;
        List<RouteInfo> routes;
        List<LinkAddress> linkAddresses;
        Boolean boolValueOf;
        String privateDnsServerName;
        boolean z = this.f42041d;
        NetworkCapabilities networkCapabilities = this.f42039b;
        Network network = this.f42038a;
        Boolean boolValueOf2 = (network == null || z) ? Boolean.FALSE : networkCapabilities == null ? null : Boolean.valueOf(networkCapabilities.hasCapability(12));
        boolean z2 = false;
        s04 s04Var = new s04(0, 4, 1);
        ArrayList arrayList = new ArrayList();
        Iterator it = s04Var.iterator();
        while (((r04) it).f29677k) {
            Object next = ((l04) it).next();
            int iIntValue = ((Number) next).intValue();
            if (networkCapabilities != null && networkCapabilities.hasTransport(iIntValue)) {
                arrayList.add(next);
            }
        }
        if (z14.m12812k(boolValueOf2, Boolean.TRUE) && !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                int iIntValue2 = ((Number) obj).intValue();
                if (iIntValue2 == 1 || iIntValue2 == 3) {
                    z2 = true;
                    break;
                }
            }
        }
        List listM13005E = zl5.m13005E(12, 16, 17, 15, 13);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listM13005E) {
            int iIntValue3 = ((Number) obj2).intValue();
            if (networkCapabilities != null && networkCapabilities.hasCapability(iIntValue3)) {
                arrayList2.add(obj2);
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        LinkProperties linkProperties = this.f42040c;
        if (i2 >= 28) {
            if (linkProperties != null) {
                boolValueOf = Boolean.valueOf(linkProperties.isPrivateDnsActive());
                privateDnsServerName = linkProperties.getPrivateDnsServerName();
            } else {
                boolValueOf = null;
                privateDnsServerName = null;
            }
            str = boolValueOf + ":" + privateDnsServerName;
        } else {
            str = "";
        }
        String str3 = str;
        Long lValueOf = network != null ? Long.valueOf(network.getNetworkHandle()) : null;
        Boolean boolValueOf3 = Boolean.valueOf(z);
        String interfaceName = linkProperties != null ? linkProperties.getInterfaceName() : null;
        if (linkProperties == null || (linkAddresses = linkProperties.getLinkAddresses()) == null) {
            listM12031K0 = null;
        } else {
            ArrayList arrayList3 = new ArrayList(yb1.m12566V(linkAddresses, 10));
            Iterator<T> it2 = linkAddresses.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((LinkAddress) it2.next()).toString());
            }
            listM12031K0 = xb1.m12031K0(arrayList3);
        }
        if (linkProperties == null || (routes = linkProperties.getRoutes()) == null) {
            listM12031K1 = null;
        } else {
            ArrayList arrayList4 = new ArrayList(yb1.m12566V(routes, 10));
            Iterator<T> it3 = routes.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((RouteInfo) it3.next()).toString());
            }
            listM12031K1 = xb1.m12031K0(arrayList4);
        }
        if (linkProperties == null || (dnsServers = linkProperties.getDnsServers()) == null) {
            listM12032L0 = null;
        } else {
            ArrayList arrayList5 = new ArrayList(yb1.m12566V(dnsServers, 10));
            Iterator<T> it4 = dnsServers.iterator();
            while (it4.hasNext()) {
                arrayList5.add(((InetAddress) it4.next()).getHostAddress());
            }
            listM12032L0 = xb1.m12032L0(arrayList5, new c03((byte) 6));
        }
        if (linkProperties != null) {
            String domains = linkProperties.getDomains();
            Integer numValueOf = Integer.valueOf(linkProperties.getMtu());
            httpProxy = linkProperties.getHttpProxy();
            num = numValueOf;
            str2 = domains;
        } else {
            str2 = null;
            num = null;
            httpProxy = null;
        }
        return new C0665rw(boolValueOf2, xb1.m12066q0(zl5.m13005E(lValueOf, boolValueOf3, arrayList, arrayList2, interfaceName, listM12031K0, listM12031K1, listM12032L0, str2, num, httpProxy, str3), "|", null, null, null, 62), z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0914ym)) {
            return false;
        }
        C0914ym c0914ym = (C0914ym) obj;
        return z14.m12812k(this.f42038a, c0914ym.f42038a) && z14.m12812k(this.f42039b, c0914ym.f42039b) && z14.m12812k(this.f42040c, c0914ym.f42040c) && this.f42041d == c0914ym.f42041d;
    }

    public final int hashCode() {
        Network network = this.f42038a;
        int iHashCode = (network == null ? 0 : network.hashCode()) * 31;
        NetworkCapabilities networkCapabilities = this.f42039b;
        int iHashCode2 = (iHashCode + (networkCapabilities == null ? 0 : networkCapabilities.hashCode())) * 31;
        LinkProperties linkProperties = this.f42040c;
        return Boolean.hashCode(this.f42041d) + ((iHashCode2 + (linkProperties != null ? linkProperties.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "AndroidPath(network=" + this.f42038a + ", capabilities=" + this.f42039b + ", properties=" + this.f42040c + ", blocked=" + this.f42041d + ")";
    }

    public C0914ym(Network network, NetworkCapabilities networkCapabilities, LinkProperties linkProperties, boolean z) {
        this.f42038a = network;
        this.f42039b = networkCapabilities;
        this.f42040c = linkProperties;
        this.f42041d = z;
    }
}
