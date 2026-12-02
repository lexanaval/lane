package p000;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mo5 extends ProxySelector {

    /* JADX INFO: renamed from: a */
    public static final mo5 f22563a = new mo5();

    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        if (uri != null) {
            return zl5.m13004D(Proxy.NO_PROXY);
        }
        fr2.m3618q("uri must not be null");
        return null;
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }
}
