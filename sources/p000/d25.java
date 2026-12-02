package p000;

import android.os.Build;
import android.os.Bundle;
import android.os.Messenger;
import android.service.media.MediaBrowserService;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d25 extends MediaBrowserService {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ dc1 f5384i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ dc1 f5385j;

    public d25(dc1 dc1Var, p75 p75Var) {
        this.f5385j = dc1Var;
        this.f5384i = dc1Var;
        attachBaseContext(p75Var);
    }

    @Override // android.service.media.MediaBrowserService
    public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
        int pid;
        Bundle bundle2;
        rg2 rg2Var;
        rg2 rg2Var2;
        Bundle bundleM3526a = fh9.m3526a(bundle);
        dc1 dc1Var = this.f5384i;
        Bundle bundle3 = bundleM3526a == null ? null : new Bundle(bundleM3526a);
        if (Build.VERSION.SDK_INT >= 28) {
            d25 d25Var = (d25) dc1Var.f5823i;
            d25Var.getClass();
            pid = d25Var.getCurrentBrowserInfo().getPid();
        } else {
            pid = -1;
        }
        int i2 = pid;
        if (bundle3 == null || bundle3.getInt("extra_client_version", 0) == 0) {
            bundle2 = null;
        } else {
            bundle3.remove("extra_client_version");
            dc1Var.f5824j = new Messenger(((p75) dc1Var.f5825k).f26913o);
            Bundle bundle4 = new Bundle();
            bundle4.putInt("extra_service_version", 2);
            bundle4.putBinder("extra_messenger", ((Messenger) dc1Var.f5824j).getBinder());
            c65 c65Var = ((p75) dc1Var.f5825k).f26914p;
            if (c65Var != null) {
                cq3 cq3VarM1594a = c65Var.m1594a();
                bundle4.putBinder("extra_session_binder", cq3VarM1594a == null ? null : cq3VarM1594a.asBinder());
            } else {
                ((ArrayList) dc1Var.f5827m).add(bundle4);
            }
            bundle3.remove("extra_calling_pid");
            bundle2 = bundle4;
        }
        c25 c25Var = new c25((p75) dc1Var.f5825k, str, i2, i, null);
        p75 p75Var = (p75) dc1Var.f5825k;
        p75Var.f26912n = c25Var;
        dc1 dc1Var2 = p75Var.f26907i;
        dc1Var2.getClass();
        i75 i75VarMo2317n = dc1Var2.mo2317n();
        if (bundle3 == null) {
            bundle3 = Bundle.EMPTY;
        }
        boolean zM811t = p75Var.f26915q.m811t(i75VarMo2317n);
        int i3 = mj4.f22315a;
        bundle3.getInt("androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT", 0);
        o55 o55Var = new o55(i75VarMo2317n, 0, 0, zM811t, null, bundle3);
        AtomicReference atomicReference = new AtomicReference();
        yj1 yj1Var = new yj1();
        fh9.m3531f(p75Var.f26916r.f23349l, new z45(p75Var, o55Var, atomicReference, yj1Var, (byte) 4));
        try {
            synchronized (yj1Var) {
                while (!yj1Var.f41958i) {
                    yj1Var.wait();
                }
            }
            m55 m55Var = (m55) atomicReference.get();
            if (m55Var == null || !m55Var.f20913a) {
                rg2Var = null;
            } else {
                fh9.m3531f(p75Var.f26916r.f23349l, new z45(p75Var, i75VarMo2317n, o55Var, m55Var, (byte) 5));
                rg2Var = j15.f15524s;
            }
        } catch (InterruptedException e) {
            C0863x8.m11927B("MSSLegacyStub", "Couldn't get a result from onConnect", e);
        }
        p75 p75Var2 = (p75) dc1Var.f5825k;
        p75Var2.f26912n = null;
        if (rg2Var == null) {
            rg2Var2 = null;
        } else {
            if (((Messenger) dc1Var.f5824j) != null) {
                p75Var2.f26910l.add(c25Var);
            }
            Bundle bundle5 = (Bundle) rg2Var.f30433j;
            if (bundle2 == null) {
                bundle2 = bundle5;
            } else if (bundle5 != null) {
                bundle2.putAll(bundle5);
            }
            rg2Var2 = new rg2(bundle2, (byte) 13);
        }
        if (rg2Var2 != null) {
            return new MediaBrowserService.BrowserRoot("androidx.media3.session.MediaLibraryService", (Bundle) rg2Var2.f30433j);
        }
        return null;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result, Bundle bundle) {
        fh9.m3526a(bundle);
        p75 p75Var = (p75) this.f5385j.f5826l;
        c25 c25Var = p75Var.f26909k;
        jl9 jl9Var = new jl9(result, (byte) 15);
        p75Var.f26912n = c25Var;
        jl9Var.m5740k(null);
        p75Var.f26912n = null;
        p75Var.f26912n = null;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadItem(String str, MediaBrowserService.Result result) {
        jl9 jl9Var = new jl9(result, (byte) 15);
        p75 p75Var = (p75) this.f5384i.f5825k;
        p75Var.f26912n = p75Var.f26909k;
        jl9Var.m5740k(null);
        p75Var.f26912n = null;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result) {
        jl9 jl9Var = new jl9(result, (byte) 15);
        p75 p75Var = (p75) this.f5384i.f5825k;
        p75Var.f26912n = p75Var.f26909k;
        jl9Var.m5740k(null);
        p75Var.f26912n = null;
    }
}
