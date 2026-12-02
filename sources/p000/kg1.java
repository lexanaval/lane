package p000;

import android.app.Application;
import android.app.PictureInPictureUiState;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.skiy.lane.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kg1 extends jg1 implements pk9, qe3, nw7, vr5, lj5, InterfaceC0235g9 {

    /* JADX INFO: renamed from: A */
    public final rp8 f17800A;

    /* JADX INFO: renamed from: B */
    public final rp8 f17801B;

    /* JADX INFO: renamed from: j */
    public final en1 f17802j;

    /* JADX INFO: renamed from: k */
    public final j05 f17803k;

    /* JADX INFO: renamed from: l */
    public final dz3 f17804l;

    /* JADX INFO: renamed from: m */
    public ok9 f17805m;

    /* JADX INFO: renamed from: n */
    public final gg1 f17806n;

    /* JADX INFO: renamed from: o */
    public final rp8 f17807o;

    /* JADX INFO: renamed from: p */
    public final AtomicInteger f17808p;

    /* JADX INFO: renamed from: q */
    public final ig1 f17809q;

    /* JADX INFO: renamed from: r */
    public final CopyOnWriteArrayList f17810r;

    /* JADX INFO: renamed from: s */
    public final CopyOnWriteArrayList f17811s;

    /* JADX INFO: renamed from: t */
    public final CopyOnWriteArrayList f17812t;

    /* JADX INFO: renamed from: u */
    public final CopyOnWriteArrayList f17813u;

    /* JADX INFO: renamed from: v */
    public final CopyOnWriteArrayList f17814v;

    /* JADX INFO: renamed from: w */
    public final CopyOnWriteArrayList f17815w;

    /* JADX INFO: renamed from: x */
    public final CopyOnWriteArrayList f17816x;

    /* JADX INFO: renamed from: y */
    public boolean f17817y;

    /* JADX INFO: renamed from: z */
    public boolean f17818z;

    public kg1() {
        en1 en1Var = new en1();
        this.f17802j = en1Var;
        final byte b = 1;
        this.f17803k = new j05(new ag1(this, (byte) 1));
        final byte b2 = 0;
        dz3 dz3Var = new dz3(new j45(this, new mw7(this, (byte) 0)));
        this.f17804l = dz3Var;
        this.f17806n = new gg1(this);
        this.f17807o = new rp8(new bg1(this, (byte) 1));
        this.f17808p = new AtomicInteger();
        this.f17809q = new ig1(this);
        this.f17810r = new CopyOnWriteArrayList();
        this.f17811s = new CopyOnWriteArrayList();
        this.f17812t = new CopyOnWriteArrayList();
        this.f17813u = new CopyOnWriteArrayList();
        this.f17814v = new CopyOnWriteArrayList();
        this.f17815w = new CopyOnWriteArrayList();
        this.f17816x = new CopyOnWriteArrayList();
        this.f17800A = new rp8(new bg1(this, (byte) 2));
        qn4 qn4Var = this.f16181i;
        if (qn4Var == null) {
            fr2.m3619r("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        qn4Var.m8800a(new jn4(this) { // from class: cg1

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ kg1 f4216j;

            {
                this.f4216j = this;
            }

            @Override // p000.jn4
            /* JADX INFO: renamed from: i */
            public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b2;
                kg1 kg1Var = this.f4216j;
                switch (b3) {
                    case 0:
                        if (dn4Var == dn4.ON_STOP && (window = kg1Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (dn4Var == dn4.ON_DESTROY) {
                            kg1Var.f17802j.f8014b = null;
                            if (!kg1Var.isChangingConfigurations()) {
                                kg1Var.mo1183e().m8070a();
                            }
                            gg1 gg1Var = kg1Var.f17806n;
                            kg1 kg1Var2 = gg1Var.f11041l;
                            kg1Var2.getWindow().getDecorView().removeCallbacks(gg1Var);
                            kg1Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(gg1Var);
                        }
                        break;
                }
            }
        });
        this.f16181i.m8800a(new jn4(this) { // from class: cg1

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ kg1 f4216j;

            {
                this.f4216j = this;
            }

            @Override // p000.jn4
            /* JADX INFO: renamed from: i */
            public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b;
                kg1 kg1Var = this.f4216j;
                switch (b3) {
                    case 0:
                        if (dn4Var == dn4.ON_STOP && (window = kg1Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (dn4Var == dn4.ON_DESTROY) {
                            kg1Var.f17802j.f8014b = null;
                            if (!kg1Var.isChangingConfigurations()) {
                                kg1Var.mo1183e().m8070a();
                            }
                            gg1 gg1Var = kg1Var.f17806n;
                            kg1 kg1Var2 = gg1Var.f11041l;
                            kg1Var2.getWindow().getDecorView().removeCallbacks(gg1Var);
                            kg1Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(gg1Var);
                        }
                        break;
                }
            }
        });
        this.f16181i.m8800a(new tj7(this, (byte) 1));
        dz3Var.m2709w();
        ds7.m2504w(this);
        ((ep3) dz3Var.f6938k).m3109W("android:support:activity-result", new dg1(this, (byte) 0));
        eg1 eg1Var = new eg1(this, (byte) 0);
        kg1 kg1Var = en1Var.f8014b;
        if (kg1Var != null) {
            eg1Var.m2892a(kg1Var);
        }
        en1Var.f8013a.add(eg1Var);
        new rp8(new bg1(this, (byte) 3));
        this.f17801B = new rp8(new bg1(this, (byte) 4));
    }

    /* JADX INFO: renamed from: i */
    public static final void m6260i(kg1 kg1Var) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!z14.m12812k(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!z14.m12812k(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: a */
    public final s58 mo6261a() {
        return mo6262b().m10791b().f32766c;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m6263h();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f17806n.m4089a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // p000.vr5
    /* JADX INFO: renamed from: b */
    public final ur5 mo6262b() {
        return (ur5) this.f17801B.getValue();
    }

    @Override // p000.qe3
    /* JADX INFO: renamed from: c */
    public final yd5 mo1182c() {
        yd5 yd5Var = new yd5(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = yd5Var.f18503a;
        if (application != null) {
            linkedHashMap.put(jk9.f16379d, getApplication());
        }
        linkedHashMap.put(ds7.f6629k, this);
        linkedHashMap.put(ds7.f6630l, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(ds7.f6631m, extras);
        }
        return yd5Var;
    }

    @Override // p000.InterfaceC0235g9
    /* JADX INFO: renamed from: d */
    public final ig1 mo3973d() {
        return this.f17809q;
    }

    @Override // p000.pk9
    /* JADX INFO: renamed from: e */
    public final ok9 mo1183e() {
        if (getApplication() == null) {
            fr2.m3619r("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        ok9 ok9Var = this.f17805m;
        if (ok9Var == null) {
            fg1 fg1Var = (fg1) getLastNonConfigurationInstance();
            if (fg1Var != null) {
                this.f17805m = fg1Var.f9342a;
            }
            ok9Var = this.f17805m;
            if (ok9Var == null) {
                ok9Var = new ok9();
                this.f17805m = ok9Var;
            }
        }
        ok9Var.getClass();
        return ok9Var;
    }

    @Override // p000.nw7
    /* JADX INFO: renamed from: f */
    public final ep3 mo1184f() {
        return (ep3) this.f17804l.f6938k;
    }

    @Override // p000.mn4
    /* JADX INFO: renamed from: g */
    public final qn4 mo1185g() {
        return this.f16181i;
    }

    /* JADX INFO: renamed from: h */
    public final void m6263h() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.f17809q.m5056a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((a92) this.f17800A.getValue()).m8044a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.f17810r.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ul1) it.next()).accept(configuration);
        }
    }

    @Override // p000.jg1, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f17804l.m2710x(bundle);
        en1 en1Var = this.f17802j;
        en1Var.getClass();
        en1Var.f8014b = this;
        Iterator it = en1Var.f8013a.iterator();
        while (it.hasNext()) {
            ((eg1) it.next()).m2892a(this);
        }
        super.onCreate(bundle);
        int i = jn7.f16491j;
        hn7.m4626b(this);
        getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.f17803k.f15463k).iterator();
        while (it.hasNext()) {
            ((p23) it.next()).f26677a.m11300k();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.f17803k.f15463k).iterator();
            while (it.hasNext()) {
                if (((p23) it.next()).f26677a.m11305p()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.f17817y = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.f17817y = false;
            Iterator it = this.f17813u.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((ul1) it.next()).accept(new rd5(z));
            }
        } catch (Throwable th) {
            this.f17817y = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.f17812t.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ul1) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.f17803k.f15463k).iterator();
        while (it.hasNext()) {
            ((p23) it.next()).f26677a.m11306q();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.f17818z = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.f17818z = false;
            Iterator it = this.f17814v.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((ul1) it.next()).accept(new y26(z));
            }
        } catch (Throwable th) {
            this.f17818z = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        C0769up c0769up;
        pictureInPictureUiState.getClass();
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            pictureInPictureUiState.isStashed();
            pictureInPictureUiState.isTransitioningToPip();
            c0769up = new C0769up((byte) 25);
        } else if (i >= 31) {
            pictureInPictureUiState.isStashed();
            c0769up = new C0769up((byte) 25);
        } else {
            c0769up = new C0769up((byte) 25);
        }
        Iterator it = this.f17815w.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ul1) it.next()).accept(c0769up);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.f17803k.f15463k).iterator();
        while (it.hasNext()) {
            ((p23) it.next()).f26677a.m11309t();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.f17809q.m5056a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        fg1 fg1Var;
        ok9 ok9Var = this.f17805m;
        if (ok9Var == null && (fg1Var = (fg1) getLastNonConfigurationInstance()) != null) {
            ok9Var = fg1Var.f9342a;
        }
        if (ok9Var == null) {
            return null;
        }
        fg1 fg1Var2 = new fg1();
        fg1Var2.f9342a = ok9Var;
        return fg1Var2;
    }

    @Override // p000.jg1, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        qn4 qn4Var = this.f16181i;
        if (qn4Var != null) {
            qn4Var.getClass();
            qn4Var.m8806g(en4.f8025k);
        }
        super.onSaveInstanceState(bundle);
        this.f17804l.m2711y(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.f17811s.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ul1) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f17816x.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (f95.m3350r()) {
                f95.m3337e("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            v73 v73Var = (v73) this.f17807o.getValue();
            synchronized (v73Var.f36698a) {
                v73Var.f36699b = true;
                ArrayList arrayList = v73Var.f36700c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((w73) obj).mo240b();
                }
                v73Var.f36700c.clear();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        m6263h();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f17806n.m4089a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        m6263h();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f17806n.m4089a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m6263h();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.f17806n.m4089a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.f17817y) {
            return;
        }
        Iterator it = this.f17813u.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ul1) it.next()).accept(new rd5(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.f17818z) {
            return;
        }
        Iterator it = this.f17814v.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((ul1) it.next()).accept(new y26(z));
        }
    }
}
