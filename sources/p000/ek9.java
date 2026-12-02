package p000;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ek9 extends View {

    /* JADX INFO: renamed from: u */
    public static final q82 f7896u = new q82((byte) 3);

    /* JADX INFO: renamed from: i */
    public final id2 f7897i;

    /* JADX INFO: renamed from: j */
    public final b71 f7898j;

    /* JADX INFO: renamed from: k */
    public final a71 f7899k;

    /* JADX INFO: renamed from: l */
    public boolean f7900l;

    /* JADX INFO: renamed from: m */
    public Outline f7901m;

    /* JADX INFO: renamed from: n */
    public boolean f7902n;

    /* JADX INFO: renamed from: o */
    public e42 f7903o;

    /* JADX INFO: renamed from: p */
    public ce4 f7904p;

    /* JADX INFO: renamed from: q */
    public y73 f7905q;

    /* JADX INFO: renamed from: r */
    public dd3 f7906r;

    /* JADX INFO: renamed from: s */
    public float f7907s;

    /* JADX INFO: renamed from: t */
    public float f7908t;

    public ek9(id2 id2Var, b71 b71Var, a71 a71Var) {
        super(id2Var.getContext());
        this.f7897i = id2Var;
        this.f7898j = b71Var;
        this.f7899k = a71Var;
        setOutlineProvider(f7896u);
        this.f7902n = true;
        this.f7903o = AbstractC0021ak.f941s;
        this.f7904p = ce4.f4130i;
        fd3.f9227a.getClass();
        this.f7905q = C0660rr.f31043z;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.f7907s;
        a71 a71Var = this.f7899k;
        b71 b71Var = this.f7898j;
        if (f > 0.0f || this.f7908t > 0.0f) {
            int iSave = canvas.save();
            canvas.translate(this.f7907s, this.f7908t);
            C0725ti c0725ti = b71Var.f2199a;
            Canvas canvas2 = c0725ti.f33971a;
            c0725ti.f33971a = canvas;
            e42 e42Var = this.f7903o;
            ce4 ce4Var = this.f7904p;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(getWidth())) << 32) | (((long) Float.floatToRawIntBits(getHeight())) & 4294967295L);
            dd3 dd3Var = this.f7906r;
            y73 y73Var = this.f7905q;
            oa1 oa1Var = a71Var.f301j;
            oa1 oa1Var2 = a71Var.f301j;
            e42 e42VarM7927z = oa1Var.m7927z();
            ce4 ce4VarM7886B = oa1Var2.m7886B();
            x61 x61VarM7923v = oa1Var2.m7923v();
            long jM7889E = oa1Var2.m7889E();
            dd3 dd3Var2 = (dd3) oa1Var2.f25077k;
            oa1Var2.m7905W(e42Var);
            oa1Var2.m7906X(ce4Var);
            oa1Var2.m7904V(c0725ti);
            oa1Var2.m7907Y(jFloatToRawIntBits);
            oa1Var2.f25077k = dd3Var;
            c0725ti.mo9341i();
            try {
                y73Var.mo37c(a71Var);
                c0725ti.mo9349q();
                oa1Var2.m7905W(e42VarM7927z);
                oa1Var2.m7906X(ce4VarM7886B);
                oa1Var2.m7904V(x61VarM7923v);
                oa1Var2.m7907Y(jM7889E);
                oa1Var2.f25077k = dd3Var2;
                b71Var.f2199a.f33971a = canvas2;
                canvas.restoreToCount(iSave);
            } catch (Throwable th) {
                c0725ti.mo9349q();
                oa1Var2.m7905W(e42VarM7927z);
                oa1Var2.m7906X(ce4VarM7886B);
                oa1Var2.m7904V(x61VarM7923v);
                oa1Var2.m7907Y(jM7889E);
                oa1Var2.f25077k = dd3Var2;
                throw th;
            }
        } else {
            C0725ti c0725ti2 = b71Var.f2199a;
            Canvas canvas3 = c0725ti2.f33971a;
            c0725ti2.f33971a = canvas;
            e42 e42Var2 = this.f7903o;
            ce4 ce4Var2 = this.f7904p;
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(getWidth())) << 32) | (((long) Float.floatToRawIntBits(getHeight())) & 4294967295L);
            dd3 dd3Var3 = this.f7906r;
            y73 y73Var2 = this.f7905q;
            oa1 oa1Var3 = a71Var.f301j;
            oa1 oa1Var4 = a71Var.f301j;
            e42 e42VarM7927z2 = oa1Var3.m7927z();
            ce4 ce4VarM7886B2 = oa1Var4.m7886B();
            x61 x61VarM7923v2 = oa1Var4.m7923v();
            long jM7889E2 = oa1Var4.m7889E();
            dd3 dd3Var4 = (dd3) oa1Var4.f25077k;
            oa1Var4.m7905W(e42Var2);
            oa1Var4.m7906X(ce4Var2);
            oa1Var4.m7904V(c0725ti2);
            oa1Var4.m7907Y(jFloatToRawIntBits2);
            oa1Var4.f25077k = dd3Var3;
            c0725ti2.mo9341i();
            try {
                y73Var2.mo37c(a71Var);
                c0725ti2.mo9349q();
                oa1Var4.m7905W(e42VarM7927z2);
                oa1Var4.m7906X(ce4VarM7886B2);
                oa1Var4.m7904V(x61VarM7923v2);
                oa1Var4.m7907Y(jM7889E2);
                oa1Var4.f25077k = dd3Var4;
                b71Var.f2199a.f33971a = canvas3;
            } catch (Throwable th2) {
                c0725ti2.mo9349q();
                oa1Var4.m7905W(e42VarM7927z2);
                oa1Var4.m7906X(ce4VarM7886B2);
                oa1Var4.m7904V(x61VarM7923v2);
                oa1Var4.m7907Y(jM7889E2);
                oa1Var4.f25077k = dd3Var4;
                throw th2;
            }
        }
        this.f7900l = false;
    }

    public final boolean getCanUseCompositingLayer$ui_graphics() {
        return this.f7902n;
    }

    public final b71 getCanvasHolder() {
        return this.f7898j;
    }

    public final View getOwnerView() {
        return this.f7897i;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f7902n;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f7900l) {
            return;
        }
        this.f7900l = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics(boolean z) {
        if (this.f7902n != z) {
            this.f7902n = z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z) {
        this.f7900l = z;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
