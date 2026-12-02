package p000;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dr5 {

    /* JADX INFO: renamed from: A */
    public short f6564A;

    /* JADX INFO: renamed from: B */
    public ct7 f6565B;

    /* JADX INFO: renamed from: C */
    public zq8 f6566C;

    /* JADX INFO: renamed from: b */
    public b0a f6568b;

    /* JADX INFO: renamed from: e */
    public px7 f6571e;

    /* JADX INFO: renamed from: f */
    public boolean f6572f;

    /* JADX INFO: renamed from: g */
    public boolean f6573g;

    /* JADX INFO: renamed from: h */
    public hf3 f6574h;

    /* JADX INFO: renamed from: i */
    public boolean f6575i;

    /* JADX INFO: renamed from: j */
    public boolean f6576j;

    /* JADX INFO: renamed from: k */
    public hf3 f6577k;

    /* JADX INFO: renamed from: l */
    public ko3 f6578l;

    /* JADX INFO: renamed from: m */
    public ProxySelector f6579m;

    /* JADX INFO: renamed from: n */
    public hf3 f6580n;

    /* JADX INFO: renamed from: o */
    public SocketFactory f6581o;

    /* JADX INFO: renamed from: p */
    public SSLSocketFactory f6582p;

    /* JADX INFO: renamed from: q */
    public X509TrustManager f6583q;

    /* JADX INFO: renamed from: r */
    public List f6584r;

    /* JADX INFO: renamed from: s */
    public List f6585s;

    /* JADX INFO: renamed from: t */
    public HostnameVerifier f6586t;

    /* JADX INFO: renamed from: u */
    public p71 f6587u;

    /* JADX INFO: renamed from: v */
    public e65 f6588v;

    /* JADX INFO: renamed from: w */
    public int f6589w;

    /* JADX INFO: renamed from: x */
    public int f6590x;

    /* JADX INFO: renamed from: y */
    public int f6591y;

    /* JADX INFO: renamed from: z */
    public char f6592z;

    /* JADX INFO: renamed from: a */
    public s58 f6567a = new s58((byte) 10);

    /* JADX INFO: renamed from: c */
    public final ArrayList f6569c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f6570d = new ArrayList();

    public dr5() {
        TimeZone timeZone = wx9.f39436a;
        this.f6571e = new px7((byte) 24);
        this.f6572f = true;
        this.f6573g = true;
        hf3 hf3Var = hf3.f12685k;
        this.f6574h = hf3Var;
        this.f6575i = true;
        this.f6576j = true;
        this.f6577k = hf3.f12689o;
        this.f6578l = ko3.f18361q;
        this.f6580n = hf3Var;
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.f6581o = socketFactory;
        this.f6584r = er5.f8280E;
        this.f6585s = er5.f8279D;
        this.f6586t = br5.f3177a;
        this.f6587u = p71.f26894c;
        this.f6589w = 10000;
        this.f6590x = 10000;
        this.f6591y = 10000;
        this.f6592z = (char) 60000;
        this.f6564A = (short) 1024;
    }
}
