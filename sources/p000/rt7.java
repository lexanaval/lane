package p000;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rt7 {

    /* JADX INFO: renamed from: a */
    public final C0345ja f31127a;

    /* JADX INFO: renamed from: b */
    public final Proxy f31128b;

    /* JADX INFO: renamed from: c */
    public final InetSocketAddress f31129c;

    public rt7(C0345ja c0345ja, Proxy proxy, InetSocketAddress inetSocketAddress) {
        inetSocketAddress.getClass();
        this.f31127a = c0345ja;
        this.f31128b = proxy;
        this.f31129c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rt7)) {
            return false;
        }
        rt7 rt7Var = (rt7) obj;
        return rt7Var.f31127a.equals(this.f31127a) && rt7Var.f31128b.equals(this.f31128b) && z14.m12812k(rt7Var.f31129c, this.f31129c);
    }

    public final int hashCode() {
        return this.f31129c.hashCode() + ((this.f31128b.hashCode() + ((this.f31127a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        String hostAddress;
        StringBuilder sb = new StringBuilder();
        mp3 mp3Var = this.f31127a.f15950h;
        String str = mp3Var.f22590d;
        InetSocketAddress inetSocketAddress = this.f31129c;
        InetAddress address = inetSocketAddress.getAddress();
        String strM7700b = (address == null || (hostAddress = address.getHostAddress()) == null) ? null : nr9.m7700b(hostAddress);
        if (nl8.m7642d0(str, ':')) {
            sb.append("[");
            sb.append(str);
            sb.append("]");
        } else {
            sb.append(str);
        }
        if (mp3Var.f22591e != inetSocketAddress.getPort() || str.equals(strM7700b)) {
            sb.append(":");
            sb.append(mp3Var.f22591e);
        }
        if (!str.equals(strM7700b)) {
            if (this.f31128b.equals(Proxy.NO_PROXY)) {
                sb.append(" at ");
            } else {
                sb.append(" via proxy ");
            }
            if (strM7700b == null) {
                sb.append("<unresolved>");
            } else if (nl8.m7642d0(strM7700b, ':')) {
                sb.append("[");
                sb.append(strM7700b);
                sb.append("]");
            } else {
                sb.append(strM7700b);
            }
            sb.append(":");
            sb.append(inetSocketAddress.getPort());
        }
        return sb.toString();
    }
}
