package p000;

import android.graphics.Bitmap;
import java.net.URI;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: vo */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0805vo extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public /* synthetic */ String f37340m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ long f37341n;

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj2).longValue();
        C0805vo c0805vo = new C0805vo(3, (nn1) obj3);
        c0805vo.f37340m = (String) obj;
        c0805vo.f37341n = jLongValue;
        return c0805vo.mo7w(dc9.f5870a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b5 A[Catch: all -> 0x00c0, ExcHandler: InterruptedException -> 0x00b5, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00c0, InterruptedException -> 0x00b5, InterruptedException -> 0x00b5, Exception -> 0x00bc, blocks: (B:32:0x00a9, B:35:0x00b5), top: B:43:0x00a9 }] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String lowerCase;
        String str = this.f37340m;
        long j = this.f37341n;
        yy4.m12769w(obj);
        C0545oo c0545oo = C0545oo.f25971p;
        C0582po c0582po = new C0582po();
        c0582po.f27564a = c0545oo;
        str.getClass();
        if (j > 0 && str.length() <= 2048) {
            try {
                URI uri = new URI(str);
                if (z14.m12812k(uri.getScheme(), "https")) {
                    Set set = AbstractC0657ro.f30844a;
                    String host = uri.getHost();
                    if (host != null) {
                        lowerCase = host.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    } else {
                        lowerCase = null;
                    }
                    if (xb1.m12051b0(set, lowerCase) && r00.m9108q0(new Integer[]{-1, 443}).contains(Integer.valueOf(uri.getPort())) && uri.getRawUserInfo() == null && uri.getRawQuery() == null && uri.getRawFragment() == null) {
                        String rawPath = uri.getRawPath();
                        if (rawPath == null) {
                            rawPath = "";
                        }
                        if (nl8.m7630C0(rawPath, '/')) {
                            Future futureSubmit = AbstractC0657ro.f30845b.submit(new CallableC0508no(c0582po, uri.toURL(), (byte) 0));
                            if (j > 1500) {
                                j = 1500;
                            }
                            try {
                                return (Bitmap) futureSubmit.get(j, TimeUnit.MILLISECONDS);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                return null;
                            } catch (Exception unused2) {
                                return null;
                            } finally {
                                futureSubmit.cancel(true);
                            }
                        }
                    }
                }
            } catch (RuntimeException | Exception unused3) {
            }
        }
        return null;
    }
}
