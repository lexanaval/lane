package p000;

import android.os.Build;
import android.os.LocaleList;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: renamed from: zi */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0947zi implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43400i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0429lj f43401j;

    public /* synthetic */ C0947zi(ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj, byte b) {
        this.f43400i = b;
        this.f43401j = viewTreeObserverOnGlobalLayoutListenerC0429lj;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f43400i;
        int i = 0;
        ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = this.f43401j;
        switch (b) {
            case 0:
                C0326ir c0326ir = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19863V;
                if (c0326ir != null) {
                    int childCount = c0326ir.getChildCount();
                    while (i < childCount) {
                        View childAt = c0326ir.getChildAt(i);
                        AbstractC0179er abstractC0179er = childAt instanceof AbstractC0179er ? (AbstractC0179er) childAt : null;
                        if (abstractC0179er != null && abstractC0179er.isLayoutRequested()) {
                            abstractC0179er.layout(abstractC0179er.getLeft(), abstractC0179er.getTop(), abstractC0179er.getRight(), abstractC0179er.getBottom());
                        }
                        i++;
                    }
                }
                return dc9.f5870a;
            case 1:
                if (Build.VERSION.SDK_INT > 28 && viewTreeObserverOnGlobalLayoutListenerC0429lj.isAttachedToWindow()) {
                    if (ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19822V0 == null) {
                        RunnableC0457ma runnableC0457ma = new RunnableC0457ma((byte) 1);
                        ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19822V0 = runnableC0457ma;
                        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                        try {
                            if (ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19818R0 == null) {
                                ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19818R0 = Class.forName("android.os.SystemProperties");
                            }
                            Method declaredMethod = ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19820T0;
                            if (declaredMethod == null) {
                                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                                Class cls = ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19818R0;
                                declaredMethod = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                                ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19820T0 = declaredMethod;
                            }
                            if (declaredMethod != null) {
                                declaredMethod.invoke(null, runnableC0457ma);
                            }
                            break;
                        } catch (Throwable unused) {
                        }
                        StrictMode.setVmPolicy(vmPolicy);
                    }
                    pe5 pe5Var = ViewTreeObserverOnGlobalLayoutListenerC0429lj.f19821U0;
                    synchronized (pe5Var) {
                        pe5Var.m8393a(viewTreeObserverOnGlobalLayoutListenerC0429lj);
                    }
                }
                return dc9.f5870a;
            case 2:
                Boolean bool = (Boolean) viewTreeObserverOnGlobalLayoutListenerC0429lj.f19903x.getValue();
                bool.getClass();
                return bool;
            case 3:
                LocaleList locales = viewTreeObserverOnGlobalLayoutListenerC0429lj.getConfiguration().getLocales();
                ct4 ct4Var = new ct4(new dt4(locales));
                if (locales.isEmpty()) {
                    ct4Var = new ct4(new dt4(LocaleList.getDefault()));
                }
                dt4 dt4Var = ct4Var.f5076a;
                int size = dt4Var.f6675a.size();
                ArrayList arrayList = new ArrayList(size);
                while (i < size) {
                    Locale locale = dt4Var.f6675a.get(i);
                    locale.getClass();
                    arrayList.add(new at4(locale));
                    i++;
                }
                return new bt4(arrayList);
            default:
                MotionEvent motionEvent = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                if (motionEvent != null) {
                    boolean zContains = zl5.m13005E(9, 7, 8).contains(Integer.valueOf(motionEvent.getActionMasked()));
                    MotionEvent motionEvent2 = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                    if (motionEvent2 != null && motionEvent2.getButtonState() == 0) {
                        i = 1;
                    }
                    if (zContains && i != 0) {
                        viewTreeObserverOnGlobalLayoutListenerC0429lj.f19902w0 = SystemClock.uptimeMillis();
                        viewTreeObserverOnGlobalLayoutListenerC0429lj.post(viewTreeObserverOnGlobalLayoutListenerC0429lj.f19832D0);
                    }
                }
                viewTreeObserverOnGlobalLayoutListenerC0429lj.f19844J0.mo240b();
                return dc9.f5870a;
        }
    }
}
