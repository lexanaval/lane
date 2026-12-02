package p000;

import android.R;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public enum ds8 {
    /* JADX INFO: Fake field, exist only in values array */
    Cut(AbstractC0021ak.f916E, R.string.cut, R.attr.actionModeCutDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    Copy(AbstractC0021ak.f917F, R.string.copy, R.attr.actionModeCopyDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    Paste(AbstractC0021ak.f918G, R.string.paste, R.attr.actionModePasteDrawable),
    /* JADX INFO: Fake field, exist only in values array */
    SelectAll(AbstractC0021ak.f919H, R.string.selectAll, R.attr.actionModeSelectAllDrawable),
    Autofill(AbstractC0021ak.f920I, Build.VERSION.SDK_INT <= 26 ? com.skiy.lane.R.string.androidx_compose_foundation_autofill : R.string.autofill, 0);


    /* JADX INFO: renamed from: i */
    public final Object f6640i;

    /* JADX INFO: renamed from: j */
    public final int f6641j;

    /* JADX INFO: renamed from: k */
    public final int f6642k;

    ds8(Object obj, int i, int i2) {
        this.f6640i = obj;
        this.f6641j = i;
        this.f6642k = i2;
    }
}
