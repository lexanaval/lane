package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: renamed from: k4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC0377k4 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: i */
    public final float f17242i;

    /* JADX INFO: renamed from: j */
    public final int f17243j;

    /* JADX INFO: renamed from: k */
    public final int f17244k;

    /* JADX INFO: renamed from: l */
    public final View f17245l;

    /* JADX INFO: renamed from: m */
    public b23 f17246m;

    /* JADX INFO: renamed from: n */
    public b23 f17247n;

    /* JADX INFO: renamed from: o */
    public boolean f17248o;

    /* JADX INFO: renamed from: p */
    public int f17249p;

    /* JADX INFO: renamed from: q */
    public final int[] f17250q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ byte f17251r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ View f17252s;

    public ViewOnTouchListenerC0377k4(View view) {
        this.f17250q = new int[2];
        this.f17245l = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f17242i = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f17243j = tapTimeout;
        this.f17244k = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m6010a() {
        b23 b23Var = this.f17247n;
        View view = this.f17245l;
        if (b23Var != null) {
            view.removeCallbacks(b23Var);
        }
        b23 b23Var2 = this.f17246m;
        if (b23Var2 != null) {
            view.removeCallbacks(b23Var2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final g95 m6011b() {
        C0451m4 c0451m4;
        byte b = this.f17251r;
        View view = this.f17252s;
        switch (b) {
            case 0:
                AbstractC0414l4 abstractC0414l4 = ((ActionMenuItemView) view).f1159u;
                if (abstractC0414l4 == null || (c0451m4 = ((C0488n4) abstractC0414l4).f23200a.f26784y) == null) {
                    return null;
                }
                return c0451m4.m4917a();
            default:
                C0451m4 c0451m5 = ((C0525o4) view).f24803l.f26783x;
                if (c0451m5 != null) {
                    return c0451m5.m4917a();
                }
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m6012c() {
        g95 g95VarM6011b;
        byte b = this.f17251r;
        View view = this.f17252s;
        switch (b) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                a95 a95Var = actionMenuItemView.f1157s;
                return a95Var != null && a95Var.mo204a(actionMenuItemView.f1154p) && (g95VarM6011b = m6011b()) != null && g95VarM6011b.mo3954d();
            default:
                ((C0525o4) view).f24803l.m8312j();
                return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:21:0x0060  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e9  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        C0562p4 c0562p4;
        boolean z2;
        g95 g95VarM6011b;
        je2 je2Var;
        boolean z3 = this.f17248o;
        View view2 = this.f17245l;
        if (z3) {
            g95 g95VarM6011b2 = m6011b();
            if (g95VarM6011b2 == null || !g95VarM6011b2.mo3954d() || (je2Var = (je2) g95VarM6011b2.mo3957j()) == null || !je2Var.isShown()) {
                switch (this.f17251r) {
                    case 1:
                        c0562p4 = ((C0525o4) this.f17252s).f24803l;
                        if (c0562p4.f26785z != null) {
                            c0562p4.m8311e();
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        break;
                    default:
                        g95VarM6011b = m6011b();
                        if (g95VarM6011b != null && g95VarM6011b.mo3954d()) {
                            g95VarM6011b.dismiss();
                        }
                        z2 = true;
                        break;
                }
                if (z2) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f17250q;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                je2Var.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zM5650b = je2Var.m5650b(motionEventObtainNoHistory, this.f17249p);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z4 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zM5650b && z4) {
                    z = true;
                } else {
                    switch (this.f17251r) {
                        case 1:
                            c0562p4 = ((C0525o4) this.f17252s).f24803l;
                            if (c0562p4.f26785z != null) {
                                c0562p4.m8311e();
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            break;
                        default:
                            g95VarM6011b = m6011b();
                            if (g95VarM6011b != null) {
                                g95VarM6011b.dismiss();
                            }
                            z2 = true;
                            break;
                    }
                    if (z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f17249p = motionEvent.getPointerId(0);
                    b23 b23Var = this.f17246m;
                    if (b23Var == null) {
                        b23Var = new b23(this, (byte) 0);
                        this.f17246m = b23Var;
                    }
                    view2.postDelayed(b23Var, this.f17243j);
                    b23 b23Var2 = this.f17247n;
                    if (b23Var2 == null) {
                        b23Var2 = new b23(this, (byte) 1);
                        this.f17247n = b23Var2;
                    }
                    view2.postDelayed(b23Var2, this.f17244k);
                } else if (actionMasked2 == 1) {
                    m6010a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f17249p);
                    if (iFindPointerIndex >= 0) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float f = this.f17242i;
                        float f2 = -f;
                        if (x < f2 || y < f2 || x >= (view2.getRight() - view2.getLeft()) + f || y >= (view2.getBottom() - view2.getTop()) + f) {
                            m6010a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            z = m6012c();
                        }
                    }
                } else if (actionMasked2 == 3) {
                    m6010a();
                }
            }
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f17248o = z;
        return z || z3;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f17248o = false;
        this.f17249p = -1;
        b23 b23Var = this.f17246m;
        if (b23Var != null) {
            this.f17245l.removeCallbacks(b23Var);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC0377k4(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.f17251r = (byte) 0;
        this.f17252s = actionMenuItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewOnTouchListenerC0377k4(C0525o4 c0525o4, C0525o4 c0525o5) {
        this(c0525o5);
        this.f17251r = (byte) 1;
        this.f17252s = c0525o4;
    }
}
