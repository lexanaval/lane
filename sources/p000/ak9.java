package p000;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ak9 extends AbstractC0179er {

    /* JADX INFO: renamed from: J */
    public final View f989J;

    /* JADX INFO: renamed from: K */
    public final ck5 f990K;

    /* JADX INFO: renamed from: L */
    public kv7 f991L;

    /* JADX INFO: renamed from: M */
    public y73 f992M;

    /* JADX INFO: renamed from: N */
    public y73 f993N;

    /* JADX INFO: renamed from: O */
    public y73 f994O;

    public ak9(Context context, y73 y73Var, i93 i93Var, lv7 lv7Var, int i, ViewTreeObserverOnGlobalLayoutListenerC0429lj viewTreeObserverOnGlobalLayoutListenerC0429lj) {
        View view = (View) y73Var.mo37c(context);
        ck5 ck5Var = new ck5();
        super(context, i93Var, i, ck5Var, view, viewTreeObserverOnGlobalLayoutListenerC0429lj);
        this.f989J = view;
        this.f990K = ck5Var;
        setClipChildren(false);
        String strValueOf = String.valueOf(i);
        Object objMo208e = lv7Var != null ? lv7Var.mo208e(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objMo208e instanceof SparseArray ? (SparseArray) objMo208e : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (lv7Var != null) {
            setSavableRegistryEntry(lv7Var.mo205a(new C0031ar(this, (byte) 2), strValueOf));
        }
        C0099cm c0099cm = C0823w5.f38207b;
        this.f992M = c0099cm;
        this.f993N = c0099cm;
        this.f994O = c0099cm;
    }

    /* JADX INFO: renamed from: n */
    public static final void m358n(ak9 ak9Var) {
        ak9Var.f994O.mo37c(ak9Var.f989J);
        ak9Var.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(kv7 kv7Var) {
        kv7 kv7Var2 = this.f991L;
        if (kv7Var2 != null) {
            ((j05) kv7Var2).m5399D();
        }
        this.f991L = kv7Var;
    }

    public final ck5 getDispatcher() {
        return this.f990K;
    }

    public final y73 getReleaseBlock() {
        return this.f994O;
    }

    public final y73 getResetBlock() {
        return this.f993N;
    }

    public /* bridge */ /* synthetic */ AbstractC0041b0 getSubCompositionView() {
        return null;
    }

    public final y73 getUpdateBlock() {
        return this.f992M;
    }

    public final void setReleaseBlock(y73 y73Var) {
        this.f994O = y73Var;
        setRelease(new C0031ar(this, (byte) 3));
    }

    public final void setResetBlock(y73 y73Var) {
        this.f993N = y73Var;
        setReset(new C0031ar(this, (byte) 4));
    }

    public final void setUpdateBlock(y73 y73Var) {
        this.f992M = y73Var;
        setUpdate(new C0031ar(this, (byte) 5));
    }

    public View getViewRoot() {
        return this;
    }
}
