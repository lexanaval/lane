package p000;

import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class er5 {

    /* JADX INFO: renamed from: D */
    public static final List f8279D = wx9.m11724j(new bb7[]{bb7.f2429n, bb7.f2427l});

    /* JADX INFO: renamed from: E */
    public static final List f8280E = wx9.m11724j(new rk1[]{rk1.f30664e, rk1.f30665f});

    /* JADX INFO: renamed from: A */
    public final ct7 f8281A;

    /* JADX INFO: renamed from: B */
    public final zq8 f8282B;

    /* JADX INFO: renamed from: C */
    public final b0a f8283C;

    /* JADX INFO: renamed from: a */
    public final s58 f8284a;

    /* JADX INFO: renamed from: b */
    public final List f8285b;

    /* JADX INFO: renamed from: c */
    public final List f8286c;

    /* JADX INFO: renamed from: d */
    public final px7 f8287d;

    /* JADX INFO: renamed from: e */
    public final boolean f8288e;

    /* JADX INFO: renamed from: f */
    public final boolean f8289f;

    /* JADX INFO: renamed from: g */
    public final hf3 f8290g;

    /* JADX INFO: renamed from: h */
    public final boolean f8291h;

    /* JADX INFO: renamed from: i */
    public final boolean f8292i;

    /* JADX INFO: renamed from: j */
    public final hf3 f8293j;

    /* JADX INFO: renamed from: k */
    public final ko3 f8294k;

    /* JADX INFO: renamed from: l */
    public final ProxySelector f8295l;

    /* JADX INFO: renamed from: m */
    public final hf3 f8296m;

    /* JADX INFO: renamed from: n */
    public final SocketFactory f8297n;

    /* JADX INFO: renamed from: o */
    public final SSLSocketFactory f8298o;

    /* JADX INFO: renamed from: p */
    public final X509TrustManager f8299p;

    /* JADX INFO: renamed from: q */
    public final List f8300q;

    /* JADX INFO: renamed from: r */
    public final List f8301r;

    /* JADX INFO: renamed from: s */
    public final HostnameVerifier f8302s;

    /* JADX INFO: renamed from: t */
    public final p71 f8303t;

    /* JADX INFO: renamed from: u */
    public final e65 f8304u;

    /* JADX INFO: renamed from: v */
    public final int f8305v;

    /* JADX INFO: renamed from: w */
    public final int f8306w;

    /* JADX INFO: renamed from: x */
    public final int f8307x;

    /* JADX INFO: renamed from: y */
    public final char f8308y;

    /* JADX INFO: renamed from: z */
    public final short f8309z;

    /* JADX WARN: Type inference failed for: r1v8, types: [int, short] */
    public er5(dr5 dr5Var) throws NoSuchAlgorithmException, KeyStoreException {
        e65 e65VarMo3031c;
        this.f8284a = dr5Var.f6567a;
        this.f8285b = wx9.m11723i(dr5Var.f6569c);
        this.f8286c = wx9.m11723i(dr5Var.f6570d);
        this.f8287d = dr5Var.f6571e;
        this.f8288e = dr5Var.f6572f;
        this.f8289f = dr5Var.f6573g;
        this.f8290g = dr5Var.f6574h;
        this.f8291h = dr5Var.f6575i;
        this.f8292i = dr5Var.f6576j;
        this.f8293j = dr5Var.f6577k;
        this.f8294k = dr5Var.f6578l;
        ProxySelector proxySelector = dr5Var.f6579m;
        if (proxySelector == null && (proxySelector = ProxySelector.getDefault()) == null) {
            proxySelector = mo5.f22563a;
        }
        this.f8295l = proxySelector;
        this.f8296m = dr5Var.f6580n;
        this.f8297n = dr5Var.f6581o;
        List list = dr5Var.f6584r;
        this.f8300q = list;
        this.f8301r = dr5Var.f6585s;
        this.f8302s = dr5Var.f6586t;
        this.f8305v = dr5Var.f6589w;
        this.f8306w = dr5Var.f6590x;
        this.f8307x = dr5Var.f6591y;
        this.f8308y = dr5Var.f6592z;
        this.f8309z = dr5Var.f6564A;
        ct7 ct7Var = dr5Var.f6565B;
        this.f8281A = ct7Var == null ? new ct7((byte) 19) : ct7Var;
        zq8 zq8Var = dr5Var.f6566C;
        this.f8282B = zq8Var == null ? zq8.f43773l : zq8Var;
        b0a b0aVar = dr5Var.f6568b;
        if (b0aVar == null) {
            b0aVar = new b0a((byte) 6);
            dr5Var.f6568b = b0aVar;
        }
        this.f8283C = b0aVar;
        if (list != null && list.isEmpty()) {
            this.f8298o = null;
            this.f8304u = null;
            this.f8299p = null;
            this.f8303t = p71.f26894c;
            e65VarMo3031c = null;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.f8298o = null;
                this.f8304u = null;
                this.f8299p = null;
                this.f8303t = p71.f26894c;
                e65VarMo3031c = null;
                break;
            }
            if (((rk1) it.next()).f30666a) {
                SSLSocketFactory sSLSocketFactory = dr5Var.f6582p;
                if (sSLSocketFactory != null) {
                    this.f8298o = sSLSocketFactory;
                    e65VarMo3031c = dr5Var.f6588v;
                    e65VarMo3031c.getClass();
                    this.f8304u = e65VarMo3031c;
                    X509TrustManager x509TrustManager = dr5Var.f6583q;
                    x509TrustManager.getClass();
                    this.f8299p = x509TrustManager;
                    p71 p71Var = dr5Var.f6587u;
                    p71Var.getClass();
                    this.f8303t = z14.m12812k(p71Var.f26896b, e65VarMo3031c) ? p71Var : new p71(p71Var.f26895a, e65VarMo3031c);
                    break;
                }
                r36 r36Var = r36.f29918a;
                r36.f29918a.getClass();
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                trustManagers.getClass();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager2 = (X509TrustManager) trustManager;
                        this.f8299p = x509TrustManager2;
                        r36 r36Var2 = r36.f29918a;
                        r36Var2.getClass();
                        try {
                            SSLContext sSLContextMo3037k = r36Var2.mo3037k();
                            sSLContextMo3037k.init(null, new TrustManager[]{x509TrustManager2}, null);
                            SSLSocketFactory socketFactory = sSLContextMo3037k.getSocketFactory();
                            socketFactory.getClass();
                            this.f8298o = socketFactory;
                            e65VarMo3031c = r36.f29918a.mo3031c(x509TrustManager2);
                            this.f8304u = e65VarMo3031c;
                            p71 p71Var2 = dr5Var.f6587u;
                            p71Var2.getClass();
                            this.f8303t = z14.m12812k(p71Var2.f26896b, e65VarMo3031c) ? p71Var2 : new p71(p71Var2.f26895a, e65VarMo3031c);
                            break;
                        } catch (GeneralSecurityException e) {
                            throw new AssertionError("No System TLS: " + e, e);
                        }
                    }
                }
                String string = Arrays.toString(trustManagers);
                string.getClass();
                b85.m935d("Unexpected default trust managers: ".concat(string));
                throw null;
            }
        }
        X509TrustManager x509TrustManager3 = this.f8299p;
        SSLSocketFactory sSLSocketFactory2 = this.f8298o;
        List list2 = this.f8286c;
        List list3 = this.f8285b;
        list3.getClass();
        if (list3.contains(null)) {
            b85.m938g(list3, "Null interceptor: ");
            throw null;
        }
        list2.getClass();
        if (list2.contains(null)) {
            b85.m938g(list2, "Null network interceptor: ");
            throw null;
        }
        List list4 = this.f8300q;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((rk1) it2.next()).f30666a) {
                    if (sSLSocketFactory2 == null) {
                        fr2.m3619r("sslSocketFactory == null");
                        throw null;
                    }
                    if (e65VarMo3031c == null) {
                        fr2.m3619r("certificateChainCleaner == null");
                        throw null;
                    }
                    if (x509TrustManager3 == null) {
                        fr2.m3619r("x509TrustManager == null");
                        throw null;
                    }
                    return;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            fr2.m3619r("Check failed.");
            throw null;
        }
        if (e65VarMo3031c != null) {
            fr2.m3619r("Check failed.");
            throw null;
        }
        if (x509TrustManager3 != null) {
            fr2.m3619r("Check failed.");
            throw null;
        }
        if (z14.m12812k(this.f8303t, p71.f26894c)) {
            return;
        }
        fr2.m3619r("Check failed.");
        throw null;
    }
}
