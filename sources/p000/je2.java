package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.skiy.lane.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class je2 extends ListView {

    /* JADX INFO: renamed from: i */
    public final Rect f16098i;

    /* JADX INFO: renamed from: j */
    public int f16099j;

    /* JADX INFO: renamed from: k */
    public int f16100k;

    /* JADX INFO: renamed from: l */
    public int f16101l;

    /* JADX INFO: renamed from: m */
    public int f16102m;

    /* JADX INFO: renamed from: n */
    public int f16103n;

    /* JADX INFO: renamed from: o */
    public he2 f16104o;

    /* JADX INFO: renamed from: p */
    public boolean f16105p;

    /* JADX INFO: renamed from: q */
    public final boolean f16106q;

    /* JADX INFO: renamed from: r */
    public boolean f16107r;

    /* JADX INFO: renamed from: s */
    public sp4 f16108s;

    /* JADX INFO: renamed from: t */
    public RunnableC0318ij f16109t;

    public je2(Context context, boolean z) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.f16098i = new Rect();
        this.f16099j = 0;
        this.f16100k = 0;
        this.f16101l = 0;
        this.f16102m = 0;
        this.f16106q = z;
        setCacheColorHint(0);
    }

    /* JADX INFO: renamed from: a */
    public final int m5649a(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return measuredHeight;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i3 = 0;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = adapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = adapter.getView(i4, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i5 = layoutParams.height;
            view.measure(i, i5 > 0 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : 0);
            view.forceLayout();
            if (i4 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i2) {
                return i2;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0147  */
    /* JADX WARN: Code duplicated, block: B:81:0x015c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0165  */
    /* JADX WARN: Code duplicated, block: B:87:0x0174  */
    /* JADX WARN: Code duplicated, block: B:88:0x0176  */
    /* JADX WARN: Code duplicated, block: B:90:0x017a  */
    /* JADX INFO: renamed from: b */
    public final boolean m5650b(MotionEvent motionEvent, int i) {
        boolean z;
        boolean zM4045a;
        View childAt;
        View childAt2;
        sp4 sp4Var;
        int actionMasked = motionEvent.getActionMasked();
        boolean z2 = true;
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                z = true;
            } else if (actionMasked != 3) {
                z = true;
                z2 = false;
            } else {
                z = false;
                z2 = false;
            }
            if (z || z2) {
                this.f16107r = false;
                setPressed(false);
                drawableStateChanged();
                childAt2 = getChildAt(this.f16103n - getFirstVisiblePosition());
                if (childAt2 != null) {
                    childAt2.setPressed(false);
                }
            }
            sp4Var = this.f16108s;
            if (z) {
                if (sp4Var == null) {
                    sp4Var = new sp4(this);
                    this.f16108s = sp4Var;
                }
                sp4Var.f32699w = true;
                sp4Var.onTouch(this, motionEvent);
            } else if (sp4Var != null) {
                if (sp4Var.f32699w) {
                    sp4Var.m9914d();
                }
                sp4Var.f32699w = false;
            }
            return z;
        }
        z = false;
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            z = false;
            z2 = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y);
            if (iPointToPosition != -1) {
                View childAt3 = getChildAt(iPointToPosition - getFirstVisiblePosition());
                float f = x;
                float f2 = y;
                this.f16107r = true;
                ee2.m2884a(this, f, f2);
                if (!isPressed()) {
                    setPressed(true);
                }
                layoutChildren();
                int i2 = this.f16103n;
                if (i2 != -1 && (childAt = getChildAt(i2 - getFirstVisiblePosition())) != null && childAt != childAt3 && childAt.isPressed()) {
                    childAt.setPressed(false);
                }
                this.f16103n = iPointToPosition;
                ee2.m2884a(childAt3, f - childAt3.getLeft(), f2 - childAt3.getTop());
                if (!childAt3.isPressed()) {
                    childAt3.setPressed(true);
                }
                Drawable selector = getSelector();
                boolean z3 = (selector == null || iPointToPosition == -1) ? false : true;
                if (z3) {
                    selector.setVisible(false, false);
                }
                int left = childAt3.getLeft();
                int top = childAt3.getTop();
                int right = childAt3.getRight();
                int bottom = childAt3.getBottom();
                Rect rect = this.f16098i;
                rect.set(left, top, right, bottom);
                rect.left -= this.f16099j;
                rect.top -= this.f16100k;
                rect.right += this.f16101l;
                rect.bottom += this.f16102m;
                if (Build.VERSION.SDK_INT >= 33) {
                    zM4045a = ge2.m4045a(this);
                } else {
                    Field field = ie2.f14420a;
                    if (field != null) {
                        try {
                            zM4045a = field.getBoolean(this);
                        } catch (IllegalAccessException e) {
                            e.printStackTrace();
                            zM4045a = false;
                        }
                    } else {
                        zM4045a = false;
                    }
                }
                if (childAt3.isEnabled() != zM4045a) {
                    boolean z4 = !zM4045a;
                    if (Build.VERSION.SDK_INT >= 33) {
                        ge2.m4046b(this, z4);
                    } else {
                        Field field2 = ie2.f14420a;
                        if (field2 != null) {
                            try {
                                field2.set(this, Boolean.valueOf(z4));
                            } catch (IllegalAccessException e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                    if (iPointToPosition != -1) {
                        refreshDrawableState();
                    }
                }
                if (z3) {
                    float fExactCenterX = rect.exactCenterX();
                    float fExactCenterY = rect.exactCenterY();
                    selector.setVisible(getVisibility() == 0, false);
                    selector.setHotspot(fExactCenterX, fExactCenterY);
                }
                Drawable selector2 = getSelector();
                if (selector2 != null && iPointToPosition != -1) {
                    selector2.setHotspot(f, f2);
                }
                he2 he2Var = this.f16104o;
                if (he2Var != null) {
                    he2Var.f12607j = false;
                }
                refreshDrawableState();
                if (actionMasked == 1) {
                    performItemClick(childAt3, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                }
                z2 = false;
                z = true;
            }
        }
        if (z) {
            this.f16107r = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f16103n - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        } else {
            this.f16107r = false;
            setPressed(false);
            drawableStateChanged();
            childAt2 = getChildAt(this.f16103n - getFirstVisiblePosition());
            if (childAt2 != null) {
                childAt2.setPressed(false);
            }
        }
        sp4Var = this.f16108s;
        if (z) {
            if (sp4Var == null) {
                sp4Var = new sp4(this);
                this.f16108s = sp4Var;
            }
            sp4Var.f32699w = true;
            sp4Var.onTouch(this, motionEvent);
        } else if (sp4Var != null) {
            if (sp4Var.f32699w) {
                sp4Var.m9914d();
            }
            sp4Var.f32699w = false;
        }
        return z;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.f16098i;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.f16109t == null) {
            super.drawableStateChanged();
            he2 he2Var = this.f16104o;
            if (he2Var != null) {
                he2Var.f12607j = true;
            }
            Drawable selector = getSelector();
            if (selector != null && this.f16107r && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.f16106q || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.f16106q || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.f16106q || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.f16106q && this.f16105p) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f16109t = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f16109t == null) {
            RunnableC0318ij runnableC0318ij = new RunnableC0318ij(this, (byte) 3);
            this.f16109t = runnableC0318ij;
            post(runnableC0318ij);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (Build.VERSION.SDK_INT < 30 || !fe2.f9268d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        fe2.f9265a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        fe2.f9266b.invoke(this, Integer.valueOf(iPointToPosition));
                        fe2.f9267c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    } catch (InvocationTargetException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.f16107r && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f16103n = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        RunnableC0318ij runnableC0318ij = this.f16109t;
        if (runnableC0318ij != null) {
            je2 je2Var = (je2) runnableC0318ij.f14679j;
            je2Var.f16109t = null;
            je2Var.removeCallbacks(runnableC0318ij);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.f16105p = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        he2 he2Var = null;
        if (drawable != null) {
            he2 he2Var2 = new he2();
            Drawable drawable2 = he2Var2.f12606i;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            he2Var2.f12606i = drawable;
            drawable.setCallback(he2Var2);
            he2Var2.f12607j = true;
            he2Var = he2Var2;
        }
        this.f16104o = he2Var;
        super.setSelector(he2Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f16099j = rect.left;
        this.f16100k = rect.top;
        this.f16101l = rect.right;
        this.f16102m = rect.bottom;
    }
}
