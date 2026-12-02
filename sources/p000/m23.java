package p000;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.skiy.lane.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m23 extends FrameLayout {

    /* JADX INFO: renamed from: i */
    public final ArrayList f20713i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f20714j;

    /* JADX INFO: renamed from: k */
    public View.OnApplyWindowInsetsListener f20715k;

    /* JADX INFO: renamed from: l */
    public boolean f20716l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m23(Context context, AttributeSet attributeSet, w23 w23Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.f20713i = new ArrayList();
        this.f20714j = new ArrayList();
        this.f20716l = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wd7.f38599b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        j23 j23VarM11267C = w23Var.m11267C(id);
        if (classAttribute != null && j23VarM11267C == null) {
            if (id == -1) {
                fr2.m3619r(ml1.m7224l("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            q23 q23VarM11270G = w23Var.m11270G();
            context.getClassLoader();
            j23 j23VarM8631a = q23VarM11270G.m8631a(classAttribute);
            j23VarM8631a.getClass();
            j23VarM8631a.f15568F = id;
            j23VarM8631a.f15569G = id;
            j23VarM8631a.f15570H = string;
            j23VarM8631a.f15564B = w23Var;
            l23 l23Var = w23Var.f38025w;
            j23VarM8631a.f15565C = l23Var;
            j23VarM8631a.f15575M = true;
            if ((l23Var == null ? null : l23Var.f18989v) != null) {
                j23VarM8631a.f15575M = true;
            }
            ei0 ei0Var = new ei0(w23Var);
            ei0Var.f7721o = true;
            j23VarM8631a.f15576N = this;
            j23VarM8631a.f15604x = true;
            ei0Var.m2912f(getId(), j23VarM8631a, string);
            if (ei0Var.f7713g) {
                fr2.m3619r("This transaction is already being added to the back stack");
                throw null;
            }
            w23 w23Var2 = ei0Var.f7723q;
            if (w23Var2.f38025w != null && !w23Var2.f37996J) {
                w23Var2.m11315z(true);
                ei0 ei0Var2 = w23Var2.f38010h;
                if (ei0Var2 != null) {
                    ei0Var2.f7724r = false;
                    ei0Var2.m2910d();
                    if (w23.m11260J(3)) {
                        Log.d("FragmentManager", "Reversing mTransitioningOp " + w23Var2.f38010h + " as part of execSingleAction for action " + ei0Var);
                    }
                    w23Var2.f38010h.m2911e(false, false);
                    w23Var2.f38010h.mo2907a(w23Var2.f37998L, w23Var2.f37999M);
                    ArrayList arrayList = w23Var2.f38010h.f7707a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        j23 j23Var = ((g33) obj).f10434b;
                        if (j23Var != null) {
                            j23Var.f15601u = false;
                        }
                    }
                    w23Var2.f38010h = null;
                }
                ei0Var.mo2907a(w23Var2.f37998L, w23Var2.f37999M);
                w23Var2.f38004b = true;
                try {
                    w23Var2.m11279T(w23Var2.f37998L, w23Var2.f37999M);
                    w23Var2.m11291d();
                    w23Var2.m11294e0();
                    w23Var2.m11311v();
                    ((HashMap) w23Var2.f38005c.f31636k).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    w23Var2.m11291d();
                    throw th;
                }
            }
        }
        ArrayList arrayListM9601I = w23Var.f38005c.m9601I();
        int size2 = arrayListM9601I.size();
        while (i < size2) {
            Object obj2 = arrayListM9601I.get(i);
            i++;
            j23 j23Var2 = ((d33) obj2).f5427c;
            getId();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7073a(View view) {
        if (this.f20714j.contains(view)) {
            this.f20713i.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof j23 ? (j23) tag : null) != null) {
            super.addView(view, i, layoutParams);
        } else {
            fr2.m3612k(view, " is not associated with a Fragment.", "Views added to a FragmentContainerView must be associated with a Fragment. View ");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        jn9 jn9VarM5773c;
        windowInsets.getClass();
        jn9 jn9VarM5773c2 = jn9.m5773c(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f20715k;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            windowInsetsOnApplyWindowInsets.getClass();
            jn9VarM5773c = jn9.m5773c(null, windowInsetsOnApplyWindowInsets);
        } else {
            Field field = xj9.f40499a;
            WindowInsets windowInsetsM5774b = jn9VarM5773c2.m5774b();
            if (windowInsetsM5774b != null && !windowInsetsM5774b.equals(windowInsetsM5774b)) {
                jn9VarM5773c2 = jn9.m5773c(this, windowInsetsM5774b);
            }
            jn9VarM5773c = jn9VarM5773c2;
        }
        if (!jn9VarM5773c.f16496a.mo4206s()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                xj9.m12212a(getChildAt(i), jn9VarM5773c);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.f20716l) {
            ArrayList arrayList = this.f20713i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (this.f20716l) {
            ArrayList arrayList = this.f20713i;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        this.f20714j.remove(view);
        if (this.f20713i.remove(view)) {
            this.f20716l = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends j23> F getFragment() {
        j23 j23Var;
        SignInHubActivity signInHubActivity;
        w23 w23VarM5489h;
        View view = this;
        while (true) {
            if (view == null) {
                j23Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            j23Var = tag instanceof j23 ? (j23) tag : null;
            if (j23Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (j23Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    signInHubActivity = null;
                    break;
                }
                if (context instanceof SignInHubActivity) {
                    signInHubActivity = (SignInHubActivity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (signInHubActivity == null) {
                bf2.m1139i(this, " is not within a subclass of FragmentActivity.", "View ");
                return null;
            }
            w23VarM5489h = ((l23) signInHubActivity.f4772C.f1944i).f18992y;
        } else {
            if (j23Var.f15565C == null || !j23Var.f15599s) {
                throw new IllegalStateException("The Fragment " + j23Var + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            w23VarM5489h = j23Var.m5489h();
        }
        return (F) w23VarM5489h.m11267C(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                m7073a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        m7073a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        m7073a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        view.getClass();
        m7073a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            m7073a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            m7073a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.f20716l = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f20715k = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.f20714j.add(view);
        }
        super.startViewTransition(view);
    }
}
