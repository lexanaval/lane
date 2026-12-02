package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.skiy.lane.R;

/* JADX INFO: renamed from: o4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0525o4 extends C0777ux implements InterfaceC0599q4 {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0562p4 f24803l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0525o4(C0562p4 c0562p4, Context context) {
        super(context, R.attr.actionOverflowButtonStyle);
        this.f24803l = c0562p4;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        i09.m4815a(this, getContentDescription());
        setOnTouchListener(new ViewOnTouchListenerC0377k4(this, this));
    }

    @Override // p000.InterfaceC0599q4
    /* JADX INFO: renamed from: b */
    public final boolean mo434b() {
        return false;
    }

    @Override // p000.InterfaceC0599q4
    /* JADX INFO: renamed from: c */
    public final boolean mo435c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f24803l.m8312j();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
