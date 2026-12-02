package p000;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.ActionBarContainer;

/* JADX INFO: renamed from: e4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0156e4 extends Drawable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f7087a;

    /* JADX INFO: renamed from: b */
    public final Object f7088b;

    public /* synthetic */ C0156e4(Object obj, byte b) {
        this.f7087a = b;
        this.f7088b = obj;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.f7087a;
        Object obj = this.f7088b;
        switch (b) {
            case 0:
                ActionBarContainer actionBarContainer = (ActionBarContainer) obj;
                if (actionBarContainer.f1189o) {
                    Drawable drawable = actionBarContainer.f1188n;
                    if (drawable != null) {
                        drawable.draw(canvas);
                    }
                    break;
                } else {
                    Drawable drawable2 = actionBarContainer.f1186l;
                    if (drawable2 != null) {
                        drawable2.draw(canvas);
                    }
                    Drawable drawable3 = actionBarContainer.f1187m;
                    if (drawable3 != null && actionBarContainer.f1190p) {
                        drawable3.draw(canvas);
                        break;
                    }
                }
                break;
            default:
                ((oq3) obj).mo3996d(canvas);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        byte b = this.f7087a;
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        switch (this.f7087a) {
            case 0:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.f7088b;
                if (!actionBarContainer.f1189o) {
                    Drawable drawable = actionBarContainer.f1186l;
                    if (drawable != null) {
                        drawable.getOutline(outline);
                    }
                } else if (actionBarContainer.f1188n != null) {
                    actionBarContainer.f1186l.getOutline(outline);
                }
                break;
            default:
                super.getOutline(outline);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        byte b = this.f7087a;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.f7087a;
    }

    /* JADX INFO: renamed from: a */
    private final void m2756a(int i) {
    }

    /* JADX INFO: renamed from: b */
    private final void m2757b(int i) {
    }

    /* JADX INFO: renamed from: c */
    private final void m2758c(ColorFilter colorFilter) {
    }

    /* JADX INFO: renamed from: d */
    private final void m2759d(ColorFilter colorFilter) {
    }
}
