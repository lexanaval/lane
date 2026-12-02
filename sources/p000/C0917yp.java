package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: yp */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0917yp {

    /* JADX INFO: renamed from: a */
    public boolean f42170a;

    /* JADX INFO: renamed from: b */
    public Object f42171b;

    /* JADX INFO: renamed from: c */
    public Object f42172c;

    /* JADX INFO: renamed from: d */
    public Object f42173d;

    /* JADX INFO: renamed from: e */
    public Object f42174e;

    /* JADX INFO: renamed from: a */
    public final boolean m12694a(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        ViewParent viewParentM12696c;
        int i4;
        int i5;
        NestedScrollView nestedScrollView = (NestedScrollView) this.f42173d;
        if (!this.f42170a || (viewParentM12696c = m12696c(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            nestedScrollView.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null && (iArr = (int[]) this.f42174e) == null) {
            iArr = new int[2];
            this.f42174e = iArr;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (viewParentM12696c instanceof kk5) {
            ((kk5) viewParentM12696c).mo444d(i, i2, i3, iArr);
        } else if (i3 == 0) {
            try {
                viewParentM12696c.onNestedPreScroll(nestedScrollView, i, i2, iArr);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentM12696c + " does not implement interface method onNestedPreScroll", e);
            }
        }
        if (iArr2 != null) {
            nestedScrollView.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12695b(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentM12696c;
        int i6;
        int i7;
        int[] iArr3;
        NestedScrollView nestedScrollView = (NestedScrollView) this.f42173d;
        if (this.f42170a && (viewParentM12696c = m12696c(i5)) != null) {
            if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    i6 = iArr[0];
                    i7 = iArr[1];
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (iArr2 == null) {
                    int[] iArr4 = (int[]) this.f42174e;
                    if (iArr4 == null) {
                        iArr4 = new int[2];
                        this.f42174e = iArr4;
                    }
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (viewParentM12696c instanceof lk5) {
                    ((lk5) viewParentM12696c).mo448h(nestedScrollView, i, i2, i3, i4, i5, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i3;
                    iArr3[1] = iArr3[1] + i4;
                    if (viewParentM12696c instanceof kk5) {
                        ((kk5) viewParentM12696c).mo442a(nestedScrollView, i, i2, i3, i4, i5);
                    } else if (i5 == 0) {
                        try {
                            viewParentM12696c.onNestedScroll(nestedScrollView, i, i2, i3, i4);
                        } catch (AbstractMethodError e) {
                            Log.e("ViewParentCompat", "ViewParent " + viewParentM12696c + " does not implement interface method onNestedScroll", e);
                        }
                    }
                }
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i6;
                    iArr[1] = iArr[1] - i7;
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final ViewParent m12696c(int i) {
        if (i == 0) {
            return (ViewParent) this.f42171b;
        }
        if (i != 1) {
            return null;
        }
        return (ViewParent) this.f42172c;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m12697d() {
        if (this.f42170a) {
            return;
        }
        Boolean boolM12700g = m12700g();
        this.f42173d = boolM12700g;
        if (boolM12700g == null) {
            bf2 bf2Var = new bf2((byte) 14);
            this.f42172c = bf2Var;
            ((er2) ((cn8) this.f42171b)).m3147a(bf2Var);
        }
        this.f42170a = true;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m12698e() {
        boolean z;
        boolean zBooleanValue;
        m12697d();
        Boolean bool = (Boolean) this.f42173d;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            iv2 iv2Var = ((FirebaseMessaging) this.f42174e).f4843a;
            iv2Var.m5318a();
            xu1 xu1Var = (xu1) iv2Var.f15259g.get();
            synchronized (xu1Var) {
                try {
                    z = xu1Var.f40895a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            zBooleanValue = z;
        }
        return zBooleanValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final int m12699f(d65 d65Var, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, boolean z) {
        byte b;
        int i;
        int i2;
        zf3 zf3Var = (zf3) this.f42172c;
        cg3 cg3Var = (cg3) this.f42174e;
        if (this.f42170a) {
            return 0;
        }
        try {
            this.f42170a = true;
            h12 h12VarM11054H = ((vk1) this.f42173d).m11054H(d65Var, viewTreeObserverOnGlobalLayoutListenerC0429lj);
            tu4 tu4Var = (tu4) h12VarM11054H.f12038k;
            int iM10410e = tu4Var.m10410e();
            int i3 = 0;
            while (true) {
                if (i3 >= iM10410e) {
                    b = true;
                    break;
                }
                nt6 nt6Var = (nt6) tu4Var.m10411f(i3);
                if (nt6Var.f24346d || nt6Var.f24350h) {
                    b = false;
                    break;
                }
                i3++;
            }
            int iM10410e2 = tu4Var.m10410e();
            for (int i4 = 0; i4 < iM10410e2; i4++) {
                nt6 nt6Var2 = (nt6) tu4Var.m10411f(i4);
                if (b != false || cp4.m2037t(nt6Var2)) {
                    ((te4) this.f42171b).m10204B(nt6Var2.f24345c, cg3Var, nt6Var2.f24351i, true);
                    if (!cg3Var.f4231i.m8401i()) {
                        zf3Var.m12928a(nt6Var2.f24343a, cg3Var, cp4.m2037t(nt6Var2));
                        cg3Var.clear();
                    }
                }
            }
            boolean zM12929b = zf3Var.m12929b(h12VarM11054H, z);
            if (h12VarM11054H.f12037j) {
                i = 0;
                break;
            }
            int iM10410e3 = tu4Var.m10410e();
            int i5 = 0;
            while (true) {
                if (i5 >= iM10410e3) {
                    i = 0;
                    break;
                }
                nt6 nt6Var3 = (nt6) tu4Var.m10411f(i5);
                if (!nq5.m7691c(cp4.m2003J(nt6Var3, true), 0L) && nt6Var3.m7709c()) {
                    i = 1;
                    break;
                }
                i5++;
            }
            int iM10410e4 = tu4Var.m10410e();
            for (int i6 = 0; i6 < iM10410e4; i6++) {
                if (((nt6) tu4Var.m10411f(i6)).m7709c()) {
                    i2 = 1;
                    return (zM12929b ? 1 : 0) | (i << 1) | (i2 << 2);
                }
            }
            i2 = 0;
            return (zM12929b ? 1 : 0) | (i << 1) | (i2 << 2);
        } finally {
            this.f42170a = false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final Boolean m12700g() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        iv2 iv2Var = ((FirebaseMessaging) this.f42174e).f4843a;
        iv2Var.m5318a();
        Context context = iv2Var.f15253a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m12701h() {
        if (this.f42170a) {
            return;
        }
        this.f42170a = true;
        Context context = (Context) this.f42174e;
        if (context != null) {
            ((C0880xp) this.f42172c).m12293b(context);
            context.unregisterComponentCallbacks((ComponentCallbacks2C0654rl) this.f42173d);
        }
        ((WeakReference) this.f42171b).clear();
    }
}
