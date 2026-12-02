package p000;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nc9 extends RippleDrawable {

    /* JADX INFO: renamed from: i */
    public final boolean f23663i;

    /* JADX INFO: renamed from: j */
    public bc1 f23664j;

    /* JADX INFO: renamed from: k */
    public boolean f23665k;

    public nc9(boolean z) {
        super(ColorStateList.valueOf(-16777216), null, z ? new ColorDrawable(-1) : null);
        this.f23663i = z;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.f23663i) {
            this.f23665k = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.f23665k = false;
        return dirtyBounds;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean isProjected() {
        return this.f23665k;
    }
}
