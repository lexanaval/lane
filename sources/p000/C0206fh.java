package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.Build;
import java.util.List;

/* JADX INFO: renamed from: fh */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0206fh {

    /* JADX INFO: renamed from: a */
    public final o13 f9410a;

    /* JADX INFO: renamed from: b */
    public final p13 f9411b;

    /* JADX INFO: renamed from: c */
    public boolean f9412c;

    /* JADX INFO: renamed from: d */
    public Typeface f9413d = m3504a(null);

    /* JADX INFO: renamed from: e */
    public final AssetManager f9414e;

    /* JADX INFO: renamed from: f */
    public final String f9415f;

    public C0206fh(AssetManager assetManager, String str, p13 p13Var, o13 o13Var) {
        this.f9410a = o13Var;
        this.f9411b = p13Var;
        this.f9414e = assetManager;
        this.f9415f = str;
    }

    /* JADX INFO: renamed from: a */
    public final Typeface m3504a(Context context) {
        int size;
        FontVariationAxis[] fontVariationAxisArr;
        FontVariationAxis fontVariationAxis;
        if (context == null) {
            return null;
        }
        Typeface.Builder builder = new Typeface.Builder(this.f9414e, this.f9415f);
        r00.m9075a(context);
        int i = 0;
        int i2 = (Build.VERSION.SDK_INT < 31 || context.getResources().getConfiguration().fontWeightAdjustment == Integer.MAX_VALUE) ? 0 : context.getResources().getConfiguration().fontWeightAdjustment;
        List list = this.f9410a.f24672a;
        if (i2 == 0) {
            int size2 = list.size();
            fontVariationAxisArr = new FontVariationAxis[size2];
            while (i < size2) {
                fontVariationAxisArr[i] = new FontVariationAxis(((l13) list.get(i)).mo6445b(), ((l13) list.get(i)).mo6444a());
                i++;
            }
        } else {
            int size3 = list.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size3) {
                    size = list.size() + 1;
                    break;
                }
                if (z14.m12812k(((l13) list.get(i3)).mo6445b(), "wght")) {
                    size = list.size();
                    break;
                }
                i3++;
            }
            FontVariationAxis[] fontVariationAxisArr2 = new FontVariationAxis[size];
            while (i < size) {
                if (i == list.size()) {
                    fontVariationAxis = new FontVariationAxis("wght", nv4.m7751j(i2 + 400.0f, 1.0f, 1000.0f));
                } else {
                    fontVariationAxis = z14.m12812k(((l13) list.get(i)).mo6445b(), "wght") ? new FontVariationAxis("wght", nv4.m7751j(((l13) list.get(i)).mo6444a() + i2, 1.0f, 1000.0f)) : new FontVariationAxis(((l13) list.get(i)).mo6445b(), ((l13) list.get(i)).mo6444a());
                }
                fontVariationAxisArr2[i] = fontVariationAxis;
                i++;
            }
            fontVariationAxisArr = fontVariationAxisArr2;
        }
        return builder.setFontVariationSettings(fontVariationAxisArr).build();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0206fh)) {
            return false;
        }
        C0206fh c0206fh = (C0206fh) obj;
        return z14.m12812k(this.f9415f, c0206fh.f9415f) && this.f9410a.equals(c0206fh.f9410a);
    }

    public final int hashCode() {
        return this.f9410a.f24672a.hashCode() + (this.f9415f.hashCode() * 31);
    }

    public final String toString() {
        return "Font(assetManager, path=" + this.f9415f + ", weight=" + this.f9411b + ", style=Normal)";
    }
}
