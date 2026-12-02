package p000;

import android.os.Messenger;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.common.internal.AbstractC0102a;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: ij */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0318ij implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14678i;

    /* JADX INFO: renamed from: j */
    public final Object f14679j;

    public RunnableC0318ij(zx9 zx9Var, tf1 tf1Var) {
        this.f14678i = (byte) 14;
        Objects.requireNonNull(zx9Var);
        this.f14679j = tf1Var;
    }

    /* JADX INFO: renamed from: a */
    private final void m5128a() {
        al9 al9Var = (al9) this.f14679j;
        synchronized (al9Var.f1037a) {
            if (al9Var.m388b()) {
                Log.e("WakeLock", String.valueOf(al9Var.f1046j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                al9Var.m390d();
                if (al9Var.m388b()) {
                    al9Var.f1039c = 1;
                    al9Var.m391e();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int actionMasked;
        int i;
        Object obj;
        sq8 sq8VarM13091b;
        long jNanoTime;
        C0562p4 c0562p4;
        switch (this.f14678i) {
            case 0:
                ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj = (ViewTreeObserverOnGlobalLayoutListenerC0429lj) this.f14679j;
                viewTreeObserverOnGlobalLayoutListenerC0429lj.removeCallbacks(this);
                MotionEvent motionEvent = viewTreeObserverOnGlobalLayoutListenerC0429lj.f19900v0;
                if (motionEvent == null || (actionMasked = motionEvent.getActionMasked()) == 10 || actionMasked == 1) {
                    return;
                }
                int i2 = 7;
                if (actionMasked == 7) {
                    i = i2;
                } else if (actionMasked != 8) {
                    if (actionMasked != 9) {
                        i2 = 2;
                    }
                    i = i2;
                } else {
                    i = 9;
                }
                viewTreeObserverOnGlobalLayoutListenerC0429lj.m6844M(motionEvent, i, viewTreeObserverOnGlobalLayoutListenerC0429lj.f19902w0, false);
                return;
            case 1:
                sp4 sp4Var = (sp4) this.f14679j;
                je2 je2Var = sp4Var.f32687k;
                af0 af0Var = sp4Var.f32685i;
                if (sp4Var.f32698v) {
                    if (sp4Var.f32696t) {
                        sp4Var.f32696t = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        af0Var.f677d = jCurrentAnimationTimeMillis;
                        af0Var.f679f = -1L;
                        af0Var.f678e = jCurrentAnimationTimeMillis;
                        af0Var.f680g = 0.5f;
                    }
                    if ((af0Var.f679f > 0 && AnimationUtils.currentAnimationTimeMillis() > af0Var.f679f + ((long) af0Var.f681h)) || !sp4Var.m9915e()) {
                        sp4Var.f32698v = false;
                        return;
                    }
                    if (sp4Var.f32697u) {
                        sp4Var.f32697u = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        je2Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (af0Var.f678e == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fM273a = af0Var.m273a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - af0Var.f678e;
                    af0Var.f678e = jCurrentAnimationTimeMillis2;
                    sp4Var.f32700x.scrollListBy((int) (j * ((fM273a * 4.0f) + ((-4.0f) * fM273a * fM273a)) * af0Var.f676c));
                    Field field = xj9.f40499a;
                    je2Var.postOnAnimation(this);
                    return;
                }
                return;
            case 2:
                h82 h82Var = (h82) this.f14679j;
                h82Var.f12350c0.onDismiss(h82Var.f12358k0);
                return;
            case 3:
                je2 je2Var2 = (je2) this.f14679j;
                je2Var2.f16109t = null;
                je2Var2.drawableStateChanged();
                return;
            case 4:
                j23 j23Var = (j23) this.f14679j;
                if (j23Var.f15579Q != null) {
                    j23Var.m5488d();
                    return;
                }
                return;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((w23) this.f14679j).m11265A(true);
                return;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                synchronized (((fe5) this.f14679j).f9273a) {
                    obj = ((fe5) this.f14679j).f9278f;
                    ((fe5) this.f14679j).f9278f = fe5.f9272k;
                    break;
                }
                ((fe5) this.f14679j).m3478h(obj);
                return;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                c25 c25Var = (c25) this.f14679j;
                n00 n00Var = c25Var.f3570g.f26911m;
                ct7 ct7Var = c25Var.f3568e;
                ct7Var.getClass();
                n00Var.remove(((Messenger) ct7Var.f5083j).getBinder());
                return;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f14679j;
                if (searchView$SearchAutoComplete.f1254n) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f1254n = false;
                    return;
                }
                return;
            case 9:
                zq8 zq8Var = (zq8) this.f14679j;
                synchronized (zq8Var) {
                    zq8Var.f43780g++;
                    sq8VarM13091b = zq8Var.m13091b();
                }
                if (sq8VarM13091b != null) {
                    Thread threadCurrentThread = Thread.currentThread();
                    String name = threadCurrentThread.getName();
                    do {
                        sq8 sq8Var = sq8VarM13091b;
                        try {
                            threadCurrentThread.setName(sq8Var.f32741a);
                            Logger logger = ((zq8) this.f14679j).f43775b;
                            yq8 yq8Var = sq8Var.f32743c;
                            yq8Var.getClass();
                            boolean zIsLoggable = logger.isLoggable(Level.FINE);
                            if (zIsLoggable) {
                                jNanoTime = System.nanoTime();
                                jt4.m5867o(logger, sq8Var, yq8Var, "starting");
                            } else {
                                jNanoTime = -1;
                            }
                            try {
                                long jMo283a = sq8Var.mo283a();
                                if (zIsLoggable) {
                                    jt4.m5867o(logger, sq8Var, yq8Var, "finished run in " + jt4.m5860h(System.nanoTime() - jNanoTime));
                                }
                                zq8 zq8Var2 = (zq8) this.f14679j;
                                synchronized (zq8Var2) {
                                    zq8Var2.m13090a(sq8Var, jMo283a, true);
                                    sq8VarM13091b = zq8Var2.m13091b();
                                }
                            } catch (Throwable th) {
                                if (zIsLoggable) {
                                    jt4.m5867o(logger, sq8Var, yq8Var, "failed a run in " + jt4.m5860h(System.nanoTime() - jNanoTime));
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                zq8 zq8Var3 = (zq8) this.f14679j;
                                synchronized (zq8Var3) {
                                    zq8Var3.m13090a(sq8Var, -1L, false);
                                    if (!(th2 instanceof InterruptedException)) {
                                        throw th2;
                                    }
                                    Thread.currentThread().interrupt();
                                }
                            } catch (Throwable th3) {
                                threadCurrentThread.setName(name);
                                throw th3;
                            }
                        }
                    } while (sq8VarM13091b != null);
                    threadCurrentThread.setName(name);
                    return;
                }
                return;
            case 10:
                ActionMenuView actionMenuView = ((Toolbar) this.f14679j).f1280i;
                if (actionMenuView == null || (c0562p4 = actionMenuView.f1232A) == null) {
                    return;
                }
                c0562p4.m8312j();
                return;
            case 11:
                ((fy9) this.f14679j).m3844a();
                return;
            case 12:
                AbstractC0102a abstractC0102a = ((fy9) ((vk1) this.f14679j).f37208i).f10241e;
                abstractC0102a.m1943c(abstractC0102a.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 13:
                ((ny9) this.f14679j).f24585k.m11148b(new ok1(4, null, null));
                return;
            case 14:
                throw null;
            case 15:
                m5128a();
                return;
            default:
                if (((vq8) this.f14679j).m11095c(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
        }
    }

    public /* synthetic */ RunnableC0318ij(Object obj, byte b) {
        this.f14678i = b;
        this.f14679j = obj;
    }

    public RunnableC0318ij(ny9 ny9Var) {
        this.f14678i = (byte) 13;
        Objects.requireNonNull(ny9Var);
        this.f14679j = ny9Var;
    }
}
