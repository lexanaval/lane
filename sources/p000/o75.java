package p000;

import android.app.Notification;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Pair;
import com.skiy.lane.player.NativeLaneMediaSessionService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o75 extends Service implements mn4 {

    /* JADX INFO: renamed from: q */
    public static final /* synthetic */ int f24917q = 0;

    /* JADX INFO: renamed from: l */
    public n75 f24921l;

    /* JADX INFO: renamed from: m */
    public g55 f24922m;

    /* JADX INFO: renamed from: n */
    public yz1 f24923n;

    /* JADX INFO: renamed from: p */
    public boolean f24925p;

    /* JADX INFO: renamed from: i */
    public final j05 f24918i = new j05(this);

    /* JADX INFO: renamed from: j */
    public final Object f24919j = new Object();

    /* JADX INFO: renamed from: k */
    public final Handler f24920k = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: o */
    public final n00 f24924o = new n00(0);

    /* JADX INFO: renamed from: c */
    public static o55 m7814c(Intent intent) {
        ComponentName component = intent.getComponent();
        String packageName = component != null ? component.getPackageName() : "androidx.media3.session.MediaSessionService";
        Bundle bundle = new Bundle();
        bundle.putString("androidx.media3.session.hint.controller_info_type", "android.intent.action.MEDIA_BUTTON");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            bundle.putBundle("androidx.media3.session.hint.intent_extras", extras);
        }
        Uri data = intent.getData();
        if (data != null) {
            b68 b68Var = n65.f23332E;
            List<String> pathSegments = data.getPathSegments();
            bundle.putString("androidx.media3.session.hint.session_id", (Objects.equals(data.getScheme(), "androidx") && Objects.equals(data.getAuthority(), "media3.session") && !pathSegments.isEmpty()) ? pathSegments.get(0) : "");
        }
        return new o55(new i75(-1, packageName, -1), 1011001300, 10, false, null, bundle);
    }

    /* JADX INFO: renamed from: a */
    public final void m7815a(q55 q55Var) {
        q55 q55Var2;
        du4.m2557q(q55Var, "session must not be null");
        boolean z = true;
        du4.m2554n("session is already released", !q55Var.f28379a.m7434l());
        synchronized (this.f24919j) {
            q55Var2 = (q55) this.f24924o.get(q55Var.f28379a.f23346i);
            if (q55Var2 != null && q55Var2 != q55Var) {
                z = false;
            }
            du4.m2554n("Session ID should be unique", z);
            this.f24924o.put(q55Var.f28379a.f23346i, q55Var);
        }
        if (q55Var2 == null) {
            fh9.m3531f(this.f24920k, new m75(this, q55Var, (byte) 0));
        }
    }

    /* JADX INFO: renamed from: d */
    public final g55 m7816d() {
        g55 g55Var = this.f24922m;
        if (g55Var == null) {
            du4.m2557q(getBaseContext(), "Accessing service context before onCreate()");
            h12 h12Var = new h12(getApplicationContext());
            du4.m2560t(!h12Var.f12037j);
            i12 i12Var = new i12(h12Var);
            h12Var.f12037j = true;
            yz1 yz1Var = this.f24923n;
            if (yz1Var == null) {
                yz1Var = new yz1(this);
                this.f24923n = yz1Var;
            }
            g55Var = new g55(this, i12Var, yz1Var);
            this.f24922m = g55Var;
        }
        return g55Var;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m7817e() {
        ArrayList arrayList;
        synchronized (this.f24919j) {
            arrayList = new ArrayList(this.f24924o.values());
        }
        return arrayList;
    }

    @Override // p000.mn4
    /* JADX INFO: renamed from: g */
    public final qn4 mo1185g() {
        return (qn4) this.f24918i.f15462j;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7818h(q55 q55Var) {
        boolean zContainsKey;
        synchronized (this.f24919j) {
            zContainsKey = this.f24924o.containsKey(q55Var.f28379a.f23346i);
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: i */
    public final IBinder m7819i(Intent intent) {
        intent.getClass();
        j05 j05Var = this.f24918i;
        j05Var.getClass();
        j05Var.m5418y(dn4.ON_START);
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final void m7820j() {
        j05 j05Var = this.f24918i;
        j05Var.getClass();
        j05Var.m5418y(dn4.ON_CREATE);
        super.onCreate();
    }

    /* JADX INFO: renamed from: k */
    public final void m7821k() {
        j05 j05Var = this.f24918i;
        j05Var.getClass();
        j05Var.m5418y(dn4.ON_STOP);
        j05Var.m5418y(dn4.ON_DESTROY);
        super.onDestroy();
    }

    /* JADX INFO: renamed from: l */
    public final C0372k m7822l(q55 q55Var, boolean z) {
        a55 a55Var = new a55(m7816d(), q55Var, m7816d().m3936d(z));
        c61 c61Var = new c61();
        c61Var.f3754c = new zn7();
        e61 e61Var = new e61(c61Var);
        c61Var.f3753b = e61Var;
        c61Var.f3752a = a55.class;
        try {
            c61Var.f3752a = a55Var.m126a(c61Var);
        } catch (Exception e) {
            e61Var.f7185j.m10001k(e);
        }
        RunnableC0043b2 runnableC0043b2M830o = RunnableC0043b2.m830o(e61Var, new qt1((byte) 8), r00.m9062N(this));
        l75 l75Var = new l75(this, (byte) 0);
        Executor executorM9062N = r00.m9062N(this);
        int i = AbstractRunnableC0409l.f18873s;
        C0372k c0372k = new C0372k(runnableC0043b2M830o, Throwable.class, l75Var);
        runnableC0043b2M830o.mo2098a(c0372k, qr4.m8887C(executorM9062N, c0372k));
        return c0372k;
    }

    /* JADX INFO: renamed from: m */
    public final void m7823m(q55 q55Var) {
        du4.m2557q(q55Var, "session must not be null");
        synchronized (this.f24919j) {
            du4.m2554n("session not found", this.f24924o.containsKey(q55Var.f28379a.f23346i));
            this.f24924o.remove(q55Var.f28379a.f23346i);
        }
        fh9.m3531f(this.f24920k, new m75(this, q55Var, (byte) 1));
    }

    /* JADX INFO: renamed from: n */
    public final void m7824n() {
        try {
            try {
                Pair pairM3933a = m7816d().m3933a(this);
                fh9.m3532g(this, ((Integer) pairM3933a.first).intValue(), (Notification) pairM3933a.second);
                m7816d().m3934b();
                stopForeground(1);
            } catch (IllegalStateException e) {
                if (Build.VERSION.SDK_INT < 31 || !AbstractC0837wj.m11567y(e)) {
                    throw e;
                }
                this.f24920k.post(new RunnableC0001a0(this, (byte) 16));
            }
            stopSelf();
        } catch (Throwable th) {
            stopSelf();
            throw th;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        p75 p75Var;
        String str = fh9.f9454a;
        m7819i(intent);
        String action = intent.getAction();
        if (action == null) {
            return null;
        }
        if (action.equals("androidx.media3.session.MediaSessionService")) {
            n75 n75Var = this.f24921l;
            n75Var.getClass();
            return n75Var;
        }
        if (!action.equals("android.media.browse.MediaBrowserService")) {
            return null;
        }
        Bundle bundle = Bundle.EMPTY;
        q55 q55Var = ((NativeLaneMediaSessionService) this).f4883x;
        if (q55Var == null) {
            return null;
        }
        m7815a(q55Var);
        n65 n65Var = q55Var.f28379a;
        synchronized (n65Var.f23338a) {
            p75Var = n65Var.f23361x;
            if (p75Var == null) {
                c65 c65Var = ((w55) n65Var.f23345h.f12316o.f5580j).f38237c;
                p75 p75Var2 = new p75(n65Var);
                p75Var2.m8319a(c65Var);
                n65Var.f23361x = p75Var2;
                p75Var = p75Var2;
            }
        }
        return p75Var.onBind(new Intent("android.media.browse.MediaBrowserService"));
    }

    @Override // android.app.Service
    public void onCreate() {
        m7820j();
        this.f24921l = new n75(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        m7821k();
        g55 g55Var = this.f24922m;
        if (g55Var != null) {
            g55Var.m3934b();
        }
        n75 n75Var = this.f24921l;
        if (n75Var != null) {
            n75Var.f23386d.clear();
            n75Var.f23387e.removeCallbacksAndMessages(null);
            Set set = n75Var.f23388f;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                s05.m9514m((xp3) it.next());
            }
            set.clear();
            this.f24921l = null;
        }
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        j05 j05Var = this.f24918i;
        j05Var.getClass();
        j05Var.m5418y(dn4.ON_START);
        super.onStart(intent, i);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x0095  */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:70:0x0103  */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        q55 q55Var;
        q55 q55Var2;
        Bundle extras;
        Object obj;
        String str;
        Object obj2;
        Bundle bundle;
        Bundle bundle2;
        g55 g55VarM7816d;
        l25 l25VarM3935c;
        boolean zEquals;
        super.onStartCommand(intent, i, i2);
        if (intent != null) {
            if (this.f24923n == null) {
                this.f24923n = new yz1(this);
            }
            Uri data = intent.getData();
            if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || "androidx.media3.session.CUSTOM_NOTIFICATION_ACTION".equals(intent.getAction())) {
                if (data == null) {
                    q55Var = null;
                    break;
                }
                synchronized (this.f24919j) {
                    Iterator it = ((m00) this.f24924o.values()).iterator();
                    while (true) {
                        j00 j00Var = (j00) it;
                        if (!j00Var.hasNext()) {
                            q55Var = null;
                            break;
                        }
                        q55Var = (q55) j00Var.next();
                        if (Objects.equals(q55Var.f28379a.f23339b, data)) {
                            break;
                        }
                    }
                }
                if (q55Var == null) {
                    m7814c(intent);
                    q55Var = ((NativeLaneMediaSessionService) this).f4883x;
                    if (q55Var != null) {
                        m7815a(q55Var);
                        q55Var2 = q55Var;
                        if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
                            n65 n65Var = q55Var2.f28379a;
                            n65Var.f23349l.post(new RunnableC0172ek(n65Var, intent, (byte) 25));
                        } else {
                            extras = intent.getExtras();
                            if (extras != null) {
                                obj = extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION");
                            } else {
                                obj = null;
                            }
                            if (obj instanceof String) {
                                str = (String) obj;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                Bundle extras2 = intent.getExtras();
                                obj2 = extras2 != null ? extras2.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS") : null;
                                if (obj2 instanceof Bundle) {
                                    bundle = (Bundle) obj2;
                                } else {
                                    bundle = Bundle.EMPTY;
                                }
                                bundle2 = bundle;
                                g55VarM7816d = m7816d();
                                l25VarM3935c = g55VarM7816d.m3935c(q55Var2);
                                if (l25VarM3935c != null) {
                                    fh9.m3531f(q55Var2.f28379a.f23349l, new z45(g55VarM7816d, q55Var2, str, bundle2, l25VarM3935c));
                                }
                            } else if (!this.f24925p) {
                                m7824n();
                                return 1;
                            }
                        }
                        if (!this.f24925p && intent.hasExtra("androidx.media3.session.intent.uid")) {
                            zEquals = Objects.equals(m7816d().f10528g, intent.getStringExtra("androidx.media3.session.intent.uid"));
                            this.f24925p = zEquals;
                            if (!zEquals) {
                                C0863x8.m11952a0("MSessionService", "Terminating service that was started by a stale start intent");
                                m7824n();
                            }
                        }
                    } else if (!this.f24925p) {
                        m7824n();
                        return 1;
                    }
                } else {
                    q55Var2 = q55Var;
                    if ("android.intent.action.MEDIA_BUTTON".equals(intent.getAction())) {
                        n65 n65Var2 = q55Var2.f28379a;
                        n65Var2.f23349l.post(new RunnableC0172ek(n65Var2, intent, (byte) 25));
                    } else {
                        extras = intent.getExtras();
                        if (extras != null) {
                            obj = extras.get("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            Bundle extras3 = intent.getExtras();
                            if (extras3 != null) {
                            }
                            if (obj2 instanceof Bundle) {
                                bundle = (Bundle) obj2;
                            } else {
                                bundle = Bundle.EMPTY;
                            }
                            bundle2 = bundle;
                            g55VarM7816d = m7816d();
                            l25VarM3935c = g55VarM7816d.m3935c(q55Var2);
                            if (l25VarM3935c != null) {
                                fh9.m3531f(q55Var2.f28379a.f23349l, new z45(g55VarM7816d, q55Var2, str, bundle2, l25VarM3935c));
                            }
                        } else if (!this.f24925p) {
                            m7824n();
                            return 1;
                        }
                    }
                    if (!this.f24925p) {
                        zEquals = Objects.equals(m7816d().f10528g, intent.getStringExtra("androidx.media3.session.intent.uid"));
                        this.f24925p = zEquals;
                        if (!zEquals) {
                            C0863x8.m11952a0("MSessionService", "Terminating service that was started by a stale start intent");
                            m7824n();
                        }
                    }
                }
            } else if (!this.f24925p) {
                zEquals = Objects.equals(m7816d().f10528g, intent.getStringExtra("androidx.media3.session.intent.uid"));
                this.f24925p = zEquals;
                if (!zEquals) {
                    C0863x8.m11952a0("MSessionService", "Terminating service that was started by a stale start intent");
                    m7824n();
                }
            }
        }
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        if (m7816d().f10533l) {
            ArrayList arrayListM7817e = m7817e();
            for (int i = 0; i < arrayListM7817e.size(); i++) {
                n65 n65Var = ((q55) arrayListM7817e.get(i)).f28379a;
                n65Var.m7445x();
                if (((bc6) n65Var.f23357t.f17149j).mo1064e0()) {
                    return;
                }
            }
        }
        m7816d().m3934b();
        ArrayList arrayListM7817e2 = m7817e();
        for (int i2 = 0; i2 < arrayListM7817e2.size(); i2++) {
            n65 n65Var2 = ((q55) arrayListM7817e2.get(i2)).f28379a;
            n65Var2.m7445x();
            ((bc6) n65Var2.f23357t.f17149j).mo1044Q(false);
        }
        stopSelf();
    }
}
