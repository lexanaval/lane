package p000;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q82 extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f28495a;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        ek9 ek9Var;
        Outline outline2;
        switch (this.f28495a) {
            case 0:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 1:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 2:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 3:
                if (!(view instanceof ek9) || (outline2 = (ek9Var = (ek9) view).f7901m) == null) {
                    return;
                }
                outline.set(outline2);
                float f = ek9Var.f7907s;
                if (f == 0.0f && ek9Var.f7908t == 0.0f) {
                    return;
                }
                outline.offset((int) f, (int) ek9Var.f7908t);
                return;
            default:
                view.getClass();
                throw new ClassCastException();
        }
    }
}
