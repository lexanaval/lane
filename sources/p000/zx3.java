package p000;

import android.content.Context;
import android.view.GestureDetector;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zx3 {

    /* JADX INFO: renamed from: a */
    public final C0910yi f44049a;

    /* JADX INFO: renamed from: b */
    public int f44050b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f44051c;

    /* JADX INFO: renamed from: d */
    public final GestureDetector f44052d;

    public zx3(Context context, C0910yi c0910yi) {
        this.f44049a = c0910yi;
        this.f44052d = new GestureDetector(context, new yx3(this));
    }
}
