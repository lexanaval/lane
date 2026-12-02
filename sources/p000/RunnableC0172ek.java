package p000;

import android.app.job.JobParameters;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Process;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.StrictMode;
import android.util.LongSparseArray;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.skiy.lane.player.NativeLaneMediaSessionService;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: ek */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0172ek implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7853i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f7854j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f7855k;

    public /* synthetic */ RunnableC0172ek(n65 n65Var, o55 o55Var, Runnable runnable) {
        this.f7853i = (byte) 22;
        this.f7854j = n65Var;
        this.f7855k = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b85 b85Var;
        b68 b68Var;
        switch (this.f7853i) {
            case 0:
                AbstractC0209fk.m3559b((ViewOnAttachStateChangeListenerC0283hk) this.f7854j, (LongSparseArray) this.f7855k);
                return;
            case 1:
                xj7 xj7Var = (xj7) this.f7854j;
                WebView webView = (WebView) this.f7855k;
                if (xj7Var.f40405i) {
                    return;
                }
                xj7Var.f40405i = true;
                webView.setWebViewClient(new WebViewClient());
                webView.setWebChromeClient(null);
                webView.destroy();
                return;
            case 2:
                kg1 kg1Var = (kg1) this.f7854j;
                kg1Var.f16181i.m8800a(new dr0((ur5) this.f7855k, kg1Var, (byte) 1));
                return;
            case 3:
                xu5 xu5Var = (xu5) this.f7854j;
                gb7 gb7Var = (gb7) this.f7855k;
                if (xu5Var.f40915b != xu5.f40913d) {
                    fr2.m3619r("provide() can be called only once.");
                    return;
                }
                synchronized (xu5Var) {
                    b85Var = xu5Var.f40914a;
                    xu5Var.f40914a = null;
                    xu5Var.f40915b = gb7Var;
                    break;
                }
                b85Var.getClass();
                return;
            case 4:
                ej4 ej4Var = (ej4) this.f7854j;
                gb7 gb7Var2 = (gb7) this.f7855k;
                synchronized (ej4Var) {
                    if (ej4Var.f7837b == null) {
                        ej4Var.f7836a.add(gb7Var2);
                    } else {
                        ej4Var.f7837b.add(gb7Var2.get());
                    }
                }
                return;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((oa1) this.f7854j).m7921t((hk1) this.f7855k);
                return;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((qr1) this.f7854j).m8876c().onResult((ha3) this.f7855k);
                return;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((qr1) this.f7854j).m8876c().mo6981a(((ck7) this.f7855k).f4584i);
                return;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((qr1) this.f7854j).m8876c().mo6981a((ea3) this.f7855k);
                return;
            case 9:
                ((lr1) this.f7854j).mo6981a(this.f7855k);
                return;
            case 10:
                ((vr1) this.f7854j).m11098c().mo6981a(((ck7) this.f7855k).f4584i);
                return;
            case 11:
                ((vr1) this.f7854j).m11098c().onResult((ha3) this.f7855k);
                return;
            case 12:
                ((vr1) this.f7854j).m11098c().mo6981a((ia3) this.f7855k);
                return;
            case 13:
                ((vr1) this.f7854j).m11098c().mo6981a((ea3) this.f7855k);
                return;
            case 14:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$3$0$0((lr1) this.f7854j, (ck7) this.f7855k);
                return;
            case 15:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$2$0$0$0((lr1) this.f7854j, (Exception) this.f7855k);
                return;
            case 16:
                mu1 mu1Var = (mu1) this.f7854j;
                Runnable runnable = (Runnable) this.f7855k;
                Process.setThreadPriority(mu1Var.f22779c);
                StrictMode.ThreadPolicy threadPolicy = mu1Var.f22780d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 17:
                Callable callable = (Callable) this.f7854j;
                t32 t32Var = (t32) ((vk1) this.f7855k).f37208i;
                try {
                    t32Var.m10000j(callable.call());
                    return;
                } catch (Exception e) {
                    t32Var.m10001k(e);
                    return;
                }
            case 18:
                ((t61) this.f7854j).m10079F((ge3) this.f7855k);
                return;
            case 19:
                tq3 tq3Var = (tq3) this.f7854j;
                vq8 vq8Var = (vq8) this.f7855k;
                try {
                    vq8Var.m11094b(tq3Var.m10359f());
                    return;
                } catch (Exception e2) {
                    vq8Var.m11093a(e2);
                    return;
                }
            case 20:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.f7854j;
                JobParameters jobParameters = (JobParameters) this.f7855k;
                int i = JobInfoSchedulerService.f4711i;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 21:
                r35 r35Var = (r35) this.f7854j;
                z35 z35Var = (z35) this.f7855k;
                if (r35Var.f29906o) {
                    return;
                }
                z35Var.mo2860a(r35Var);
                return;
            case 22:
                n65 n65Var = (n65) this.f7854j;
                Runnable runnable2 = (Runnable) this.f7855k;
                n65Var.getClass();
                runnable2.run();
                return;
            case 23:
                n65 n65Var2 = (n65) this.f7854j;
                kh6 kh6Var = (kh6) this.f7855k;
                h75 h75Var = n65Var2.f23345h;
                n65Var2.f23357t = kh6Var;
                l65 l65Var = new l65(n65Var2, kh6Var);
                kh6Var.mo1084p(l65Var);
                n65Var2.f23359v = l65Var;
                try {
                    h75Var.f12312k.m2517r(0, kh6Var);
                    break;
                } catch (RemoteException e3) {
                    C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e3);
                }
                ((w55) h75Var.f12316o.f5580j).f38235a.setActive(true);
                n65Var2.f23356s = new de6(kh6Var.mo1042P(), 0, kh6Var.m6311b1(), kh6Var.m6310a1(), kh6Var.m6310a1(), 0, kh6Var.mo1013A0(), kh6Var.mo1099w0(), kh6Var.mo1023F0(), kh6Var.mo1090s(), kh6Var.m6313d1(), 0, kh6Var.mo1079m0(18) ? kh6Var.mo1062d0() : w45.f38114M, kh6Var.mo1079m0(22) ? kh6Var.mo1096v() : 1.0f, 1.0f, kh6Var.mo1079m0(21) ? kh6Var.mo1100x() : k90.f17433i, 0, kh6Var.mo1079m0(28) ? kh6Var.mo1066f0() : rt1.f31113d, kh6Var.mo1104z(), kh6Var.mo1079m0(23) ? kh6Var.mo1057b() : 0, kh6Var.m6315f1(), kh6Var.mo1071i(), 1, kh6Var.mo1095u0(), kh6Var.mo1056a0(), kh6Var.mo1064e0(), kh6Var.mo1049T(), kh6Var.m6314e1(), kh6Var.mo1045Q0(), kh6Var.mo1048S(), kh6Var.mo1082o(), kh6Var.mo1079m0(30) ? kh6Var.mo1060c0() : b79.f2227b, kh6Var.mo1025G0());
                n65Var2.m7430h(kh6Var.mo1067g());
                return;
            case 24:
                cs3 cs3Var = (cs3) this.f7854j;
                ResultReceiver resultReceiver = (ResultReceiver) this.f7855k;
                try {
                    b68Var = (b68) cs3Var.f5037i;
                    du4.m2557q(b68Var, "SessionResult must not be null");
                    break;
                } catch (InterruptedException e4) {
                    e = e4;
                    C0863x8.m11954b0("MediaSessionLegacyStub", "Custom command failed", e);
                    b68Var = new b68(-1);
                } catch (CancellationException e5) {
                    C0863x8.m11954b0("MediaSessionLegacyStub", "Custom command cancelled", e5);
                    b68Var = new b68(1);
                } catch (ExecutionException e6) {
                    e = e6;
                    C0863x8.m11954b0("MediaSessionLegacyStub", "Custom command failed", e);
                    b68Var = new b68(-1);
                }
                resultReceiver.send(b68Var.f2182a, b68Var.f2183b);
                return;
            case 25:
                n65 n65Var3 = (n65) this.f7854j;
                Intent intent = (Intent) this.f7855k;
                o55 o55VarM7429g = n65Var3.m7429g();
                if (o55VarM7429g == null) {
                    o55VarM7429g = o75.m7814c(intent);
                }
                if (n65Var3.m7438q(o55VarM7429g, intent)) {
                    return;
                }
                C0863x8.m11978y("MSessionService", "Ignored unrecognized media button intent.");
                return;
            case 26:
                NativeLaneMediaSessionService nativeLaneMediaSessionService = (NativeLaneMediaSessionService) this.f7854j;
                wh5 wh5Var = (wh5) this.f7855k;
                if (NativeLaneMediaSessionService.f4875B.get() == nativeLaneMediaSessionService && nativeLaneMediaSessionService.m1984o() == wh5Var) {
                    nativeLaneMediaSessionService.m1985p();
                    return;
                }
                return;
            case 27:
                ((f28) this.f7854j).m3294j((is5) this.f7855k, dc9.f5870a);
                return;
            case 28:
                ((C0888xx) this.f7854j).m12337k((Typeface) this.f7855k);
                return;
            default:
                ((lr1) this.f7854j).onResult((ha3) this.f7855k);
                return;
        }
    }

    public /* synthetic */ RunnableC0172ek(Object obj, Object obj2, byte b) {
        this.f7853i = b;
        this.f7854j = obj;
        this.f7855k = obj2;
    }
}
