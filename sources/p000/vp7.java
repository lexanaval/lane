package p000;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vp7 {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f37422a;

    /* JADX INFO: renamed from: b */
    public final Configuration f37423b;

    /* JADX INFO: renamed from: c */
    public final int f37424c;

    public vp7(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f37422a = colorStateList;
        this.f37423b = configuration;
        this.f37424c = theme == null ? 0 : theme.hashCode();
    }
}
