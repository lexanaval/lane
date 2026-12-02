package p000;

import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kp3 {

    /* JADX INFO: renamed from: a */
    public static final qt4 f18407a = st4.m9925b("io.ktor.client.plugins.HttpTimeout");

    /* JADX INFO: renamed from: b */
    public static final oa1 f18408b;

    static {
        ip3 ip3Var = ip3.f14998p;
        cn3 cn3Var = new cn3((byte) 4);
        ip3Var.getClass();
        f18408b = new oa1("HttpTimeout", ip3Var, cn3Var);
    }

    /* JADX INFO: renamed from: a */
    public static final SocketTimeoutException m6372a(xg1 xg1Var, Throwable th) {
        Object obj;
        xg1Var.getClass();
        StringBuilder sb = new StringBuilder("Socket timeout has expired [url=");
        sb.append((vd9) xg1Var.f40263j);
        sb.append(", socket_timeout=");
        hp3 hp3Var = (hp3) xg1Var.m12132k();
        if (hp3Var == null || (obj = hp3Var.f13158c) == null) {
            obj = "unknown";
        }
        sb.append(obj);
        sb.append("] ms");
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(sb.toString());
        socketTimeoutException.initCause(th);
        return socketTimeoutException;
    }
}
