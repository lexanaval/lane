package p000;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fn9 extends en9 {
    public fn9(jn9 jn9Var, WindowInsets windowInsets) {
        super(jn9Var, windowInsets);
    }

    @Override // p000.ym9, p000.gn9
    /* JADX INFO: renamed from: f */
    public List<Rect> mo3592f(int i) {
        return this.f42074c.getBoundingRects(in9.m5227a(i));
    }

    @Override // p000.ym9, p000.gn9
    /* JADX INFO: renamed from: g */
    public List<Rect> mo3593g(int i) {
        return this.f42074c.getBoundingRectsIgnoringVisibility(in9.m5227a(i));
    }

    public fn9(jn9 jn9Var, fn9 fn9Var) {
        super(jn9Var, fn9Var);
    }

    @Override // p000.ym9, p000.gn9
    /* JADX INFO: renamed from: q */
    public void mo3594q() {
    }
}
