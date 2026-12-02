package p000;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class n65 {

    /* JADX INFO: renamed from: E */
    public static final b68 f23332E = new b68(1);

    /* JADX INFO: renamed from: F */
    public static final do8 f23333F = xo4.m12287v(new x35((byte) 4));

    /* JADX INFO: renamed from: A */
    public boolean f23334A;

    /* JADX INFO: renamed from: B */
    public final fl7 f23335B;

    /* JADX INFO: renamed from: C */
    public final fl7 f23336C;

    /* JADX INFO: renamed from: D */
    public final Bundle f23337D;

    /* JADX INFO: renamed from: a */
    public final Object f23338a = new Object();

    /* JADX INFO: renamed from: b */
    public final Uri f23339b;

    /* JADX INFO: renamed from: c */
    public final k65 f23340c;

    /* JADX INFO: renamed from: d */
    public final j65 f23341d;

    /* JADX INFO: renamed from: e */
    public final l55 f23342e;

    /* JADX INFO: renamed from: f */
    public final Context f23343f;

    /* JADX INFO: renamed from: g */
    public final q85 f23344g;

    /* JADX INFO: renamed from: h */
    public final h75 f23345h;

    /* JADX INFO: renamed from: i */
    public final String f23346i;

    /* JADX INFO: renamed from: j */
    public final c68 f23347j;

    /* JADX INFO: renamed from: k */
    public final q55 f23348k;

    /* JADX INFO: renamed from: l */
    public final Handler f23349l;

    /* JADX INFO: renamed from: m */
    public final tx0 f23350m;

    /* JADX INFO: renamed from: n */
    public final h65 f23351n;

    /* JADX INFO: renamed from: o */
    public final Handler f23352o;

    /* JADX INFO: renamed from: p */
    public final boolean f23353p;

    /* JADX INFO: renamed from: q */
    public final boolean f23354q;

    /* JADX INFO: renamed from: r */
    public final fl7 f23355r;

    /* JADX INFO: renamed from: s */
    public de6 f23356s;

    /* JADX INFO: renamed from: t */
    public kh6 f23357t;

    /* JADX INFO: renamed from: u */
    public final PendingIntent f23358u;

    /* JADX INFO: renamed from: v */
    public l65 f23359v;

    /* JADX INFO: renamed from: w */
    public yz1 f23360w;

    /* JADX INFO: renamed from: x */
    public p75 f23361x;

    /* JADX INFO: renamed from: y */
    public boolean f23362y;

    /* JADX INFO: renamed from: z */
    public final short f23363z;

    public n65(q55 q55Var, Context context, qn1 qn1Var, PendingIntent pendingIntent, fl7 fl7Var, fl7 fl7Var2, fl7 fl7Var3, l55 l55Var, Bundle bundle, Bundle bundle2, tx0 tx0Var) {
        C0863x8.m11939N("MediaSessionImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + fh9.f9454a + "]");
        this.f23348k = q55Var;
        this.f23343f = context;
        this.f23346i = "";
        this.f23358u = pendingIntent;
        this.f23335B = fl7Var;
        this.f23336C = fl7Var2;
        this.f23355r = fl7Var3;
        this.f23342e = l55Var;
        this.f23337D = bundle2;
        this.f23350m = tx0Var;
        this.f23353p = true;
        this.f23354q = true;
        q85 q85Var = new q85(this);
        this.f23344g = q85Var;
        this.f23352o = new Handler(Looper.getMainLooper());
        Looper looperMo1015B0 = ((bc6) qn1Var.f17149j).mo1015B0();
        Handler handler = new Handler(looperMo1015B0);
        this.f23349l = handler;
        this.f23356s = de6.f5950H;
        this.f23340c = new k65(this, looperMo1015B0);
        this.f23341d = new j65(this, looperMo1015B0);
        Uri uriM7422b = m7422b("");
        this.f23339b = uriM7422b;
        h75 h75Var = new h75(this, uriM7422b, handler, bundle, pendingIntent, fl7Var, fl7Var2, m55.f20909g, m55.f20911i, bundle2);
        this.f23345h = h75Var;
        this.f23347j = new c68(Process.myUid(), 1011001300, 10, context.getPackageName(), q85Var, bundle, ((w55) h75Var.f12316o.f5580j).f38237c.f3763j, null);
        kh6 kh6Var = new kh6(qn1Var);
        this.f23357t = kh6Var;
        fh9.m3531f(handler, new RunnableC0172ek(this, kh6Var, (byte) 23));
        this.f23363z = (short) 3000;
        this.f23351n = new h65(this, (byte) 1);
        fh9.m3531f(handler, new h65(this, (byte) 2));
    }

    /* JADX INFO: renamed from: b */
    public static Uri m7422b(String str) {
        Uri.Builder builderAuthority = new Uri.Builder().scheme("androidx").authority("media3.session");
        if (str == null) {
            str = "";
        }
        return builderAuthority.appendPath(str).build();
    }

    /* JADX INFO: renamed from: f */
    public static int m7423f(Context context) {
        int iIntValue = ((Integer) f23333F.get()).intValue();
        return Build.VERSION.SDK_INT < 27 ? Math.max(iIntValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics())) : iIntValue;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m7424m(o55 o55Var) {
        return o55Var != null && Objects.equals(o55Var.f24849a.f13995a.f17393a, "com.android.systemui");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0076  */
    /* JADX INFO: renamed from: a */
    public final boolean m7425a(KeyEvent keyEvent, boolean z, boolean z2) {
        ek1 ek1Var;
        n65 n65Var;
        o55 o55VarM7429g = this.f23348k.f28379a.m7429g();
        if (o55VarM7429g == null) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 85 || keyCode == 79) && z) {
            keyCode = 87;
        }
        if (keyCode == 79) {
            m7445x();
            if (!this.f23357t.mo1071i()) {
                ek1Var = new ek1(this, o55VarM7429g, (byte) 5);
            } else {
                ek1Var = new ek1(this, o55VarM7429g, (byte) 6);
            }
        } else if (keyCode == 126) {
            ek1Var = new ek1(this, o55VarM7429g, (byte) 7);
        } else if (keyCode == 127) {
            ek1Var = new ek1(this, o55VarM7429g, (byte) 8);
        } else if (keyCode == 272) {
            ek1Var = new ek1(this, o55VarM7429g, (byte) 9);
        } else if (keyCode != 273) {
            switch (keyCode) {
                case 85:
                    m7445x();
                    if (!this.f23357t.mo1071i()) {
                        ek1Var = new ek1(this, o55VarM7429g, (byte) 6);
                    } else {
                        ek1Var = new ek1(this, o55VarM7429g, (byte) 5);
                    }
                    break;
                case 86:
                    ek1Var = new ek1(this, o55VarM7429g, (byte) 4);
                    break;
                case 87:
                    ek1Var = new ek1(this, o55VarM7429g, (byte) 9);
                    break;
                case 88:
                    ek1Var = new ek1(this, o55VarM7429g, (byte) 1);
                    break;
                case 89:
                    ek1Var = new ek1(this, o55VarM7429g, (byte) 3);
                    break;
                case 90:
                    ek1Var = new ek1(this, o55VarM7429g, (byte) 2);
                    break;
                default:
                    return false;
            }
        } else {
            ek1Var = new ek1(this, o55VarM7429g, (byte) 1);
        }
        if (z2) {
            C0161e9 c0161e9 = new C0161e9(new w58("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", Bundle.EMPTY));
            Handler handler = this.f23349l;
            if (handler.getLooper() == Looper.myLooper()) {
                m7426c(o55VarM7429g, c0161e9);
                n65Var = this;
            } else {
                n65Var = this;
                fh9.m3531f(handler, new z45(n65Var, new zn7(), o55VarM7429g, c0161e9, (byte) 2));
            }
        } else {
            n65Var = this;
        }
        ek1Var.run();
        n65Var.f23344g.f28501e.m7922u(o55VarM7429g);
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final up4 m7426c(o55 o55Var, C0161e9 c0161e9) {
        int i;
        up4 up4VarM351t;
        q85 q85Var = this.f23344g;
        try {
            wo2 wo2VarM7888D = q85Var.f28501e.m7888D(o55Var);
            if (wo2VarM7888D != null) {
                c48 c48VarM11606d = wo2VarM7888D.m11606d(f23332E);
                i = c48VarM11606d.f3703p;
                up4VarM351t = c48VarM11606d;
            } else {
                if (!m7432j(o55Var)) {
                    return AbstractC0021ak.m351t(new b68(-100));
                }
                i = 0;
                up4VarM351t = AbstractC0021ak.m351t(new b68(0));
            }
            n55 n55Var = o55Var.f24853e;
            if (n55Var != null) {
                w58 w58Var = (w58) c0161e9.f7334j;
                Bundle bundle = Bundle.EMPTY;
                n55Var.mo2510e(i, w58Var);
            }
            return up4VarM351t;
        } catch (DeadObjectException unused) {
            q85Var.f28501e.m7899Q(o55Var);
            return AbstractC0021ak.m351t(new b68(-100));
        } catch (RemoteException e) {
            C0863x8.m11954b0("MediaSessionImpl", "Exception in " + o55Var, e);
            return AbstractC0021ak.m351t(new b68(-1));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7427d(o55 o55Var, m65 m65Var) {
        int iM11607e;
        q85 q85Var = this.f23344g;
        try {
            wo2 wo2VarM7888D = q85Var.f28501e.m7888D(o55Var);
            if (wo2VarM7888D != null) {
                iM11607e = wo2VarM7888D.m11607e();
            } else if (!m7432j(o55Var)) {
                return;
            } else {
                iM11607e = 0;
            }
            n55 n55Var = o55Var.f24853e;
            if (n55Var != null) {
                m65Var.mo2862d(n55Var, iM11607e);
            }
        } catch (DeadObjectException unused) {
            q85Var.f28501e.m7899Q(o55Var);
        } catch (RemoteException e) {
            C0863x8.m11954b0("MediaSessionImpl", "Exception in " + o55Var, e);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7428e(m65 m65Var) {
        ms3 ms3VarM7924w = this.f23344g.f28501e.m7924w();
        for (int i = 0; i < ms3VarM7924w.size(); i++) {
            m7427d((o55) ms3VarM7924w.get(i), m65Var);
        }
        try {
            m65Var.mo2862d(this.f23345h.f12312k, 0);
        } catch (RemoteException e) {
            C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    /* JADX INFO: renamed from: g */
    public final o55 m7429g() {
        m7445x();
        ms3 ms3VarM7924w = this.f23344g.f28501e.m7924w();
        for (int i = 0; i < ms3VarM7924w.size(); i++) {
            o55 o55Var = (o55) ms3VarM7924w.get(i);
            if (m7433k(o55Var)) {
                return o55Var;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final void m7430h(xb6 xb6Var) {
        this.f23340c.m6025a(false, false);
        m7428e(new w35(xb6Var));
        try {
            dt2 dt2Var = this.f23345h.f12312k;
            f52 f52Var = this.f23356s.f6010s;
            dt2Var.m2515p();
        } catch (RemoteException e) {
            C0863x8.m11927B("MediaSessionImpl", "Exception in using media1 API", e);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m7431i(o55 o55Var, boolean z) {
        yz1 yz1Var = this.f23360w;
        up4 up4VarM12777b = yz1Var != null ? yz1Var.m12777b(this.f23348k) : AbstractC0021ak.m351t(Boolean.TRUE);
        up4VarM12777b.mo2098a(new a93(up4VarM12777b, new i65(this, o55Var, z), (byte) 0), new ExecutorC0060bj(this, (byte) 4));
    }

    /* JADX INFO: renamed from: j */
    public final boolean m7432j(o55 o55Var) {
        return this.f23344g.f28501e.m7892I(o55Var) || this.f23345h.f12307f.m7892I(o55Var);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m7433k(o55 o55Var) {
        return Objects.equals(o55Var.f24849a.f13995a.f17393a, this.f23343f.getPackageName()) && o55Var.f24850b != 0 && new Bundle(o55Var.f24854f).getBoolean("androidx.media3.session.MediaNotificationManager", false);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m7434l() {
        boolean z;
        synchronized (this.f23338a) {
            z = this.f23362y;
        }
        return z;
    }

    /* JADX INFO: renamed from: n */
    public final up4 m7435n(o55 o55Var, fl7 fl7Var) {
        m7442u(o55Var);
        this.f23342e.getClass();
        return l55.m6537p(fl7Var);
    }

    /* JADX INFO: renamed from: o */
    public final up4 m7436o(final o55 o55Var) {
        Bundle bundle;
        x58 x58Var;
        xb6 xb6Var;
        ms3 ms3VarM7321k;
        ms3 ms3VarM7321k2;
        if (!this.f23334A || !m7424m(o55Var)) {
            m55 m55VarMo6538b = this.f23342e.mo6538b(this.f23348k, o55Var);
            if (!m55VarMo6538b.f20913a || (bundle = m55VarMo6538b.f20918f) == null || !bundle.getBoolean("androidx.media3.session.CALLBACK_NOT_IMPLEMENTED", false)) {
                m7444w(o55Var, m55VarMo6538b);
                return AbstractC0021ak.m351t(m55VarMo6538b);
            }
            if (o55Var.f24852d) {
                x58Var = m55.f20909g;
                xb6Var = m55.f20911i;
            } else {
                x58Var = m55.f20910h;
                xb6Var = m55.f20912j;
            }
            return fh9.m3534i(AbstractC0021ak.m351t(new m55(true, x58Var, xb6Var, null, null, null)), new z70() { // from class: g65
                @Override // p000.z70
                public final up4 apply(Object obj) {
                    m55 m55Var = (m55) obj;
                    this.f10599a.m7444w(o55Var, m55Var);
                    return AbstractC0021ak.m351t(m55Var);
                }
            });
        }
        h75 h75Var = this.f23345h;
        h75Var.getClass();
        x58 x58Var2 = x58.f39774b;
        xb6 xb6Var2 = xb6.f40067b;
        x58 x58Var3 = h75Var.f12327z;
        x58Var3.getClass();
        xb6 xb6Var3 = h75Var.f12306A;
        xb6Var3.getClass();
        if (h75Var.f12326y.isEmpty()) {
            ms3 ms3Var = h75Var.f12325x;
            ms3VarM7321k = ms3Var == null ? null : ms3.m7321k(ms3Var);
            ms3VarM7321k2 = null;
        } else {
            ms3 ms3Var2 = h75Var.f12326y;
            ms3VarM7321k2 = ms3Var2 == null ? null : ms3.m7321k(ms3Var2);
            ms3VarM7321k = null;
        }
        return AbstractC0021ak.m351t(new m55(true, x58Var3, xb6Var3, ms3VarM7321k, ms3VarM7321k2, null));
    }

    /* JADX INFO: renamed from: p */
    public final cs3 m7437p(o55 o55Var) {
        m7442u(o55Var);
        this.f23342e.getClass();
        return AbstractC0021ak.m351t(new b68(-6));
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dd  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: q */
    public final boolean m7438q(o55 o55Var, Intent intent) {
        boolean z;
        h75 h75Var;
        int i = o55Var.f24850b;
        KeyEvent keyEventM12776a = yz1.m12776a(intent);
        ComponentName component = intent.getComponent();
        if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON")) {
            Context context = this.f23343f;
            if ((component == null || Objects.equals(component.getPackageName(), context.getPackageName())) && keyEventM12776a != null) {
                m7445x();
                this.f23342e.getClass();
                if (keyEventM12776a.getAction() != 0) {
                    int keyCode = keyEventM12776a.getKeyCode();
                    if (keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 272 && keyCode != 273) {
                        switch (keyCode) {
                        }
                    }
                    return true;
                }
                int keyCode2 = keyEventM12776a.getKeyCode();
                boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.software.leanback");
                RunnableC0065bo runnableC0065bo = null;
                j65 j65Var = this.f23341d;
                if (keyCode2 == 79 || keyCode2 == 85) {
                    if (!zHasSystemFeature && i == 0 && keyEventM12776a.getRepeatCount() == 0) {
                        RunnableC0065bo runnableC0065bo2 = j65Var.f15781a;
                        if (runnableC0065bo2 == null) {
                            RunnableC0065bo runnableC0065bo3 = new RunnableC0065bo(j65Var, o55Var, keyEventM12776a, (byte) 8);
                            j65Var.f15781a = runnableC0065bo3;
                            j65Var.postDelayed(runnableC0065bo3, ViewConfiguration.getDoubleTapTimeout());
                            return true;
                        }
                        if (runnableC0065bo2 != null) {
                            j65Var.removeCallbacks(runnableC0065bo2);
                            j65Var.f15781a = null;
                        }
                        z = true;
                    } else {
                        RunnableC0065bo runnableC0065bo4 = j65Var.f15781a;
                        if (runnableC0065bo4 != null) {
                            j65Var.removeCallbacks(runnableC0065bo4);
                            RunnableC0065bo runnableC0065bo5 = j65Var.f15781a;
                            j65Var.f15781a = null;
                            runnableC0065bo = runnableC0065bo5;
                        }
                        if (runnableC0065bo != null) {
                            fh9.m3531f(j65Var, runnableC0065bo);
                        }
                    }
                    if (!this.f23334A) {
                        boolean booleanExtra = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                        if (keyEventM12776a.getRepeatCount() <= 0 || m7425a(keyEventM12776a, z, booleanExtra)) {
                            return true;
                        }
                    } else {
                        h75Var = this.f23345h;
                        if ((keyCode2 != 85 || keyCode2 == 79) && z) {
                            h75Var.mo4434z();
                            return true;
                        }
                        if (i != 0) {
                            ((n25) ((vk1) h75Var.f12316o.f5581k).f37208i).f23144a.dispatchMediaButtonEvent(keyEventM12776a);
                            return true;
                        }
                    }
                } else {
                    RunnableC0065bo runnableC0065bo6 = j65Var.f15781a;
                    if (runnableC0065bo6 != null) {
                        j65Var.removeCallbacks(runnableC0065bo6);
                        RunnableC0065bo runnableC0065bo7 = j65Var.f15781a;
                        j65Var.f15781a = null;
                        runnableC0065bo = runnableC0065bo7;
                    }
                    if (runnableC0065bo != null) {
                        fh9.m3531f(j65Var, runnableC0065bo);
                    }
                }
                z = false;
                if (!this.f23334A) {
                    boolean booleanExtra2 = intent.getBooleanExtra("androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
                    if (keyEventM12776a.getRepeatCount() <= 0) {
                    }
                    return true;
                }
                h75Var = this.f23345h;
                if (keyCode2 != 85) {
                    h75Var.mo4434z();
                    return true;
                }
                h75Var.mo4434z();
                return true;
                if (i != 0) {
                    ((n25) ((vk1) h75Var.f12316o.f5581k).f37208i).f23144a.dispatchMediaButtonEvent(keyEventM12776a);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final void m7439r(o55 o55Var) {
        m7442u(o55Var);
        this.f23342e.getClass();
    }

    /* JADX INFO: renamed from: s */
    public final r68 m7440s(o55 o55Var, fl7 fl7Var, final int i, final long j) {
        m7442u(o55Var);
        this.f23342e.getClass();
        return fh9.m3534i(l55.m6537p(fl7Var), new z70() { // from class: k55
            @Override // p000.z70
            public final up4 apply(Object obj) {
                return AbstractC0021ak.m351t(new p55(i, j, (List) obj));
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public final void m7441t() {
        String str;
        boolean zAwait;
        StringBuilder sb = new StringBuilder("Release ");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" [AndroidXMedia3/1.11.1] [");
        sb.append(fh9.f9454a);
        sb.append("] [");
        HashSet hashSet = t45.f33348a;
        synchronized (t45.class) {
            str = t45.f33349b;
        }
        sb.append(str);
        sb.append("]");
        C0863x8.m11939N("MediaSessionImpl", sb.toString());
        synchronized (this.f23338a) {
            if (this.f23362y) {
                return;
            }
            this.f23362y = true;
            j65 j65Var = this.f23341d;
            RunnableC0065bo runnableC0065bo = j65Var.f15781a;
            if (runnableC0065bo != null) {
                j65Var.removeCallbacks(runnableC0065bo);
                j65Var.f15781a = null;
            }
            this.f23349l.removeCallbacksAndMessages(null);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
                if (this.f23349l.getLooper().getThread().isAlive()) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    fh9.m3531f(this.f23349l, new RunnableC0065bo(this, atomicBoolean, countDownLatch, (byte) 7));
                    zAwait = countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                } else {
                    zAwait = false;
                }
            } catch (Exception e) {
                C0863x8.m11954b0("MediaSessionImpl", "Exception thrown while closing", e);
            }
            if (zAwait || !atomicBoolean.compareAndSet(false, true)) {
                return;
            }
            try {
                this.f23345h.m4407N();
                this.f23344g.m8676G0();
            } catch (RuntimeException e2) {
                C0863x8.m11954b0("MediaSessionImpl", "Exception thrown during emergency main thread release fallback", e2);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final o55 m7442u(o55 o55Var) {
        o55 o55VarM7429g;
        return (this.f23334A && m7424m(o55Var) && (o55VarM7429g = m7429g()) != null) ? o55VarM7429g : o55Var;
    }

    /* JADX INFO: renamed from: v */
    public final void m7443v() {
        long j = this.f23363z;
        Handler handler = this.f23349l;
        h65 h65Var = this.f23351n;
        handler.removeCallbacks(h65Var);
        if (!this.f23354q || j <= 0) {
            return;
        }
        if (this.f23357t.mo1064e0() || this.f23357t.mo1049T()) {
            handler.postDelayed(h65Var, j);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m7444w(o55 o55Var, m55 m55Var) {
        if (m7433k(o55Var) && m55Var.f20913a) {
            this.f23334A = true;
            ms3 ms3Var = m55Var.f20917e;
            q55 q55Var = this.f23348k;
            if (ms3Var == null) {
                n65 n65Var = q55Var.f28379a;
                n65Var.m7445x();
                ms3Var = n65Var.f23336C;
            }
            boolean zIsEmpty = ms3Var.isEmpty();
            h75 h75Var = this.f23345h;
            if (zIsEmpty) {
                ms3 ms3Var2 = m55Var.f20916d;
                if (ms3Var2 == null) {
                    n65 n65Var2 = q55Var.f28379a;
                    n65Var2.m7445x();
                    ms3Var2 = n65Var2.f23335B;
                }
                h75Var.f12325x = ms3Var2;
            } else {
                h75Var.f12326y = ms3Var;
                h75Var.m4409P();
            }
            x58 x58Var = m55Var.f20914b;
            xb6 xb6Var = m55Var.f20915c;
            boolean z = h75Var.f12306A.m12077a(17) != xb6Var.m12077a(17);
            h75Var.f12327z = x58Var;
            h75Var.f12306A = xb6Var;
            if (!h75Var.f12326y.isEmpty()) {
                h75Var.m4409P();
            }
            n65 n65Var3 = h75Var.f12310i;
            if (z) {
                n65Var3.m7445x();
                h75Var.m4406M(new y65(h75Var, n65Var3.f23357t, (byte) 0));
            } else {
                n65Var3.m7445x();
                h75Var.m4410Q(n65Var3.f23357t);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m7445x() {
        if (Looper.myLooper() == this.f23349l.getLooper()) {
            return;
        }
        fr2.m3619r("Player callback method is called from a wrong thread. See javadoc of MediaSession for details.");
    }
}
